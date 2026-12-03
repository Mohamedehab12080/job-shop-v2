package com.jobshop.lib.json.adapter.core.service;


import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import org.springframework.stereotype.Service;
import com.jobshop.lib.json.adapter.api.service.JSONParser;
import com.jobshop.lib.logger.annotation.LogClass;


//@Log4j2
@Service
@LogClass
//@AllArgsConstructor
public class JsonParserImpl implements JSONParser {

    @Override
    public Object getValueByJsonPath(String jsonStr, String jsonPath) throws Exception {
        // fully qualified: the module's own JSONParser interface has the same simple name
        JsonElement current = com.google.gson.JsonParser.parseString(jsonStr);

        String[] parts = jsonPath.split("\\.");
        for (String part : parts) {
            if (current == null || !current.isJsonObject())
                return null; // Path not found
            current = current.getAsJsonObject().get(part);
        }

        return toPlainValue(current);
    }

    /**
     * Returns the Java types json-simple returned before (String, Boolean, Long for integers, Double for decimals, and an
     * object/array whose toString() is compact JSON), so callers that use String.valueOf(...) see the same text.
     */
    private static Object toPlainValue(JsonElement value) {
        if (value == null || value.isJsonNull())
            return null;
        if (!value.isJsonPrimitive())
            return value;

        JsonPrimitive primitive = value.getAsJsonPrimitive();
        if (primitive.isBoolean())
            return primitive.getAsBoolean();
        if (primitive.isString())
            return primitive.getAsString();

        String number = primitive.getAsString(); // json-simple: Double if it has '.', 'e' or 'E', else Long
        return number.matches(".*[.eE].*") ? (Object) Double.valueOf(number) : (Object) Long.valueOf(number);
    }
}
