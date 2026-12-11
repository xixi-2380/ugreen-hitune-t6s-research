package androidx.compose.material3;

import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10079b;
    public final float c;

    public Z(long j, long j2, float f10) {
        this.f10078a = j;
        this.f10079b = j2;
        this.c = f10;
    }

    public final InterfaceC0662b0 a(boolean z10, C0691n c0691n) {
        c0691n.U(1899621712);
        InterfaceC0662b0 interfaceC0662b0N = C0663c.N(AbstractC0446i.a(this.c, z10 ? this.f10078a : this.f10079b), c0691n);
        c0691n.q(false);
        return interfaceC0662b0N;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Z)) {
            return false;
        }
        Z z10 = (Z) obj;
        return C0737u.c(this.f10078a, z10.f10078a) && C0737u.c(this.f10079b, z10.f10079b) && T.e.a(this.c, z10.c);
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Float.hashCode(this.c) + androidx.appcompat.widget.d1.d(Long.hashCode(this.f10078a) * 31, 31, this.f10079b);
    }
}
