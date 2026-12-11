package org.bouncycastle.jcajce.provider.asymmetric.dh;

import Cd.d;
import Cd.m;
import Id.C0232d;
import Id.C0233e;
import Id.C0235g;
import Nd.a;
import Od.b;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.e;
import org.bouncycastle.util.h;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.b0;
import ud.c;

/* JADX INFO: loaded from: classes5.dex */
public class BCDHPrivateKey implements DHPrivateKey, b {
    static final long serialVersionUID = 311058815616901812L;
    private transient e attrCarrier = new e();
    private transient C0233e dhPrivateKey;
    private transient DHParameterSpec dhSpec;
    private transient c info;
    private BigInteger x;

    public BCDHPrivateKey() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
        this.info = null;
        this.attrCarrier = new e();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    public C0233e engineGetKeyParameters() {
        C0233e c0233e = this.dhPrivateKey;
        if (c0233e != null) {
            return c0233e;
        }
        DHParameterSpec dHParameterSpec = this.dhSpec;
        return dHParameterSpec instanceof a ? new C0233e(this.x, ((a) dHParameterSpec).a()) : new C0233e(this.x, new C0232d(dHParameterSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL()));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHPrivateKey)) {
            return false;
        }
        DHPrivateKey dHPrivateKey = (DHPrivateKey) obj;
        return getX().equals(dHPrivateKey.getX()) && getParams().getG().equals(dHPrivateKey.getParams().getG()) && getParams().getP().equals(dHPrivateKey.getParams().getP()) && getParams().getL() == dHPrivateKey.getParams().getL();
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DH";
    }

    @Override // Od.b
    public InterfaceC1912g getBagAttribute(C1922q c1922q) {
        return this.attrCarrier.getBagAttribute(c1922q);
    }

    @Override // Od.b
    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.f36552b.elements();
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        c cVar;
        try {
            c cVar2 = this.info;
            if (cVar2 != null) {
                return cVar2.g();
            }
            DHParameterSpec dHParameterSpec = this.dhSpec;
            if (!(dHParameterSpec instanceof a) || ((a) dHParameterSpec).f3848a == null) {
                cVar = new c(new Bd.a(ud.b.f37868w1, new ud.a(dHParameterSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL()).e()), new C1917l(getX()), null, null);
            } else {
                C0232d c0232dA = ((a) dHParameterSpec).a();
                C0235g c0235g = c0232dA.f2801g;
                d dVar = c0235g != null ? new d(org.bouncycastle.util.d.b(c0235g.f2804a), c0235g.f2805b) : null;
                C1922q c1922q = m.f783a1;
                BigInteger bigInteger = c0232dA.f2797b;
                BigInteger bigInteger2 = c0232dA.f2796a;
                BigInteger bigInteger3 = c0232dA.c;
                BigInteger bigInteger4 = c0232dA.f2798d;
                if (bigInteger == null) {
                    throw new IllegalArgumentException("'p' cannot be null");
                }
                if (bigInteger2 == null) {
                    throw new IllegalArgumentException("'g' cannot be null");
                }
                if (bigInteger3 == null) {
                    throw new IllegalArgumentException("'q' cannot be null");
                }
                C1917l c1917l = new C1917l(bigInteger);
                C1917l c1917l2 = new C1917l(bigInteger2);
                C1917l c1917l3 = new C1917l(bigInteger3);
                C1917l c1917l4 = bigInteger4 != null ? new C1917l(bigInteger4) : null;
                C1913h c1913h = new C1913h(5);
                c1913h.a(c1917l);
                c1913h.a(c1917l2);
                c1913h.a(c1917l3);
                if (c1917l4 != null) {
                    c1913h.a(c1917l4);
                }
                if (dVar != null) {
                    c1913h.a(dVar);
                }
                b0 b0Var = new b0(c1913h, 0);
                b0Var.f33656d = -1;
                cVar = new c(new Bd.a(c1922q, b0Var), new C1917l(getX()), null, null);
            }
            return cVar.g();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
        return this.dhSpec;
    }

    @Override // javax.crypto.interfaces.DHPrivateKey
    public BigInteger getX() {
        return this.x;
    }

    public int hashCode() {
        return ((getX().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getL();
    }

    @Override // Od.b
    public void setBagAttribute(C1922q c1922q, InterfaceC1912g interfaceC1912g) {
        this.attrCarrier.setBagAttribute(c1922q, interfaceC1912g);
    }

    public String toString() {
        BigInteger bigInteger = this.x;
        C0232d c0232d = new C0232d(this.dhSpec.getP(), this.dhSpec.getG(), 0);
        StringBuffer stringBuffer = new StringBuffer("DH Private Key [");
        String str = h.f36694a;
        BigInteger bigIntegerModPow = c0232d.f2796a.modPow(bigInteger, c0232d.f2797b);
        stringBuffer.append(p195p6.a.q(bigIntegerModPow, c0232d));
        stringBuffer.append("]");
        stringBuffer.append(str);
        stringBuffer.append("              Y: ");
        stringBuffer.append(bigIntegerModPow.toString(16));
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public BCDHPrivateKey(C0233e c0233e) {
        this.x = c0233e.c;
        this.dhSpec = new a(c0233e.f2795b);
    }

    public BCDHPrivateKey(DHPrivateKey dHPrivateKey) {
        this.x = dHPrivateKey.getX();
        this.dhSpec = dHPrivateKey.getParams();
    }

    public BCDHPrivateKey(DHPrivateKeySpec dHPrivateKeySpec) {
        this.x = dHPrivateKeySpec.getX();
        this.dhSpec = new DHParameterSpec(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
    }

    public BCDHPrivateKey(c cVar) throws IOException {
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(cVar.f37871b.f491b);
        C1917l c1917l = (C1917l) cVar.i();
        C1922q c1922q = cVar.f37871b.f490a;
        this.info = cVar;
        this.x = c1917l.u();
        if (c1922q.o(ud.b.f37868w1)) {
            ud.a aVarH = ud.a.h(abstractC1927wU);
            BigInteger bigIntegerI = aVarH.i();
            C1917l c1917l2 = aVarH.f37861b;
            C1917l c1917l3 = aVarH.f37860a;
            if (bigIntegerI != null) {
                this.dhSpec = new DHParameterSpec(c1917l3.t(), c1917l2.t(), aVarH.i().intValue());
                this.dhPrivateKey = new C0233e(this.x, new C0232d(c1917l3.t(), c1917l2.t(), aVarH.i().intValue()));
                return;
            } else {
                this.dhSpec = new DHParameterSpec(c1917l3.t(), c1917l2.t());
                this.dhPrivateKey = new C0233e(this.x, new C0232d(c1917l3.t(), c1917l2.t(), 0));
                return;
            }
        }
        if (!c1922q.o(m.f783a1)) {
            throw new IllegalArgumentException("unknown algorithm type: " + c1922q);
        }
        Cd.c cVar2 = abstractC1927wU != null ? new Cd.c(AbstractC1927w.u(abstractC1927wU)) : null;
        C1917l c1917l4 = cVar2.f736a;
        C1917l c1917l5 = cVar2.f738d;
        C1917l c1917l6 = cVar2.f737b;
        C1917l c1917l7 = cVar2.c;
        this.dhSpec = new a(0, 0, c1917l4.t(), c1917l7.t(), c1917l6.t(), c1917l5 == null ? null : c1917l5.t());
        this.dhPrivateKey = new C0233e(this.x, new C0232d(cVar2.f736a.t(), c1917l6.t(), c1917l7.t(), 160, 0, c1917l5 != null ? c1917l5.t() : null, null));
    }
}
