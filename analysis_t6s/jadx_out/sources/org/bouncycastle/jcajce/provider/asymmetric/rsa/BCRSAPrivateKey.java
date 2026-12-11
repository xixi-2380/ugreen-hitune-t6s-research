package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import Id.B;
import J.c;
import Od.b;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.RSAPrivateKeySpec;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.asymmetric.util.e;
import org.bouncycastle.util.h;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import ud.d;

/* JADX INFO: loaded from: classes5.dex */
public class BCRSAPrivateKey implements RSAPrivateKey, b {
    private static BigInteger ZERO = BigInteger.valueOf(0);
    static final long serialVersionUID = 5110188922551353628L;
    protected transient Bd.a algorithmIdentifier;
    private byte[] algorithmIdentifierEnc;
    protected transient e attrCarrier;
    protected BigInteger modulus;
    protected BigInteger privateExponent;
    protected transient B rsaPrivateKey;

    public BCRSAPrivateKey(Bd.a aVar, B b10) {
        Bd.a aVar2 = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(aVar2);
        this.algorithmIdentifier = aVar2;
        this.attrCarrier = new e();
        this.algorithmIdentifier = aVar;
        this.algorithmIdentifierEnc = getEncoding(aVar);
        this.modulus = b10.f2777b;
        this.privateExponent = b10.c;
        this.rsaPrivateKey = b10;
    }

    private static byte[] getEncoding(Bd.a aVar) {
        try {
            return aVar.getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        if (this.algorithmIdentifierEnc == null) {
            this.algorithmIdentifierEnc = getEncoding(BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER);
        }
        this.algorithmIdentifier = Bd.a.h(this.algorithmIdentifierEnc);
        this.attrCarrier = new e();
        this.rsaPrivateKey = new B(true, this.modulus, this.privateExponent);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
    }

    public B engineGetKeyParameters() {
        return this.rsaPrivateKey;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RSAPrivateKey)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        RSAPrivateKey rSAPrivateKey = (RSAPrivateKey) obj;
        return getModulus().equals(rSAPrivateKey.getModulus()) && getPrivateExponent().equals(rSAPrivateKey.getPrivateExponent());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithmIdentifier.f490a.o(ud.b.f37867u1) ? "RSASSA-PSS" : "RSA";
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
        Bd.a aVar = this.algorithmIdentifier;
        BigInteger modulus = getModulus();
        BigInteger bigInteger = ZERO;
        BigInteger privateExponent = getPrivateExponent();
        BigInteger bigInteger2 = ZERO;
        return c.A(aVar, new d(modulus, bigInteger, privateExponent, bigInteger2, bigInteger2, bigInteger2, bigInteger2, bigInteger2));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // java.security.interfaces.RSAKey
    public BigInteger getModulus() {
        return this.modulus;
    }

    @Override // java.security.interfaces.RSAPrivateKey
    public BigInteger getPrivateExponent() {
        return this.privateExponent;
    }

    public int hashCode() {
        return getModulus().hashCode() ^ getPrivateExponent().hashCode();
    }

    @Override // Od.b
    public void setBagAttribute(C1922q c1922q, InterfaceC1912g interfaceC1912g) {
        this.attrCarrier.setBagAttribute(c1922q, interfaceC1912g);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("RSA Private Key [");
        String str = h.f36694a;
        stringBuffer.append(a.b(getModulus()));
        stringBuffer.append("],[]");
        stringBuffer.append(str);
        stringBuffer.append("            modulus: ");
        stringBuffer.append(getModulus().toString(16));
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public BCRSAPrivateKey(Bd.a aVar, d dVar) {
        Bd.a aVar2 = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(aVar2);
        this.algorithmIdentifier = aVar2;
        this.attrCarrier = new e();
        this.algorithmIdentifier = aVar;
        this.algorithmIdentifierEnc = getEncoding(aVar);
        this.modulus = dVar.f37875b;
        this.privateExponent = dVar.f37876d;
        this.rsaPrivateKey = new B(true, this.modulus, this.privateExponent);
    }

    public BCRSAPrivateKey(B b10) {
        Bd.a aVar = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(aVar);
        this.algorithmIdentifier = aVar;
        this.attrCarrier = new e();
        this.modulus = b10.f2777b;
        this.privateExponent = b10.c;
        this.rsaPrivateKey = b10;
    }

    public BCRSAPrivateKey(RSAPrivateKey rSAPrivateKey) {
        Bd.a aVar = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(aVar);
        this.algorithmIdentifier = aVar;
        this.attrCarrier = new e();
        this.modulus = rSAPrivateKey.getModulus();
        this.privateExponent = rSAPrivateKey.getPrivateExponent();
        this.rsaPrivateKey = new B(true, this.modulus, this.privateExponent);
    }

    public BCRSAPrivateKey(RSAPrivateKeySpec rSAPrivateKeySpec) {
        Bd.a aVar = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(aVar);
        this.algorithmIdentifier = aVar;
        this.attrCarrier = new e();
        this.modulus = rSAPrivateKeySpec.getModulus();
        this.privateExponent = rSAPrivateKeySpec.getPrivateExponent();
        this.rsaPrivateKey = new B(true, this.modulus, this.privateExponent);
    }
}
