package Bd;

import java.io.IOException;
import org.bouncycastle.asn1.x500.X500Name;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1907b;
import p130jd.C1922q;
import p130jd.InterfaceC1911f;
import p130jd.InterfaceC1912g;
import p130jd.K;
import p130jd.V;
import p130jd.r;
import p167n.B;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends AbstractC1919n implements InterfaceC1911f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1912g f498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f499b;

    public f(int i3, AbstractC1919n abstractC1919n) {
        this.f498a = abstractC1919n;
        this.f499b = i3;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    public static f h(Object obj) {
        C1922q c1922qS;
        if (obj == null || (obj instanceof f)) {
            return (f) obj;
        }
        if (!(obj instanceof K)) {
            if (!(obj instanceof byte[])) {
                throw new IllegalArgumentException("unknown object in getInstance: ".concat(obj.getClass().getName()));
            }
            try {
                return h(AbstractC1924t.p((byte[]) obj));
            } catch (IOException unused) {
                throw new IllegalArgumentException("unable to parse encoded general name");
            }
        }
        K k = (K) obj;
        int i3 = k.c;
        C1907b c1907b = AbstractC1927w.f33708b;
        switch (i3) {
            case 0:
            case 3:
            case 5:
                return new f(i3, (AbstractC1927w) c1907b.c1(k, false));
            case 1:
            case 2:
            case 6:
                return new f(i3, (V) V.f33649b.c1(k, false));
            case 4:
                Ad.a aVar = X500Name.f36528f;
                AbstractC1927w abstractC1927w = (AbstractC1927w) c1907b.c1(k, true);
                return new f(i3, abstractC1927w != null ? new X500Name(AbstractC1927w.u(abstractC1927w)) : null);
            case 7:
                return new f(i3, (r) r.f33693b.c1(k, false));
            case 8:
                C1907b c1907b2 = C1922q.c;
                int i10 = k.f33629a;
                if (i10 == 3 || i10 == 4) {
                    c1922qS = (C1922q) C1922q.c.c1(k, false);
                } else {
                    AbstractC1924t abstractC1924tV = k.v();
                    if (abstractC1924tV instanceof C1922q) {
                        c1922qS = (C1922q) C1922q.c.c1(k, false);
                    } else {
                        c1922qS = C1922q.s(r.s(abstractC1924tV).f33694a, true);
                    }
                }
                return new f(i3, c1922qS);
            default:
                throw new IllegalArgumentException(B.b(i3, "unknown tag: "));
        }
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        int i3 = this.f499b;
        return new K(i3 == 4, i3, this.f498a, 1);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b1  */
    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        V v3;
        String strA;
        X500Name x500Name;
        StringBuffer stringBuffer = new StringBuffer();
        int i3 = this.f499b;
        stringBuffer.append(i3);
        stringBuffer.append(": ");
        InterfaceC1912g interfaceC1912g = this.f498a;
        if (i3 == 1 || i3 == 2) {
            if (interfaceC1912g != 0 || (interfaceC1912g instanceof V)) {
                v3 = (V) interfaceC1912g;
            } else {
                AbstractC1924t abstractC1924tE = interfaceC1912g.e();
                if (abstractC1924tE instanceof V) {
                    v3 = (V) abstractC1924tE;
                } else {
                    if (!(interfaceC1912g instanceof byte[])) {
                        throw new IllegalArgumentException("illegal object in getInstance: ".concat(interfaceC1912g.getClass().getName()));
                    }
                    try {
                        AbstractC1924t abstractC1924tP = AbstractC1924t.p((byte[]) interfaceC1912g);
                        if (!V.class.isInstance(abstractC1924tP)) {
                            throw new IllegalStateException("unexpected object: ".concat(abstractC1924tP.getClass().getName()));
                        }
                        v3 = (V) abstractC1924tP;
                    } catch (Exception e10) {
                        throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
                    }
                }
            }
            strA = org.bouncycastle.util.h.a(v3.f33650a);
            stringBuffer.append(strA);
        } else if (i3 == 4) {
            Ad.a aVar = X500Name.f36528f;
            if (interfaceC1912g instanceof X500Name) {
                x500Name = (X500Name) interfaceC1912g;
            } else {
                x500Name = interfaceC1912g != 0 ? new X500Name(AbstractC1927w.u(interfaceC1912g)) : null;
            }
            strA = x500Name.c.C0(x500Name);
            stringBuffer.append(strA);
        } else if (i3 != 6) {
            stringBuffer.append(interfaceC1912g.toString());
        } else {
            if (interfaceC1912g != 0) {
                v3 = (V) interfaceC1912g;
            } else {
                v3 = (V) interfaceC1912g;
            }
            strA = org.bouncycastle.util.h.a(v3.f33650a);
            stringBuffer.append(strA);
        }
        return stringBuffer.toString();
    }
}
