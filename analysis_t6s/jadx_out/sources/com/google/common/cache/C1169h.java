package com.google.common.cache;

import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.common.cache.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1169h extends AbstractC1170i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC1170i f21597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Executor f21598b;

    public C1169h(AbstractC1170i abstractC1170i, Executor executor) {
        this.f21597a = abstractC1170i;
        this.f21598b = executor;
    }

    @Override // com.google.common.cache.AbstractC1170i
    public final Object load(Object obj) {
        return this.f21597a.load(obj);
    }

    @Override // com.google.common.cache.AbstractC1170i
    public final Map loadAll(Iterable iterable) {
        return this.f21597a.loadAll(iterable);
    }

    @Override // com.google.common.cache.AbstractC1170i
    public final com.google.common.util.concurrent.N reload(Object obj, Object obj2) {
        com.google.common.util.concurrent.O o3 = new com.google.common.util.concurrent.O(new com.facebook.imagepipeline.cache.b(2, this.f21597a, obj, obj2));
        this.f21598b.execute(o3);
        return o3;
    }
}
