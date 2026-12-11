package com.ugreen.common;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f27560b;

    public c(String str, LinkedHashMap linkedHashMap, int i3) {
        linkedHashMap = (i3 & 2) != 0 ? null : linkedHashMap;
        this.f27559a = str;
        this.f27560b = linkedHashMap;
    }
}
