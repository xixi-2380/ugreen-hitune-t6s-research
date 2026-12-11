package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import Bd.a;
import Bd.g;
import Cd.i;
import Cd.k;
import Id.m;
import Id.o;
import Od.b;
import Pd.d;
import Qd.f;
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
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p130jd.AbstractC1908c;
import p130jd.AbstractC1918m;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import ud.c;

/* JADX INFO: loaded from: classes5.dex */
public class BCDSTU4145PrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, b {
    static final long serialVersionUID = 7245981689601667138L;
    private String algorithm;
    private transient e attrCarrier;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient BigInteger f36541d;
    private transient ECParameterSpec ecSpec;
    private transient AbstractC1908c publicKey;
    private boolean withCompression;

    public BCDSTU4145PrivateKey() {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new e();
    }

    private AbstractC1908c getPublicKeyDetails(BCDSTU4145PublicKey bCDSTU4145PublicKey) {
        try {
            return g.h(AbstractC1924t.p(bCDSTU4145PublicKey.getEncoded())).f501b;
        } catch (IOException unused) {
            return null;
        }
    }

    private void populateFromPrivKeyInfo(c cVar) throws IOException {
        d dVar;
        Pd.c cVar2;
        a aVar = cVar.f37871b;
        Cd.g gVarH = Cd.g.h(aVar.f491b);
        AbstractC1924t abstractC1924t = gVarH.f745a;
        if (abstractC1924t instanceof C1922q) {
            C1922q c1922qV = C1922q.v(abstractC1924t);
            i iVarR = G2.a.r(c1922qV);
            if (iVarR == null) {
                m mVarA = yd.c.a(c1922qV);
                h hVar = mVarA.f2814f;
                org.bouncycastle.util.d.b(mVarA.f2815g);
                cVar2 = new Pd.c(c1922qV.f33691a, org.bouncycastle.jcajce.provider.asymmetric.util.d.b(hVar), org.bouncycastle.jcajce.provider.asymmetric.util.d.e(mVarA.f2816h), mVarA.f2817i, mVarA.j);
            } else {
                h hVar2 = iVarR.f750b;
                org.bouncycastle.util.d.b(iVarR.f753f);
                cVar2 = new Pd.c(G2.a.p(c1922qV), org.bouncycastle.jcajce.provider.asymmetric.util.d.b(hVar2), org.bouncycastle.jcajce.provider.asymmetric.util.d.e(iVarR.c.h()), iVarR.f751d, iVarR.f752e);
            }
            this.ecSpec = cVar2;
        } else if (abstractC1924t instanceof AbstractC1918m) {
            this.ecSpec = null;
        } else {
            AbstractC1927w abstractC1927wU = AbstractC1927w.u(abstractC1924t);
            if (abstractC1927wU.v(0) instanceof C1917l) {
                i iVarH = i.h(gVarH.f745a);
                h hVar3 = iVarH.f750b;
                org.bouncycastle.util.d.b(iVarH.f753f);
                this.ecSpec = new ECParameterSpec(org.bouncycastle.jcajce.provider.asymmetric.util.d.b(hVar3), org.bouncycastle.jcajce.provider.asymmetric.util.d.e(iVarH.c.h()), iVarH.f751d, iVarH.f752e.intValue());
            } else {
                yd.d dVarH = yd.d.h(abstractC1927wU);
                C1922q c1922q = dVarH.f39422a;
                if (c1922q != null) {
                    m mVarA2 = yd.c.a(c1922q);
                    dVar = new Pd.b(c1922q.f33691a, mVarA2.f2814f, mVarA2.f2816h, mVarA2.f2817i, mVarA2.j, org.bouncycastle.util.d.b(mVarA2.f2815g));
                } else {
                    yd.b bVar = dVarH.f39423b;
                    byte[] bArrB = org.bouncycastle.util.d.b(bVar.f39416d.f33694a);
                    C1922q c1922q2 = aVar.f490a;
                    C1922q c1922q3 = yd.e.f39424a;
                    if (c1922q2.o(c1922q3)) {
                        reverseBytes(bArrB);
                    }
                    yd.a aVar2 = bVar.f39415b;
                    f fVar = new f(aVar2.f39411a, aVar2.f39412b, aVar2.c, aVar2.f39413d, bVar.c.u(), new BigInteger(1, bArrB));
                    byte[] bArrB2 = org.bouncycastle.util.d.b(bVar.f39418f.f33694a);
                    if (aVar.f490a.o(c1922q3)) {
                        reverseBytes(bArrB2);
                    }
                    dVar = new d(fVar, p095h3.d.r(fVar, bArrB2), bVar.f39417e.u());
                }
                this.ecSpec = new ECParameterSpec(org.bouncycastle.jcajce.provider.asymmetric.util.d.b(dVar.f4115a), org.bouncycastle.jcajce.provider.asymmetric.util.d.e(dVar.c), dVar.f4117d, dVar.f4118e.intValue());
            }
        }
        AbstractC1924t abstractC1924tI = cVar.i();
        if (abstractC1924tI instanceof C1917l) {
            this.f36541d = C1917l.s(abstractC1924tI).u();
            return;
        }
        p274wd.a aVarH = p274wd.a.h(abstractC1924tI);
        this.f36541d = aVarH.i();
        this.publicKey = aVarH.j();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        populateFromPrivKeyInfo(c.h(AbstractC1924t.p((byte[]) objectInputStream.readObject())));
        this.attrCarrier = new e();
    }

    private void reverseBytes(byte[] bArr) {
        for (int i3 = 0; i3 < bArr.length / 2; i3++) {
            byte b10 = bArr[i3];
            bArr[i3] = bArr[(bArr.length - 1) - i3];
            bArr[(bArr.length - 1) - i3] = b10;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public d engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? org.bouncycastle.jcajce.provider.asymmetric.util.d.f(eCParameterSpec) : ((org.bouncycastle.jce.provider.a) BouncyCastleProvider.CONFIGURATION).a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCDSTU4145PrivateKey)) {
            return false;
        }
        BCDSTU4145PrivateKey bCDSTU4145PrivateKey = (BCDSTU4145PrivateKey) obj;
        return getD().equals(bCDSTU4145PrivateKey.getD()) && engineGetSpec().equals(bCDSTU4145PrivateKey.engineGetSpec());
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
        return this.f36541d;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0087  */
    /* JADX WARN: Code duplicated, block: B:15:0x0093  */
    /* JADX WARN: Code duplicated, block: B:19:0x00aa A[Catch: IOException -> 0x00c8, TRY_ENTER, TryCatch #0 {IOException -> 0x00c8, blocks: (B:16:0x009c, B:19:0x00aa, B:21:0x00c3, B:20:0x00b7), top: B:24:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00b7 A[Catch: IOException -> 0x00c8, TryCatch #0 {IOException -> 0x00c8, blocks: (B:16:0x009c, B:19:0x00aa, B:21:0x00c3, B:20:0x00b7), top: B:24:0x009c }] */
    @Override // java.security.Key
    public byte[] getEncoded() {
        Cd.g gVar;
        int iT;
        p274wd.a aVar;
        AbstractC1927w abstractC1927w;
        boolean zEquals;
        AbstractC1924t abstractC1924t;
        c cVar;
        ECParameterSpec eCParameterSpec = this.ecSpec;
        try {
            if (!(eCParameterSpec instanceof Pd.c)) {
                if (eCParameterSpec == null) {
                    gVar = new Cd.g();
                    iT = G2.a.t(BouncyCastleProvider.CONFIGURATION, null, getS());
                } else {
                    h hVarA = org.bouncycastle.jcajce.provider.asymmetric.util.d.a(eCParameterSpec.getCurve());
                    gVar = new Cd.g(new i(hVarA, new k(org.bouncycastle.jcajce.provider.asymmetric.util.d.c(hVarA, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
                }
                if (this.publicKey != null) {
                    aVar = new p274wd.a(iT, getS(), this.publicKey, gVar);
                } else {
                    aVar = new p274wd.a(iT, getS(), null, gVar);
                }
                abstractC1927w = aVar.f38268a;
                zEquals = this.algorithm.equals("DSTU4145");
                abstractC1924t = gVar.f745a;
                if (zEquals) {
                    cVar = new c(new a(yd.e.f39425b, abstractC1924t), abstractC1927w, null, null);
                } else {
                    cVar = new c(new a(Cd.m.f759A0, abstractC1924t), abstractC1927w, null, null);
                }
                return cVar.g();
            }
            C1922q c1922qS = G2.a.s(((Pd.c) eCParameterSpec).f4114a);
            if (c1922qS == null) {
                c1922qS = new C1922q(((Pd.c) this.ecSpec).f4114a);
            }
            gVar = new Cd.g(c1922qS);
            abstractC1927w = aVar.f38268a;
            zEquals = this.algorithm.equals("DSTU4145");
            abstractC1924t = gVar.f745a;
            if (zEquals) {
                cVar = new c(new a(yd.e.f39425b, abstractC1924t), abstractC1927w, null, null);
            } else {
                cVar = new c(new a(Cd.m.f759A0, abstractC1924t), abstractC1927w, null, null);
            }
            return cVar.g();
        } catch (IOException unused) {
            return null;
        }
        iT = G2.a.t(BouncyCastleProvider.CONFIGURATION, this.ecSpec.getOrder(), getS());
        if (this.publicKey != null) {
            aVar = new p274wd.a(iT, getS(), this.publicKey, gVar);
        } else {
            aVar = new p274wd.a(iT, getS(), null, gVar);
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // org.bouncycastle.jce.interfaces.ECPrivateKey
    public d getParameters() {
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
        return this.f36541d;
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
        return G2.a.I(this.algorithm, this.f36541d, engineGetSpec());
    }

    public BCDSTU4145PrivateKey(Pd.e eVar) {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new e();
        throw null;
    }

    public BCDSTU4145PrivateKey(String str, o oVar) {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new e();
        this.algorithm = str;
        throw null;
    }

    public BCDSTU4145PrivateKey(String str, o oVar, BCDSTU4145PublicKey bCDSTU4145PublicKey, d dVar) {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new e();
        throw null;
    }

    public BCDSTU4145PrivateKey(String str, o oVar, BCDSTU4145PublicKey bCDSTU4145PublicKey, ECParameterSpec eCParameterSpec) {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new e();
        throw null;
    }

    public BCDSTU4145PrivateKey(ECPrivateKey eCPrivateKey) {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new e();
        this.f36541d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public BCDSTU4145PrivateKey(ECPrivateKeySpec eCPrivateKeySpec) {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new e();
        this.f36541d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    public BCDSTU4145PrivateKey(BCDSTU4145PrivateKey bCDSTU4145PrivateKey) {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new e();
        this.f36541d = bCDSTU4145PrivateKey.f36541d;
        this.ecSpec = bCDSTU4145PrivateKey.ecSpec;
        this.withCompression = bCDSTU4145PrivateKey.withCompression;
        this.attrCarrier = bCDSTU4145PrivateKey.attrCarrier;
        this.publicKey = bCDSTU4145PrivateKey.publicKey;
    }

    public BCDSTU4145PrivateKey(c cVar) throws IOException {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new e();
        populateFromPrivKeyInfo(cVar);
    }
}
