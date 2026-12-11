package org.bouncycastle.jce.provider;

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
import p130jd.AbstractC1918m;
import p130jd.AbstractC1924t;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.P;
import p130jd.Y;
import p130jd.r;
import p178nd.e;

/* JADX INFO: loaded from: classes5.dex */
public class JCEECPublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey {
    private String algorithm;
    private ECParameterSpec ecSpec;
    private e gostParams;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private q f36568q;
    private boolean withCompression;

    public JCEECPublicKey(g gVar) {
        this.algorithm = "EC";
        populateFromPubKeyInfo(gVar);
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, m mVar) {
        return new ECParameterSpec(ellipticCurve, d.e(mVar.f2816h), mVar.f2817i, mVar.j.intValue());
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

    private void populateFromPubKeyInfo(g gVar) {
        h hVar;
        byte b10;
        Bd.a aVar = gVar.f500a;
        P p3 = gVar.f501b;
        C1922q c1922q = aVar.f490a;
        InterfaceC1912g interfaceC1912g = aVar.f491b;
        if (c1922q.o(p178nd.a.f36184b)) {
            this.algorithm = "ECGOST3410";
            try {
                byte[] bArr = ((r) AbstractC1924t.p(p3.t())).f33694a;
                byte[] bArr2 = new byte[65];
                bArr2[0] = 4;
                for (int i3 = 1; i3 <= 32; i3++) {
                    bArr2[i3] = bArr[32 - i3];
                    bArr2[i3 + 32] = bArr[64 - i3];
                }
                e eVarH = e.h(interfaceC1912g);
                this.gostParams = eVarH;
                b bVarW = R5.a.w(p178nd.b.c(eVarH.f36197a));
                h hVar2 = bVarW.f4115a;
                EllipticCurve ellipticCurveB = d.b(hVar2);
                this.f36568q = hVar2.e(bArr2);
                this.ecSpec = new c(p178nd.b.c(this.gostParams.f36197a), ellipticCurveB, d.e(bVarW.c), bVarW.f4117d, bVarW.f4118e);
                return;
            } catch (IOException unused) {
                throw new IllegalArgumentException("error recovering public key");
            }
        }
        AbstractC1924t abstractC1924t = Cd.g.h(interfaceC1912g).f745a;
        if (abstractC1924t instanceof C1922q) {
            C1922q c1922q2 = (C1922q) abstractC1924t;
            i iVarR = G2.a.r(c1922q2);
            hVar = iVarR.f750b;
            org.bouncycastle.util.d.b(iVarR.f753f);
            this.ecSpec = new c(G2.a.p(c1922q2), d.b(hVar), d.e(iVarR.c.h()), iVarR.f751d, iVarR.f752e);
        } else if (abstractC1924t instanceof AbstractC1918m) {
            this.ecSpec = null;
            hVar = ((a) BouncyCastleProvider.CONFIGURATION).a().f4115a;
        } else {
            i iVarH = i.h(abstractC1924t);
            hVar = iVarH.f750b;
            org.bouncycastle.util.d.b(iVarH.f753f);
            this.ecSpec = new ECParameterSpec(d.b(hVar), d.e(iVarH.c.h()), iVarH.f751d, iVarH.f752e.intValue());
        }
        byte[] bArrT = p3.t();
        r y6 = new Y(bArrT);
        if (bArrT[0] == 4 && bArrT[1] == bArrT.length - 2 && (((b10 = bArrT[2]) == 2 || b10 == 3) && (hVar.i() + 7) / 8 >= bArrT.length - 3)) {
            try {
                y6 = (r) AbstractC1924t.p(bArrT);
            } catch (IOException unused2) {
                throw new IllegalArgumentException("error recovering public key");
            }
        }
        byte[] bArrB = org.bouncycastle.util.d.b(y6.f33694a);
        new Y(bArrB);
        this.f36568q = hVar.e(bArrB).o();
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        populateFromPubKeyInfo(g.h(AbstractC1924t.p((byte[]) objectInputStream.readObject())));
        this.algorithm = (String) objectInputStream.readObject();
        this.withCompression = objectInputStream.readBoolean();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getEncoded());
        objectOutputStream.writeObject(this.algorithm);
        objectOutputStream.writeBoolean(this.withCompression);
    }

    public q engineGetQ() {
        return this.f36568q;
    }

    public Pd.d engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? d.f(eCParameterSpec) : ((a) BouncyCastleProvider.CONFIGURATION).a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JCEECPublicKey)) {
            return false;
        }
        JCEECPublicKey jCEECPublicKey = (JCEECPublicKey) obj;
        return engineGetQ().d(jCEECPublicKey.engineGetQ()) && engineGetSpec().equals(jCEECPublicKey.engineGetSpec());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        Cd.g gVar;
        g gVar2;
        if (this.algorithm.equals("ECGOST3410")) {
            InterfaceC1912g gVar3 = this.gostParams;
            if (gVar3 == null) {
                ECParameterSpec eCParameterSpec = this.ecSpec;
                if (eCParameterSpec instanceof c) {
                    gVar3 = new e(p178nd.b.d(((c) eCParameterSpec).f4114a), p178nd.a.c);
                } else {
                    h hVarA = d.a(eCParameterSpec.getCurve());
                    gVar3 = new Cd.g(new i(hVarA, new k(d.c(hVarA, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
                }
            }
            q qVar = this.f36568q;
            qVar.b();
            BigInteger bigIntegerW = qVar.f4354b.w();
            BigInteger bigIntegerW2 = this.f36568q.e().w();
            byte[] bArr = new byte[64];
            extractBytes(bArr, 0, bigIntegerW);
            extractBytes(bArr, 32, bigIntegerW2);
            try {
                gVar2 = new g(new Bd.a(p178nd.a.f36184b, gVar3), new Y(bArr));
            } catch (IOException unused) {
                return null;
            }
        } else {
            ECParameterSpec eCParameterSpec2 = this.ecSpec;
            if (eCParameterSpec2 instanceof c) {
                C1922q c1922qS = G2.a.s(((c) eCParameterSpec2).f4114a);
                if (c1922qS == null) {
                    c1922qS = new C1922q(((c) this.ecSpec).f4114a);
                }
                gVar = new Cd.g(c1922qS);
            } else if (eCParameterSpec2 == null) {
                gVar = new Cd.g();
            } else {
                h hVarA2 = d.a(eCParameterSpec2.getCurve());
                gVar = new Cd.g(new i(hVarA2, new k(d.c(hVarA2, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            }
            gVar2 = new g(new Bd.a(Cd.m.f759A0, gVar), getQ().h(this.withCompression));
        }
        try {
            return gVar2.g();
        } catch (Exception unused2) {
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
        return d.f(eCParameterSpec);
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return this.ecSpec;
    }

    @Override // org.bouncycastle.jce.interfaces.ECPublicKey
    public q getQ() {
        return this.ecSpec == null ? this.f36568q.o().c() : this.f36568q;
    }

    @Override // java.security.interfaces.ECPublicKey
    public ECPoint getW() {
        return d.e(this.f36568q);
    }

    public int hashCode() {
        return engineGetQ().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("EC Public Key");
        String str = org.bouncycastle.util.h.f36694a;
        stringBuffer.append(str);
        stringBuffer.append("            X: ");
        q qVar = this.f36568q;
        qVar.b();
        stringBuffer.append(qVar.f4354b.w().toString(16));
        stringBuffer.append(str);
        stringBuffer.append("            Y: ");
        stringBuffer.append(this.f36568q.e().w().toString(16));
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public JCEECPublicKey(String str, p pVar) {
        this.algorithm = str;
        this.f36568q = pVar.c;
        this.ecSpec = null;
    }

    public JCEECPublicKey(String str, p pVar, Pd.d dVar) {
        ECParameterSpec eCParameterSpecG;
        this.algorithm = "EC";
        m mVar = (m) pVar.f2806b;
        this.algorithm = str;
        this.f36568q = pVar.c;
        if (dVar == null) {
            h hVar = mVar.f2814f;
            org.bouncycastle.util.d.b(mVar.f2815g);
            eCParameterSpecG = createSpec(d.b(hVar), mVar);
        } else {
            eCParameterSpecG = d.g(d.b(dVar.f4115a), dVar);
        }
        this.ecSpec = eCParameterSpecG;
    }

    public JCEECPublicKey(String str, p pVar, ECParameterSpec eCParameterSpec) {
        this.algorithm = "EC";
        m mVar = (m) pVar.f2806b;
        this.algorithm = str;
        this.f36568q = pVar.c;
        if (eCParameterSpec != null) {
            this.ecSpec = eCParameterSpec;
            return;
        }
        h hVar = mVar.f2814f;
        org.bouncycastle.util.d.b(mVar.f2815g);
        this.ecSpec = createSpec(d.b(hVar), mVar);
    }

    public JCEECPublicKey(String str, f fVar) {
        this.algorithm = str;
        throw null;
    }

    public JCEECPublicKey(String str, ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = str;
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.f36568q = d.d(params, eCPublicKeySpec.getW());
    }

    public JCEECPublicKey(String str, JCEECPublicKey jCEECPublicKey) {
        this.algorithm = str;
        this.f36568q = jCEECPublicKey.f36568q;
        this.ecSpec = jCEECPublicKey.ecSpec;
        this.withCompression = jCEECPublicKey.withCompression;
        this.gostParams = jCEECPublicKey.gostParams;
    }

    public JCEECPublicKey(ECPublicKey eCPublicKey) {
        this.algorithm = "EC";
        this.algorithm = eCPublicKey.getAlgorithm();
        ECParameterSpec params = eCPublicKey.getParams();
        this.ecSpec = params;
        this.f36568q = d.d(params, eCPublicKey.getW());
    }
}
