package com.ugreen.db.room.base.dao.datamanager;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1504b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1514l f27916b;

    public /* synthetic */ C1504b(C1514l c1514l, int i3) {
        this.f27915a = i3;
        this.f27916b = c1514l;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f27915a) {
            case 0:
                this.f27916b.c((androidx.collection.f) obj);
                break;
            case 1:
                this.f27916b.b((androidx.collection.f) obj);
                break;
            default:
                this.f27916b.a((androidx.collection.f) obj);
                break;
        }
        return kotlin.m.f33901a;
    }
}
