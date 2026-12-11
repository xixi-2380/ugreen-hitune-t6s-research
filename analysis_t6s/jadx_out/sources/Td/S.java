package Td;

import com.realsil.sdk.dfu.DfuException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class S extends Qd.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qd.x[] f4955h = {new Q(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.o f4956g;

    public S() {
        super(DfuException.ERROR_DFU_ROLE_SWAP_FAILED, 5, 7, 12);
        Qd.x xVar = null;
        this.f4956g = new Qd.o(this, xVar, xVar, 13);
        this.f4339b = new Q(BigInteger.valueOf(0L));
        this.c = new Q(BigInteger.valueOf(1L));
        this.f4340d = new BigInteger(1, se.b.c("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE9AE2ED07577265DFF7F94451E061E163C61"));
        this.f4341e = BigInteger.valueOf(4L);
        this.f4342f = 6;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new S();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        long[] jArr = new long[i3 * 10];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            p000a.b.y(i10, ((Q) qVar.f4354b).f4954h, jArr);
            p000a.b.y(i10 + 5, ((Q) qVar.c).f4954h, jArr);
            i10 += 10;
        }
        return new Rd.a(this, i3, jArr, 26);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.o(this, xVar, xVar2, 13);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new Q(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return DfuException.ERROR_DFU_ROLE_SWAP_FAILED;
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f4956g;
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 6;
    }
}
