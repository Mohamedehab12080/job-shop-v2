package com.jobshop.lib.session.api.service;

/**
 * Lets a business module put its own values in the request context (for example as-backend's store id) while the
 * library stays generic. Every bean implementing this interface is called, in {@code @Order}, after the library has
 * filled the context:
 * <ul>
 *     <li>{@link #initializeRestRequestContext(Object...)} by the REST filter of rest-adapter-core, before the
 *     controller; input: the {@code HttpServletRequest} and the {@code HttpServletResponse};</li>
 *     <li>{@link #initializeMQRequestContext(Object...)} by the MQ context of mq-adapter-core, before the listener;
 *     input: the message headers ({@code Map<String, Object>}).</li>
 * </ul>
 * A handler implements both: a module decides explicitly what each kind of request puts in the context.
 */
public interface RequestContextHandler {

    void initializeRestRequestContext(Object... input);

    void initializeMQRequestContext(Object... input);
}
