package com.ugreen.rnmodule.communication;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ScheduledExecutorService f29430a;

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(2);
        kotlin.jvm.internal.h.f(scheduledExecutorServiceNewScheduledThreadPool, "newScheduledThreadPool(...)");
        f29430a = scheduledExecutorServiceNewScheduledThreadPool;
        new ConcurrentHashMap();
        new ConcurrentHashMap();
    }

    public static WritableArray a(List list) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (Object obj : list) {
            if (obj instanceof String) {
                writableArrayCreateArray.pushString((String) obj);
            } else if (obj instanceof Integer) {
                writableArrayCreateArray.pushInt(((Number) obj).intValue());
            } else if (obj instanceof Double) {
                writableArrayCreateArray.pushDouble(((Number) obj).doubleValue());
            } else if (obj instanceof Boolean) {
                writableArrayCreateArray.pushBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Map) {
                writableArrayCreateArray.pushMap(b((Map) obj));
            } else if (obj instanceof List) {
                writableArrayCreateArray.pushArray(a((List) obj));
            } else if (obj == null) {
                writableArrayCreateArray.pushNull();
            } else {
                writableArrayCreateArray.pushString(obj.toString());
            }
        }
        return writableArrayCreateArray;
    }

    public static WritableMap b(Map map) {
        kotlin.jvm.internal.h.g(map, "map");
        WritableMap writableMapCreateMap = Arguments.createMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                writableMapCreateMap.putString(str, (String) value);
            } else if (value instanceof Integer) {
                writableMapCreateMap.putInt(str, ((Number) value).intValue());
            } else if (value instanceof Double) {
                writableMapCreateMap.putDouble(str, ((Number) value).doubleValue());
            } else if (value instanceof Boolean) {
                writableMapCreateMap.putBoolean(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Map) {
                writableMapCreateMap.putMap(str, b((Map) value));
            } else if (value instanceof List) {
                writableMapCreateMap.putArray(str, a((List) value));
            } else if (value == null) {
                writableMapCreateMap.putNull(str);
            } else {
                writableMapCreateMap.putString(str, value.toString());
            }
        }
        return writableMapCreateMap;
    }
}
