package com.jobshop.platform.file.proxy.rest.client.service;

import com.jobshop.lib.common.model.enums.AppLanguages;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.proxy.api.service.RestClientProxy;
import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.platform.file.model.config.FileVariables;
import com.jobshop.platform.file.model.generated.FileVTO;
import com.jobshop.platform.file.model.generated.UploadFileVTO;
import com.jobshop.platform.file.model.helpers.FileInfo;
import com.jobshop.platform.file.proxy.service.FileMgtProxyService;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Optional;

import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.BEARER_USER_TOKEN;
import static com.jobshop.platform.file.proxy.annotation.config.FileProxyConfig.*;
import static org.springframework.http.HttpHeaders.AUTHORIZATION;

@Service(FileVariables.REST_PROXY_SERVICE_BEAN_NAME)
@LogClass
@RequiredArgsConstructor
public class RestClientFileProxyService implements FileMgtProxyService, RestClientProxy {

    private final RequestContext context;

    @Setter
    private RestClient restClient;

    @Override
    public UploadFileVTO uploadFile(Integer domainId, FileInfo file, AppLanguages language) {
        String token = context.get(BEARER_USER_TOKEN);

        ByteArrayResource content = new ByteArrayResource(file.getContent()) {
            @Override
            public String getFilename() {
                return file.getOriginalFilename();
            }
        };

        HttpHeaders partHeaders = new HttpHeaders();
        partHeaders.setContentType(file.getContentType() != null
                ? MediaType.parseMediaType(file.getContentType())
                : MediaType.APPLICATION_OCTET_STREAM);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", new HttpEntity<>(content, partHeaders));

        return restClient.post()
                .uri(uriBuilder -> uriBuilder.path(UPLOAD_FILE_PATH)
                        .queryParamIfPresent("language", Optional.ofNullable(language))
                        .build(domainId))
                .header(AUTHORIZATION, token)
                .contentType(MediaType.MULTIPART_FORM_DATA)
                .body(body)
                .retrieve()
                .body(UploadFileVTO.class);
    }

    @Override
    public FileInfo downloadFile(String fid, AppLanguages language) {
        String token = context.get(BEARER_USER_TOKEN);
        ResponseEntity<byte[]> response = restClient.get()
                .uri(uriBuilder -> uriBuilder.path(DOWNLOAD_FILE_PATH)
                        .queryParamIfPresent("language", Optional.ofNullable(language))
                        .build(fid))
                .header(AUTHORIZATION, token)
                .retrieve()
                .toEntity(byte[].class);

        byte[] bytes = response.getBody() != null ? response.getBody() : new byte[0];
        String filename = Optional.ofNullable(response.getHeaders().getContentDisposition().getFilename())
                .orElse(fid);
        String ext = filename.contains(".")
                ? filename.substring(filename.lastIndexOf('.') + 1).toLowerCase()
                : "";
        MediaType contentType = response.getHeaders().getContentType();
        return FileInfo.builder()
                .originalFilename(filename)
                .extension(ext)
                .size(bytes.length)
                .contentType(contentType != null ? contentType.toString() : MediaType.APPLICATION_OCTET_STREAM_VALUE)
                .content(bytes)
                .build();
    }

    @Override
    public FileVTO getFileByFID(String fid) {
        String token = context.get(BEARER_USER_TOKEN);
        return restClient.get()
                .uri(uriBuilder -> uriBuilder.path(FILE_METADATA_PATH).build(fid))
                .header(AUTHORIZATION, token)
                .retrieve()
                .body(FileVTO.class);
    }

    @Override
    public void updateFileUsage(Integer domainId, String entityId, List<String> fids) {
        throw new UnsupportedOperationException("updateFileUsage is only available through the LOCAL file proxy");
    }

    @Override
    public void deleteAllByFids(List<String> fids) {
        throw new UnsupportedOperationException("deleteAllByFids is only available through the LOCAL file proxy");
    }
}
