package org.bouncycastle.jcajce.provider.asymmetric.ecgost;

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
import org.bouncycastle.jcajce.provider.asymmetric.util.d;
import org.bouncycastle.jcajce.provider.asymmetric.util.e;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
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
public class BCECGOST3410PrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, b {
    static final long serialVersionUID = 7245981689601667138L;
    private String algorithm;
    private transient e attrCarrier;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient BigInteger f36543d;
    private transient ECParameterSpec ecSpec;
    private transient InterfaceC1912g gostParams;
    private transient AbstractC1908c publicKey;
    private boolean withCompression;

    public BCECGOST3410PrivateKey() {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new e();
    }

    private void extractBytes(byte[] bArr, int i3, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < 32) {
            byte[] bArr2 = new byte[32];
            System.arraycopy(byteArray, 0, bArr2, 32 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i10 = 0; i10 != 32; i10++) {
            bArr[i3 + i10] = byteArray[(byteArray.length - 1) - i10];
        }
    }

    private AbstractC1908c getPublicKeyDetails(BCECGOST3410PublicKey bCECGOST3410PublicKey) {
        try {
            return g.h(AbstractC1924t.p(bCECGOST3410PublicKey.getEncoded())).f501b;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:34:0x0103  */
    private void populateFromPrivKeyInfo(c cVar) throws IOException {
        ECParameterSpec eCParameterSpec;
        AbstractC1924t abstractC1924tI;
        InterfaceC1912g interfaceC1912g = cVar.f37871b.f491b;
        AbstractC1924t abstractC1924tE = interfaceC1912g.e();
        if ((abstractC1924tE instanceof AbstractC1927w) && (AbstractC1927w.u(abstractC1924tE).size() == 2 || AbstractC1927w.u(abstractC1924tE).size() == 3)) {
            p178nd.e eVarH = p178nd.e.h(interfaceC1912g);
            this.gostParams = eVarH;
            Pd.b bVarW = R5.a.w(p178nd.b.c(eVarH.f36197a));
            this.ecSpec = new Pd.c(p178nd.b.c(eVarH.f36197a), d.b(bVarW.f4115a), d.e(bVarW.c), bVarW.f4117d, bVarW.f4118e);
            AbstractC1924t abstractC1924tI2 = cVar.i();
            if (abstractC1924tI2 instanceof C1917l) {
                this.f36543d = C1917l.s(abstractC1924tI2).t();
                return;
            }
            byte[] bArr = r.s(abstractC1924tI2).f33694a;
            byte[] bArr2 = new byte[bArr.length];
            for (int i3 = 0; i3 != bArr.length; i3++) {
                bArr2[i3] = bArr[(bArr.length - 1) - i3];
            }
            this.f36543d = new BigInteger(1, bArr2);
            return;
        }
        AbstractC1924t abstractC1924t = Cd.g.h(interfaceC1912g).f745a;
        if (!(abstractC1924t instanceof C1922q)) {
            if (abstractC1924t instanceof AbstractC1918m) {
                this.ecSpec = null;
            } else {
                i iVarH = i.h(abstractC1924t);
                h hVar = iVarH.f750b;
                org.bouncycastle.util.d.b(iVarH.f753f);
                eCParameterSpec = new ECParameterSpec(d.b(hVar), d.e(iVarH.c.h()), iVarH.f751d, iVarH.f752e.intValue());
            }
            abstractC1924tI = cVar.i();
            if (abstractC1924tI instanceof C1917l) {
                this.f36543d = C1917l.s(abstractC1924tI).u();
                return;
            }
            p274wd.a aVarH = p274wd.a.h(abstractC1924tI);
            this.f36543d = aVarH.i();
            this.publicKey = aVarH.j();
        }
        C1922q c1922qV = C1922q.v(abstractC1924t);
        i iVarR = G2.a.r(c1922qV);
        if (iVarR == null) {
            throw new IllegalStateException();
        }
        String strP = G2.a.p(c1922qV);
        h hVar2 = iVarR.f750b;
        org.bouncycastle.util.d.b(iVarR.f753f);
        eCParameterSpec = new Pd.c(strP, d.b(hVar2), d.e(iVarR.c.h()), iVarR.f751d, iVarR.f752e);
        this.ecSpec = eCParameterSpec;
        abstractC1924tI = cVar.i();
        if (abstractC1924tI instanceof C1917l) {
            this.f36543d = C1917l.s(abstractC1924tI).u();
            return;
        }
        p274wd.a aVarH2 = p274wd.a.h(abstractC1924tI);
        this.f36543d = aVarH2.i();
        this.publicKey = aVarH2.j();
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
        return eCParameterSpec != null ? d.f(eCParameterSpec) : ((org.bouncycastle.jce.provider.a) BouncyCastleProvider.CONFIGURATION).a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECGOST3410PrivateKey)) {
            return false;
        }
        BCECGOST3410PrivateKey bCECGOST3410PrivateKey = (BCECGOST3410PrivateKey) obj;
        return getD().equals(bCECGOST3410PrivateKey.getD()) && engineGetSpec().equals(bCECGOST3410PrivateKey.engineGetSpec());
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
        return this.f36543d;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        Cd.g gVar;
        int iT;
        try {
            if (this.gostParams != null) {
                byte[] bArr = new byte[32];
                extractBytes(bArr, 0, getS());
                return new c(new Bd.a(p178nd.a.f36184b, this.gostParams), new Y(bArr), null, null).g();
            }
            ECParameterSpec eCParameterSpec = this.ecSpec;
            if (eCParameterSpec instanceof Pd.c) {
                C1922q c1922qS = G2.a.s(((Pd.c) eCParameterSpec).f4114a);
                if (c1922qS == null) {
                    c1922qS = new C1922q(((Pd.c) this.ecSpec).f4114a);
                }
                gVar = new Cd.g(c1922qS);
                iT = G2.a.t(BouncyCastleProvider.CONFIGURATION, this.ecSpec.getOrder(), getS());
            } else if (eCParameterSpec == null) {
                gVar = new Cd.g();
                iT = G2.a.t(BouncyCastleProvider.CONFIGURATION, null, getS());
            } else {
                h hVarA = d.a(eCParameterSpec.getCurve());
                gVar = new Cd.g(new i(hVarA, new k(d.c(hVarA, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
                iT = G2.a.t(BouncyCastleProvider.CONFIGURATION, this.ecSpec.getOrder(), getS());
            }
            return new c(new Bd.a(p178nd.a.f36184b, gVar.f745a), (this.publicKey != null ? new p274wd.a(iT, getS(), this.publicKey, gVar) : new p274wd.a(iT, getS(), null, gVar)).f38268a, null, null).g();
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
        return d.f(eCParameterSpec);
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return this.ecSpec;
    }

    @Override // java.security.interfaces.ECPrivateKey
    public BigInteger getS() {
        return this.f36543d;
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
        return G2.a.I(this.algorithm, this.f36543d, engineGetSpec());
    }

    public BCECGOST3410PrivateKey(Pd.e eVar) {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new e();
        throw null;
    }

    public BCECGOST3410PrivateKey(String str, o oVar) {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new e();
        this.algorithm = str;
        throw null;
    }

    public BCECGOST3410PrivateKey(String str, o oVar, BCECGOST3410PublicKey bCECGOST3410PublicKey, Pd.d dVar) {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new e();
        this.algorithm = str;
        throw null;
    }

    public BCECGOST3410PrivateKey(String str, o oVar, BCECGOST3410PublicKey bCECGOST3410PublicKey, ECParameterSpec eCParameterSpec) {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new e();
        this.algorithm = str;
        throw null;
    }

    public BCECGOST3410PrivateKey(ECPrivateKey eCPrivateKey) {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new e();
        this.f36543d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public BCECGOST3410PrivateKey(ECPrivateKeySpec eCPrivateKeySpec) {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new e();
        this.f36543d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    public BCECGOST3410PrivateKey(BCECGOST3410PrivateKey bCECGOST3410PrivateKey) {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new e();
        this.f36543d = bCECGOST3410PrivateKey.f36543d;
        this.ecSpec = bCECGOST3410PrivateKey.ecSpec;
        this.withCompression = bCECGOST3410PrivateKey.withCompression;
        this.attrCarrier = bCECGOST3410PrivateKey.attrCarrier;
        this.publicKey = bCECGOST3410PrivateKey.publicKey;
        this.gostParams = bCECGOST3410PrivateKey.gostParams;
    }

    public BCECGOST3410PrivateKey(c cVar) throws IOException {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new e();
        populateFromPrivKeyInfo(cVar);
    }
}
