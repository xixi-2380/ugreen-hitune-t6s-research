package com.google.common.util.concurrent;

/* JADX INFO: renamed from: com.google.common.util.concurrent.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1314b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1314b f22085b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f22086a;

    static {
        final String str = "Failure occurred while trying to finish a future.";
        f22085b = new C1314b(new Throwable(str) { // from class: com.google.common.util.concurrent.AbstractFuture$Failure$1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });
    }

    public C1314b(Throwable th) {
        th.getClass();
        this.f22086a = th;
    }
}
