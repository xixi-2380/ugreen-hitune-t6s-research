package Td;

import com.alibaba.fastjson.asm.Opcodes;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class P extends Qd.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qd.x[] f4952h = {new O(Qd.a.f4324b)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.o f4953g;

    public P() {
        super(239, Opcodes.IFLE, 0, 0);
        Qd.x xVar = null;
        this.f4953g = new Qd.o(this, xVar, xVar, 12);
        this.f4339b = new O(BigInteger.valueOf(0L));
        this.c = new O(BigInteger.valueOf(1L));
        this.f4340d = new BigInteger(1, se.b.c("2000000000000000000000000000005A79FEC67CB6E91F1C1DA800E478A5"));
        this.f4341e = BigInteger.valueOf(4L);
        this.f4342f = 6;
    }

    @Override // Qd.h
    public final Qd.h a() {
        return new P();
    }

    @Override // Qd.h
    public final Qd.x b(Qd.q[] qVarArr, int i3) {
        long[] jArr = new long[i3 * 8];
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Qd.q qVar = qVarArr[i11];
            p000a.a.v(i10, ((O) qVar.f4354b).f4951h, jArr);
            p000a.a.v(i10 + 4, ((O) qVar.c).f4951h, jArr);
            i10 += 8;
        }
        return new Rd.a(this, i3, jArr, 25);
    }

    @Override // Qd.h
    public final Qd.q d(Qd.x xVar, Qd.x xVar2) {
        return new Qd.o(this, xVar, xVar2, 12);
    }

    @Override // Qd.h
    public final Qd.x h(BigInteger bigInteger) {
        return new O(bigInteger);
    }

    @Override // Qd.h
    public final int i() {
        return 239;
    }

    @Override // Qd.h
    public final Qd.q j() {
        return this.f4953g;
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 6;
    }
}
