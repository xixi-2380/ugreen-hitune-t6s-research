package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import Bd.g;
import Cd.i;
import Cd.k;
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
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.d;
import p130jd.AbstractC1908c;
import p130jd.AbstractC1918m;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.Y;
import p130jd.r;
import ud.c;

/* JADX INFO: loaded from: classes5.dex */
public class BCECGOST3410_2012PrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, b {
    static final long serialVersionUID = 7245981689601667138L;
    private String algorithm;
    private transient e attrCarrier;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient BigInteger f36544d;
    private transient ECParameterSpec ecSpec;
    private transient p178nd.e gostParams;
    private transient AbstractC1908c publicKey;
    private boolean withCompression;

    public BCECGOST3410_2012PrivateKey() {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new e();
    }

    private void extractBytes(byte[] bArr, int i3, int i10, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < i3) {
            byte[] bArr2 = new byte[i3];
            System.arraycopy(byteArray, 0, bArr2, i3 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i11 = 0; i11 != i3; i11++) {
            bArr[i10 + i11] = byteArray[(byteArray.length - 1) - i11];
        }
    }

    private AbstractC1908c getPublicKeyDetails(BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey) {
        return g.h(bCECGOST3410_2012PublicKey.getEncoded()).f501b;
    }

    private void populateFromPrivKeyInfo(c cVar) throws IOException {
        Pd.c cVar2;
        Bd.a aVar = cVar.f37871b;
        AbstractC1924t abstractC1924tE = aVar.f491b.e();
        byte[] bArr = null;
        if (!(abstractC1924tE instanceof AbstractC1927w) || (AbstractC1927w.u(abstractC1924tE).size() != 2 && AbstractC1927w.u(abstractC1924tE).size() != 3)) {
            AbstractC1924t abstractC1924t = Cd.g.h(aVar.f491b).f745a;
            if (abstractC1924t instanceof C1922q) {
                C1922q c1922qV = C1922q.v(abstractC1924t);
                i iVarR = G2.a.r(c1922qV);
                if (iVarR == null) {
                    i iVarB = p178nd.b.b(c1922qV);
                    h hVar = iVarB.f750b;
                    d.b(iVarB.f753f);
                    cVar2 = new Pd.c(p178nd.b.c(c1922qV), org.bouncycastle.jcajce.provider.asymmetric.util.d.b(hVar), org.bouncycastle.jcajce.provider.asymmetric.util.d.e(iVarB.c.h()), iVarB.f751d, iVarB.f752e);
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
                this.f36544d = C1917l.s(abstractC1924tI).u();
                return;
            }
            p274wd.a aVarH = p274wd.a.h(abstractC1924tI);
            this.f36544d = aVarH.i();
            this.publicKey = aVarH.j();
            return;
        }
        p178nd.e eVarH = p178nd.e.h(aVar.f491b);
        this.gostParams = eVarH;
        Pd.b bVarW = R5.a.w(p178nd.b.c(eVarH.f36197a));
        this.ecSpec = new Pd.c(p178nd.b.c(this.gostParams.f36197a), org.bouncycastle.jcajce.provider.asymmetric.util.d.b(bVarW.f4115a), org.bouncycastle.jcajce.provider.asymmetric.util.d.e(bVarW.c), bVarW.f4117d, bVarW.f4118e);
        byte[] bArr2 = cVar.c.f33694a;
        new Y(bArr2);
        int i3 = 0;
        if (bArr2.length != 32 && bArr2.length != 64) {
            AbstractC1924t abstractC1924tI2 = cVar.i();
            if (abstractC1924tI2 instanceof C1917l) {
                this.f36544d = C1917l.s(abstractC1924tI2).t();
                return;
            }
            byte[] bArr3 = r.s(abstractC1924tI2).f33694a;
            if (bArr3 != null) {
                int length = bArr3.length;
                bArr = new byte[length];
                while (true) {
                    length--;
                    if (length < 0) {
                        break;
                    }
                    bArr[length] = bArr3[i3];
                    i3++;
                }
            }
            this.f36544d = new BigInteger(1, bArr);
            return;
        }
        int length2 = bArr2.length;
        byte[] bArr4 = new byte[length2];
        while (true) {
            length2--;
            if (length2 < 0) {
                this.f36544d = new BigInteger(1, bArr4);
                return;
            } else {
                bArr4[length2] = bArr2[i3];
                i3++;
            }
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        populateFromPrivKeyInfo(c.h(AbstractC1924t.p((byte[]) objectInputStream.readObject())));
        this.attrCarrier = new e();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public Pd.d engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? org.bouncycastle.jcajce.provider.asymmetric.util.d.f(eCParameterSpec) : ((org.bouncycastle.jce.provider.a) BouncyCastleProvider.CONFIGURATION).a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECGOST3410_2012PrivateKey)) {
            return false;
        }
        BCECGOST3410_2012PrivateKey bCECGOST3410_2012PrivateKey = (BCECGOST3410_2012PrivateKey) obj;
        return getD().equals(bCECGOST3410_2012PrivateKey.getD()) && engineGetSpec().equals(bCECGOST3410_2012PrivateKey.engineGetSpec());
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
        return this.f36544d;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d2  */
    @Override // java.security.Key
    public byte[] getEncoded() {
        Cd.g gVar;
        int iT;
        p274wd.a aVar;
        c cVar;
        boolean z10 = this.f36544d.bitLength() > 256;
        C1922q c1922q = z10 ? p267vd.a.f37996d : p267vd.a.c;
        int i3 = z10 ? 64 : 32;
        try {
            if (this.gostParams != null) {
                byte[] bArr = new byte[i3];
                extractBytes(bArr, i3, 0, getS());
                cVar = new c(new Bd.a(c1922q, this.gostParams), new Y(bArr), null, null);
            } else {
                ECParameterSpec eCParameterSpec = this.ecSpec;
                if (eCParameterSpec instanceof Pd.c) {
                    C1922q c1922qS = G2.a.s(((Pd.c) eCParameterSpec).f4114a);
                    if (c1922qS == null) {
                        c1922qS = new C1922q(((Pd.c) this.ecSpec).f4114a);
                    }
                    gVar = new Cd.g(c1922qS);
                } else {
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
                    cVar = new c(new Bd.a(c1922q, gVar.f745a), aVar.f38268a, null, null);
                }
                iT = G2.a.t(BouncyCastleProvider.CONFIGURATION, this.ecSpec.getOrder(), getS());
                if (this.publicKey != null) {
                    aVar = new p274wd.a(iT, getS(), this.publicKey, gVar);
                } else {
                    aVar = new p274wd.a(iT, getS(), null, gVar);
                }
                cVar = new c(new Bd.a(c1922q, gVar.f745a), aVar.f38268a, null, null);
            }
            return cVar.g();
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
        return this.f36544d;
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
        return G2.a.I(this.algorithm, this.f36544d, engineGetSpec());
    }

    public BCECGOST3410_2012PrivateKey(Pd.e eVar) {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new e();
        throw null;
    }

    public BCECGOST3410_2012PrivateKey(String str, o oVar) {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new e();
        this.algorithm = str;
        throw null;
    }

    public BCECGOST3410_2012PrivateKey(String str, o oVar, BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey, Pd.d dVar) {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new e();
        throw null;
    }

    public BCECGOST3410_2012PrivateKey(String str, o oVar, BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey, ECParameterSpec eCParameterSpec) {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new e();
        throw null;
    }

    public BCECGOST3410_2012PrivateKey(ECPrivateKey eCPrivateKey) {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new e();
        this.f36544d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public BCECGOST3410_2012PrivateKey(ECPrivateKeySpec eCPrivateKeySpec) {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new e();
        this.f36544d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    public BCECGOST3410_2012PrivateKey(BCECGOST3410_2012PrivateKey bCECGOST3410_2012PrivateKey) {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new e();
        this.f36544d = bCECGOST3410_2012PrivateKey.f36544d;
        this.ecSpec = bCECGOST3410_2012PrivateKey.ecSpec;
        this.withCompression = bCECGOST3410_2012PrivateKey.withCompression;
        this.attrCarrier = bCECGOST3410_2012PrivateKey.attrCarrier;
        this.publicKey = bCECGOST3410_2012PrivateKey.publicKey;
        this.gostParams = bCECGOST3410_2012PrivateKey.gostParams;
    }

    public BCECGOST3410_2012PrivateKey(c cVar) throws IOException {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new e();
        populateFromPrivKeyInfo(cVar);
    }
}
