package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.NotFoundException;
import com.tencent.bugly.BuglyStrategy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends e {
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f22197d;

    public c(p208q5.a aVar, String str, String str2) {
        super(aVar);
        this.c = str2;
        this.f22197d = str;
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.e
    public final int A(int i3) {
        return i3 % BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH;
    }

    @Override // S1.c
    public final String q() throws NotFoundException {
        if (((p208q5.a) this.f4633a).f37400b != 84) {
            throw NotFoundException.getNotFoundInstance();
        }
        StringBuilder sb2 = new StringBuilder();
        x(sb2, 8);
        B(sb2, 48, 20);
        int iC = m.c(68, 16, ((m) this.f4634b).f22208a);
        if (iC != 38400) {
            sb2.append('(');
            sb2.append(this.c);
            sb2.append(')');
            int i3 = iC % 32;
            int i10 = iC / 32;
            int i11 = (i10 % 12) + 1;
            int i12 = i10 / 12;
            if (i12 / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(i12);
            if (i11 / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(i11);
            if (i3 / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(i3);
        }
        return sb2.toString();
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.e
    public final void z(StringBuilder sb2, int i3) {
        sb2.append('(');
        sb2.append(this.f22197d);
        sb2.append(i3 / BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH);
        sb2.append(')');
    }
}
