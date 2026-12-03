package com.jobshop.lib.rest.core.error;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Errors Spring MVC raises before a controller runs get their own status and REST error code instead of 500
 * REST-0001.
 */
class RESTGlobalExceptionHandlerTest {

    @RestController
    static class ItemsController {
        @GetMapping("/items")
        Map<String, String> list() {
            return Map.of("name", "item");
        }

        @PostMapping(value = "/items", consumes = MediaType.APPLICATION_JSON_VALUE)
        Map<String, Object> create(@RequestBody Map<String, Object> item) {
            return item;
        }
    }

    private final MockMvc mvc = MockMvcBuilders.standaloneSetup(new ItemsController())
            .setControllerAdvice(new RESTGlobalExceptionHandler())
            .build();

    @Test
    void unknownPath_is404() throws Exception {
        mvc.perform(get("/no/such/path"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("REST-0005"));
    }

    @Test
    void wrongMethod_is405_withAllowHeader() throws Exception {
        mvc.perform(delete("/items"))
                .andExpect(status().isMethodNotAllowed())
                .andExpect(header().exists("Allow"))
                .andExpect(jsonPath("$.code").value("REST-0006"));
    }

    @Test
    void unsupportedContentType_is415() throws Exception {
        mvc.perform(post("/items").contentType(MediaType.TEXT_PLAIN).content("name=item"))
                .andExpect(status().isUnsupportedMediaType())
                .andExpect(jsonPath("$.code").value("REST-0007"));
    }

    @Test
    void unreadableBody_is400() throws Exception {
        mvc.perform(post("/items").contentType(MediaType.APPLICATION_JSON).content("{\"name\": "))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("REST-0004"))
                .andExpect(jsonPath("$.reqBodyErrors[0]").value("The request body can't be read"));
    }

    @Test
    void validRequest_isUnchanged() throws Exception {
        mvc.perform(post("/items").contentType(MediaType.APPLICATION_JSON).content("{\"name\": \"item\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("item"));
    }
}
