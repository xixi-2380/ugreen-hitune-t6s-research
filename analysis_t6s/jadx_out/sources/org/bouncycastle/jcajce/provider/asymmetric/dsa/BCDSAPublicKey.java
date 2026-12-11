package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import Bd.d;
import Bd.g;
import Cd.m;
import Id.i;
import Id.k;
import J.c;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPublicKeySpec;
import org.bouncycastle.util.h;
import p130jd.AbstractC1924t;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.W;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public class BCDSAPublicKey implements DSAPublicKey {
    private static BigInteger ZERO = BigInteger.valueOf(0);
    private static final long serialVersionUID = 1752452449903495175L;
    private transient DSAParams dsaSpec;
    private transient k lwKeyParams;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BigInteger f36540y;

    public BCDSAPublicKey(g gVar) {
        try {
            AbstractC1924t abstractC1924tI = gVar.i();
            Bd.a aVar = gVar.f500a;
            this.f36540y = ((C1917l) abstractC1924tI).u();
            if (isNotNull(aVar.f491b)) {
                d dVarH = d.h(aVar.f491b);
                this.dsaSpec = new DSAParameterSpec(dVarH.f494a.t(), dVarH.f495b.t(), dVarH.c.t());
            } else {
                this.dsaSpec = null;
            }
            this.lwKeyParams = new k(this.f36540y, a.b(this.dsaSpec));
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DSA public key");
        }
    }

    private boolean isNotNull(InterfaceC1912g interfaceC1912g) {
        return (interfaceC1912g == null || W.f33651a.o(interfaceC1912g.e())) ? false : true;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        BigInteger bigInteger = (BigInteger) objectInputStream.readObject();
        if (bigInteger.equals(ZERO)) {
            this.dsaSpec = null;
        } else {
            this.dsaSpec = new DSAParameterSpec(bigInteger, (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
        }
        this.lwKeyParams = new k(this.f36540y, a.b(this.dsaSpec));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        BigInteger g3;
        objectOutputStream.defaultWriteObject();
        DSAParams dSAParams = this.dsaSpec;
        if (dSAParams == null) {
            g3 = ZERO;
        } else {
            objectOutputStream.writeObject(dSAParams.getP());
            objectOutputStream.writeObject(this.dsaSpec.getQ());
            g3 = this.dsaSpec.getG();
        }
        objectOutputStream.writeObject(g3);
    }

    public k engineGetKeyParameters() {
        return this.lwKeyParams;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAPublicKey)) {
            return false;
        }
        DSAPublicKey dSAPublicKey = (DSAPublicKey) obj;
        if (this.dsaSpec != null) {
            return getY().equals(dSAPublicKey.getY()) && dSAPublicKey.getParams() != null && getParams().getG().equals(dSAPublicKey.getParams().getG()) && getParams().getP().equals(dSAPublicKey.getParams().getP()) && getParams().getQ().equals(dSAPublicKey.getParams().getQ());
        }
        return getY().equals(dSAPublicKey.getY()) && dSAPublicKey.getParams() == null;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DSA";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        DSAParams dSAParams = this.dsaSpec;
        if (dSAParams == null) {
            return c.B(new Bd.a(m.f781Y0), new C1917l(this.f36540y));
        }
        C1922q c1922q = m.f781Y0;
        BigInteger p3 = dSAParams.getP();
        BigInteger q3 = this.dsaSpec.getQ();
        BigInteger g3 = this.dsaSpec.getG();
        C1917l c1917l = new C1917l(p3);
        C1917l c1917l2 = new C1917l(q3);
        C1917l c1917l3 = new C1917l(g3);
        C1913h c1913h = new C1913h(3);
        c1913h.a(c1917l);
        c1913h.a(c1917l2);
        c1913h.a(c1917l3);
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return c.B(new Bd.a(c1922q, b0Var), new C1917l(this.f36540y));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // java.security.interfaces.DSAKey
    public DSAParams getParams() {
        return this.dsaSpec;
    }

    @Override // java.security.interfaces.DSAPublicKey
    public BigInteger getY() {
        return this.f36540y;
    }

    public int hashCode() {
        return this.dsaSpec != null ? ((getY().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getQ().hashCode() : getY().hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("DSA Public Key [");
        String str = h.f36694a;
        stringBuffer.append(a.a(this.f36540y, getParams()));
        stringBuffer.append("]");
        stringBuffer.append(str);
        stringBuffer.append("            Y: ");
        stringBuffer.append(getY().toString(16));
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public BCDSAPublicKey(k kVar) {
        this.f36540y = kVar.c;
        i iVar = (i) kVar.f2806b;
        if (iVar != null) {
            this.dsaSpec = new DSAParameterSpec(iVar.c, iVar.f2808b, iVar.f2807a);
        } else {
            this.dsaSpec = null;
        }
        this.lwKeyParams = kVar;
    }

    public BCDSAPublicKey(DSAPublicKey dSAPublicKey) {
        this.f36540y = dSAPublicKey.getY();
        this.dsaSpec = dSAPublicKey.getParams();
        this.lwKeyParams = new k(this.f36540y, a.b(this.dsaSpec));
    }

    public BCDSAPublicKey(DSAPublicKeySpec dSAPublicKeySpec) {
        this.f36540y = dSAPublicKeySpec.getY();
        this.dsaSpec = new DSAParameterSpec(dSAPublicKeySpec.getP(), dSAPublicKeySpec.getQ(), dSAPublicKeySpec.getG());
        this.lwKeyParams = new k(this.f36540y, a.b(this.dsaSpec));
    }
}
