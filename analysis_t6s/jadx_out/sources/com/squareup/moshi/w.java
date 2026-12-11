package com.squareup.moshi;

import java.lang.reflect.Type;
import java.util.Date;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A7.e f26029a;

    public w(A7.e eVar) {
        this.f26029a = eVar;
    }

    @Override // com.squareup.moshi.j
    public final k a(Type type, Set set, z zVar) {
        if (!set.isEmpty()) {
            return null;
        }
        Set set2 = B7.e.f345a;
        if (C.b(Date.class, type)) {
            return this.f26029a;
        }
        return null;
    }
}
