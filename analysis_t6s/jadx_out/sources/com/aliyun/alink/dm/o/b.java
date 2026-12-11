package com.aliyun.alink.dm.o;

import com.google.gson.Gson;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Gson f14901a = new Gson();

    public static String a(Object obj) {
        return f14901a.toJson(obj);
    }
}
