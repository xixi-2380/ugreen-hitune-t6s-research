package Id;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class B extends AbstractC0230b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BigInteger f2775d = new BigInteger("8138e8a0fcf3a4e84a771d40fd305d7f4aa59306d7251de54d98af8fe95729a1f73d893fa424cd2edc8636a6c3285e022b0e3866a565ae8108eed8591cd4fe8d2ce86165a978d719ebf647f362d33fca29cd179fb42401cbaf3df0c614056f9c8f3cfd51e474afb6bc6974f78db8aba8e9e517fded658591ab7502bd41849462f", 16);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f2776e = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BigInteger f2777b;
    public final BigInteger c;

    public B(boolean z10, BigInteger bigInteger, BigInteger bigInteger2) {
        super(z10);
        if (!z10 && (bigInteger2.intValue() & 1) == 0) {
            throw new IllegalArgumentException("RSA publicExponent is even");
        }
        if ((bigInteger.intValue() & 1) == 0) {
            throw new IllegalArgumentException("RSA modulus is even");
        }
        if (!org.bouncycastle.util.f.b("org.bouncycastle.rsa.allow_unsafe_mod") && !bigInteger.gcd(f2775d).equals(f2776e)) {
            throw new IllegalArgumentException("RSA modulus has a small prime factor");
        }
        this.f2777b = bigInteger;
        this.c = bigInteger2;
    }
}
