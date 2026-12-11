package p274wd;

import Cd.g;
import java.math.BigInteger;
import p130jd.AbstractC1908c;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.InterfaceC1912g;
import p130jd.K;
import p130jd.Y;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f38269a;

    public b(BigInteger bigInteger, AbstractC1908c abstractC1908c, g gVar) {
        BigInteger bigInteger2 = org.bouncycastle.util.b.f36690a;
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray[0] == 0 && byteArray.length != 1) {
            int length = byteArray.length - 1;
            byte[] bArr = new byte[length];
            System.arraycopy(byteArray, 1, bArr, 0, length);
            byteArray = bArr;
        }
        C1913h c1913h = new C1913h(4);
        c1913h.a(new C1917l(1L));
        c1913h.a(new Y(byteArray));
        c1913h.a(new K(true, 0, (InterfaceC1912g) gVar, 1));
        if (abstractC1908c != null) {
            c1913h.a(new K(true, 1, (InterfaceC1912g) abstractC1908c, 1));
            c1913h.a(new K(true, 1, (InterfaceC1912g) abstractC1908c, 1));
        }
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        this.f38269a = b0Var;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        return this.f38269a;
    }
}
