package Td;

import com.realsil.sdk.dfu.DfuException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class T extends Qd.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qd.x[] f4957h = {new Q(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.o f4958g;

    public T() {
        super(DfuException.ERROR_DFU_ROLE_SWAP_FAILED, 5, 7, 12);
        Qd.x xVar = null;
        this.f4958g = new Qd.o(this, xVar, xVar, 14);
        this.f4339b = new Q(BigInteger.valueOf(1L));
        this.c = new Q(new BigInteger(1, se.b.c("027B680AC8B8596DA5A4AF8A19A0303FCA97FD7645309FA2A581485AF6263E313B79A2F5")));
        this.f4340d = new BigInteger(1, se.b.c("03FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEF90399660FC938A90165B042A7CEFADB307"));
        this.f4341e = BigInteger.valueOf(2L);
        this.f4342f = 6;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new T();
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
        return new Rd.a(this, i3, jArr, 27);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.o(this, xVar, xVar2, 14);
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
        return this.f4958g;
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 6;
    }
}
