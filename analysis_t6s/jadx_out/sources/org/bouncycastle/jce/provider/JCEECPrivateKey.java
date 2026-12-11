package org.bouncycastle.jce.provider;

import Bd.g;
import Cd.i;
import Cd.k;
import Id.m;
import Id.o;
import Od.b;
import Qd.h;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.asymmetric.util.e;
import org.bouncycastle.util.d;
import p130jd.AbstractC1908c;
import p130jd.AbstractC1918m;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.K;
import p130jd.b0;
import p130jd.r;
import ud.c;

/* JADX INFO: loaded from: classes5.dex */
public class JCEECPrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, b {
    private String algorithm;
    private e attrCarrier;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BigInteger f36567d;
    private ECParameterSpec ecSpec;
    private AbstractC1908c publicKey;
    private boolean withCompression;

    public JCEECPrivateKey() {
        this.algorithm = "EC";
        this.attrCarrier = new e();
    }

    private AbstractC1908c getPublicKeyDetails(JCEECPublicKey jCEECPublicKey) {
        try {
            return g.h(AbstractC1924t.p(jCEECPublicKey.getEncoded())).f501b;
        } catch (IOException unused) {
            return null;
        }
    }

    private void populateFromPrivKeyInfo(c cVar) throws IOException {
        Pd.c cVar2;
        AbstractC1924t abstractC1924t = Cd.g.h(cVar.f37871b.f491b).f745a;
        AbstractC1924t abstractC1924tV = null;
        if (abstractC1924t instanceof C1922q) {
            C1922q c1922qV = C1922q.v(abstractC1924t);
            i iVarR = G2.a.r(c1922qV);
            if (iVarR == null) {
                m mVar = (m) p178nd.b.f36192b.get(c1922qV);
                h hVar = mVar.f2814f;
                d.b(mVar.f2815g);
                cVar2 = new Pd.c(p178nd.b.c(c1922qV), org.bouncycastle.jcajce.provider.asymmetric.util.d.b(hVar), org.bouncycastle.jcajce.provider.asymmetric.util.d.e(mVar.f2816h), mVar.f2817i, mVar.j);
            } else {
                h hVar2 = iVarR.f750b;
                d.b(iVarR.f753f);
                cVar2 = new Pd.c(G2.a.p(c1922qV), org.bouncycastle.jcajce.provider.asymmetric.util.d.b(hVar2), org.bouncycastle.jcajce.provider.asymmetric.util.d.e(iVarR.c.h()), iVarR.f751d, iVarR.f752e);
            }
            this.ecSpec = cVar2;
        } else if (abstractC1924t instanceof AbstractC1918m) {
            this.ecSpec = null;
        } else {
            i iVarH = i.h(abstractC1924t);
            h hVar3 = iVarH.f750b;
            d.b(iVarH.f753f);
            this.ecSpec = new ECParameterSpec(org.bouncycastle.jcajce.provider.asymmetric.util.d.b(hVar3), org.bouncycastle.jcajce.provider.asymmetric.util.d.e(iVarH.c.h()), iVarH.f751d, iVarH.f752e.intValue());
        }
        AbstractC1924t abstractC1924tI = cVar.i();
        if (abstractC1924tI instanceof C1917l) {
            this.f36567d = C1917l.s(abstractC1924tI).u();
            return;
        }
        AbstractC1927w abstractC1927w = (AbstractC1927w) abstractC1924tI;
        this.f36567d = new BigInteger(1, ((r) abstractC1927w.v(1)).f33694a);
        Enumeration enumerationW = abstractC1927w.w();
        while (enumerationW.hasMoreElements()) {
            InterfaceC1912g interfaceC1912g = (InterfaceC1912g) enumerationW.nextElement();
            if (interfaceC1912g instanceof K) {
                K k = (K) interfaceC1912g;
                if (k.c == 1) {
                    abstractC1924tV = k.v();
                    abstractC1924tV.getClass();
                    break;
                }
            }
        }
        this.publicKey = (AbstractC1908c) abstractC1924tV;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        populateFromPrivKeyInfo(c.h(AbstractC1924t.p((byte[]) objectInputStream.readObject())));
        this.algorithm = (String) objectInputStream.readObject();
        this.withCompression = objectInputStream.readBoolean();
        e eVar = new e();
        this.attrCarrier = eVar;
        eVar.a(objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getEncoded());
        objectOutputStream.writeObject(this.algorithm);
        objectOutputStream.writeBoolean(this.withCompression);
        this.attrCarrier.b(objectOutputStream);
    }

    public Pd.d engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? org.bouncycastle.jcajce.provider.asymmetric.util.d.f(eCParameterSpec) : ((a) BouncyCastleProvider.CONFIGURATION).a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JCEECPrivateKey)) {
            return false;
        }
        JCEECPrivateKey jCEECPrivateKey = (JCEECPrivateKey) obj;
        return getD().equals(jCEECPrivateKey.getD()) && engineGetSpec().equals(jCEECPrivateKey.engineGetSpec());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // Od.b
    public InterfaceC1912g getBagAttribute(C1922q c1922q) {
        return this.attrCarrier.getBagAttribute(c1922q);
    }

    @Override // Od.b
    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.f36552b.elements();
    }

    @Override // org.bouncycastle.jce.interfaces.ECPrivateKey
    public BigInteger getD() {
        return this.f36567d;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        Cd.g gVar;
        ECParameterSpec eCParameterSpec = this.ecSpec;
        if (eCParameterSpec instanceof Pd.c) {
            C1922q c1922qS = G2.a.s(((Pd.c) eCParameterSpec).f4114a);
            if (c1922qS == null) {
                c1922qS = new C1922q(((Pd.c) this.ecSpec).f4114a);
            }
            gVar = new Cd.g(c1922qS);
        } else if (eCParameterSpec == null) {
            gVar = new Cd.g();
        } else {
            h hVarA = org.bouncycastle.jcajce.provider.asymmetric.util.d.a(eCParameterSpec.getCurve());
            gVar = new Cd.g(new i(hVarA, new k(org.bouncycastle.jcajce.provider.asymmetric.util.d.c(hVarA, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
        }
        try {
            b0 b0Var = (this.publicKey != null ? new p274wd.b(getS(), this.publicKey, gVar) : new p274wd.b(getS(), null, gVar)).f38269a;
            boolean zEquals = this.algorithm.equals("ECGOST3410");
            AbstractC1924t abstractC1924t = gVar.f745a;
            return (zEquals ? new c(new Bd.a(p178nd.a.f36184b, abstractC1924t), b0Var, null, null) : new c(new Bd.a(Cd.m.f759A0, abstractC1924t), b0Var, null, null)).g();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // org.bouncycastle.jce.interfaces.ECPrivateKey
    public Pd.d getParameters() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        if (eCParameterSpec == null) {
            return null;
        }
        return org.bouncycastle.jcajce.provider.asymmetric.util.d.f(eCParameterSpec);
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return this.ecSpec;
    }

    @Override // java.security.interfaces.ECPrivateKey
    public BigInteger getS() {
        return this.f36567d;
    }

    public int hashCode() {
        return getD().hashCode() ^ engineGetSpec().hashCode();
    }

    @Override // Od.b
    public void setBagAttribute(C1922q c1922q, InterfaceC1912g interfaceC1912g) {
        this.attrCarrier.setBagAttribute(c1922q, interfaceC1912g);
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("EC Private Key");
        String str = org.bouncycastle.util.h.f36694a;
        stringBuffer.append(str);
        stringBuffer.append("             S: ");
        stringBuffer.append(this.f36567d.toString(16));
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public JCEECPrivateKey(String str, o oVar) {
        this.algorithm = "EC";
        this.attrCarrier = new e();
        this.algorithm = str;
        throw null;
    }

    public JCEECPrivateKey(String str, o oVar, JCEECPublicKey jCEECPublicKey, Pd.d dVar) {
        this.algorithm = "EC";
        this.attrCarrier = new e();
        this.algorithm = str;
        throw null;
    }

    public JCEECPrivateKey(String str, o oVar, JCEECPublicKey jCEECPublicKey, ECParameterSpec eCParameterSpec) {
        this.algorithm = "EC";
        this.attrCarrier = new e();
        this.algorithm = str;
        throw null;
    }

    public JCEECPrivateKey(String str, Pd.e eVar) {
        this.algorithm = "EC";
        this.attrCarrier = new e();
        this.algorithm = str;
        throw null;
    }

    public JCEECPrivateKey(String str, ECPrivateKeySpec eCPrivateKeySpec) {
        this.algorithm = "EC";
        this.attrCarrier = new e();
        this.algorithm = str;
        this.f36567d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    public JCEECPrivateKey(String str, JCEECPrivateKey jCEECPrivateKey) {
        this.algorithm = "EC";
        this.attrCarrier = new e();
        this.algorithm = str;
        this.f36567d = jCEECPrivateKey.f36567d;
        this.ecSpec = jCEECPrivateKey.ecSpec;
        this.withCompression = jCEECPrivateKey.withCompression;
        this.attrCarrier = jCEECPrivateKey.attrCarrier;
        this.publicKey = jCEECPrivateKey.publicKey;
    }

    public JCEECPrivateKey(ECPrivateKey eCPrivateKey) {
        this.algorithm = "EC";
        this.attrCarrier = new e();
        this.f36567d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public JCEECPrivateKey(c cVar) throws IOException {
        this.algorithm = "EC";
        this.attrCarrier = new e();
        populateFromPrivKeyInfo(cVar);
    }
}
