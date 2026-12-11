package com.airbnb.lottie;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f14563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f14564b;

    public A(j jVar) {
        this.f14563a = jVar;
        this.f14564b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a2 = (A) obj;
        j jVar = this.f14563a;
        if (jVar != null && jVar.equals(a2.f14563a)) {
            return true;
        }
        Throwable th = this.f14564b;
        if (th == null || a2.f14564b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f14563a, this.f14564b});
    }

    public A(Throwable th) {
        this.f14564b = th;
        this.f14563a = null;
    }
}
