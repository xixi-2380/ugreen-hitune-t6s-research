package p017b4;

import C4.G;
import C4.w;
import R3.k;
import R3.l;
import R3.v;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.ParserException;
import com.jieli.lib.gif.GifError;
import com.realsil.sdk.dfu.DfuException;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f13841m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f13842n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, GifError.ERR_WRONG_RECORD, 118, 130, 143, 157, 173, 190, 209, 230, 253, DfuException.ERROR_SEND_COMMAND_FAIL, HttpStatusCodesKt.HTTP_TEMP_REDIRECT, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f13843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f13844b;
    public final e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f13846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w f13847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f13848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1155y f13849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13850i;
    public long j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f13851l;

    public a(l lVar, v vVar, e eVar) throws ParserException {
        this.f13843a = lVar;
        this.f13844b = vVar;
        this.c = eVar;
        int i3 = eVar.f13865d;
        int iMax = Math.max(1, i3 / 10);
        this.f13848g = iMax;
        byte[] bArr = (byte[]) eVar.f13868g;
        int length = bArr.length;
        byte b10 = bArr[0];
        byte b11 = bArr[1];
        int i10 = ((bArr[3] & 255) << 8) | (bArr[2] & 255);
        this.f13845d = i10;
        int i11 = eVar.c;
        int i12 = eVar.f13866e;
        int i13 = (((i12 - (i11 * 4)) * 8) / (eVar.f13867f * i11)) + 1;
        if (i10 != i13) {
            StringBuilder sb2 = new StringBuilder(56);
            sb2.append("Expected frames per block: ");
            sb2.append(i13);
            sb2.append("; got: ");
            sb2.append(i10);
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
        int iE = G.e(iMax, i10);
        this.f13846e = new byte[iE * i12];
        this.f13847f = new w(i10 * 2 * i11 * iE);
        int i14 = ((i12 * i3) * 8) / i10;
        C1154x c1154x = new C1154x();
        c1154x.k = "audio/raw";
        c1154x.f20938f = i14;
        c1154x.f20939g = i14;
        c1154x.f20942l = iMax * 2 * i11;
        c1154x.x = i11;
        c1154x.f20953y = i3;
        c1154x.f20954z = 2;
        this.f13849h = new C1155y(c1154x);
    }

    @Override // p017b4.b
    public final void a(int i3, long j) {
        this.f13843a.l(new f(this.c, this.f13845d, i3, j));
        this.f13844b.a(this.f13849h);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:37:0x0135  */
    /* JADX WARN: Code duplicated, block: B:43:0x0045 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x010b A[EDGE_INSN: B:47:0x010b->B:35:0x010b BREAK  A[LOOP:1: B:17:0x004b->B:34:0x0101], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003c -> B:4:0x0020). Please report as a decompilation issue!!! */
    @Override // p017b4.b
    public final boolean b(k kVar, long j) {
        byte[] bArr;
        int i3;
        int i10;
        int i11;
        w wVar;
        int i12;
        int i13;
        int i14;
        byte[] bArr2;
        int i15;
        int i16;
        int iG;
        int iMin;
        int[] iArr;
        int i17;
        int i18;
        int i19;
        byte b10;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26 = this.k;
        e eVar = this.c;
        int i27 = i26 / (eVar.c * 2);
        int i28 = this.f13848g;
        int i29 = this.f13845d;
        int iE = G.e(i28 - i27, i29);
        int i30 = eVar.f13866e;
        int i31 = iE * i30;
        boolean z10 = j == 0;
        while (true) {
            bArr = this.f13846e;
            if (z10 && (i24 = this.f13850i) < i31) {
                i25 = kVar.read(bArr, this.f13850i, (int) Math.min(i31 - i24, j));
                if (i25 == -1) {
                    break;
                }
                this.f13850i += i25;
                bArr = this.f13846e;
                if (z10) {
                }
            }
            i3 = this.f13850i / i30;
            if (i3 > 0) {
                i11 = 0;
                while (true) {
                    wVar = this.f13847f;
                    if (i11 < i3) {
                        break;
                    }
                    i13 = 0;
                    while (true) {
                        i14 = eVar.c;
                        if (i13 < i14) {
                            bArr2 = wVar.f646b;
                            int i32 = (i13 * 4) + (i11 * i30);
                            i15 = (i14 * 4) + i32;
                            i16 = (i30 / i14) - 4;
                            iG = (short) ((bArr[i32] & 255) | ((bArr[i32 + 1] & 255) << 8));
                            int i33 = i3;
                            iMin = Math.min(bArr[i32 + 2] & 255, 88);
                            iArr = f13842n;
                            i17 = iArr[iMin];
                            i18 = ((i11 * i29 * i14) + i13) * 2;
                            bArr2[i18] = (byte) (iG & 255);
                            bArr2[i18 + 1] = (byte) (iG >> 8);
                            int i34 = i11;
                            i19 = 0;
                            while (i19 < i16 * 2) {
                                b10 = bArr[((i19 / 8) * i14 * 4) + i15 + ((i19 / 2) % 4)];
                                i20 = i19;
                                i21 = b10 & 255;
                                if (i20 % 2 == 0) {
                                    i22 = b10 & 15;
                                } else {
                                    i22 = i21 >> 4;
                                }
                                i23 = ((((i22 & 7) * 2) + 1) * i17) >> 3;
                                if ((i22 & 8) != 0) {
                                    i23 = -i23;
                                }
                                iG = G.g(iG + i23, -32768, 32767);
                                i18 = (i14 * 2) + i18;
                                bArr2[i18] = (byte) (iG & 255);
                                bArr2[i18 + 1] = (byte) (iG >> 8);
                                iMin = G.g(iMin + f13841m[i22], 0, 88);
                                i17 = iArr[iMin];
                                i19 = i20 + 1;
                            }
                            i13++;
                            i3 = i33;
                            i11 = i34;
                        }
                    }
                    i11++;
                }
                int i35 = i3;
                int i36 = i29 * i35 * 2 * eVar.c;
                wVar.A(0);
                wVar.z(i36);
                this.f13850i -= i35 * i30;
                int i37 = wVar.f647d;
                this.f13844b.c(i37, wVar);
                i12 = this.k + i37;
                this.k = i12;
                if (i12 / (eVar.c * 2) >= i28) {
                    d(i28);
                }
            }
            if (z10 && (i10 = this.k / (eVar.c * 2)) > 0) {
                d(i10);
            }
            return z10;
        }
        while (true) {
            bArr = this.f13846e;
            if (z10) {
            }
            i3 = this.f13850i / i30;
            if (i3 > 0) {
                i11 = 0;
                while (true) {
                    wVar = this.f13847f;
                    if (i11 < i3) {
                        break;
                        break;
                    }
                    i13 = 0;
                    while (true) {
                        i14 = eVar.c;
                        if (i13 < i14) {
                            bArr2 = wVar.f646b;
                            int i38 = (i13 * 4) + (i11 * i30);
                            i15 = (i14 * 4) + i38;
                            i16 = (i30 / i14) - 4;
                            iG = (short) ((bArr[i38] & 255) | ((bArr[i38 + 1] & 255) << 8));
                            int i39 = i3;
                            iMin = Math.min(bArr[i38 + 2] & 255, 88);
                            iArr = f13842n;
                            i17 = iArr[iMin];
                            i18 = ((i11 * i29 * i14) + i13) * 2;
                            bArr2[i18] = (byte) (iG & 255);
                            bArr2[i18 + 1] = (byte) (iG >> 8);
                            int i310 = i11;
                            i19 = 0;
                            while (i19 < i16 * 2) {
                                b10 = bArr[((i19 / 8) * i14 * 4) + i15 + ((i19 / 2) % 4)];
                                i20 = i19;
                                i21 = b10 & 255;
                                if (i20 % 2 == 0) {
                                    i22 = b10 & 15;
                                } else {
                                    i22 = i21 >> 4;
                                }
                                i23 = ((((i22 & 7) * 2) + 1) * i17) >> 3;
                                if ((i22 & 8) != 0) {
                                    i23 = -i23;
                                }
                                iG = G.g(iG + i23, -32768, 32767);
                                i18 = (i14 * 2) + i18;
                                bArr2[i18] = (byte) (iG & 255);
                                bArr2[i18 + 1] = (byte) (iG >> 8);
                                iMin = G.g(iMin + f13841m[i22], 0, 88);
                                i17 = iArr[iMin];
                                i19 = i20 + 1;
                            }
                            i13++;
                            i3 = i39;
                            i11 = i310;
                        }
                    }
                    i11++;
                }
                int i311 = i3;
                int i312 = i29 * i311 * 2 * eVar.c;
                wVar.A(0);
                wVar.z(i312);
                this.f13850i -= i311 * i30;
                int i313 = wVar.f647d;
                this.f13844b.c(i313, wVar);
                i12 = this.k + i313;
                this.k = i12;
                if (i12 / (eVar.c * 2) >= i28) {
                    d(i28);
                }
            }
            if (z10) {
                d(i10);
            }
            return z10;
            this.f13850i += i25;
        }
    }

    @Override // p017b4.b
    public final void c(long j) {
        this.f13850i = 0;
        this.j = j;
        this.k = 0;
        this.f13851l = 0L;
    }

    public final void d(int i3) {
        long j = this.j;
        long j2 = this.f13851l;
        e eVar = this.c;
        long jU = j + G.u(j2, 1000000L, eVar.f13865d);
        int i10 = i3 * 2 * eVar.c;
        this.f13844b.d(jU, 1, i10, this.k - i10, null);
        this.f13851l += (long) i3;
        this.k -= i10;
    }
}
