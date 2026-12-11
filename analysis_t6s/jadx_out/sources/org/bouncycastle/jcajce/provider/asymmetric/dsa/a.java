package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import Cd.m;
import Dd.l;
import Id.i;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import org.bouncycastle.util.d;
import p130jd.C1922q;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    static {
        C1922q c1922q = m.f784w0;
        C1922q c1922q2 = p248td.b.f37760a;
        C1922q c1922q3 = m.f784w0;
    }

    public static String a(BigInteger bigInteger, DSAParams dSAParams) {
        byte[] bArrF = d.f(bigInteger.toByteArray(), dSAParams.getP().toByteArray(), dSAParams.getQ().toByteArray(), dSAParams.getG().toByteArray());
        l lVar = new l();
        lVar.update(bArrF, 0, bArrF.length);
        byte[] bArr = new byte[20];
        lVar.k(0, 20, bArr);
        StringBuffer stringBuffer = new StringBuffer();
        for (int i3 = 0; i3 != 20; i3++) {
            if (i3 > 0) {
                stringBuffer.append(":");
            }
            int i10 = (bArr[i3] >>> 4) & 15;
            char[] cArr = d.f36692a;
            stringBuffer.append(cArr[i10]);
            stringBuffer.append(cArr[bArr[i3] & 15]);
        }
        return stringBuffer.toString();
    }

    public static i b(DSAParams dSAParams) {
        if (dSAParams == null) {
            return null;
        }
        BigInteger p3 = dSAParams.getP();
        BigInteger q3 = dSAParams.getQ();
        BigInteger g3 = dSAParams.getG();
        i iVar = new i();
        iVar.f2807a = g3;
        iVar.c = p3;
        iVar.f2808b = q3;
        return iVar;
    }
}
