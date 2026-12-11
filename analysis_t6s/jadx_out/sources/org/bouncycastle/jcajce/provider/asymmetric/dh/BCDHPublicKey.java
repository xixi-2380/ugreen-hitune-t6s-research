package org.bouncycastle.jcajce.provider.asymmetric.dh;

import Bd.a;
import Bd.g;
import Cd.c;
import Cd.d;
import Cd.m;
import Id.C0232d;
import Id.C0234f;
import Id.C0235g;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import org.bouncycastle.util.h;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.b0;
import ud.b;

/* JADX INFO: loaded from: classes5.dex */
public class BCDHPublicKey implements DHPublicKey {
    static final long serialVersionUID = -216691575254424324L;
    private transient C0234f dhPublicKey;
    private transient DHParameterSpec dhSpec;
    private transient g info;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BigInteger f36539y;

    public BCDHPublicKey(g gVar) {
        this.info = gVar;
        try {
            AbstractC1924t abstractC1924tI = gVar.i();
            a aVar = gVar.f500a;
            this.f36539y = ((C1917l) abstractC1924tI).u();
            AbstractC1927w abstractC1927wU = AbstractC1927w.u(aVar.f491b);
            C1922q c1922q = aVar.f490a;
            if (c1922q.o(b.f37868w1) || isPKCSParam(abstractC1927wU)) {
                ud.a aVarH = ud.a.h(abstractC1927wU);
                BigInteger bigIntegerI = aVarH.i();
                C1917l c1917l = aVarH.f37861b;
                C1917l c1917l2 = aVarH.f37860a;
                if (bigIntegerI != null) {
                    this.dhSpec = new DHParameterSpec(c1917l2.t(), c1917l.t(), aVarH.i().intValue());
                    this.dhPublicKey = new C0234f(this.f36539y, new C0232d(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL()));
                    return;
                } else {
                    this.dhSpec = new DHParameterSpec(c1917l2.t(), c1917l.t());
                    this.dhPublicKey = new C0234f(this.f36539y, new C0232d(this.dhSpec.getP(), this.dhSpec.getG(), 0));
                    return;
                }
            }
            if (!c1922q.o(m.f783a1)) {
                throw new IllegalArgumentException("unknown algorithm type: " + c1922q);
            }
            c cVar = abstractC1927wU != null ? new c(AbstractC1927w.u(abstractC1927wU)) : null;
            d dVar = cVar.f739e;
            C1917l c1917l3 = cVar.f738d;
            C1917l c1917l4 = cVar.c;
            C1917l c1917l5 = cVar.f737b;
            C1917l c1917l6 = cVar.f736a;
            if (dVar != null) {
                this.dhPublicKey = new C0234f(this.f36539y, new C0232d(c1917l6.t(), c1917l5.t(), c1917l4.t(), 160, 0, c1917l3 != null ? c1917l3.t() : null, new C0235g(dVar.f740a.t(), dVar.f741b.t().intValue())));
            } else {
                this.dhPublicKey = new C0234f(this.f36539y, new C0232d(c1917l6.t(), c1917l5.t(), c1917l4.t(), 160, 0, c1917l3 != null ? c1917l3.t() : null, null));
            }
            this.dhSpec = new Nd.a(this.dhPublicKey.f2795b);
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DH public key");
        }
    }

    private boolean isPKCSParam(AbstractC1927w abstractC1927w) {
        if (abstractC1927w.size() == 2) {
            return true;
        }
        if (abstractC1927w.size() > 3) {
            return false;
        }
        return C1917l.s(abstractC1927w.v(2)).u().compareTo(BigInteger.valueOf((long) C1917l.s(abstractC1927w.v(0)).u().bitLength())) <= 0;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
        this.info = null;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    public C0234f engineGetKeyParameters() {
        return this.dhPublicKey;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHPublicKey)) {
            return false;
        }
        DHPublicKey dHPublicKey = (DHPublicKey) obj;
        return getY().equals(dHPublicKey.getY()) && getParams().getG().equals(dHPublicKey.getParams().getG()) && getParams().getP().equals(dHPublicKey.getParams().getP()) && getParams().getL() == dHPublicKey.getParams().getL();
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        g gVar = this.info;
        if (gVar != null) {
            try {
                return gVar.g();
            } catch (Exception unused) {
                return null;
            }
        }
        DHParameterSpec dHParameterSpec = this.dhSpec;
        if (dHParameterSpec instanceof Nd.a) {
            Nd.a aVar = (Nd.a) dHParameterSpec;
            if (aVar.f3848a != null) {
                C0232d c0232dA = aVar.a();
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
                return J.c.B(new a(c1922q, b0Var), new C1917l(this.f36539y));
            }
        }
        return J.c.B(new a(b.f37868w1, new ud.a(dHParameterSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL()).e()), new C1917l(this.f36539y));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
        return this.dhSpec;
    }

    @Override // javax.crypto.interfaces.DHPublicKey
    public BigInteger getY() {
        return this.f36539y;
    }

    public int hashCode() {
        return ((getY().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getL();
    }

    public String toString() {
        BigInteger bigInteger = this.f36539y;
        C0232d c0232d = new C0232d(this.dhSpec.getP(), this.dhSpec.getG(), 0);
        StringBuffer stringBuffer = new StringBuffer("DH Public Key [");
        String str = h.f36694a;
        stringBuffer.append(p195p6.a.q(bigInteger, c0232d));
        stringBuffer.append("]");
        stringBuffer.append(str);
        stringBuffer.append("             Y: ");
        stringBuffer.append(bigInteger.toString(16));
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public BCDHPublicKey(C0234f c0234f) {
        this.f36539y = c0234f.c;
        this.dhSpec = new Nd.a(c0234f.f2795b);
        this.dhPublicKey = c0234f;
    }

    public BCDHPublicKey(BigInteger bigInteger, DHParameterSpec dHParameterSpec) {
        this.f36539y = bigInteger;
        this.dhSpec = dHParameterSpec;
        if (dHParameterSpec instanceof Nd.a) {
            this.dhPublicKey = new C0234f(bigInteger, ((Nd.a) dHParameterSpec).a());
        } else {
            this.dhPublicKey = new C0234f(bigInteger, new C0232d(dHParameterSpec.getP(), dHParameterSpec.getG(), 0));
        }
    }

    public BCDHPublicKey(DHPublicKey dHPublicKey) {
        this.f36539y = dHPublicKey.getY();
        DHParameterSpec params = dHPublicKey.getParams();
        this.dhSpec = params;
        if (params instanceof Nd.a) {
            this.dhPublicKey = new C0234f(this.f36539y, ((Nd.a) params).a());
        } else {
            this.dhPublicKey = new C0234f(this.f36539y, new C0232d(this.dhSpec.getP(), this.dhSpec.getG(), 0));
        }
    }

    public BCDHPublicKey(DHPublicKeySpec dHPublicKeySpec) {
        this.f36539y = dHPublicKeySpec.getY();
        this.dhSpec = new DHParameterSpec(dHPublicKeySpec.getP(), dHPublicKeySpec.getG());
        this.dhPublicKey = new C0234f(this.f36539y, new C0232d(dHPublicKeySpec.getP(), dHPublicKeySpec.getG(), 0));
    }
}
