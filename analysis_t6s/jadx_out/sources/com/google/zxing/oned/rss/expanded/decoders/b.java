package com.google.zxing.oned.rss.expanded.decoders;

import androidx.compose.foundation.text.o;
import com.google.zxing.NotFoundException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends d {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(p208q5.a aVar, int i3) {
        super(aVar);
        this.c = i3;
    }

    @Override // S1.c
    public final String q() throws NotFoundException {
        switch (this.c) {
            case 0:
                m mVar = (m) this.f4634b;
                if (((p208q5.a) this.f4633a).f37400b < 48) {
                    throw NotFoundException.getNotFoundInstance();
                }
                StringBuilder sb2 = new StringBuilder();
                x(sb2, 8);
                int iC = m.c(48, 2, mVar.f22208a);
                sb2.append("(392");
                sb2.append(iC);
                sb2.append(')');
                sb2.append(mVar.b(50, null).c);
                return sb2.toString();
            case 1:
                m mVar2 = (m) this.f4634b;
                if (((p208q5.a) this.f4633a).f37400b < 48) {
                    throw NotFoundException.getNotFoundInstance();
                }
                StringBuilder sb3 = new StringBuilder();
                x(sb3, 8);
                int iC2 = m.c(48, 2, mVar2.f22208a);
                sb3.append("(393");
                sb3.append(iC2);
                sb3.append(')');
                int iC3 = m.c(50, 10, mVar2.f22208a);
                if (iC3 / 100 == 0) {
                    sb3.append('0');
                }
                if (iC3 / 10 == 0) {
                    sb3.append('0');
                }
                sb3.append(iC3);
                sb3.append(mVar2.b(60, null).c);
                return sb3.toString();
            default:
                StringBuilder sbW = o.w("(01)");
                int length = sbW.length();
                m mVar3 = (m) this.f4634b;
                sbW.append(m.c(4, 4, mVar3.f22208a));
                y(sbW, 8, length);
                return mVar3.a(sbW, 48);
        }
    }
}
