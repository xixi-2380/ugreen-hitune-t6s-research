package Wd;

import D1.e;
import Dd.k;
import Dd.l;
import I2.b;
import com.quick.qt.commonsdk.statistics.UMErrorCode;
import com.realsil.sdk.bbpro.params.Mmi;
import com.ugreen.unisdk.h6magic.jl.operate.c;
import io.netty.handler.codec.http2.Http2CodecUtil;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f5582a = {1559614445, 1477600026, -1560830762, 350157278, 0, 0, 0, ClientDefaults.MAX_MSG_SIZE};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f5583b = {52811034, 25909283, 8072341, 50637101, 13785486, 30858332, 20483199, 20966410, 43936626, 4379245};
    public static final int[] c = {40265304, 26843545, 6710886, 53687091, 13421772, 40265318, 26843545, 6710886, 53687091, 13421772};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f5584d = {56195235, 47411844, 25868126, 40503822, 57364, 58321048, 30416477, 31930572, 57760639, 10749657};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f5585e = {45281625, 27714825, 18181821, 13898781, 114729, 49533232, 60832955, 30306712, 48412415, 4722099};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f5586f = {23454386, 55429651, 2809210, 27797563, 229458, 31957600, 54557047, 27058993, 29715967, 9444199};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f5587g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int[] f5588h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f5589i = {-1420278541, 595116690, -1916432555, 560775794, -1361693040, -1001465015, 2093622249, -1, -1, -1, -1, -1, -1, 1073741823};
    public static final int[] j = {118276190, 40534716, 9670182, 135141552, 85017403, 259173222, 68333082, 171784774, 174973732, 15824510, 73756743, 57518561, 94773951, 248652241, 107736333, 82941708};
    public static final int[] k = {36764180, 8885695, 130592152, 20104429, 163904957, 30304195, 121295871, 5901357, 125344798, 171541512, 175338348, 209069246, 3626697, 38307682, 24032956, 110359655};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Object f5590l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int[] f5591m = null;

    public static void a(byte[] bArr, byte[] bArr2) {
        k kVar = new k();
        byte[] bArr3 = new byte[64];
        kVar.update(bArr, 0, 32);
        kVar.d(0, bArr3);
        byte[] bArr4 = new byte[32];
        j(bArr3, bArr4);
        b bVar = new b(3);
        l(bArr4, bVar);
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        int[] iArr3 = new int[10];
        int[] iArr4 = new int[8];
        Vd.a.h(0, 0, (int[]) bVar.c, iArr3);
        Vd.a.v(iArr3);
        Vd.a.m(0, 0, iArr3, iArr4);
        Vd.a.m(5, 4, iArr3, iArr4);
        F0.a.O(Vd.a.f5396a, iArr4, iArr4);
        Vd.a.j(0, 0, iArr4, iArr2);
        Vd.a.j(4, 5, iArr4, iArr2);
        iArr2[9] = iArr2[9] & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND;
        Vd.a.t((int[]) bVar.f2613a, iArr2, iArr);
        Vd.a.t((int[]) bVar.f2614b, iArr2, iArr2);
        Vd.a.v(iArr);
        Vd.a.v(iArr2);
        int[] iArr5 = new int[10];
        int[] iArr6 = new int[10];
        int[] iArr7 = new int[10];
        Vd.a.z(iArr, iArr6);
        Vd.a.z(iArr2, iArr7);
        Vd.a.t(iArr6, iArr7, iArr5);
        Vd.a.B(iArr7, iArr6, iArr7);
        Vd.a.t(iArr5, f5584d, iArr5);
        iArr5[0] = iArr5[0] + 1;
        Vd.a.B(iArr5, iArr7, iArr5);
        Vd.a.v(iArr5);
        int i3 = 0;
        for (int i10 = 0; i10 < 10; i10++) {
            i3 |= iArr5[i10];
        }
        int i11 = (((i3 >>> 1) | (i3 & 1)) - 1) >> 31;
        Vd.a.n(iArr2, 0, bArr2, 0);
        Vd.a.n(iArr2, 5, bArr2, 16);
        bArr2[31] = (byte) (((iArr[0] & 1) << 7) | bArr2[31]);
        if (i11 == 0) {
            throw new IllegalStateException();
        }
    }

    public static void b(byte[] bArr, byte[] bArr2) {
        l lVar = new l();
        byte[] bArr3 = new byte[UMErrorCode.E_UM_BE_FILE_OVERSIZE];
        lVar.update(bArr, 0, 57);
        lVar.k(0, UMErrorCode.E_UM_BE_FILE_OVERSIZE, bArr3);
        byte[] bArr4 = new byte[57];
        k(bArr3, bArr4);
        c cVar = new c(8);
        m(bArr4, cVar);
        int[] iArr = new int[16];
        int[] iArr2 = new int[16];
        Vd.a.r((int[]) cVar.f29911d, iArr2);
        Vd.a.u((int[]) cVar.f29910b, iArr2, iArr);
        Vd.a.u((int[]) cVar.c, iArr2, iArr2);
        Vd.a.y(1, iArr);
        Vd.a.y(-1, iArr);
        Vd.a.y(1, iArr2);
        Vd.a.y(-1, iArr2);
        int[] iArr3 = new int[16];
        int[] iArr4 = new int[16];
        int[] iArr5 = new int[16];
        Vd.a.A(iArr, iArr4);
        Vd.a.A(iArr2, iArr5);
        Vd.a.u(iArr4, iArr5, iArr3);
        Vd.a.b(iArr4, iArr5, iArr4);
        Vd.a.s(iArr3, iArr3);
        int[] iArr6 = new int[16];
        iArr6[0] = 1;
        Vd.a.C(iArr3, iArr6, iArr3);
        Vd.a.b(iArr3, iArr4, iArr3);
        Vd.a.y(1, iArr3);
        Vd.a.y(-1, iArr3);
        int i3 = 0;
        for (int i10 = 0; i10 < 16; i10++) {
            i3 |= iArr3[i10];
        }
        int i11 = (((i3 >>> 1) | (i3 & 1)) - 1) >> 31;
        Vd.a.l(iArr2, bArr2);
        bArr2[56] = (byte) ((1 & iArr[0]) << 7);
        if (i11 == 0) {
            throw new IllegalStateException();
        }
    }

    public static void c(boolean z10, e eVar, e eVar2, e eVar3) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArr5 = new int[10];
        int[] iArr6 = new int[10];
        int[] iArr7 = new int[10];
        int[] iArr8 = new int[10];
        int[] iArr9 = new int[10];
        int[] iArr10 = new int[10];
        int[] iArr11 = new int[10];
        int[] iArr12 = new int[10];
        if (z10) {
            iArr2 = iArr7;
            iArr = iArr8;
            iArr4 = iArr10;
            iArr3 = iArr11;
        } else {
            iArr = iArr7;
            iArr2 = iArr8;
            iArr3 = iArr10;
            iArr4 = iArr11;
        }
        Vd.a.c((int[]) eVar.c, (int[]) eVar.f801b, iArr6, iArr5);
        Vd.a.c((int[]) eVar2.c, (int[]) eVar2.f801b, iArr2, iArr);
        Vd.a.t(iArr5, iArr7, iArr5);
        Vd.a.t(iArr6, iArr8, iArr6);
        Vd.a.t((int[]) eVar.f803e, (int[]) eVar2.f803e, iArr7);
        Vd.a.t(iArr7, f5585e, iArr7);
        Vd.a.t((int[]) eVar.f802d, (int[]) eVar2.f802d, iArr8);
        Vd.a.a(iArr8, iArr8, iArr8);
        Vd.a.c(iArr6, iArr5, iArr12, iArr9);
        Vd.a.c(iArr8, iArr7, iArr4, iArr3);
        Vd.a.d(iArr4);
        Vd.a.t(iArr9, iArr10, (int[]) eVar3.f801b);
        Vd.a.t(iArr11, iArr12, (int[]) eVar3.c);
        Vd.a.t(iArr10, iArr11, (int[]) eVar3.f802d);
        Vd.a.t(iArr9, iArr12, (int[]) eVar3.f803e);
    }

    public static void d(boolean z10, c cVar, c cVar2) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArr5 = (int[]) cVar2.f29911d;
        int[] iArr6 = new int[16];
        int[] iArr7 = new int[16];
        int[] iArr8 = new int[16];
        int[] iArr9 = new int[16];
        int[] iArr10 = new int[16];
        int[] iArr11 = new int[16];
        int[] iArr12 = new int[16];
        int[] iArr13 = new int[16];
        int[] iArr14 = (int[]) cVar.c;
        int[] iArr15 = (int[]) cVar.f29910b;
        if (z10) {
            Vd.a.C(iArr14, iArr15, iArr13);
            iArr2 = iArr7;
            iArr = iArr10;
            iArr4 = iArr11;
            iArr3 = iArr12;
        } else {
            Vd.a.b(iArr14, iArr15, iArr13);
            iArr = iArr7;
            iArr2 = iArr10;
            iArr3 = iArr11;
            iArr4 = iArr12;
        }
        int[] iArr16 = (int[]) cVar.f29911d;
        int[] iArr17 = (int[]) cVar2.c;
        int[] iArr18 = (int[]) cVar2.f29910b;
        Vd.a.u(iArr16, iArr5, iArr6);
        Vd.a.A(iArr6, iArr7);
        Vd.a.u((int[]) cVar.f29910b, iArr18, iArr8);
        Vd.a.u((int[]) cVar.c, iArr17, iArr9);
        Vd.a.u(iArr8, iArr9, iArr10);
        Vd.a.s(iArr10, iArr10);
        Vd.a.b(iArr7, iArr10, iArr3);
        Vd.a.C(iArr7, iArr10, iArr4);
        Vd.a.b(iArr18, iArr17, iArr10);
        Vd.a.u(iArr13, iArr10, iArr13);
        Vd.a.b(iArr9, iArr8, iArr);
        Vd.a.C(iArr9, iArr8, iArr2);
        Vd.a.e(iArr);
        Vd.a.C(iArr13, iArr7, iArr13);
        Vd.a.u(iArr13, iArr6, iArr13);
        Vd.a.u(iArr10, iArr6, iArr10);
        Vd.a.u(iArr11, iArr13, iArr18);
        Vd.a.u(iArr10, iArr12, iArr17);
        Vd.a.u(iArr11, iArr12, iArr5);
    }

    public static e e(b bVar) {
        e eVar = new e(5);
        Vd.a.h(0, 0, (int[]) bVar.f2613a, (int[]) eVar.f801b);
        Vd.a.h(0, 0, (int[]) bVar.f2614b, (int[]) eVar.c);
        Vd.a.h(0, 0, (int[]) bVar.c, (int[]) eVar.f802d);
        Vd.a.t((int[]) bVar.f2615d, (int[]) bVar.f2616e, (int[]) eVar.f803e);
        return eVar;
    }

    public static c f(c cVar) {
        c cVar2 = new c(8);
        Vd.a.i(0, 0, (int[]) cVar.f29910b, (int[]) cVar2.f29910b);
        Vd.a.i(0, 0, (int[]) cVar.c, (int[]) cVar2.c);
        Vd.a.i(0, 0, (int[]) cVar.f29911d, (int[]) cVar2.f29911d);
        return cVar2;
    }

    public static void g(b bVar) {
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        int[] iArr3 = new int[10];
        int[] iArr4 = (int[]) bVar.f2615d;
        int[] iArr5 = new int[10];
        int[] iArr6 = new int[10];
        int[] iArr7 = (int[]) bVar.f2616e;
        int[] iArr8 = (int[]) bVar.f2613a;
        Vd.a.z(iArr8, iArr);
        int[] iArr9 = (int[]) bVar.f2614b;
        Vd.a.z(iArr9, iArr2);
        int[] iArr10 = (int[]) bVar.c;
        Vd.a.z(iArr10, iArr3);
        Vd.a.a(iArr3, iArr3, iArr3);
        Vd.a.c(iArr, iArr2, iArr7, iArr6);
        Vd.a.a(iArr8, iArr9, iArr4);
        Vd.a.z(iArr4, iArr4);
        Vd.a.B(iArr7, iArr4, iArr4);
        Vd.a.a(iArr3, iArr6, iArr5);
        Vd.a.d(iArr5);
        Vd.a.t(iArr4, iArr5, iArr8);
        Vd.a.t(iArr6, iArr7, iArr9);
        Vd.a.t(iArr5, iArr6, iArr10);
    }

    public static void h(c cVar) {
        int[] iArr = new int[16];
        int[] iArr2 = new int[16];
        int[] iArr3 = new int[16];
        int[] iArr4 = new int[16];
        int[] iArr5 = new int[16];
        int[] iArr6 = new int[16];
        int[] iArr7 = (int[]) cVar.f29910b;
        int[] iArr8 = (int[]) cVar.c;
        Vd.a.b(iArr7, iArr8, iArr);
        Vd.a.A(iArr, iArr);
        Vd.a.A(iArr7, iArr2);
        Vd.a.A(iArr8, iArr3);
        Vd.a.b(iArr2, iArr3, iArr4);
        Vd.a.e(iArr4);
        int[] iArr9 = (int[]) cVar.f29911d;
        Vd.a.A(iArr9, iArr5);
        Vd.a.b(iArr5, iArr5, iArr5);
        Vd.a.e(iArr5);
        Vd.a.C(iArr4, iArr5, iArr6);
        Vd.a.C(iArr, iArr4, iArr);
        Vd.a.C(iArr2, iArr3, iArr2);
        Vd.a.u(iArr, iArr6, iArr7);
        Vd.a.u(iArr4, iArr2, iArr8);
        Vd.a.u(iArr4, iArr6, iArr9);
    }

    public static void i(e eVar) {
        e eVar2 = new e(5);
        c(false, eVar, eVar, eVar2);
        e[] eVarArr = new e[32];
        e eVar3 = new e(5);
        Vd.a.h(0, 0, (int[]) eVar.f801b, (int[]) eVar3.f801b);
        Vd.a.h(0, 0, (int[]) eVar.c, (int[]) eVar3.c);
        Vd.a.h(0, 0, (int[]) eVar.f802d, (int[]) eVar3.f802d);
        Vd.a.h(0, 0, (int[]) eVar.f803e, (int[]) eVar3.f803e);
        eVarArr[0] = eVar3;
        for (int i3 = 1; i3 < 32; i3++) {
            e eVar4 = eVarArr[i3 - 1];
            e eVar5 = new e(5);
            eVarArr[i3] = eVar5;
            c(false, eVar4, eVar2, eVar5);
        }
    }

    public static void j(byte[] bArr, byte[] bArr2) {
        System.arraycopy(bArr, 0, bArr2, 0, 32);
        bArr2[0] = (byte) (bArr2[0] & Mmi.AU_MMI_AV_PAUSE);
        byte b10 = (byte) (bArr2[31] & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT);
        bArr2[31] = b10;
        bArr2[31] = (byte) (b10 | 64);
    }

    public static void k(byte[] bArr, byte[] bArr2) {
        System.arraycopy(bArr, 0, bArr2, 0, 56);
        bArr2[0] = (byte) (bArr2[0] & 252);
        bArr2[55] = (byte) (bArr2[55] | 128);
        bArr2[56] = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v3, types: [int] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [int] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v29 */
    public static void l(byte[] bArr, b bVar) {
        int i3;
        boolean z10;
        int i10;
        ?? r14;
        int i11;
        synchronized (f5587g) {
            try {
                int i12 = 3;
                int i13 = 4;
                int i14 = 8;
                int i15 = 10;
                boolean z11 = true;
                i3 = 0;
                if (f5588h != null) {
                    i10 = 8;
                    z10 = true;
                } else {
                    e eVar = new e(5);
                    int[] iArr = f5583b;
                    Vd.a.h(0, 0, iArr, (int[]) eVar.f801b);
                    int[] iArr2 = c;
                    Vd.a.h(0, 0, iArr2, (int[]) eVar.c);
                    Vd.a.w((int[]) eVar.f802d);
                    Vd.a.t((int[]) eVar.f801b, (int[]) eVar.c, (int[]) eVar.f803e);
                    i(eVar);
                    b bVar2 = new b(3);
                    Vd.a.h(0, 0, iArr, (int[]) bVar2.f2613a);
                    Vd.a.h(0, 0, iArr2, (int[]) bVar2.f2614b);
                    Vd.a.w((int[]) bVar2.c);
                    Vd.a.h(0, 0, (int[]) bVar2.f2613a, (int[]) bVar2.f2615d);
                    Vd.a.h(0, 0, (int[]) bVar2.f2614b, (int[]) bVar2.f2616e);
                    f5588h = new int[1920];
                    int i16 = 0;
                    int i17 = 0;
                    while (i16 < i14) {
                        e[] eVarArr = new e[i13];
                        e eVar2 = new e(5);
                        Vd.a.D((int[]) eVar2.f801b);
                        Vd.a.w((int[]) eVar2.c);
                        Vd.a.w((int[]) eVar2.f802d);
                        Vd.a.D((int[]) eVar2.f803e);
                        for (int i18 = 0; i18 < i13; i18++) {
                            c(z11, eVar2, e(bVar2), eVar2);
                            g(bVar2);
                            eVarArr[i18] = e(bVar2);
                            if (i16 + i18 != i15) {
                                for (?? r15 = z11; r15 < i14; r15++) {
                                    g(bVar2);
                                }
                            }
                        }
                        e[] eVarArr2 = new e[i14];
                        eVarArr2[0] = eVar2;
                        ?? r16 = z11;
                        int i19 = 0;
                        while (i19 < i12) {
                            int i20 = (z11 ? 1 : 0) << i19;
                            int i21 = i12;
                            int i22 = 0;
                            while (i22 < i20) {
                                r14 = r16;
                                boolean z12 = z11 ? 1 : 0;
                                e eVar3 = eVarArr2[r14 - i20];
                                e eVar4 = eVarArr[i19];
                                e eVar5 = new e(5);
                                eVarArr2[r14] = eVar5;
                                c(false, eVar3, eVar4, eVar5);
                                i22++;
                                z11 = z12 ? 1 : 0;
                                r14++;
                            }
                            r14 = r16;
                            boolean z13 = z11 ? 1 : 0;
                            i19++;
                            i12 = i21;
                            r16 = r14;
                        }
                        int i23 = i12;
                        boolean z14 = z11 ? 1 : 0;
                        int[] iArr3 = new int[80];
                        int[] iArr4 = new int[10];
                        Vd.a.h(0, 0, (int[]) eVarArr2[0].f802d, iArr4);
                        Vd.a.h(0, 0, iArr4, iArr3);
                        int i24 = 0;
                        while (true) {
                            int i25 = i24 + 1;
                            if (i25 >= 8) {
                                break;
                            }
                            Vd.a.t(iArr4, (int[]) eVarArr2[i25].f802d, iArr4);
                            Vd.a.h(0, i25 * 10, iArr4, iArr3);
                            i24 = i25;
                        }
                        Vd.a.a(iArr4, iArr4, iArr4);
                        int[] iArr5 = new int[10];
                        int[] iArr6 = new int[8];
                        Vd.a.h(0, 0, iArr4, iArr5);
                        Vd.a.v(iArr5);
                        Vd.a.m(0, 0, iArr5, iArr6);
                        Vd.a.m(5, 4, iArr5, iArr6);
                        F0.a.P(Vd.a.f5396a, iArr6, iArr6);
                        Vd.a.j(0, 0, iArr6, iArr4);
                        Vd.a.j(4, 5, iArr6, iArr4);
                        iArr4[9] = iArr4[9] & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND;
                        int[] iArr7 = new int[10];
                        while (i24 > 0) {
                            int i26 = i24 - 1;
                            Vd.a.h(i26 * 10, 0, iArr3, iArr7);
                            Vd.a.t(iArr7, iArr4, iArr7);
                            Vd.a.h(0, i24 * 10, iArr7, iArr3);
                            Vd.a.t(iArr4, (int[]) eVarArr2[i24].f802d, iArr4);
                            i24 = i26;
                        }
                        Vd.a.h(0, 0, iArr4, iArr3);
                        for (int i27 = 0; i27 < 8; i27++) {
                            e eVar6 = eVarArr2[i27];
                            int[] iArr8 = new int[10];
                            int[] iArr9 = new int[10];
                            Vd.a.h(i27 * 10, 0, iArr3, iArr9);
                            Vd.a.t((int[]) eVar6.f801b, iArr9, iArr8);
                            Vd.a.t((int[]) eVar6.c, iArr9, iArr9);
                            int[] iArr10 = new int[10];
                            int[] iArr11 = new int[10];
                            int[] iArr12 = new int[10];
                            Vd.a.c(iArr9, iArr8, iArr10, iArr11);
                            Vd.a.t(iArr8, iArr9, iArr12);
                            Vd.a.t(iArr12, f5586f, iArr12);
                            Vd.a.v(iArr10);
                            Vd.a.v(iArr11);
                            Vd.a.h(0, i17, iArr10, f5588h);
                            Vd.a.h(0, i17 + 10, iArr11, f5588h);
                            Vd.a.h(0, i17 + 20, iArr12, f5588h);
                            i17 += 30;
                        }
                        i16++;
                        i12 = i23;
                        z11 = z14 ? 1 : 0;
                        i13 = 4;
                        i14 = 8;
                        i15 = 10;
                    }
                    z10 = z11;
                    i10 = 8;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int[] iArr13 = new int[i10];
        int i28 = 0;
        while (i28 < i10) {
            int i29 = i28 * 4;
            iArr13[i28] = (bArr[i29 + 3] << 24) | (bArr[i29] & 255) | ((bArr[i29 + 1] & 255) << i10) | ((bArr[i29 + 2] & 255) << 16);
            i28++;
            i10 = 8;
        }
        com.facebook.imagepipeline.nativecode.b.k(8, (~iArr13[0]) & 1, iArr13, f5582a, iArr13);
        ?? r3 = z10;
        int i30 = 8;
        while (true) {
            i30--;
            if (i30 < 0) {
                break;
            }
            int i31 = iArr13[i30];
            iArr13[i30] = (r3 << 31) | (i31 >>> 1);
            r3 = i31;
        }
        int i32 = 0;
        while (true) {
            i11 = 7;
            if (i32 >= 8) {
                break;
            }
            iArr13[i32] = ve.a.m(ve.a.m(ve.a.m(ve.a.m(iArr13[i32], 11141290, 7), 52428, 14), 15728880, 4), 65280, 8);
            i32++;
        }
        int[] iArr14 = new int[10];
        int[] iArr15 = new int[10];
        int[] iArr16 = new int[10];
        Vd.a.D((int[]) bVar.f2613a);
        Vd.a.w((int[]) bVar.f2614b);
        Vd.a.w((int[]) bVar.c);
        Vd.a.D((int[]) bVar.f2615d);
        Vd.a.w((int[]) bVar.f2616e);
        int i33 = 28;
        while (true) {
            int i34 = i3;
            while (i34 < 8) {
                int i35 = iArr13[i34] >>> i33;
                int i36 = (i35 >>> 3) & 1;
                int i37 = (i35 ^ (-i36)) & i11;
                int i38 = i34 * 240;
                for (int i39 = i3; i39 < 8; i39++) {
                    int i40 = ((i39 ^ i37) - 1) >> 31;
                    Vd.a.f(i40, i38, f5588h, iArr14);
                    Vd.a.f(i40, i38 + 10, f5588h, iArr15);
                    Vd.a.f(i40, i38 + 20, f5588h, iArr16);
                    i38 += 30;
                }
                int i41 = 0 - i36;
                for (int i42 = i3; i42 < 10; i42++) {
                    int i43 = iArr14[i42];
                    int i44 = iArr15[i42];
                    int i45 = (i43 ^ i44) & i41;
                    iArr14[i42] = i43 ^ i45;
                    iArr15[i42] = i44 ^ i45;
                }
                for (int i46 = i3; i46 < 10; i46++) {
                    iArr16[i46] = (iArr16[i46] ^ i41) - i41;
                }
                int[] iArr17 = new int[10];
                int[] iArr18 = new int[10];
                int[] iArr19 = new int[10];
                int[] iArr20 = (int[]) bVar.f2615d;
                int[] iArr21 = new int[10];
                int[] iArr22 = new int[10];
                int[] iArr23 = (int[]) bVar.f2616e;
                int[] iArr24 = (int[]) bVar.f2614b;
                int[] iArr25 = (int[]) bVar.f2613a;
                Vd.a.c(iArr24, iArr25, iArr18, iArr17);
                Vd.a.t(iArr17, iArr15, iArr17);
                Vd.a.t(iArr18, iArr14, iArr18);
                int i47 = i33;
                Vd.a.t((int[]) bVar.f2615d, iArr23, iArr19);
                Vd.a.t(iArr19, iArr16, iArr19);
                Vd.a.c(iArr18, iArr17, iArr23, iArr20);
                int[] iArr26 = (int[]) bVar.c;
                Vd.a.c(iArr26, iArr19, iArr22, iArr21);
                Vd.a.d(iArr22);
                Vd.a.t(iArr20, iArr21, iArr25);
                Vd.a.t(iArr22, iArr23, iArr24);
                Vd.a.t(iArr21, iArr22, iArr26);
                i34++;
                i33 = i47;
                i11 = 7;
                i3 = 0;
            }
            i33 -= 4;
            if (i33 < 0) {
                return;
            }
            g(bVar);
            i11 = 7;
            i3 = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v2, types: [int] */
    /* JADX WARN: Type inference failed for: r10v30 */
    public static void m(byte[] bArr, c cVar) {
        int i3;
        int i10;
        synchronized (f5590l) {
            try {
                int i11 = 8;
                int i12 = 4;
                char c10 = ' ';
                int i13 = 5;
                i3 = 16;
                boolean z10 = true;
                i10 = 0;
                if (f5591m == null) {
                    c cVar2 = new c(8);
                    Vd.a.i(0, 0, j, (int[]) cVar2.f29910b);
                    Vd.a.i(0, 0, k, (int[]) cVar2.c);
                    int[] iArr = (int[]) cVar2.f29911d;
                    iArr[0] = 1;
                    for (int i14 = 1; i14 < 16; i14++) {
                        iArr[i14] = 0;
                    }
                    c cVarF = f(cVar2);
                    h(cVarF);
                    c[] cVarArr = new c[32];
                    cVarArr[0] = f(cVar2);
                    for (int i15 = 1; i15 < 32; i15++) {
                        c cVarF2 = f(cVarArr[i15 - 1]);
                        cVarArr[i15] = cVarF2;
                        d(false, cVarF, cVarF2);
                    }
                    f5591m = new int[2560];
                    int i16 = 0;
                    int i17 = 0;
                    while (i16 < i13) {
                        c[] cVarArr2 = new c[i13];
                        char c11 = c10;
                        c cVar3 = new c(8);
                        int[] iArr2 = (int[]) cVar3.f29910b;
                        for (int i18 = 0; i18 < 16; i18++) {
                            iArr2[i18] = 0;
                        }
                        int[] iArr3 = (int[]) cVar3.c;
                        iArr3[0] = z10 ? 1 : 0;
                        for (int i19 = z10 ? 1 : 0; i19 < 16; i19++) {
                            iArr3[i19] = 0;
                        }
                        int[] iArr4 = (int[]) cVar3.f29911d;
                        iArr4[0] = z10 ? 1 : 0;
                        for (int i20 = z10 ? 1 : 0; i20 < 16; i20++) {
                            iArr4[i20] = 0;
                        }
                        int i21 = 0;
                        while (i21 < i13) {
                            d(z10, cVar2, cVar3);
                            h(cVar2);
                            cVarArr2[i21] = f(cVar2);
                            if (i16 + i21 != i11) {
                                for (int i22 = z10 ? 1 : 0; i22 < 18; i22++) {
                                    h(cVar2);
                                }
                            }
                            i21++;
                            i13 = 5;
                        }
                        c[] cVarArr3 = new c[16];
                        cVarArr3[0] = cVar3;
                        int i23 = z10 ? 1 : 0;
                        int i24 = 0;
                        ?? r10 = z10;
                        while (i24 < i12) {
                            int i25 = r10 << i24;
                            int i26 = i12;
                            int i27 = 0;
                            while (i27 < i25) {
                                c cVarF3 = f(cVarArr3[i23 - i25]);
                                cVarArr3[i23] = cVarF3;
                                d(false, cVarArr2[i24], cVarF3);
                                i27++;
                                i23++;
                            }
                            i24++;
                            i12 = i26;
                            r10 = 1;
                        }
                        int i28 = i12;
                        int[] iArr5 = new int[256];
                        int[] iArr6 = new int[16];
                        Vd.a.i(0, 0, (int[]) cVarArr3[0].f29911d, iArr6);
                        Vd.a.i(0, 0, iArr6, iArr5);
                        int i29 = 0;
                        while (true) {
                            int i30 = i29 + 1;
                            if (i30 >= 16) {
                                break;
                            }
                            Vd.a.u(iArr6, (int[]) cVarArr3[i30].f29911d, iArr6);
                            Vd.a.i(0, i30 * 16, iArr6, iArr5);
                            i29 = i30;
                        }
                        int[] iArr7 = new int[16];
                        int[] iArr8 = new int[14];
                        Vd.a.i(0, 0, iArr6, iArr7);
                        Vd.a.y(1, iArr7);
                        Vd.a.y(-1, iArr7);
                        Vd.a.o(0, 0, iArr7, iArr8);
                        Vd.a.o(8, 7, iArr7, iArr8);
                        F0.a.P(Vd.a.f5397b, iArr8, iArr8);
                        Vd.a.k(0, 0, iArr8, iArr6);
                        Vd.a.k(7, 8, iArr8, iArr6);
                        int[] iArr9 = new int[16];
                        while (i29 > 0) {
                            int i31 = i29 - 1;
                            Vd.a.i(i31 * 16, 0, iArr5, iArr9);
                            Vd.a.u(iArr9, iArr6, iArr9);
                            Vd.a.i(0, i29 * 16, iArr9, iArr5);
                            Vd.a.u(iArr6, (int[]) cVarArr3[i29].f29911d, iArr6);
                            i29 = i31;
                        }
                        Vd.a.i(0, 0, iArr6, iArr5);
                        for (int i32 = 0; i32 < 16; i32++) {
                            c cVar4 = cVarArr3[i32];
                            Vd.a.i(i32 * 16, 0, iArr5, (int[]) cVar4.f29911d);
                            int[] iArr10 = (int[]) cVar4.f29910b;
                            Vd.a.u(iArr10, (int[]) cVar4.f29911d, iArr10);
                            int[] iArr11 = (int[]) cVar4.c;
                            Vd.a.u(iArr11, (int[]) cVar4.f29911d, iArr11);
                            Vd.a.i(0, i17, (int[]) cVar4.f29910b, f5591m);
                            Vd.a.i(0, i17 + 16, (int[]) cVar4.c, f5591m);
                            i17 += 32;
                        }
                        i16++;
                        c10 = c11;
                        i12 = i28;
                        i11 = 8;
                        i13 = 5;
                        z10 = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i33 = 15;
        int[] iArr12 = new int[15];
        for (int i34 = 0; i34 < 14; i34++) {
            int i35 = i34 * 4;
            iArr12[i34] = (bArr[i35 + 3] << 24) | (bArr[i35] & 255) | ((bArr[i35 + 1] & 255) << 8) | ((bArr[i35 + 2] & 255) << 16);
        }
        iArr12[14] = com.facebook.imagepipeline.nativecode.b.k(14, (~iArr12[0]) & 1, iArr12, f5589i, iArr12) + 4;
        int i36 = 15;
        int i37 = 0;
        while (true) {
            i36--;
            if (i36 < 0) {
                break;
            }
            int i38 = iArr12[i36];
            iArr12[i36] = (i37 << 31) | (i38 >>> 1);
            i37 = i38;
        }
        int[] iArr13 = new int[16];
        int[] iArr14 = new int[16];
        int[] iArr15 = (int[]) cVar.f29910b;
        for (int i39 = 0; i39 < 16; i39++) {
            iArr15[i39] = 0;
        }
        int[] iArr16 = (int[]) cVar.c;
        iArr16[0] = 1;
        for (int i40 = 1; i40 < 16; i40++) {
            iArr16[i40] = 0;
        }
        int[] iArr17 = (int[]) cVar.f29911d;
        iArr17[0] = 1;
        for (int i41 = 1; i41 < 16; i41++) {
            iArr17[i41] = 0;
        }
        int i42 = 17;
        while (true) {
            int i43 = i42;
            int i44 = i10;
            while (i44 < 5) {
                int i45 = i10;
                int i46 = i45;
                while (i45 < 5) {
                    i46 = (i46 & (~(1 << i45))) ^ ((iArr12[i43 >>> 5] >>> (i43 & 31)) << i45);
                    i43 += 18;
                    i45++;
                }
                int i47 = -((i46 >>> 4) & 1);
                int i48 = (i46 ^ i47) & i33;
                int i49 = i44 * 512;
                for (int i50 = i10; i50 < i3; i50++) {
                    int i51 = ((i50 ^ i48) - 1) >> 31;
                    Vd.a.g(i51, i49, f5591m, iArr13);
                    Vd.a.g(i51, i49 + 16, f5591m, iArr14);
                    i49 += 32;
                }
                int[] iArr18 = new int[i3];
                Vd.a.C(iArr18, iArr13, iArr18);
                Vd.a.g(i47, i10, iArr18, iArr13);
                int[] iArr19 = new int[i3];
                int[] iArr20 = new int[i3];
                int[] iArr21 = new int[i3];
                int[] iArr22 = new int[i3];
                int[] iArr23 = new int[i3];
                int[] iArr24 = new int[i3];
                int[] iArr25 = new int[i3];
                Vd.a.A((int[]) cVar.f29911d, iArr19);
                int[] iArr26 = (int[]) cVar.f29910b;
                Vd.a.u(iArr13, iArr26, iArr20);
                int[] iArr27 = (int[]) cVar.c;
                Vd.a.u(iArr14, iArr27, iArr21);
                Vd.a.u(iArr20, iArr21, iArr22);
                Vd.a.s(iArr22, iArr22);
                Vd.a.b(iArr19, iArr22, iArr23);
                Vd.a.C(iArr19, iArr22, iArr24);
                Vd.a.b(iArr13, iArr14, iArr19);
                Vd.a.b(iArr26, iArr27, iArr22);
                Vd.a.u(iArr19, iArr22, iArr25);
                Vd.a.b(iArr21, iArr20, iArr19);
                Vd.a.C(iArr21, iArr20, iArr22);
                Vd.a.e(iArr19);
                Vd.a.C(iArr25, iArr19, iArr25);
                int[] iArr28 = (int[]) cVar.f29911d;
                Vd.a.u(iArr25, iArr28, iArr25);
                Vd.a.u(iArr22, iArr28, iArr22);
                Vd.a.u(iArr23, iArr25, iArr26);
                Vd.a.u(iArr22, iArr24, iArr27);
                Vd.a.u(iArr23, iArr24, iArr28);
                i44++;
                i33 = 15;
                i3 = 16;
                i10 = 0;
            }
            i42--;
            if (i42 < 0) {
                return;
            }
            h(cVar);
            i33 = 15;
            i3 = 16;
            i10 = 0;
        }
    }
}
