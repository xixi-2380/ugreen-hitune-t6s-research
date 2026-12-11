package com.aliyun.alink.linksdk.tmp.device.payload;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ALog;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ValueWrapper<T> {
    private static final String TAG = "[Tmp]ValueWrapper";
    private static Method isIntegralMethod;
    protected String type;
    protected T value;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ArrayValueWrapper extends ValueWrapper<List<ValueWrapper>> {
        public ArrayValueWrapper() {
            this.type = TmpConstant.TYPE_VALUE_ARRAY;
        }

        public void add(ValueWrapper valueWrapper) {
            if (this.value == null) {
                this.value = (T) new ArrayList();
            }
            ((List) this.value).add(valueWrapper);
        }

        @Override // com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper
        public List<ValueWrapper> getValue() {
            return (List) this.value;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper
        public void setValue(List<ValueWrapper> list) {
            this.value = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ArrayValueWrapper(List<ValueWrapper> list) {
            this();
            this.value = list;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class DoubleValueWrapper extends ValueWrapper<Double> {
        public DoubleValueWrapper() {
            this.type = TmpConstant.TYPE_VALUE_DOUBLE;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper
        public Double getValue() {
            return (Double) this.value;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper
        public void setValue(Double d10) {
            this.value = d10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public DoubleValueWrapper(Double d10) {
            this();
            this.value = d10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class IntValueWrapper extends ValueWrapper<Integer> {
        public IntValueWrapper() {
            this.type = "int";
        }

        public void setValue(int i3) {
            this.value = (T) Integer.valueOf(i3);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper
        public Integer getValue() {
            return (Integer) this.value;
        }

        public IntValueWrapper(int i3) {
            this();
            this.value = (T) Integer.valueOf(i3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class StringValueWrapper extends ValueWrapper<String> {
        public StringValueWrapper() {
            this.type = "string";
        }

        @Override // com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper
        public String getValue() {
            return (String) this.value;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper
        public void setValue(String str) {
            this.value = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public StringValueWrapper(String str) {
            this();
            this.value = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class StructValueWrapper extends ValueWrapper<Map<String, ValueWrapper>> {
        public StructValueWrapper() {
            this(new HashMap());
        }

        public ValueWrapper addValue(String str, ValueWrapper valueWrapper) {
            if (this.value == null) {
                this.value = (T) new HashMap();
            }
            return (ValueWrapper) ((Map) this.value).put(str, valueWrapper);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public StructValueWrapper(Map<String, ValueWrapper> map) {
            this.type = "struct";
            this.value = map;
        }

        @Override // com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper
        public Map<String, ValueWrapper> getValue() {
            return (Map) this.value;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper
        public void setValue(Map<String, ValueWrapper> map) {
            this.value = map;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ValueWrapperJsonDeSerializer implements JsonDeserializer<ValueWrapper> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.JsonDeserializer
        public ValueWrapper deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            StructValueWrapper structValueWrapper = null;
            if (jsonElement == null) {
                return null;
            }
            if (jsonElement.isJsonObject()) {
                StructValueWrapper structValueWrapper2 = new StructValueWrapper();
                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                for (String str : asJsonObject.keySet()) {
                    structValueWrapper2.addValue(str, (ValueWrapper) jsonDeserializationContext.deserialize(asJsonObject.get(str), ValueWrapper.class));
                }
                return structValueWrapper2;
            }
            if (jsonElement.isJsonArray()) {
                ArrayValueWrapper arrayValueWrapper = new ArrayValueWrapper();
                JsonArray asJsonArray = jsonElement.getAsJsonArray();
                for (int i3 = 0; i3 < asJsonArray.size(); i3++) {
                    arrayValueWrapper.add((ValueWrapper) jsonDeserializationContext.deserialize(asJsonArray.get(i3), ValueWrapper.class));
                }
                return arrayValueWrapper;
            }
            if (jsonElement.isJsonPrimitive()) {
                JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                if (asJsonPrimitive == null) {
                    return null;
                }
                if (asJsonPrimitive.isBoolean()) {
                    return new BooleanValueWrapper(Integer.valueOf(asJsonPrimitive.getAsInt()));
                }
                if (asJsonPrimitive.isString()) {
                    return new StringValueWrapper(asJsonPrimitive.getAsString());
                }
                if (asJsonPrimitive.isNumber()) {
                    return ValueWrapper.isInteger(asJsonPrimitive) ? new IntValueWrapper(asJsonPrimitive.getAsInt()) : new DoubleValueWrapper(Double.valueOf(asJsonPrimitive.getAsDouble()));
                }
                if (asJsonPrimitive.isJsonObject()) {
                    structValueWrapper = new StructValueWrapper();
                    JsonObject asJsonObject2 = asJsonPrimitive.getAsJsonObject();
                    for (String str2 : asJsonObject2.keySet()) {
                        structValueWrapper.addValue(str2, (ValueWrapper) jsonDeserializationContext.deserialize(asJsonObject2.get(str2), ValueWrapper.class));
                    }
                }
            }
            return structValueWrapper;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ValueWrapperJsonSerializer implements JsonSerializer<ValueWrapper> {
        @Override // com.google.gson.JsonSerializer
        public JsonElement serialize(ValueWrapper valueWrapper, Type type, JsonSerializationContext jsonSerializationContext) {
            if (valueWrapper == null) {
                return null;
            }
            if ("int".equalsIgnoreCase(valueWrapper.getType()) || "enum".equalsIgnoreCase(valueWrapper.getType())) {
                return new JsonPrimitive((Integer) valueWrapper.getValue());
            }
            if ("string".equalsIgnoreCase(valueWrapper.getType()) || TmpConstant.TYPE_VALUE_DATE.equalsIgnoreCase(valueWrapper.getType())) {
                return new JsonPrimitive((String) valueWrapper.getValue());
            }
            if ("bool".equalsIgnoreCase(valueWrapper.getType())) {
                return new JsonPrimitive((Integer) valueWrapper.getValue());
            }
            if (TmpConstant.TYPE_VALUE_DOUBLE.equalsIgnoreCase(valueWrapper.getType()) || "float".equalsIgnoreCase(valueWrapper.getType())) {
                return new JsonPrimitive((Double) valueWrapper.getValue());
            }
            if (TmpConstant.TYPE_VALUE_ARRAY.equalsIgnoreCase(valueWrapper.getType())) {
                List list = (List) valueWrapper.getValue();
                JsonArray jsonArray = new JsonArray();
                if (list == null || list.isEmpty()) {
                    ALog.w(ValueWrapper.TAG, "TYPE_VALUE_ARRAY empty return []");
                    return jsonArray;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jsonArray.add(jsonSerializationContext.serialize((ValueWrapper) it.next(), new TypeToken<ValueWrapper>() { // from class: com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper.ValueWrapperJsonSerializer.1
                    }.getType()));
                }
                return jsonArray;
            }
            if (!"struct".equalsIgnoreCase(valueWrapper.getType())) {
                return jsonSerializationContext.serialize(valueWrapper.getValue());
            }
            JsonObject jsonObject = new JsonObject();
            StructValueWrapper structValueWrapper = (StructValueWrapper) valueWrapper;
            if (valueWrapper.getValue() != null) {
                for (Map.Entry<String, ValueWrapper> entry : structValueWrapper.getValue().entrySet()) {
                    jsonObject.add(entry.getKey(), jsonSerializationContext.serialize(entry.getValue(), new TypeToken<ValueWrapper>() { // from class: com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper.ValueWrapperJsonSerializer.2
                    }.getType()));
                }
            }
            return jsonObject;
        }
    }

    public ValueWrapper(T t3) {
        this.value = t3;
    }

    public static boolean isInteger(JsonPrimitive jsonPrimitive) {
        String asString = jsonPrimitive.getAsString();
        return (asString.contains(".") || asString.contains("e") || asString.contains("E")) ? false : true;
    }

    public static boolean isIntegral(JsonPrimitive jsonPrimitive) {
        try {
            if (isIntegralMethod == null) {
                Method declaredMethod = JsonPrimitive.class.getDeclaredMethod("isIntegral", JsonPrimitive.class);
                isIntegralMethod = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            return ((Boolean) isIntegralMethod.invoke(JsonPrimitive.class, jsonPrimitive)).booleanValue();
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public String getType() {
        return this.type;
    }

    public T getValue() {
        return this.value;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setValue(T t3) {
        this.value = t3;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class BooleanValueWrapper extends IntValueWrapper {
        public BooleanValueWrapper() {
            this.type = "bool";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public BooleanValueWrapper(Integer num) {
            this();
            this.value = num;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class DateValueWrapper extends StringValueWrapper {
        public DateValueWrapper() {
            this.type = TmpConstant.TYPE_VALUE_DATE;
        }

        public DateValueWrapper(String str) {
            this();
            setValue(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class EnumValueWrapper extends IntValueWrapper {
        public EnumValueWrapper() {
            this.type = "enum";
        }

        public EnumValueWrapper(int i3) {
            this();
            setValue(i3);
        }
    }

    public ValueWrapper() {
    }
}
