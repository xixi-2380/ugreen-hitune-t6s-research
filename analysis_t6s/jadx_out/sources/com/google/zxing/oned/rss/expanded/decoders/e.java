package com.google.zxing.oned.rss.expanded.decoders;

import com.tencent.bugly.BuglyStrategy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e extends d {
    public abstract int A(int i3);

    public final void B(StringBuilder sb2, int i3, int i10) {
        int iC = m.c(i3, i10, ((m) this.f4634b).f22208a);
        z(sb2, iC);
        int iA = A(iC);
        int i11 = BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH;
        for (int i12 = 0; i12 < 5; i12++) {
            if (iA / i11 == 0) {
                sb2.append('0');
            }
            i11 /= 10;
        }
        sb2.append(iA);
    }

    public abstract void z(StringBuilder sb2, int i3);
}
