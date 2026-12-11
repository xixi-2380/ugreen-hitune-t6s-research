package Td;

import java.math.BigInteger;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: loaded from: classes5.dex */
public final class W extends Qd.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qd.x[] f4962h = {new U(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.o f4963g;

    public W() {
        super(HttpStatusCodesKt.HTTP_CONFLICT, 87, 0, 0);
        Qd.x xVar = null;
        this.f4963g = new Qd.o(this, xVar, xVar, 16);
        this.f4339b = new U(BigInteger.valueOf(1L));
        this.c = new U(new BigInteger(1, se.b.c("0021A5C2C8EE9FEB5C4B9A753B7B476B7FD6422EF1F3DD674761FA99D6AC27C8A9A197B272822F6CD57A55AA4F50AE317B13545F")));
        this.f4340d = new BigInteger(1, se.b.c("010000000000000000000000000000000000000000000000000001E2AAD6A612F33307BE5FA47C3C9E052F838164CD37D9A21173"));
        this.f4341e = BigInteger.valueOf(2L);
        this.f4342f = 6;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new W();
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
        return new Rd.a(this, i3, jArr, 29);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.o(this, xVar, xVar2, 16);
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
        return this.f4963g;
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 6;
    }
}
