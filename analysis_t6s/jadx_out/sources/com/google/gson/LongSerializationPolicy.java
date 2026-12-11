package com.google.gson;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum LongSerializationPolicy {
    DEFAULT { // from class: com.google.gson.LongSerializationPolicy.1
        @Override // com.google.gson.LongSerializationPolicy
        public JsonElement serialize(Long l3) {
            return l3 == null ? JsonNull.INSTANCE : new JsonPrimitive(l3);
        }
    },
    STRING { // from class: com.google.gson.LongSerializationPolicy.2
        @Override // com.google.gson.LongSerializationPolicy
        public JsonElement serialize(Long l3) {
            return l3 == null ? JsonNull.INSTANCE : new JsonPrimitive(l3.toString());
        }
    };

    public abstract JsonElement serialize(Long l3);
}
