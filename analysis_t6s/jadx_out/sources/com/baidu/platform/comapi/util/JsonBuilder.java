package com.baidu.platform.comapi.util;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class JsonBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StringBuilder f19032a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f19033b = false;

    private void a() {
        if (this.f19033b) {
            this.f19032a.append(",");
        }
    }

    private void b() {
        this.f19033b = false;
    }

    private void c() {
        this.f19033b = true;
    }

    public JsonBuilder arrayValue() {
        a();
        this.f19032a.append("[");
        b();
        return this;
    }

    public JsonBuilder endArrayValue() {
        this.f19032a.append("]");
        c();
        return this;
    }

    public JsonBuilder endObject() {
        this.f19032a.append("}");
        c();
        return this;
    }

    public String getJson() {
        return this.f19032a.toString();
    }

    public JsonBuilder key(String str) {
        a();
        this.f19032a.append(JSONObject.quote(str));
        this.f19032a.append(":");
        b();
        return this;
    }

    public JsonBuilder object() {
        a();
        this.f19032a.append("{");
        b();
        return this;
    }

    public JsonBuilder objectValue(String str) {
        a();
        this.f19032a.append(str);
        c();
        return this;
    }

    public JsonBuilder putObjectValue(String str, String str2) {
        if (str2 != null) {
            key(str).objectValue(str2);
        }
        return this;
    }

    public JsonBuilder putStringValue(String str, String str2) {
        if (str2 != null) {
            key(str).value(str2);
        }
        return this;
    }

    public void reset() {
        this.f19032a.setLength(0);
        this.f19033b = false;
    }

    public String toString() {
        return getJson();
    }

    public JsonBuilder value(boolean z10) {
        a();
        this.f19032a.append(z10);
        c();
        return this;
    }

    public JsonBuilder valueDirect(String str) {
        a();
        this.f19032a.append(str);
        c();
        return this;
    }

    public JsonBuilder value(int i3) {
        a();
        this.f19032a.append(i3);
        c();
        return this;
    }

    public JsonBuilder value(long j) {
        a();
        this.f19032a.append(j);
        c();
        return this;
    }

    public JsonBuilder value(double d10) {
        a();
        this.f19032a.append(String.format("%f", Double.valueOf(d10)));
        c();
        return this;
    }

    public JsonBuilder value(String str) {
        a();
        this.f19032a.append(JSONObject.quote(str));
        c();
        return this;
    }

    public JsonBuilder value(Object obj) {
        if (obj instanceof Number) {
            Number number = (Number) obj;
            if (obj instanceof Byte) {
                return value((int) number.byteValue());
            }
            if (obj instanceof Short) {
                return value((int) number.shortValue());
            }
            if (obj instanceof Integer) {
                return value(number.intValue());
            }
            if (obj instanceof Long) {
                return value(number.longValue());
            }
            if (obj instanceof Float) {
                return value(number.floatValue());
            }
            if (obj instanceof Double) {
                return value(number.doubleValue());
            }
        }
        return value(obj.toString());
    }
}
