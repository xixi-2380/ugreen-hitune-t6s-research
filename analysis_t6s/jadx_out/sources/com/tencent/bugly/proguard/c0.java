package com.tencent.bugly.proguard;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected HashMap<String, HashMap<String, byte[]>> f26693a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected HashMap<String, Object> f26694b = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap<String, Object> f26696e = new HashMap<>();
    protected String c = "GBK";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    C1417k f26695d = new C1417k();

    public void a(String str, Object obj) {
        if (str == null) {
            throw new IllegalArgumentException("put key can not is null");
        }
        if (obj == null) {
            throw new IllegalArgumentException("put value can not is null");
        }
        if (obj instanceof Set) {
            throw new IllegalArgumentException("can not support Set");
        }
        C1418l c1418l = new C1418l();
        c1418l.a(this.c);
        c1418l.a(obj, 0);
        byte[] bArrA = C1420n.a(c1418l.f26731a);
        HashMap<String, byte[]> map = new HashMap<>(1);
        ArrayList arrayList = new ArrayList(1);
        while (true) {
            if (obj.getClass().isArray()) {
                if (!obj.getClass().getComponentType().toString().equals("byte")) {
                    throw new IllegalArgumentException("only byte[] is supported");
                }
                if (Array.getLength(obj) <= 0) {
                    arrayList.add("Array");
                    arrayList.add("?");
                    map.put(C1407a.a(arrayList), bArrA);
                    this.f26696e.remove(str);
                    this.f26693a.put(str, map);
                    return;
                }
                arrayList.add("java.util.List");
                obj = Array.get(obj, 0);
            } else {
                if (obj instanceof Array) {
                    throw new IllegalArgumentException("can not support Array, please use List");
                }
                if (!(obj instanceof List)) {
                    if (obj instanceof Map) {
                        arrayList.add("java.util.Map");
                        Map map2 = (Map) obj;
                        if (map2.size() > 0) {
                            Object next = map2.keySet().iterator().next();
                            obj = map2.get(next);
                            arrayList.add(next.getClass().getName());
                        } else {
                            arrayList.add("?");
                            arrayList.add("?");
                        }
                    } else {
                        arrayList.add(obj.getClass().getName());
                    }
                    map.put(C1407a.a(arrayList), bArrA);
                    this.f26696e.remove(str);
                    this.f26693a.put(str, map);
                    return;
                }
                arrayList.add("java.util.List");
                List list = (List) obj;
                if (list.size() <= 0) {
                    arrayList.add("?");
                    map.put(C1407a.a(arrayList), bArrA);
                    this.f26696e.remove(str);
                    this.f26693a.put(str, map);
                    return;
                }
                obj = list.get(0);
            }
        }
    }

    public void a(byte[] bArr) {
        this.f26695d.a(bArr);
        this.f26695d.a(this.c);
        HashMap map = new HashMap(1);
        HashMap map2 = new HashMap(1);
        map2.put("", new byte[0]);
        map.put("", map2);
        this.f26693a = this.f26695d.a((Map) map, 0, false);
    }
}
