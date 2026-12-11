package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d extends S1.c {
    public final void x(StringBuilder sb2, int i3) {
        sb2.append("(01)");
        int length = sb2.length();
        sb2.append('9');
        y(sb2, i3, length);
    }

    public final void y(StringBuilder sb2, int i3, int i10) {
        for (int i11 = 0; i11 < 4; i11++) {
            int iC = m.c((i11 * 10) + i3, 10, ((m) this.f4634b).f22208a);
            if (iC / 100 == 0) {
                sb2.append('0');
            }
            if (iC / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(iC);
        }
        int i12 = 0;
        for (int i13 = 0; i13 < 13; i13++) {
            int iCharAt = sb2.charAt(i13 + i10) - '0';
            if ((i13 & 1) == 0) {
                iCharAt *= 3;
            }
            i12 += iCharAt;
        }
        int i14 = 10 - (i12 % 10);
        sb2.append(i14 != 10 ? i14 : 0);
    }
}
