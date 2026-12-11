package E8;

import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements Ob.h {
    @Override // Ob.h
    public final Object apply(Object obj) {
        p149l8.a it = (p149l8.a) obj;
        kotlin.jvm.internal.h.g(it, "it");
        byte[] bArr = it.c;
        if (bArr != null) {
            int i3 = 0;
            while (i3 < bArr.length) {
                int i10 = i3 + 1;
                byte b10 = bArr[i3];
                int i11 = i3 + 2;
                byte b11 = bArr[i10];
                q.R0(8, String.valueOf(Q8.l.d(bArr, i11, b11, true)));
                i3 = i11 + b11;
            }
        }
        return kotlin.m.f33901a;
    }
}
