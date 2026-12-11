package Td;

import java.math.BigInteger;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: loaded from: classes5.dex */
public final class V extends Qd.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qd.x[] f4960h = {new U(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.o f4961g;

    public V() {
        super(HttpStatusCodesKt.HTTP_CONFLICT, 87, 0, 0);
        Qd.x xVar = null;
        this.f4961g = new Qd.o(this, xVar, xVar, 15);
        this.f4339b = new U(BigInteger.valueOf(0L));
        this.c = new U(BigInteger.valueOf(1L));
        this.f4340d = new BigInteger(1, se.b.c("7FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE5F83B2D4EA20400EC4557D5ED3E3E7CA5B4B5C83B8E01E5FCF"));
        this.f4341e = BigInteger.valueOf(4L);
        this.f4342f = 6;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new V();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        long[] jArr = new long[i3 * 14];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            com.bumptech.glide.d.r(i10, ((U) qVar.f4354b).f4959h, jArr);
            com.bumptech.glide.d.r(i10 + 7, ((U) qVar.c).f4959h, jArr);
            i10 += 14;
        }
        return new Rd.a(this, i3, jArr, 28);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.o(this, xVar, xVar2, 15);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new U(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return HttpStatusCodesKt.HTTP_CONFLICT;
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f4961g;
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 6;
    }
}
