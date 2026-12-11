package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1211f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f21838b;
    public final Object c;

    public C1211f1(Object obj, Object obj2, Object obj3) {
        this.f21837a = obj;
        this.f21838b = obj2;
        this.c = obj3;
    }

    public final IllegalArgumentException a() {
        StringBuilder sb2 = new StringBuilder("Multiple entries with same key: ");
        Object obj = this.f21837a;
        sb2.append(obj);
        sb2.append("=");
        sb2.append(this.f21838b);
        sb2.append(" and ");
        sb2.append(obj);
        sb2.append("=");
        sb2.append(this.c);
        return new IllegalArgumentException(sb2.toString());
    }
}
