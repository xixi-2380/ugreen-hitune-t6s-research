package com.google.common.util.concurrent;

/* JADX INFO: renamed from: com.google.common.util.concurrent.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1313a {
    public static final C1313a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1313a f22082d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f22083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f22084b;

    static {
        if (AbstractC1327o.f22103d) {
            f22082d = null;
            c = null;
        } else {
            f22082d = new C1313a(null, false);
            c = new C1313a(null, true);
        }
    }

    public C1313a(Throwable th, boolean z10) {
        this.f22083a = z10;
        this.f22084b = th;
    }
}
