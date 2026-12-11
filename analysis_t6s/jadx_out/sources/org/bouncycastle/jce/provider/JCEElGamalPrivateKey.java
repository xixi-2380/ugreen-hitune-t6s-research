package org.bouncycastle.jce.provider;

import Id.v;
import J.c;
import Od.b;
import Pd.g;
import Pd.h;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.e;
import org.bouncycastle.jce.interfaces.ElGamalPrivateKey;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;

/* JADX INFO: loaded from: classes5.dex */
public class JCEElGamalPrivateKey implements ElGamalPrivateKey, DHPrivateKey, b {
    static final long serialVersionUID = 4819350091141529678L;
    private e attrCarrier = new e();
    g elSpec;
    BigInteger x;

    public JCEElGamalPrivateKey() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.x = (BigInteger) objectInputStream.readObject();
        this.elSpec = new g((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getX());
        objectOutputStream.writeObject(this.elSpec.f4119a);
        objectOutputStream.writeObject(this.elSpec.f4120b);
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "ElGamal";
    }

    @Override // Od.b
    public InterfaceC1912g getBagAttribute(C1922q c1922q) {
        return this.attrCarrier.getBagAttribute(c1922q);
    }

    @Override // Od.b
    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.f36552b.elements();
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        C1922q c1922q = p248td.b.c;
        g gVar = this.elSpec;
        return c.A(new Bd.a(c1922q, new p248td.a(gVar.f4119a, gVar.f4120b)), new C1917l(getX()));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // org.bouncycastle.jce.interfaces.ElGamalPrivateKey
    public g getParameters() {
        return this.elSpec;
    }

    @Override // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
        g gVar = this.elSpec;
        return new DHParameterSpec(gVar.f4119a, gVar.f4120b);
    }

    @Override // org.bouncycastle.jce.interfaces.ElGamalPrivateKey, javax.crypto.interfaces.DHPrivateKey
    public BigInteger getX() {
        return this.x;
    }

    @Override // Od.b
    public void setBagAttribute(C1922q c1922q, InterfaceC1912g interfaceC1912g) {
        this.attrCarrier.setBagAttribute(c1922q, interfaceC1912g);
    }

    public JCEElGamalPrivateKey(v vVar) {
        throw null;
    }

    public JCEElGamalPrivateKey(h hVar) {
        throw null;
    }

    public JCEElGamalPrivateKey(DHPrivateKey dHPrivateKey) {
        this.x = dHPrivateKey.getX();
        this.elSpec = new g(dHPrivateKey.getParams().getP(), dHPrivateKey.getParams().getG());
    }

    public JCEElGamalPrivateKey(DHPrivateKeySpec dHPrivateKeySpec) {
        this.x = dHPrivateKeySpec.getX();
        this.elSpec = new g(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
    }

    public JCEElGamalPrivateKey(ElGamalPrivateKey elGamalPrivateKey) {
        this.x = elGamalPrivateKey.getX();
        this.elSpec = elGamalPrivateKey.getParameters();
    }

    public JCEElGamalPrivateKey(ud.c cVar) throws IOException {
        p248td.a aVarH = p248td.a.h(cVar.f37871b.f491b);
        this.x = C1917l.s(cVar.i()).u();
        this.elSpec = new g(aVarH.f37758a.t(), aVarH.f37759b.t());
    }
}
