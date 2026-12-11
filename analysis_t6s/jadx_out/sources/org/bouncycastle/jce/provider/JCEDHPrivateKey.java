package org.bouncycastle.jce.provider;

import Cd.m;
import Id.C0232d;
import Id.C0233e;
import Od.b;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.e;
import p130jd.AbstractC1927w;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import ud.c;

/* JADX INFO: loaded from: classes5.dex */
public class JCEDHPrivateKey implements DHPrivateKey, b {
    static final long serialVersionUID = 311058815616901812L;
    private b attrCarrier = new e();
    private DHParameterSpec dhSpec;
    private c info;
    BigInteger x;

    public JCEDHPrivateKey() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.x = (BigInteger) objectInputStream.readObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getX());
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DH";
    }

    @Override // Od.b
    public InterfaceC1912g getBagAttribute(C1922q c1922q) {
        return this.attrCarrier.getBagAttribute(c1922q);
    }

    @Override // Od.b
    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            c cVar = this.info;
            return cVar != null ? cVar.g() : new c(new Bd.a(ud.b.f37868w1, new ud.a(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL())), new C1917l(getX()), null, null).g();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
        return this.dhSpec;
    }

    @Override // javax.crypto.interfaces.DHPrivateKey
    public BigInteger getX() {
        return this.x;
    }

    @Override // Od.b
    public void setBagAttribute(C1922q c1922q, InterfaceC1912g interfaceC1912g) {
        this.attrCarrier.setBagAttribute(c1922q, interfaceC1912g);
    }

    public JCEDHPrivateKey(C0233e c0233e) {
        this.x = c0233e.c;
        C0232d c0232d = c0233e.f2795b;
        this.dhSpec = new DHParameterSpec(c0232d.f2797b, c0232d.f2796a, c0232d.f2800f);
    }

    public JCEDHPrivateKey(DHPrivateKey dHPrivateKey) {
        this.x = dHPrivateKey.getX();
        this.dhSpec = dHPrivateKey.getParams();
    }

    public JCEDHPrivateKey(DHPrivateKeySpec dHPrivateKeySpec) {
        this.x = dHPrivateKeySpec.getX();
        this.dhSpec = new DHParameterSpec(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
    }

    public JCEDHPrivateKey(c cVar) throws IOException {
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(cVar.f37871b.f491b);
        C1917l c1917lS = C1917l.s(cVar.i());
        C1922q c1922q = cVar.f37871b.f490a;
        this.info = cVar;
        this.x = c1917lS.u();
        if (!c1922q.o(ud.b.f37868w1)) {
            if (c1922q.o(m.f783a1)) {
                Cd.a aVarH = Cd.a.h(abstractC1927wU);
                this.dhSpec = new DHParameterSpec(aVarH.f730a.u(), aVarH.f731b.u());
                return;
            } else {
                throw new IllegalArgumentException("unknown algorithm type: " + c1922q);
            }
        }
        ud.a aVarH2 = ud.a.h(abstractC1927wU);
        BigInteger bigIntegerI = aVarH2.i();
        C1917l c1917l = aVarH2.f37861b;
        C1917l c1917l2 = aVarH2.f37860a;
        if (bigIntegerI != null) {
            this.dhSpec = new DHParameterSpec(c1917l2.t(), c1917l.t(), aVarH2.i().intValue());
        } else {
            this.dhSpec = new DHParameterSpec(c1917l2.t(), c1917l.t());
        }
    }
}
