package org.bouncycastle.jcajce.provider.asymmetric.ec;

import Bd.g;
import Cd.i;
import Id.m;
import Id.n;
import Id.p;
import Qd.h;
import Qd.q;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.util.Collections;
import org.bouncycastle.jcajce.provider.asymmetric.util.d;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.f;
import p130jd.AbstractC1918m;
import p130jd.AbstractC1924t;
import p130jd.C1913h;
import p130jd.C1922q;
import p130jd.P;
import p130jd.Y;
import p130jd.b0;
import p130jd.r;

/* JADX INFO: loaded from: classes5.dex */
public class BCECPublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey {
    static final long serialVersionUID = 2422789860422731812L;
    private String algorithm;
    private transient Ld.a configuration;
    private transient p ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private boolean withCompression;

    public BCECPublicKey(String str, g gVar, Ld.a aVar) {
        this.algorithm = str;
        this.configuration = aVar;
        populateFromPubKeyInfo(gVar);
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, m mVar) {
        return new ECParameterSpec(ellipticCurve, d.e(mVar.f2816h), mVar.f2817i, mVar.j.intValue());
    }

    private void populateFromPubKeyInfo(g gVar) {
        m mVar;
        m nVar;
        byte b10;
        Cd.g gVarH = Cd.g.h(gVar.f500a.f491b);
        h hVarI = d.i(this.configuration, gVarH);
        this.ecSpec = d.h(gVarH, hVarI);
        byte[] bArrT = gVar.f501b.t();
        r y6 = new Y(bArrT);
        if (bArrT[0] == 4 && bArrT[1] == bArrT.length - 2 && (((b10 = bArrT[2]) == 2 || b10 == 3) && (hVarI.i() + 7) / 8 >= bArrT.length - 3)) {
            try {
                y6 = (r) AbstractC1924t.p(bArrT);
            } catch (IOException unused) {
                throw new IllegalArgumentException("error recovering public key");
            }
        }
        byte[] bArrB = org.bouncycastle.util.d.b(y6.f33694a);
        new Y(bArrB);
        q qVarO = hVarI.e(bArrB).o();
        Ld.a aVar = this.configuration;
        AbstractC1924t abstractC1924t = gVarH.f745a;
        if (abstractC1924t instanceof C1922q) {
            C1922q c1922qV = C1922q.v(abstractC1924t);
            i iVarR = G2.a.r(c1922qV);
            if (iVarR == null) {
                iVarR = (i) Collections.unmodifiableMap(((org.bouncycastle.jce.provider.a) aVar).f36579f).get(c1922qV);
            }
            nVar = new n(iVarR.f750b, iVarR.c.h(), iVarR.f751d, iVarR.f752e, org.bouncycastle.util.d.b(iVarR.f753f));
        } else {
            if (abstractC1924t instanceof AbstractC1918m) {
                Pd.d dVarA = ((org.bouncycastle.jce.provider.a) aVar).a();
                mVar = new m(dVarA.f4115a, dVarA.c, dVarA.f4117d, dVarA.f4118e, dVarA.f4116b);
            } else {
                i iVarH = i.h(abstractC1924t);
                mVar = new m(iVarH.f750b, iVarH.c.h(), iVarH.f751d, iVarH.f752e, org.bouncycastle.util.d.b(iVarH.f753f));
            }
            nVar = mVar;
        }
        this.ecPublicKey = new p(qVarO, nVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        byte[] bArr = (byte[]) objectInputStream.readObject();
        this.configuration = BouncyCastleProvider.CONFIGURATION;
        populateFromPubKeyInfo(g.h(AbstractC1924t.p(bArr)));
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
        return eCParameterSpec != null ? d.f(eCParameterSpec) : ((org.bouncycastle.jce.provider.a) this.configuration).a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECPublicKey)) {
            return false;
        }
        BCECPublicKey bCECPublicKey = (BCECPublicKey) obj;
        return this.ecPublicKey.c.d(bCECPublicKey.ecPublicKey.c) && engineGetSpec().equals(bCECPublicKey.engineGetSpec());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        boolean z10 = this.withCompression || f.b("org.bouncycastle.ec.enable_pc");
        Bd.a aVar = new Bd.a(Cd.m.f759A0, ve.a.B(this.ecSpec, z10));
        try {
            P p3 = new P(this.ecPublicKey.c.h(z10), 0);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C1913h c1913h = new C1913h(2);
            c1913h.a(aVar);
            c1913h.a(p3);
            b0 b0Var = new b0(c1913h, 0);
            b0Var.f33656d = -1;
            b0Var.k(byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception unused) {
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
        q qVar = this.ecPublicKey.c;
        return this.ecSpec == null ? qVar.o().c() : qVar;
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
        return G2.a.M("EC", this.ecPublicKey.c, engineGetSpec());
    }

    public BCECPublicKey(String str, p pVar, Ld.a aVar) {
        this.algorithm = str;
        this.ecPublicKey = pVar;
        this.ecSpec = null;
        this.configuration = aVar;
    }

    public BCECPublicKey(String str, p pVar, Pd.d dVar, Ld.a aVar) {
        ECParameterSpec eCParameterSpecG;
        this.algorithm = "EC";
        m mVar = (m) pVar.f2806b;
        this.algorithm = str;
        if (dVar == null) {
            h hVar = mVar.f2814f;
            org.bouncycastle.util.d.b(mVar.f2815g);
            eCParameterSpecG = createSpec(d.b(hVar), mVar);
        } else {
            eCParameterSpecG = d.g(d.b(dVar.f4115a), dVar);
        }
        this.ecSpec = eCParameterSpecG;
        this.ecPublicKey = pVar;
        this.configuration = aVar;
    }

    public BCECPublicKey(String str, p pVar, ECParameterSpec eCParameterSpec, Ld.a aVar) {
        this.algorithm = "EC";
        m mVar = (m) pVar.f2806b;
        this.algorithm = str;
        this.ecPublicKey = pVar;
        if (eCParameterSpec == null) {
            h hVar = mVar.f2814f;
            org.bouncycastle.util.d.b(mVar.f2815g);
            this.ecSpec = createSpec(d.b(hVar), mVar);
        } else {
            this.ecSpec = eCParameterSpec;
        }
        this.configuration = aVar;
    }

    public BCECPublicKey(String str, Pd.f fVar, Ld.a aVar) {
        this.algorithm = str;
        throw null;
    }

    public BCECPublicKey(String str, ECPublicKeySpec eCPublicKeySpec, Ld.a aVar) {
        this.algorithm = str;
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new p(d.d(params, eCPublicKeySpec.getW()), d.j(aVar, eCPublicKeySpec.getParams()));
        this.configuration = aVar;
    }

    public BCECPublicKey(String str, BCECPublicKey bCECPublicKey) {
        this.algorithm = str;
        this.ecPublicKey = bCECPublicKey.ecPublicKey;
        this.ecSpec = bCECPublicKey.ecSpec;
        this.withCompression = bCECPublicKey.withCompression;
        this.configuration = bCECPublicKey.configuration;
    }

    public BCECPublicKey(ECPublicKey eCPublicKey, Ld.a aVar) {
        this.algorithm = "EC";
        this.algorithm = eCPublicKey.getAlgorithm();
        ECParameterSpec params = eCPublicKey.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new p(d.d(params, eCPublicKey.getW()), d.j(aVar, eCPublicKey.getParams()));
        this.configuration = aVar;
    }
}
