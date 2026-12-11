package androidx.core.view;

import android.view.WindowInsetsAnimation;

/* JADX INFO: renamed from: androidx.core.view.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0886m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p093h0.c f12767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p093h0.c f12768b;

    public C0886m0(p093h0.c cVar, p093h0.c cVar2) {
        this.f12767a = cVar;
        this.f12768b = cVar2;
    }

    public final String toString() {
        return "Bounds{lower=" + this.f12767a + " upper=" + this.f12768b + "}";
    }

    public C0886m0(WindowInsetsAnimation.Bounds bounds) {
        this.f12767a = u0.f(bounds);
        this.f12768b = u0.e(bounds);
    }
}
