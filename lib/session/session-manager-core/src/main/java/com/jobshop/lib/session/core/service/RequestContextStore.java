package com.jobshop.lib.session.core.service;

import com.jobshop.lib.session.model.interfaces.RequestContextKeys;
import org.slf4j.MDC;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The request context of the current thread, in a plain {@link ThreadLocal}: no logging library holds it.
 * <p>
 * Values are kept as text and converted to the requested type on read. A key holds one value, a list ({@link
 * RequestContextKeys#isList()}) or a stack. The value of a single-value key whose {@link RequestContextKeys#isLogged()}
 * is true is also copied to SLF4J's {@link MDC}, where the log patterns ({@code %X{USER_ID}}) and the JSON logs read it;
 * lists and secrets stay out of the logs. {@link #clear()} removes only the keys of the context, so the tracing ids in
 * the MDC stay.
 */
final class RequestContextStore {
    private static final ThreadLocal<Map<RequestContextKeys, Object>> VALUES =
            ThreadLocal.withInitial(LinkedHashMap::new);

    private RequestContextStore() {
    }

    // ---------------------------------------------------------------- single values

    static void put(RequestContextKeys key, Object value) {
        String text = String.valueOf(value);
        VALUES.get().put(key, text);
        log(key, text);
    }

    /**
     * The value of the key converted to {@code clazz}; for a stack key, the top of the stack.
     */
    static <T> T get(RequestContextKeys key, Class<T> clazz) {
        Object value = VALUES.get().get(key);
        if (value instanceof Deque<?> stack)
            value = stack.peek();
        return castValue((String) value, clazz);
    }

    static boolean containsKey(RequestContextKeys key) {
        return VALUES.get().containsKey(key);
    }

    static void remove(RequestContextKeys key) {
        VALUES.get().remove(key);
        MDC.remove(key.label());
    }

    // ---------------------------------------------------------------- lists

    static void putList(RequestContextKeys key, List<?> values) {
        List<String> texts = new ArrayList<>(values.size());
        values.forEach(value -> texts.add(String.valueOf(value)));
        VALUES.get().put(key, texts);
    }

    /**
     * Sets the item at {@code index}, or appends it when {@code index} is the size of the list.
     */
    static void putListItem(RequestContextKeys key, int index, Object value) {
        List<String> list = list(key);
        if (list == null) {
            list = new ArrayList<>();
            VALUES.get().put(key, list);
        }
        if (index == list.size())
            list.add(String.valueOf(value));
        else
            list.set(index, String.valueOf(value));
    }

    // key.dataType() is untyped, so T is the caller's assertion about the key's data type
    @SuppressWarnings("unchecked")
    static <T> List<T> getList(RequestContextKeys key) {
        List<String> list = list(key);
        List<T> values = new ArrayList<>(list == null ? 0 : list.size());
        if (list != null)
            list.forEach(item -> values.add((T) castValue(item, key.dataType())));
        return values;
    }

    // key.dataType() is untyped, so T is the caller's assertion about the key's data type
    @SuppressWarnings("unchecked")
    static <T> T getListItem(RequestContextKeys key, int index) {
        List<String> list = list(key);
        return list == null ? null : (T) castValue(list.get(index), key.dataType());
    }

    // ---------------------------------------------------------------- stacks

    static void push(RequestContextKeys key, String value) {
        stack(key, true).push(value);
        log(key, value);
    }

    static String pop(RequestContextKeys key) {
        Deque<String> stack = stack(key, false);
        if (stack == null)
            return null;

        String value = stack.pop();
        if (stack.isEmpty())
            remove(key);
        else
            log(key, stack.peek());
        return value;
    }

    // ---------------------------------------------------------------- whole context

    /**
     * Every value as text, by key label (a list as {@code [a, b]}, a stack by its top value).
     */
    static Map<String, String> getAll() {
        Map<String, String> all = new LinkedHashMap<>();
        VALUES.get().forEach((key, value) -> all.put(key.label(),
                value instanceof Deque<?> stack ? String.valueOf(stack.peek()) : String.valueOf(value)));
        return Collections.unmodifiableMap(all);
    }

    static void clear() {
        VALUES.get().keySet().forEach(key -> MDC.remove(key.label()));
        VALUES.remove();
    }

    // ---------------------------------------------------------------- helpers

    private static void log(RequestContextKeys key, String value) {
        if (!key.isList() && key.isLogged())
            MDC.put(key.label(), value);
    }

    @SuppressWarnings("unchecked")
    private static List<String> list(RequestContextKeys key) {
        return (List<String>) VALUES.get().get(key);
    }

    @SuppressWarnings("unchecked")
    private static Deque<String> stack(RequestContextKeys key, boolean create) {
        Object value = VALUES.get().get(key);
        if (value == null && create) {
            value = new ArrayDeque<String>();
            VALUES.get().put(key, value);
        }
        return (Deque<String>) value;
    }

    static <T> T castValue(String value, Class<T> clazz) {
        if (value == null)
            return null;

        if (clazz.isEnum())
            return castEnumValue(value, clazz);

        return clazz.cast(switch (clazz.getSimpleName()) {
            case "Integer" -> Integer.valueOf(value);
            case "Long" -> Long.valueOf(value);
            case "Double" -> Double.valueOf(value);
            case "Float" -> Float.valueOf(value);
            case "Boolean" -> Boolean.valueOf(value);
            case "LocalDateTime" -> LocalDateTime.parse(value);
            case "LocalDate" -> LocalDate.parse(value);
            case "String" -> value;
            default -> throw new IllegalStateException("Unexpected value: " + clazz.getSimpleName());
        });
    }

    private static <T> T castEnumValue(String value, Class<T> clazz) {
        for (T constant : clazz.getEnumConstants())
            if (((Enum<?>) constant).name().equals(value))
                return constant;

        throw new IllegalArgumentException("No enum constant " + clazz.getCanonicalName() + "." + value);
    }
}
