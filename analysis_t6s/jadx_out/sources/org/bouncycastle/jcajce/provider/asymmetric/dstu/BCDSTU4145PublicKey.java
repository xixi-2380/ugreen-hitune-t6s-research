package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import Bd.a;
import Bd.g;
import Cd.i;
import Cd.k;
import Id.m;
import Id.p;
import Pd.b;
import Qd.f;
import Qd.h;
import Qd.q;
import Qd.x;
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
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.P;
import p130jd.Y;
import p130jd.b0;
import p130jd.r;
import yd.c;
import yd.d;
import yd.e;

/* JADX INFO: loaded from: classes5.dex */
public class BCDSTU4145PublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey {
    static final long serialVersionUID = 7026240464295649314L;
    private String algorithm;
    private transient d dstuParams;
    private transient p ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private boolean withCompression;

    public BCDSTU4145PublicKey(g gVar) {
        this.algorithm = "DSTU4145";
        populateFromPubKeyInfo(gVar);
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, m mVar) {
        return new ECParameterSpec(ellipticCurve, org.bouncycastle.jcajce.provider.asymmetric.util.d.e(mVar.f2816h), mVar.f2817i, mVar.j.intValue());
    }

    private void populateFromPubKeyInfo(g gVar) {
        Pd.d dVar;
        i iVarH;
        P p3 = gVar.f501b;
        a aVar = gVar.f500a;
        this.algorithm = "DSTU4145";
        try {
            byte[] bArr = ((r) AbstractC1924t.p(p3.t())).f33694a;
            C1922q c1922q = aVar.f490a;
            C1922q c1922q2 = aVar.f490a;
            C1922q c1922q3 = e.f39424a;
            if (c1922q.o(c1922q3)) {
                reverseBytes(bArr);
            }
            AbstractC1927w abstractC1927wU = AbstractC1927w.u(aVar.f491b);
            if (abstractC1927wU.v(0) instanceof C1917l) {
                iVarH = i.h(abstractC1927wU);
                dVar = new Pd.d(iVarH.f750b, iVarH.c.h(), iVarH.f751d, iVarH.f752e, org.bouncycastle.util.d.b(iVarH.f753f));
            } else {
                d dVarH = d.h(abstractC1927wU);
                this.dstuParams = dVarH;
                C1922q c1922q4 = dVarH.f39422a;
                if (c1922q4 != null) {
                    m mVarA = c.a(c1922q4);
                    dVar = new b(c1922q4.f33691a, mVarA.f2814f, mVarA.f2816h, mVarA.f2817i, mVarA.j, org.bouncycastle.util.d.b(mVarA.f2815g));
                } else {
                    yd.b bVar = dVarH.f39423b;
                    byte[] bArrB = org.bouncycastle.util.d.b(bVar.f39416d.f33694a);
                    if (c1922q2.o(c1922q3)) {
                        reverseBytes(bArrB);
                    }
                    yd.a aVar2 = bVar.f39415b;
                    f fVar = new f(aVar2.f39411a, aVar2.f39412b, aVar2.c, aVar2.f39413d, bVar.c.u(), new BigInteger(1, bArrB));
                    byte[] bArrB2 = org.bouncycastle.util.d.b(bVar.f39418f.f33694a);
                    if (c1922q2.o(c1922q3)) {
                        reverseBytes(bArrB2);
                    }
                    dVar = new Pd.d(fVar, p095h3.d.r(fVar, bArrB2), bVar.f39417e.u());
                }
                iVarH = null;
            }
            h hVar = dVar.f4115a;
            EllipticCurve ellipticCurveB = org.bouncycastle.jcajce.provider.asymmetric.util.d.b(hVar);
            if (this.dstuParams != null) {
                ECPoint eCPointE = org.bouncycastle.jcajce.provider.asymmetric.util.d.e(dVar.c);
                C1922q c1922q5 = this.dstuParams.f39422a;
                if (c1922q5 != null) {
                    this.ecSpec = new Pd.c(c1922q5.f33691a, ellipticCurveB, eCPointE, dVar.f4117d, dVar.f4118e);
                } else {
                    this.ecSpec = new ECParameterSpec(ellipticCurveB, eCPointE, dVar.f4117d, dVar.f4118e.intValue());
                }
            } else {
                this.ecSpec = new ECParameterSpec(org.bouncycastle.jcajce.provider.asymmetric.util.d.b(iVarH.f750b), org.bouncycastle.jcajce.provider.asymmetric.util.d.e(iVarH.c.h()), iVarH.f751d, iVarH.f752e.intValue());
            }
            this.ecPublicKey = new p(p095h3.d.r(hVar, bArr), org.bouncycastle.jcajce.provider.asymmetric.util.d.j(null, this.ecSpec));
        } catch (IOException unused) {
            throw new IllegalArgumentException("error recovering public key");
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        populateFromPubKeyInfo(g.h(AbstractC1924t.p((byte[]) objectInputStream.readObject())));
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

    public p engineGetKeyParameters() {
        return this.ecPublicKey;
    }

    public Pd.d engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? org.bouncycastle.jcajce.provider.asymmetric.util.d.f(eCParameterSpec) : ((org.bouncycastle.jce.provider.a) BouncyCastleProvider.CONFIGURATION).a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCDSTU4145PublicKey)) {
            return false;
        }
        BCDSTU4145PublicKey bCDSTU4145PublicKey = (BCDSTU4145PublicKey) obj;
        return this.ecPublicKey.c.d(bCDSTU4145PublicKey.ecPublicKey.c) && engineGetSpec().equals(bCDSTU4145PublicKey.engineGetSpec());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        InterfaceC1912g gVar = this.dstuParams;
        if (gVar == null) {
            ECParameterSpec eCParameterSpec = this.ecSpec;
            if (eCParameterSpec instanceof Pd.c) {
                gVar = new d(new C1922q(((Pd.c) this.ecSpec).f4114a));
            } else {
                h hVarA = org.bouncycastle.jcajce.provider.asymmetric.util.d.a(eCParameterSpec.getCurve());
                gVar = new Cd.g(new i(hVarA, new k(org.bouncycastle.jcajce.provider.asymmetric.util.d.c(hVarA, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            }
        }
        q qVarO = this.ecPublicKey.c.o();
        qVarO.b();
        x xVar = qVarO.f4354b;
        byte[] bArrF = xVar.f();
        if (!xVar.k()) {
            if (p095h3.d.W(qVarO.e().e(xVar)).j()) {
                int length = bArrF.length - 1;
                bArrF[length] = (byte) (bArrF[length] | 1);
            } else {
                int length2 = bArrF.length - 1;
                bArrF[length2] = (byte) (bArrF[length2] & 254);
            }
        }
        try {
            a aVar = new a(e.f39425b, gVar);
            P p3 = new P(new Y(bArrF).e().g(), 0);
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

    @Override // org.bouncycastle.jce.interfaces.ECPublicKey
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

    @Override // org.bouncycastle.jce.interfaces.ECPublicKey
    public q getQ() {
        q qVar = this.ecPublicKey.c;
        return this.ecSpec == null ? qVar.o().c() : qVar;
    }

    public byte[] getSbox() {
        d dVar = this.dstuParams;
        return dVar != null ? org.bouncycastle.util.d.b(dVar.c) : org.bouncycastle.util.d.b(d.f39421d);
    }

    @Override // java.security.interfaces.ECPublicKey
    public ECPoint getW() {
        return org.bouncycastle.jcajce.provider.asymmetric.util.d.e(this.ecPublicKey.c);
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

    public BCDSTU4145PublicKey(Pd.f fVar, Ld.a aVar) {
        this.algorithm = "DSTU4145";
        throw null;
    }

    public BCDSTU4145PublicKey(String str, p pVar) {
        this.algorithm = str;
        this.ecPublicKey = pVar;
        this.ecSpec = null;
    }

    public BCDSTU4145PublicKey(String str, p pVar, Pd.d dVar) {
        ECParameterSpec eCParameterSpecG;
        this.algorithm = "DSTU4145";
        m mVar = (m) pVar.f2806b;
        this.algorithm = str;
        if (dVar == null) {
            h hVar = mVar.f2814f;
            org.bouncycastle.util.d.b(mVar.f2815g);
            eCParameterSpecG = createSpec(org.bouncycastle.jcajce.provider.asymmetric.util.d.b(hVar), mVar);
        } else {
            eCParameterSpecG = org.bouncycastle.jcajce.provider.asymmetric.util.d.g(org.bouncycastle.jcajce.provider.asymmetric.util.d.b(dVar.f4115a), dVar);
        }
        this.ecSpec = eCParameterSpecG;
        this.ecPublicKey = pVar;
    }

    public BCDSTU4145PublicKey(String str, p pVar, ECParameterSpec eCParameterSpec) {
        this.algorithm = "DSTU4145";
        m mVar = (m) pVar.f2806b;
        this.algorithm = str;
        this.ecPublicKey = pVar;
        if (eCParameterSpec != null) {
            this.ecSpec = eCParameterSpec;
            return;
        }
        h hVar = mVar.f2814f;
        org.bouncycastle.util.d.b(mVar.f2815g);
        this.ecSpec = createSpec(org.bouncycastle.jcajce.provider.asymmetric.util.d.b(hVar), mVar);
    }

    public BCDSTU4145PublicKey(ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = "DSTU4145";
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new p(org.bouncycastle.jcajce.provider.asymmetric.util.d.d(params, eCPublicKeySpec.getW()), org.bouncycastle.jcajce.provider.asymmetric.util.d.j(null, this.ecSpec));
    }

    public BCDSTU4145PublicKey(BCDSTU4145PublicKey bCDSTU4145PublicKey) {
        this.algorithm = "DSTU4145";
        this.ecPublicKey = bCDSTU4145PublicKey.ecPublicKey;
        this.ecSpec = bCDSTU4145PublicKey.ecSpec;
        this.withCompression = bCDSTU4145PublicKey.withCompression;
        this.dstuParams = bCDSTU4145PublicKey.dstuParams;
    }
}
