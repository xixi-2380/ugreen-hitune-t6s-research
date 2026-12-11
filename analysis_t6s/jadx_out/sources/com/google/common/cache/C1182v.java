package com.google.common.cache;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.common.cache.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1182v extends AbstractC1170i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Callable f21621a;

    public C1182v(Callable callable) {
        this.f21621a = callable;
    }

    @Override // com.google.common.cache.AbstractC1170i
    public final Object load(Object obj) {
        return this.f21621a.call();
    }
}
