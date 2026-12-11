package androidx.compose.foundation.layout;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0458i implements InterfaceC0457h, InterfaceC0459j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8714b;
    public final Function2 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8715d;

    public C0458i(float f10, boolean z10, Function2 function2) {
        this.f8713a = f10;
        this.f8714b = z10;
        this.c = function2;
        this.f8715d = f10;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC0457h, androidx.compose.foundation.layout.InterfaceC0459j
    public final float a() {
        return this.f8715d;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC0457h
    public final void b(T.b bVar, int i3, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
        int i10;
        int iMin;
        if (iArr.length == 0) {
            return;
        }
        int iL = bVar.L(this.f8713a);
        boolean z10 = this.f8714b && layoutDirection == LayoutDirection.Rtl;
        C0456g c0456g = AbstractC0460k.f8723a;
        if (z10) {
            i10 = 0;
            iMin = 0;
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i11 = iArr[length];
                int iMin2 = Math.min(i10, i3 - i11);
                iArr2[length] = iMin2;
                iMin = Math.min(iL, (i3 - iMin2) - i11);
                i10 = iArr2[length] + i11 + iMin;
            }
        } else {
            int length2 = iArr.length;
            int i12 = 0;
            i10 = 0;
            iMin = 0;
            int i13 = 0;
            while (i12 < length2) {
                int i14 = iArr[i12];
                int iMin3 = Math.min(i10, i3 - i14);
                iArr2[i13] = iMin3;
                int iMin4 = Math.min(iL, (i3 - iMin3) - i14);
                int i15 = iArr2[i13] + i14 + iMin4;
                i12++;
                iMin = iMin4;
                i10 = i15;
                i13++;
            }
        }
        int i16 = i10 - iMin;
        Function2 function2 = this.c;
        if (function2 == null || i16 >= i3) {
            return;
        }
        int iIntValue = ((Number) function2.invoke(Integer.valueOf(i3 - i16), layoutDirection)).intValue();
        int length3 = iArr2.length;
        for (int i17 = 0; i17 < length3; i17++) {
            iArr2[i17] = iArr2[i17] + iIntValue;
        }
    }

    @Override // androidx.compose.foundation.layout.InterfaceC0459j
    public final void c(T.b bVar, int i3, int[] iArr, int[] iArr2) {
        b(bVar, i3, iArr, LayoutDirection.Ltr, iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0458i)) {
            return false;
        }
        C0458i c0458i = (C0458i) obj;
        return T.e.a(this.f8713a, c0458i.f8713a) && this.f8714b == c0458i.f8714b && kotlin.jvm.internal.h.b(this.c, c0458i.c);
    }

    public final int hashCode() {
        int iE = d1.e(Float.hashCode(this.f8713a) * 31, 31, this.f8714b);
        Function2 function2 = this.c;
        return iE + (function2 == null ? 0 : function2.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f8714b ? "" : "Absolute");
        sb2.append("Arrangement#spacedAligned(");
        sb2.append((Object) T.e.b(this.f8713a));
        sb2.append(", ");
        sb2.append(this.c);
        sb2.append(')');
        return sb2.toString();
    }
}
