package org.bouncycastle.jce.provider;

import Bd.d;
import Bd.g;
import Cd.m;
import Id.i;
import Id.k;
import java.io.ByteArrayOutputStream;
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
import p130jd.InterfaceC1912g;
import p130jd.P;
import p130jd.W;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public class JDKDSAPublicKey implements DSAPublicKey {
    private static final long serialVersionUID = 1752452449903495175L;
    private DSAParams dsaSpec;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BigInteger f36570y;

    public JDKDSAPublicKey(g gVar) {
        try {
            AbstractC1924t abstractC1924tI = gVar.i();
            Bd.a aVar = gVar.f500a;
            this.f36570y = ((C1917l) abstractC1924tI).u();
            if (isNotNull(aVar.f491b)) {
                d dVarH = d.h(aVar.f491b);
                this.dsaSpec = new DSAParameterSpec(dVarH.f494a.t(), dVarH.f495b.t(), dVarH.c.t());
            }
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DSA public key");
        }
    }

    private boolean isNotNull(InterfaceC1912g interfaceC1912g) {
        W w;
        return (interfaceC1912g == null || (w = W.f33651a) == interfaceC1912g || w.h(interfaceC1912g.e())) ? false : true;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.f36570y = (BigInteger) objectInputStream.readObject();
        this.dsaSpec = new DSAParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.f36570y);
        objectOutputStream.writeObject(this.dsaSpec.getP());
        objectOutputStream.writeObject(this.dsaSpec.getQ());
        objectOutputStream.writeObject(this.dsaSpec.getG());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAPublicKey)) {
            return false;
        }
        DSAPublicKey dSAPublicKey = (DSAPublicKey) obj;
        return getY().equals(dSAPublicKey.getY()) && getParams().getG().equals(dSAPublicKey.getParams().getG()) && getParams().getP().equals(dSAPublicKey.getParams().getP()) && getParams().getQ().equals(dSAPublicKey.getParams().getQ());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DSA";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            DSAParams dSAParams = this.dsaSpec;
            if (dSAParams == null) {
                Bd.a aVar = new Bd.a(m.f781Y0);
                P p3 = new P(new C1917l(this.f36570y).g(), 0);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                C1913h c1913h = new C1913h(2);
                c1913h.a(aVar);
                c1913h.a(p3);
                b0 b0Var = new b0(c1913h, 0);
                b0Var.f33656d = -1;
                b0Var.k(byteArrayOutputStream);
                return byteArrayOutputStream.toByteArray();
            }
            Bd.a aVar2 = new Bd.a(m.f781Y0, new d(dSAParams.getP(), this.dsaSpec.getQ(), this.dsaSpec.getG()));
            P p10 = new P(new C1917l(this.f36570y).g(), 0);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            C1913h c1913h2 = new C1913h(2);
            c1913h2.a(aVar2);
            c1913h2.a(p10);
            b0 b0Var2 = new b0(c1913h2, 0);
            b0Var2.f33656d = -1;
            b0Var2.k(byteArrayOutputStream2);
            return byteArrayOutputStream2.toByteArray();
        } catch (IOException unused) {
            return null;
        }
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
        return this.f36570y;
    }

    public int hashCode() {
        return ((getY().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getQ().hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("DSA Public Key");
        String str = h.f36694a;
        stringBuffer.append(str);
        stringBuffer.append("            y: ");
        stringBuffer.append(getY().toString(16));
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public JDKDSAPublicKey(k kVar) {
        this.f36570y = kVar.c;
        i iVar = (i) kVar.f2806b;
        this.dsaSpec = new DSAParameterSpec(iVar.c, iVar.f2808b, iVar.f2807a);
    }

    public JDKDSAPublicKey(BigInteger bigInteger, DSAParameterSpec dSAParameterSpec) {
        this.f36570y = bigInteger;
        this.dsaSpec = dSAParameterSpec;
    }

    public JDKDSAPublicKey(DSAPublicKey dSAPublicKey) {
        this.f36570y = dSAPublicKey.getY();
        this.dsaSpec = dSAPublicKey.getParams();
    }

    public JDKDSAPublicKey(DSAPublicKeySpec dSAPublicKeySpec) {
        this.f36570y = dSAPublicKeySpec.getY();
        this.dsaSpec = new DSAParameterSpec(dSAPublicKeySpec.getP(), dSAPublicKeySpec.getQ(), dSAPublicKeySpec.getG());
    }
}
