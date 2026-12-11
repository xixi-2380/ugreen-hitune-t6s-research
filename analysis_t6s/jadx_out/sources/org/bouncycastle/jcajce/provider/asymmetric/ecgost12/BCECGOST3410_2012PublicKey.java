package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import Bd.g;
import Cd.i;
import Cd.k;
import Id.m;
import Id.p;
import Pd.b;
import Pd.c;
import Pd.f;
import Qd.h;
import Qd.q;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import org.bouncycastle.jcajce.provider.asymmetric.util.d;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p130jd.AbstractC1924t;
import p130jd.C1913h;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.P;
import p130jd.Y;
import p130jd.b0;
import p130jd.r;
import p178nd.e;

/* JADX INFO: loaded from: classes5.dex */
public class BCECGOST3410_2012PublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey {
    static final long serialVersionUID = 7026240464295649314L;
    private String algorithm;
    private transient p ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private transient e gostParams;
    private boolean withCompression;

    public BCECGOST3410_2012PublicKey(g gVar) {
        this.algorithm = "ECGOST3410-2012";
        populateFromPubKeyInfo(gVar);
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, m mVar) {
        return new ECParameterSpec(ellipticCurve, d.e(mVar.f2816h), mVar.f2817i, mVar.j.intValue());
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

    private void populateFromPubKeyInfo(g gVar) {
        C1922q c1922q = gVar.f500a.f490a;
        P p3 = gVar.f501b;
        this.algorithm = "ECGOST3410-2012";
        try {
            byte[] bArr = ((r) AbstractC1924t.p(p3.t())).f33694a;
            int i3 = c1922q.o(p267vd.a.f37996d) ? 64 : 32;
            int i10 = i3 * 2;
            byte[] bArr2 = new byte[i10 + 1];
            bArr2[0] = 4;
            for (int i11 = 1; i11 <= i3; i11++) {
                bArr2[i11] = bArr[i3 - i11];
                bArr2[i11 + i3] = bArr[i10 - i11];
            }
            e eVarH = e.h(gVar.f500a.f491b);
            this.gostParams = eVarH;
            b bVarW = R5.a.w(p178nd.b.c(eVarH.f36197a));
            h hVar = bVarW.f4115a;
            EllipticCurve ellipticCurveB = d.b(hVar);
            this.ecPublicKey = new p(hVar.e(bArr2), G2.a.q(null, bVarW));
            this.ecSpec = new c(p178nd.b.c(this.gostParams.f36197a), ellipticCurveB, d.e(bVarW.c), bVarW.f4117d, bVarW.f4118e);
        } catch (IOException unused) {
            throw new IllegalArgumentException("error recovering public key");
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        populateFromPubKeyInfo(g.h(AbstractC1924t.p((byte[]) objectInputStream.readObject())));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public p engineGetKeyParameters() {
        return this.ecPublicKey;
    }

    public Pd.d engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? d.f(eCParameterSpec) : ((org.bouncycastle.jce.provider.a) BouncyCastleProvider.CONFIGURATION).a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECGOST3410_2012PublicKey)) {
            return false;
        }
        BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey = (BCECGOST3410_2012PublicKey) obj;
        return this.ecPublicKey.c.d(bCECGOST3410_2012PublicKey.ecPublicKey.c) && engineGetSpec().equals(bCECGOST3410_2012PublicKey.engineGetSpec());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        C1922q c1922q;
        int i3;
        q qVar = this.ecPublicKey.c;
        qVar.b();
        BigInteger bigIntegerW = qVar.f4354b.w();
        BigInteger bigIntegerW2 = this.ecPublicKey.c.e().w();
        boolean z10 = bigIntegerW.bitLength() > 256;
        InterfaceC1912g gostParams = getGostParams();
        if (gostParams == null) {
            ECParameterSpec eCParameterSpec = this.ecSpec;
            if (eCParameterSpec instanceof c) {
                c cVar = (c) eCParameterSpec;
                gostParams = z10 ? new e(p178nd.b.d(cVar.f4114a), p267vd.a.f37995b) : new e(p178nd.b.d(cVar.f4114a), p267vd.a.f37994a);
            } else {
                h hVarA = d.a(eCParameterSpec.getCurve());
                gostParams = new Cd.g(new i(hVarA, new k(d.c(hVarA, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            }
        }
        int i10 = 64;
        if (z10) {
            c1922q = p267vd.a.f37996d;
            i3 = 64;
            i10 = 128;
        } else {
            c1922q = p267vd.a.c;
            i3 = 32;
        }
        byte[] bArr = new byte[i10];
        int i11 = i10 / 2;
        extractBytes(bArr, i11, 0, bigIntegerW);
        extractBytes(bArr, i11, i3, bigIntegerW2);
        try {
            Bd.a aVar = new Bd.a(c1922q, gostParams);
            P p3 = new P(new Y(bArr).e().g(), 0);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C1913h c1913h = new C1913h(2);
            c1913h.a(aVar);
            c1913h.a(p3);
            b0 b0Var = new b0(c1913h, 0);
            b0Var.f33656d = -1;
            b0Var.k(byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException | Exception unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public e getGostParams() {
        if (this.gostParams == null && (this.ecSpec instanceof c)) {
            q qVar = this.ecPublicKey.c;
            qVar.b();
            this.gostParams = qVar.f4354b.w().bitLength() > 256 ? new e(p178nd.b.d(((c) this.ecSpec).f4114a), p267vd.a.f37995b) : new e(p178nd.b.d(((c) this.ecSpec).f4114a), p267vd.a.f37994a);
        }
        return this.gostParams;
    }

    @Override // org.bouncycastle.jce.interfaces.ECPublicKey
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

    @Override // org.bouncycastle.jce.interfaces.ECPublicKey
    public q getQ() {
        return this.ecSpec == null ? this.ecPublicKey.c.o().c() : this.ecPublicKey.c;
    }

    @Override // java.security.interfaces.ECPublicKey
    public ECPoint getW() {
        return d.e(this.ecPublicKey.c);
    }

    public int hashCode() {
        return this.ecPublicKey.c.hashCode() ^ engineGetSpec().hashCode();
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        return G2.a.M(this.algorithm, this.ecPublicKey.c, engineGetSpec());
    }

    public BCECGOST3410_2012PublicKey(f fVar, Ld.a aVar) {
        this.algorithm = "ECGOST3410-2012";
        throw null;
    }

    public BCECGOST3410_2012PublicKey(String str, p pVar) {
        this.algorithm = str;
        this.ecPublicKey = pVar;
        this.ecSpec = null;
    }

    public BCECGOST3410_2012PublicKey(String str, p pVar, Pd.d dVar) {
        ECParameterSpec eCParameterSpecG;
        this.algorithm = "ECGOST3410-2012";
        m mVar = (m) pVar.f2806b;
        this.algorithm = str;
        this.ecPublicKey = pVar;
        if (dVar == null) {
            h hVar = mVar.f2814f;
            org.bouncycastle.util.d.b(mVar.f2815g);
            eCParameterSpecG = createSpec(d.b(hVar), mVar);
        } else {
            eCParameterSpecG = d.g(d.b(dVar.f4115a), dVar);
        }
        this.ecSpec = eCParameterSpecG;
    }

    public BCECGOST3410_2012PublicKey(String str, p pVar, ECParameterSpec eCParameterSpec) {
        this.algorithm = "ECGOST3410-2012";
        m mVar = (m) pVar.f2806b;
        this.algorithm = str;
        this.ecPublicKey = pVar;
        if (eCParameterSpec != null) {
            this.ecSpec = eCParameterSpec;
            return;
        }
        h hVar = mVar.f2814f;
        org.bouncycastle.util.d.b(mVar.f2815g);
        this.ecSpec = createSpec(d.b(hVar), mVar);
    }

    public BCECGOST3410_2012PublicKey(ECPublicKey eCPublicKey) {
        this.algorithm = "ECGOST3410-2012";
        this.algorithm = eCPublicKey.getAlgorithm();
        ECParameterSpec params = eCPublicKey.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new p(d.d(params, eCPublicKey.getW()), d.j(null, eCPublicKey.getParams()));
    }

    public BCECGOST3410_2012PublicKey(ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = "ECGOST3410-2012";
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new p(d.d(params, eCPublicKeySpec.getW()), d.j(null, eCPublicKeySpec.getParams()));
    }

    public BCECGOST3410_2012PublicKey(BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey) {
        this.algorithm = "ECGOST3410-2012";
        this.ecPublicKey = bCECGOST3410_2012PublicKey.ecPublicKey;
        this.ecSpec = bCECGOST3410_2012PublicKey.ecSpec;
        this.withCompression = bCECGOST3410_2012PublicKey.withCompression;
        this.gostParams = bCECGOST3410_2012PublicKey.gostParams;
    }
}
