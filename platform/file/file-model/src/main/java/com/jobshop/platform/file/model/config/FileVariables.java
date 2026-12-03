package com.jobshop.platform.file.model.config;

import com.jobshop.lib.proxy.model.config.ProxyAdapterVariables;

import static com.jobshop.lib.proxy.model.config.ProxyAdapterVariables.PROXY_CLIENT_MODE_LOCAL;
import static com.jobshop.lib.proxy.model.config.ProxyAdapterVariables.PROXY_CLIENT_MODE_REST;

public class FileVariables {
    public static final String MODULE_NAME = "File";
    public static final String MODULE_LABEL = "file";
    public static final String MODULE_PATH = "com.jobshop.platform.file";

    public static final String REST_PROXY_BEAN_PREFIX = PROXY_CLIENT_MODE_REST + "_" + MODULE_LABEL + "_";
    public static final String REST_PROXY_SERVICE_BEAN_NAME = REST_PROXY_BEAN_PREFIX + ProxyAdapterVariables.PROXY_SERVICE_BEAN_NAME_POSTFIX;
    public static final String LOCAL_PROXY_SERVICE_BEAN_NAME = PROXY_CLIENT_MODE_LOCAL + "_" + MODULE_LABEL + "_" + ProxyAdapterVariables.PROXY_SERVICE_BEAN_NAME_POSTFIX;

    public static final String PROPERTY_FILE_PATH = MODULE_PATH + ".config.location";
    public static final String IS_ENABLED_PROPERTY = MODULE_PATH + ".is-enabled";

    public static final String PROXY_PREFIX = MODULE_PATH + ".proxy";
    public static final String PROXY_TYPE_PROPERTY = PROXY_PREFIX + ".client-type";

    public static final String DATABASE_PREFIX = MODULE_PATH + ".database";

    private FileVariables() {
    }
}
