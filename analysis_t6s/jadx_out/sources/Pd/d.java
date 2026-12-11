package Pd;

import Qd.q;
import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes5.dex */
public class d implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qd.h f4115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f4116b;
    public final q c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BigInteger f4117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BigInteger f4118e;

    public d(Qd.f fVar, q qVar, BigInteger bigInteger) {
        this.f4115a = fVar;
        this.c = qVar.o();
        this.f4117d = bigInteger;
        this.f4118e = BigInteger.valueOf(1L);
        this.f4116b = null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f4115a.g(dVar.f4115a) && this.c.d(dVar.c);
    }

    public final int hashCode() {
        return this.f4115a.hashCode() ^ this.c.hashCode();
    }

    public d(Qd.h hVar, q qVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f4115a = hVar;
        this.c = qVar.o();
        this.f4117d = bigInteger;
        this.f4118e = bigInteger2;
        this.f4116b = bArr;
    }
}
