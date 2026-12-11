package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import Bd.d;
import Cd.m;
import Id.j;
import J.c;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPrivateKeySpec;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.asymmetric.util.e;
import org.bouncycastle.util.h;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public class BCDSAPrivateKey implements DSAPrivateKey, Od.b {
    private static final long serialVersionUID = -4677259546958385734L;
    private transient e attrCarrier = new e();
    private transient DSAParams dsaSpec;
    private BigInteger x;

    public BCDSAPrivateKey() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.dsaSpec = new DSAParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
        this.attrCarrier = new e();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.dsaSpec.getP());
        objectOutputStream.writeObject(this.dsaSpec.getQ());
        objectOutputStream.writeObject(this.dsaSpec.getG());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAPrivateKey)) {
            return false;
        }
        DSAPrivateKey dSAPrivateKey = (DSAPrivateKey) obj;
        return getX().equals(dSAPrivateKey.getX()) && getParams().getG().equals(dSAPrivateKey.getParams().getG()) && getParams().getP().equals(dSAPrivateKey.getParams().getP()) && getParams().getQ().equals(dSAPrivateKey.getParams().getQ());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DSA";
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
        C1922q c1922q = m.f781Y0;
        BigInteger p3 = this.dsaSpec.getP();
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
        return c.A(new Bd.a(c1922q, b0Var), new C1917l(getX()));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // java.security.interfaces.DSAKey
    public DSAParams getParams() {
        return this.dsaSpec;
    }

    @Override // java.security.interfaces.DSAPrivateKey
    public BigInteger getX() {
        return this.x;
    }

    public int hashCode() {
        return ((getX().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getQ().hashCode();
    }

    @Override // Od.b
    public void setBagAttribute(C1922q c1922q, InterfaceC1912g interfaceC1912g) {
        this.attrCarrier.setBagAttribute(c1922q, interfaceC1912g);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("DSA Private Key [");
        String str = h.f36694a;
        BigInteger bigIntegerModPow = getParams().getG().modPow(this.x, getParams().getP());
        stringBuffer.append(a.a(bigIntegerModPow, getParams()));
        stringBuffer.append("]");
        stringBuffer.append(str);
        stringBuffer.append("            Y: ");
        stringBuffer.append(bigIntegerModPow.toString(16));
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public BCDSAPrivateKey(j jVar) {
        throw null;
    }

    public BCDSAPrivateKey(DSAPrivateKey dSAPrivateKey) {
        this.x = dSAPrivateKey.getX();
        this.dsaSpec = dSAPrivateKey.getParams();
    }

    public BCDSAPrivateKey(DSAPrivateKeySpec dSAPrivateKeySpec) {
        this.x = dSAPrivateKeySpec.getX();
        this.dsaSpec = new DSAParameterSpec(dSAPrivateKeySpec.getP(), dSAPrivateKeySpec.getQ(), dSAPrivateKeySpec.getG());
    }

    public BCDSAPrivateKey(ud.c cVar) throws IOException {
        d dVarH = d.h(cVar.f37871b.f491b);
        this.x = ((C1917l) cVar.i()).u();
        this.dsaSpec = new DSAParameterSpec(dVarH.f494a.t(), dVarH.f495b.t(), dVarH.c.t());
    }
}
