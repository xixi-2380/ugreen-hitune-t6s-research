package com.tencent.bugly.proguard;

import java.io.Serializable;

/* JADX INFO: renamed from: com.tencent.bugly.proguard.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1425t implements Serializable, Comparable<C1425t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f26754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f26755b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f26757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f26758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f26759g;

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(C1425t c1425t) {
        return (int) (this.c - c1425t.c);
    }
}
