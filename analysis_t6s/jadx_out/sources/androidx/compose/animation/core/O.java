package androidx.compose.animation.core;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class O implements InterfaceC0394w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8165b;
    public final Object c;

    public O(float f10, float f11, Object obj) {
        this.f8164a = f10;
        this.f8165b = f11;
        this.c = obj;
    }

    @Override // androidx.compose.animation.core.InterfaceC0379g
    public final c0 a(Z z10) {
        Object obj = this.c;
        return new org.bouncycastle.jcajce.util.a(this.f8164a, this.f8165b, obj == null ? null : (AbstractC0385m) ((a0) z10).f8211a.invoke(obj));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof O) {
            O o3 = (O) obj;
            if (o3.f8164a == this.f8164a && o3.f8165b == this.f8165b && kotlin.jvm.internal.h.b(o3.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.c;
        return Float.hashCode(this.f8165b) + d1.b((obj != null ? obj.hashCode() : 0) * 31, this.f8164a, 31);
    }

    public /* synthetic */ O(Object obj, int i3) {
        this(1.0f, 1500.0f, (i3 & 4) != 0 ? null : obj);
    }
}
