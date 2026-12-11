package org.bouncycastle.jcajce.provider.asymmetric.ec;

import Bd.g;
import Cd.m;
import Id.o;
import Od.b;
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
import p130jd.AbstractC1924t;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import ud.c;

/* JADX INFO: loaded from: classes5.dex */
public class BCECPrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, b {
    static final long serialVersionUID = 994553197664784084L;
    private String algorithm;
    private transient e attrCarrier;
    private transient Ld.a configuration;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient BigInteger f36542d;
    private transient ECParameterSpec ecSpec;
    private transient AbstractC1908c publicKey;
    private boolean withCompression;

    public BCECPrivateKey() {
        this.algorithm = "EC";
        this.attrCarrier = new e();
    }

    private AbstractC1908c getPublicKeyDetails(BCECPublicKey bCECPublicKey) {
        try {
            return g.h(AbstractC1924t.p(bCECPublicKey.getEncoded())).f501b;
        } catch (IOException unused) {
            return null;
        }
    }

    private void populateFromPrivKeyInfo(c cVar) throws IOException {
        Cd.g gVarH = Cd.g.h(cVar.f37871b.f491b);
        this.ecSpec = d.h(gVarH, d.i(this.configuration, gVarH));
        AbstractC1924t abstractC1924tI = cVar.i();
        if (abstractC1924tI instanceof C1917l) {
            this.f36542d = C1917l.s(abstractC1924tI).u();
            return;
        }
        p274wd.a aVarH = p274wd.a.h(abstractC1924tI);
        this.f36542d = aVarH.i();
        this.publicKey = aVarH.j();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        byte[] bArr = (byte[]) objectInputStream.readObject();
        this.configuration = BouncyCastleProvider.CONFIGURATION;
        populateFromPrivKeyInfo(c.h(AbstractC1924t.p(bArr)));
        this.attrCarrier = new e();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public Pd.d engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? d.f(eCParameterSpec) : ((org.bouncycastle.jce.provider.a) this.configuration).a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECPrivateKey)) {
            return false;
        }
        BCECPrivateKey bCECPrivateKey = (BCECPrivateKey) obj;
        return getD().equals(bCECPrivateKey.getD()) && engineGetSpec().equals(bCECPrivateKey.engineGetSpec());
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
        return this.f36542d;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        Cd.g gVarB = ve.a.B(this.ecSpec, this.withCompression);
        ECParameterSpec eCParameterSpec = this.ecSpec;
        int iT = eCParameterSpec == null ? G2.a.t(this.configuration, null, getS()) : G2.a.t(this.configuration, eCParameterSpec.getOrder(), getS());
        try {
            return new c(new Bd.a(m.f759A0, gVarB), this.publicKey != null ? new p274wd.a(iT, getS(), this.publicKey, gVarB) : new p274wd.a(iT, getS(), null, gVarB), null, null).g();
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
        return this.f36542d;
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
        return G2.a.I("EC", this.f36542d, engineGetSpec());
    }

    public BCECPrivateKey(String str, o oVar, Ld.a aVar) {
        this.algorithm = "EC";
        this.attrCarrier = new e();
        this.algorithm = str;
        throw null;
    }

    public BCECPrivateKey(String str, o oVar, BCECPublicKey bCECPublicKey, Pd.d dVar, Ld.a aVar) {
        this.algorithm = "EC";
        this.attrCarrier = new e();
        this.algorithm = str;
        throw null;
    }

    public BCECPrivateKey(String str, o oVar, BCECPublicKey bCECPublicKey, ECParameterSpec eCParameterSpec, Ld.a aVar) {
        this.algorithm = "EC";
        this.attrCarrier = new e();
        this.algorithm = str;
        throw null;
    }

    public BCECPrivateKey(String str, Pd.e eVar, Ld.a aVar) {
        this.algorithm = "EC";
        this.attrCarrier = new e();
        this.algorithm = str;
        throw null;
    }

    public BCECPrivateKey(String str, ECPrivateKeySpec eCPrivateKeySpec, Ld.a aVar) {
        this.algorithm = "EC";
        this.attrCarrier = new e();
        this.algorithm = str;
        this.f36542d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
        this.configuration = aVar;
    }

    public BCECPrivateKey(String str, BCECPrivateKey bCECPrivateKey) {
        this.algorithm = "EC";
        this.attrCarrier = new e();
        this.algorithm = str;
        this.f36542d = bCECPrivateKey.f36542d;
        this.ecSpec = bCECPrivateKey.ecSpec;
        this.withCompression = bCECPrivateKey.withCompression;
        this.attrCarrier = bCECPrivateKey.attrCarrier;
        this.publicKey = bCECPrivateKey.publicKey;
        this.configuration = bCECPrivateKey.configuration;
    }

    public BCECPrivateKey(String str, c cVar, Ld.a aVar) throws IOException {
        this.algorithm = "EC";
        this.attrCarrier = new e();
        this.algorithm = str;
        this.configuration = aVar;
        populateFromPrivKeyInfo(cVar);
    }

    public BCECPrivateKey(ECPrivateKey eCPrivateKey, Ld.a aVar) {
        this.algorithm = "EC";
        this.attrCarrier = new e();
        this.f36542d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
        this.configuration = aVar;
    }
}
