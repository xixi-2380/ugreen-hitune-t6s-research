package androidx.compose.material3;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class T3 implements M1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.h f10016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10017b;

    public T3(androidx.compose.ui.h hVar, int i3) {
        this.f10016a = hVar;
        this.f10017b = i3;
    }

    @Override // androidx.compose.material3.M1
    public final int a(T.j jVar, long j, int i3) {
        int i10 = (int) (j & 4294967295L);
        int i11 = this.f10017b;
        if (i3 < i10 - (i11 * 2)) {
            return p000a.a.p(this.f10016a.a(i3, i10), i11, (i10 - i11) - i3);
        }
        return androidx.compose.foundation.text.o.b(1, CropImageView.DEFAULT_ASPECT_RATIO, (i10 - i3) / 2.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T3)) {
            return false;
        }
        T3 t3 = (T3) obj;
        return this.f10016a.equals(t3.f10016a) && this.f10017b == t3.f10017b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f10017b) + (Float.hashCode(this.f10016a.f11362a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Vertical(alignment=");
        sb2.append(this.f10016a);
        sb2.append(", margin=");
        return D0.c.m(sb2, this.f10017b, ')');
    }
}
