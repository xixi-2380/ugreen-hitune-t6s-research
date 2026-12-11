package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import Bd.g;
import Id.B;
import J.c;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import org.bouncycastle.util.h;
import p130jd.W;
import ud.b;
import ud.e;

/* JADX INFO: loaded from: classes5.dex */
public class BCRSAPublicKey implements RSAPublicKey {
    static final Bd.a DEFAULT_ALGORITHM_IDENTIFIER = new Bd.a(b.f37866t1, W.f33651a);
    static final long serialVersionUID = 2675817738516720772L;
    private transient Bd.a algorithmIdentifier;
    private BigInteger modulus;
    private BigInteger publicExponent;
    private transient B rsaPublicKey;

    public BCRSAPublicKey(Bd.a aVar, B b10) {
        this.algorithmIdentifier = aVar;
        this.modulus = b10.f2777b;
        this.publicExponent = b10.c;
        this.rsaPublicKey = b10;
    }

    private void populateFromPublicKeyInfo(g gVar) {
        try {
            e eVarH = e.h(gVar.i());
            this.algorithmIdentifier = gVar.f500a;
            this.modulus = eVarH.f37882a;
            this.publicExponent = eVarH.f37883b;
            this.rsaPublicKey = new B(false, this.modulus, this.publicExponent);
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in RSA public key");
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        try {
            this.algorithmIdentifier = Bd.a.h(objectInputStream.readObject());
        } catch (Exception unused) {
            this.algorithmIdentifier = DEFAULT_ALGORITHM_IDENTIFIER;
        }
        this.rsaPublicKey = new B(false, this.modulus, this.publicExponent);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        if (this.algorithmIdentifier.equals(DEFAULT_ALGORITHM_IDENTIFIER)) {
            return;
        }
        objectOutputStream.writeObject(this.algorithmIdentifier.getEncoded());
    }

    public B engineGetKeyParameters() {
        return this.rsaPublicKey;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RSAPublicKey)) {
            return false;
        }
        RSAPublicKey rSAPublicKey = (RSAPublicKey) obj;
        return getModulus().equals(rSAPublicKey.getModulus()) && getPublicExponent().equals(rSAPublicKey.getPublicExponent());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithmIdentifier.f490a.o(b.f37867u1) ? "RSASSA-PSS" : "RSA";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return c.B(this.algorithmIdentifier, new e(getModulus(), getPublicExponent()));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // java.security.interfaces.RSAKey
    public BigInteger getModulus() {
        return this.modulus;
    }

    @Override // java.security.interfaces.RSAPublicKey
    public BigInteger getPublicExponent() {
        return this.publicExponent;
    }

    public int hashCode() {
        return getModulus().hashCode() ^ getPublicExponent().hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("RSA Public Key [");
        String str = h.f36694a;
        stringBuffer.append(a.b(getModulus()));
        stringBuffer.append("],[");
        stringBuffer.append(a.a(getPublicExponent()));
        stringBuffer.append("]");
        stringBuffer.append(str);
        stringBuffer.append("        modulus: ");
        stringBuffer.append(getModulus().toString(16));
        stringBuffer.append(str);
        stringBuffer.append("public exponent: ");
        stringBuffer.append(getPublicExponent().toString(16));
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public BCRSAPublicKey(g gVar) {
        populateFromPublicKeyInfo(gVar);
    }

    public BCRSAPublicKey(B b10) {
        this(DEFAULT_ALGORITHM_IDENTIFIER, b10);
    }

    public BCRSAPublicKey(RSAPublicKey rSAPublicKey) {
        this.algorithmIdentifier = DEFAULT_ALGORITHM_IDENTIFIER;
        this.modulus = rSAPublicKey.getModulus();
        this.publicExponent = rSAPublicKey.getPublicExponent();
        this.rsaPublicKey = new B(false, this.modulus, this.publicExponent);
    }

    public BCRSAPublicKey(RSAPublicKeySpec rSAPublicKeySpec) {
        this.algorithmIdentifier = DEFAULT_ALGORITHM_IDENTIFIER;
        this.modulus = rSAPublicKeySpec.getModulus();
        this.publicExponent = rSAPublicKeySpec.getPublicExponent();
        this.rsaPublicKey = new B(false, this.modulus, this.publicExponent);
    }
}
