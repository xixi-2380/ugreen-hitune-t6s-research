package com.quick.qt.analytics.autotrack;

import android.text.TextUtils;
import android.util.LruCache;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static LruCache<String, WeakReference<Object>> f23783a = new LruCache<>(Integer.MAX_VALUE);

    public static void a(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        f23783a.put(str, new WeakReference<>(obj));
    }

    public static Object a(String str) {
        Object obj;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            WeakReference<Object> weakReference = f23783a.get(str);
            if (weakReference != null && (obj = weakReference.get()) != null) {
                return obj;
            }
            Object objNewInstance = Class.forName(str).newInstance();
            f23783a.put(str, new WeakReference<>(objNewInstance));
            return objNewInstance;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
