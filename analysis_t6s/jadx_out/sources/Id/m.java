package Id;

import com.realsil.sdk.dfu.DfuException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class m implements Qd.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Qd.h f2814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f2815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Qd.q f2816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BigInteger f2817i;
    public final BigInteger j;

    public m(Qd.h hVar, Qd.q qVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        if (hVar == null) {
            throw new NullPointerException("curve");
        }
        if (bigInteger == null) {
            throw new NullPointerException("n");
        }
        this.f2814f = hVar;
        this.f2816h = a(hVar, qVar);
        this.f2817i = bigInteger;
        this.j = bigInteger2;
        this.f2815g = org.bouncycastle.util.d.b(bArr);
    }

    public static Qd.q a(Qd.h hVar, Qd.q qVar) {
        if (qVar == null) {
            throw new NullPointerException("Point cannot be null");
        }
        if (!hVar.g(qVar.f4353a)) {
            throw new IllegalArgumentException("Point must be on the same curve");
        }
        Qd.q qVarO = hVar.k(qVar).o();
        if (qVarO.l()) {
            throw new IllegalArgumentException("Point at infinity");
        }
        if (qVarO.k(false, true)) {
            return qVarO;
        }
        throw new IllegalArgumentException("Point not on curve");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f2814f.g(mVar.f2814f) && this.f2816h.d(mVar.f2816h) && this.f2817i.equals(mVar.f2817i);
    }

    public final int hashCode() {
        return ((((this.f2814f.hashCode() ^ DfuException.ERROR_GATT_INVALID_PDU) * 257) ^ this.f2816h.hashCode()) * 257) ^ this.f2817i.hashCode();
    }
}
