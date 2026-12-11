package p059e4;

import C4.v;
import C4.w;
import com.google.common.base.h;
import com.th3rdwave.safeareacontext.g;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import p044d4.e;
import p073f4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends g {
    public final /* synthetic */ int k;

    @Override // com.th3rdwave.safeareacontext.g
    public final p044d4.c v(e eVar, ByteBuffer byteBuffer) {
        switch (this.k) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                v vVar = new v(byteBuffer.array(), byteBuffer.limit());
                int i3 = 12;
                vVar.q(12);
                int iF = (vVar.f() + vVar.h(12)) - 4;
                vVar.q(44);
                vVar.r(vVar.h(12));
                vVar.q(16);
                ArrayList arrayList = new ArrayList();
                while (vVar.f() < iF) {
                    vVar.q(48);
                    int iH = vVar.h(8);
                    vVar.q(4);
                    int iF2 = vVar.f() + vVar.h(i3);
                    String str = null;
                    String str2 = null;
                    while (vVar.f() < iF2) {
                        int iH2 = vVar.h(8);
                        int iH3 = vVar.h(8);
                        int iF3 = vVar.f() + iH3;
                        if (iH2 == 2) {
                            int iH4 = vVar.h(16);
                            vVar.q(8);
                            if (iH4 == 3) {
                                while (vVar.f() < iF3) {
                                    int iH5 = vVar.h(8);
                                    Charset charset = h.f21518a;
                                    byte[] bArr = new byte[iH5];
                                    vVar.j(iH5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int iH6 = vVar.h(8);
                                    for (int i10 = 0; i10 < iH6; i10++) {
                                        vVar.r(vVar.h(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (iH2 == 21) {
                            Charset charset2 = h.f21518a;
                            byte[] bArr2 = new byte[iH3];
                            vVar.j(iH3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        vVar.n(iF3 * 8);
                    }
                    vVar.n(iF2 * 8);
                    if (str != null && str2 != null) {
                        arrayList.add(new b(iH, str2.length() != 0 ? str.concat(str2) : new String(str)));
                    }
                    i3 = 12;
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new p044d4.c(arrayList);
            default:
                w wVar = new w(byteBuffer.array(), byteBuffer.limit());
                String strM = wVar.m();
                strM.getClass();
                String strM2 = wVar.m();
                strM2.getClass();
                return new p044d4.c(new a(strM, strM2, wVar.l(), wVar.l(), Arrays.copyOfRange(wVar.f646b, wVar.c, wVar.f647d)));
        }
    }
}
