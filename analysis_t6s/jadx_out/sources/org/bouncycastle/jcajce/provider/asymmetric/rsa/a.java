package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import Bd.j;
import Dd.l;
import java.math.BigInteger;
import org.bouncycastle.util.d;
import p130jd.C1922q;
import ud.b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    static {
        C1922q c1922q = b.f37866t1;
        C1922q c1922q2 = j.f510a;
        C1922q c1922q3 = b.f37866t1;
        C1922q c1922q4 = b.f37866t1;
    }

    public static String a(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        l lVar = new l();
        lVar.update(byteArray, 0, byteArray.length);
        byte[] bArr = new byte[4];
        lVar.k(0, 4, bArr);
        StringBuffer stringBuffer = new StringBuffer();
        for (int i3 = 0; i3 != 4; i3++) {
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

    public static String b(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        l lVar = new l();
        lVar.update(byteArray, 0, byteArray.length);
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
}
