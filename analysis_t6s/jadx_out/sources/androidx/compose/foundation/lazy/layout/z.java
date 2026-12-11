package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.Q0;
import androidx.compose.runtime.T;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class z implements Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8968b;
    public final C0682i0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8969d;

    public z(int i3, int i10, int i11) {
        this.f8967a = i10;
        this.f8968b = i11;
        int i12 = (i3 / i10) * i10;
        this.c = C0663c.J(p000a.a.D0(Math.max(i12 - i11, 0), i12 + i10 + i11), T.f10671f);
        this.f8969d = i3;
    }

    public final void b(int i3) {
        if (i3 != this.f8969d) {
            this.f8969d = i3;
            int i10 = this.f8967a;
            int i11 = (i3 / i10) * i10;
            int i12 = this.f8968b;
            this.c.setValue(p000a.a.D0(Math.max(i11 - i12, 0), i11 + i10 + i12));
        }
    }

    @Override // androidx.compose.runtime.Q0
    public final Object getValue() {
        return (p119ic.i) this.c.getValue();
    }
}
