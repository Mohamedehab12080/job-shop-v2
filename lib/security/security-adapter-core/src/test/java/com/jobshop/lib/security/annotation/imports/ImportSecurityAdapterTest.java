package com.jobshop.lib.security.annotation.imports;

import com.jobshop.lib.security.core.error.RESTGlobalExceptionHandler;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The services get the security error handler only through {@link ImportSecurityAdapter}: the handler's own test uses a
 * standalone MockMvc, which does not prove it is registered.
 */
class ImportSecurityAdapterTest {

    @Test
    void importsTheSecurityErrorHandler() {
        Import imports = ImportSecurityAdapter.Root.class.getAnnotation(Import.class);
        assertTrue(Arrays.asList(imports.value()).contains(RESTGlobalExceptionHandler.class),
                "ImportSecurityAdapter must import the security RESTGlobalExceptionHandler");
    }
}
