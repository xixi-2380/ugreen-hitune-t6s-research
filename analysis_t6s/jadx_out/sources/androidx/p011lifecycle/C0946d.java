package androidx.p011lifecycle;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.lifecycle.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0946d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f13196b;

    public C0946d(Method method, int i3) {
        this.f13195a = i3;
        this.f13196b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0946d)) {
            return false;
        }
        C0946d c0946d = (C0946d) obj;
        return this.f13195a == c0946d.f13195a && this.f13196b.getName().equals(c0946d.f13196b.getName());
    }

    public final int hashCode() {
        return this.f13196b.getName().hashCode() + (this.f13195a * 31);
    }
}
