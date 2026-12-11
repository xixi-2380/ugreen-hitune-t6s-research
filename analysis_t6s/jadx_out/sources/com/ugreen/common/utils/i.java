package com.ugreen.common.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Gson f27690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Lazy f27691b;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setPrettyPrinting();
        Gson gsonCreate = gsonBuilder.create();
        kotlin.jvm.internal.h.f(gsonCreate, "create(...)");
        f27690a = gsonCreate;
        f27691b = kotlin.d.b(new E9.a(16));
    }
}
