package com.baidu.platform.comjni.map.basemap;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class BaseMapCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap<Long, a> f19073a = new ConcurrentHashMap<>(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap<Long, com.baidu.mapsdkplatform.comjni.a.a.a> f19074b = new ConcurrentHashMap<>(2);

    public static void release(long j) {
        f19073a.remove(Long.valueOf(j));
        f19074b.remove(Long.valueOf(j));
    }

    public static int reqLayerData(Bundle bundle, long j, int i3) {
        ConcurrentHashMap<Long, a> concurrentHashMap = f19073a;
        if (concurrentHashMap.isEmpty()) {
            return 0;
        }
        Iterator<Map.Entry<Long, a>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            a value = it.next().getValue();
            if (value != null && value.a(j)) {
                return value.a(bundle, j, i3);
            }
        }
        Iterator<Map.Entry<Long, com.baidu.mapsdkplatform.comjni.a.a.a>> it2 = f19074b.entrySet().iterator();
        while (it2.hasNext()) {
            com.baidu.mapsdkplatform.comjni.a.a.a value2 = it2.next().getValue();
            if (value2 != null && value2.a(j)) {
                return value2.a(bundle, j, i3);
            }
        }
        return 0;
    }

    public static boolean setMapCallback(long j, a aVar) {
        if (aVar == null || j == 0) {
            return false;
        }
        f19073a.put(Long.valueOf(j), aVar);
        return true;
    }

    public static boolean setMapSDKCallback(long j, com.baidu.mapsdkplatform.comjni.a.a.a aVar) {
        if (aVar == null || j == 0) {
            return false;
        }
        f19074b.put(Long.valueOf(j), aVar);
        return true;
    }
}
