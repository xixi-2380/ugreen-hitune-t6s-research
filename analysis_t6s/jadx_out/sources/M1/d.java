package M1;

import android.graphics.Bitmap;
import android.util.Log;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.bumptech.glide.load.engine.bitmap_recycle.f;
import com.google.android.exoplayer2.AbstractC1141j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f3298a;
    public final X1.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ByteBuffer f3300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f3301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public short[] f3302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f3303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f3304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f3305i;
    public final int[] j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f3306l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bitmap f3307m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f3308n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3309o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3310p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f3311q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f3312r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Boolean f3313s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f3299b = new int[256];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Bitmap.Config f3314t = Bitmap.Config.ARGB_8888;

    public d(X1.b bVar, b bVar2, ByteBuffer byteBuffer, int i3) {
        this.c = bVar;
        this.f3306l = new b();
        synchronized (this) {
            try {
                if (i3 <= 0) {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i3);
                }
                int iHighestOneBit = Integer.highestOneBit(i3);
                this.f3309o = 0;
                this.f3306l = bVar2;
                this.k = -1;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.f3300d = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.f3300d.order(ByteOrder.LITTLE_ENDIAN);
                this.f3308n = false;
                Iterator it = bVar2.f3290e.iterator();
                while (it.hasNext()) {
                    if (((a) it.next()).f3284g == 3) {
                        this.f3308n = true;
                        break;
                    }
                }
                this.f3310p = iHighestOneBit;
                int i10 = bVar2.f3291f;
                this.f3312r = i10 / iHighestOneBit;
                int i11 = bVar2.f3292g;
                this.f3311q = i11 / iHighestOneBit;
                int i12 = i10 * i11;
                f fVar = (f) this.c.c;
                this.f3305i = fVar == null ? new byte[i12] : (byte[]) fVar.c(i12, byte[].class);
                X1.b bVar3 = this.c;
                int i13 = this.f3312r * this.f3311q;
                f fVar2 = (f) bVar3.c;
                this.j = fVar2 == null ? new int[i13] : (int[]) fVar2.c(i13, int[].class);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Bitmap a() {
        Boolean bool = this.f3313s;
        Bitmap bitmapC = ((com.bumptech.glide.load.engine.bitmap_recycle.a) this.c.f5600b).c(this.f3312r, this.f3311q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f3314t);
        bitmapC.setHasAlpha(true);
        return bitmapC;
    }

    public final synchronized Bitmap b() {
        try {
            if (this.f3306l.c <= 0 || this.k < 0) {
                if (Log.isLoggable(LinkFormat.DOMAIN, 3)) {
                    Log.d(LinkFormat.DOMAIN, "Unable to decode frame, frameCount=" + this.f3306l.c + ", framePointer=" + this.k);
                }
                this.f3309o = 1;
            }
            int i3 = this.f3309o;
            if (i3 != 1 && i3 != 2) {
                this.f3309o = 0;
                if (this.f3301e == null) {
                    f fVar = (f) this.c.c;
                    this.f3301e = fVar == null ? new byte[255] : (byte[]) fVar.c(255, byte[].class);
                }
                a aVar = (a) this.f3306l.f3290e.get(this.k);
                int i10 = this.k - 1;
                a aVar2 = i10 >= 0 ? (a) this.f3306l.f3290e.get(i10) : null;
                int[] iArr = aVar.k;
                if (iArr == null) {
                    iArr = this.f3306l.f3287a;
                }
                this.f3298a = iArr;
                if (iArr == null) {
                    if (Log.isLoggable(LinkFormat.DOMAIN, 3)) {
                        Log.d(LinkFormat.DOMAIN, "No valid color table found for frame #" + this.k);
                    }
                    this.f3309o = 1;
                    return null;
                }
                if (aVar.f3283f) {
                    System.arraycopy(iArr, 0, this.f3299b, 0, iArr.length);
                    int[] iArr2 = this.f3299b;
                    this.f3298a = iArr2;
                    iArr2[aVar.f3285h] = 0;
                    if (aVar.f3284g == 2 && this.k == 0) {
                        this.f3313s = Boolean.TRUE;
                    }
                }
                return d(aVar, aVar2);
            }
            if (Log.isLoggable(LinkFormat.DOMAIN, 3)) {
                Log.d(LinkFormat.DOMAIN, "Unable to decode frame, status=" + this.f3309o);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f3314t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:98:0x01dc A[PHI: r5
  0x01dc: PHI (r5v24 int) = (r5v18 int), (r5v26 int), (r5v26 int) binds: [B:93:0x01c8, B:95:0x01d3, B:96:0x01d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v31, types: [short] */
    /* JADX WARN: Type inference failed for: r6v33 */
    public final Bitmap d(a aVar, a aVar2) {
        byte b10;
        int i3;
        int i10;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        short s10;
        int i14;
        Bitmap bitmap;
        int i15;
        X1.b bVar = this.c;
        byte b11 = 0;
        int[] iArr2 = this.j;
        if (aVar2 == null) {
            Bitmap bitmap2 = this.f3307m;
            if (bitmap2 != null) {
                ((com.bumptech.glide.load.engine.bitmap_recycle.a) bVar.f5600b).e(bitmap2);
            }
            this.f3307m = null;
            Arrays.fill(iArr2, 0);
        }
        if (aVar2 != null && aVar2.f3284g == 3 && this.f3307m == null) {
            Arrays.fill(iArr2, 0);
        }
        if (aVar2 != null && (i14 = aVar2.f3284g) > 0) {
            if (i14 == 2) {
                if (aVar.f3283f) {
                    i15 = 0;
                } else {
                    b bVar2 = this.f3306l;
                    i15 = bVar2.k;
                    if (aVar.k != null && bVar2.j == aVar.f3285h) {
                        i15 = 0;
                    }
                }
                int i16 = aVar2.f3281d;
                int i17 = this.f3310p;
                int i18 = i16 / i17;
                int i19 = aVar2.f3280b / i17;
                int i20 = aVar2.c / i17;
                int i21 = aVar2.f3279a / i17;
                int i22 = this.f3312r;
                int i23 = (i19 * i22) + i21;
                int i24 = (i18 * i22) + i23;
                while (i23 < i24) {
                    int i25 = i23 + i20;
                    for (int i26 = i23; i26 < i25; i26++) {
                        iArr2[i26] = i15;
                    }
                    i23 += this.f3312r;
                }
            } else if (i14 == 3 && (bitmap = this.f3307m) != null) {
                int i27 = this.f3311q;
                int i28 = this.f3312r;
                bitmap.getPixels(iArr2, 0, i28, 0, 0, i28, i27);
            }
        }
        this.f3300d.position(aVar.j);
        int i29 = aVar.c * aVar.f3281d;
        byte[] bArr = this.f3305i;
        if (bArr == null || bArr.length < i29) {
            f fVar = (f) bVar.c;
            this.f3305i = fVar == null ? new byte[i29] : (byte[]) fVar.c(i29, byte[].class);
        }
        byte[] bArr2 = this.f3305i;
        if (this.f3302f == null) {
            this.f3302f = new short[4096];
        }
        short[] sArr = this.f3302f;
        if (this.f3303g == null) {
            this.f3303g = new byte[4096];
        }
        byte[] bArr3 = this.f3303g;
        if (this.f3304h == null) {
            this.f3304h = new byte[4097];
        }
        byte[] bArr4 = this.f3304h;
        int i30 = this.f3300d.get() & 255;
        int i31 = 1;
        int i32 = 1 << i30;
        int i33 = i32 + 1;
        int i34 = i32 + 2;
        int i35 = i30 + 1;
        int i36 = (1 << i35) - 1;
        int i37 = 0;
        while (i37 < i32) {
            sArr[i37] = 0;
            bArr3[i37] = (byte) i37;
            i37++;
            i31 = i31;
        }
        int i38 = i31;
        byte[] bArr5 = this.f3301e;
        int i39 = 0;
        int i40 = 0;
        int i41 = 0;
        int i42 = 0;
        int i43 = 0;
        int i44 = 0;
        int i45 = 0;
        int i46 = 0;
        int i47 = i35;
        int i48 = i34;
        int i49 = i36;
        int i50 = -1;
        while (true) {
            if (i39 >= i29) {
                iArr2 = iArr2;
                b10 = b11;
                break;
            }
            if (i40 == 0) {
                i13 = -1;
                int i51 = this.f3300d.get() & 255;
                if (i51 > 0) {
                    ByteBuffer byteBuffer = this.f3300d;
                    byteBuffer.get(this.f3301e, 0, Math.min(i51, byteBuffer.remaining()));
                }
                if (i51 <= 0) {
                    this.f3309o = 3;
                    b10 = 0;
                    break;
                }
                i40 = i51;
                i41 = 0;
            } else {
                sArr = sArr;
                iArr2 = iArr2;
                i13 = -1;
            }
            i43 += (bArr5[i41] & 255) << i42;
            i41++;
            i40--;
            i42 += 8;
            i48 = i48;
            int i52 = i47;
            i50 = i50;
            i45 = i45;
            while (true) {
                i42 = i42;
                if (i42 < i52) {
                    i47 = i52;
                    b11 = 0;
                    break;
                }
                int i53 = i43 & i49;
                i43 >>= i52;
                i42 -= i52;
                if (i53 == i32) {
                    i52 = i35;
                    i48 = i34;
                    i49 = i36;
                    i42 = i42;
                    i50 = i13;
                } else {
                    if (i53 == i33) {
                        i47 = i52;
                        b11 = 0;
                        break;
                    }
                    int i54 = i52;
                    if (i50 == i13) {
                        bArr2[i44] = bArr3[i53];
                        i44++;
                        i39++;
                        i50 = i53;
                        i45 = i50;
                        i52 = i54;
                    } else {
                        if (i53 >= i48) {
                            bArr4[i46] = (byte) i45;
                            i46++;
                            s10 = i50;
                        } else {
                            s10 = i53;
                        }
                        while (s10 >= i32) {
                            bArr4[i46] = bArr3[s10];
                            i46++;
                            s10 = sArr[s10];
                        }
                        i45 = bArr3[s10] & 255;
                        byte b12 = (byte) i45;
                        bArr2[i44] = b12;
                        while (true) {
                            i44++;
                            i39++;
                            if (i46 <= 0) {
                                break;
                            }
                            i46--;
                            bArr2[i44] = bArr4[i46];
                        }
                        if (i48 < 4096) {
                            sArr[i48] = (short) i50;
                            bArr3[i48] = b12;
                            i48++;
                            if ((i48 & i49) != 0 || i48 >= 4096) {
                                i52 = i54;
                            } else {
                                i52 = i54 + 1;
                                i49 += i48;
                            }
                        } else {
                            i52 = i54;
                        }
                        i50 = i53;
                    }
                    i13 = -1;
                }
            }
        }
        Arrays.fill(bArr2, i44, i29, b10);
        if (aVar.f3282e || this.f3310p != i38) {
            int i55 = aVar.f3281d;
            int i56 = this.f3310p;
            int i57 = i55 / i56;
            int i58 = aVar.f3280b / i56;
            int i59 = aVar.c / i56;
            int i60 = aVar.f3279a / i56;
            boolean z10 = this.k == 0;
            byte[] bArr6 = this.f3305i;
            int[] iArr3 = this.f3298a;
            Boolean bool = this.f3313s;
            int i61 = 8;
            int i62 = 0;
            int i63 = 1;
            int i64 = 0;
            while (i64 < i57) {
                if (aVar.f3282e) {
                    if (i62 >= i57) {
                        i63++;
                        if (i63 == 2) {
                            i62 = 4;
                        } else if (i63 == 3) {
                            i61 = 4;
                            i62 = 2;
                        } else if (i63 == 4) {
                            i62 = 1;
                            i61 = 2;
                        }
                    }
                    i3 = i62 + i61;
                } else {
                    i3 = i62;
                    i62 = i64;
                }
                int i65 = i62 + i58;
                int i66 = i57;
                boolean z11 = i56 == 1;
                if (i65 < this.f3311q) {
                    int i67 = this.f3312r;
                    int i68 = i65 * i67;
                    int i69 = i68 + i60;
                    int i70 = i69 + i59;
                    int i71 = i68 + i67;
                    if (i71 < i70) {
                        i70 = i71;
                    }
                    int i72 = i64 * i56 * aVar.c;
                    int[] iArr4 = this.j;
                    if (z11) {
                        while (i69 < i70) {
                            int i73 = i69;
                            int i74 = iArr3[bArr6[i72] & 255];
                            if (i74 != 0) {
                                iArr4[i73] = i74;
                            } else if (z10 && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i72 += i56;
                            i69 = i73 + 1;
                        }
                    } else {
                        int iA = AbstractC1141j.a(i70, i69, i56, i72);
                        while (i69 < i70) {
                            int i75 = i69;
                            int i76 = aVar.c;
                            int i77 = i56;
                            int i78 = i72;
                            int i79 = 0;
                            int i80 = 0;
                            int i81 = 0;
                            int i82 = 0;
                            int i83 = 0;
                            while (true) {
                                if (i78 >= this.f3310p + i72) {
                                    i11 = i70;
                                    break;
                                }
                                byte[] bArr7 = this.f3305i;
                                i11 = i70;
                                if (i78 >= bArr7.length || i78 >= iA) {
                                    break;
                                }
                                int i84 = this.f3298a[bArr7[i78] & 255];
                                if (i84 != 0) {
                                    i79 += (i84 >> 24) & 255;
                                    i80 += (i84 >> 16) & 255;
                                    i81 += (i84 >> 8) & 255;
                                    i82 += i84 & 255;
                                    i83++;
                                }
                                i78++;
                                i70 = i11;
                            }
                            int i85 = i72 + i76;
                            int i86 = i85;
                            while (i86 < this.f3310p + i85) {
                                byte[] bArr8 = this.f3305i;
                                int i87 = i85;
                                if (i86 >= bArr8.length || i86 >= iA) {
                                    break;
                                }
                                int i88 = this.f3298a[bArr8[i86] & 255];
                                if (i88 != 0) {
                                    i79 += (i88 >> 24) & 255;
                                    i80 += (i88 >> 16) & 255;
                                    i81 += (i88 >> 8) & 255;
                                    i82 += i88 & 255;
                                    i83++;
                                }
                                i86++;
                                i85 = i87;
                            }
                            int i89 = i83 == 0 ? 0 : ((i79 / i83) << 24) | ((i80 / i83) << 16) | ((i81 / i83) << 8) | (i82 / i83);
                            if (i89 != 0) {
                                iArr4[i75] = i89;
                            } else if (z10 && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i72 += i77;
                            i69 = i75 + 1;
                            i56 = i77;
                            i70 = i11;
                        }
                    }
                    i10 = i56;
                } else {
                    i10 = i56;
                }
                i64++;
                i62 = i3;
                i57 = i66;
                i59 = i59;
                i58 = i58;
                i56 = i10;
            }
            if (this.f3313s == null) {
                this.f3313s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
            }
        } else {
            int i90 = aVar.f3281d;
            int i91 = aVar.f3280b;
            int i92 = aVar.c;
            int i93 = aVar.f3279a;
            byte b13 = this.k == 0 ? (byte) 1 : b10;
            byte[] bArr9 = this.f3305i;
            int[] iArr5 = this.f3298a;
            byte b14 = -1;
            for (int i94 = b10; i94 < i90; i94++) {
                int i95 = this.f3312r;
                int i96 = (i94 + i91) * i95;
                int i97 = i96 + i93;
                int i98 = i97 + i92;
                int i99 = i96 + i95;
                if (i99 < i98) {
                    i98 = i99;
                }
                int i100 = aVar.c * i94;
                while (i97 < i98) {
                    byte b15 = bArr9[i100];
                    int i101 = b15 & 255;
                    if (i101 != b14) {
                        int i102 = iArr5[i101];
                        if (i102 != 0) {
                            this.j[i97] = i102;
                        } else {
                            b14 = b15;
                        }
                    }
                    i100++;
                    i97++;
                }
            }
            Boolean bool2 = this.f3313s;
            this.f3313s = Boolean.valueOf((bool2 != null && bool2.booleanValue()) || !(this.f3313s != null || b13 == 0 || b14 == -1));
        }
        if (this.f3308n && ((i12 = aVar.f3284g) == 0 || i12 == 1)) {
            if (this.f3307m == null) {
                this.f3307m = a();
            }
            Bitmap bitmap3 = this.f3307m;
            int i103 = this.f3311q;
            int i104 = this.f3312r;
            iArr = iArr2;
            bitmap3.setPixels(iArr, 0, i104, 0, 0, i104, i103);
        } else {
            iArr = iArr2;
        }
        Bitmap bitmapA = a();
        int i105 = this.f3311q;
        int i106 = this.f3312r;
        bitmapA.setPixels(iArr, 0, i106, 0, 0, i106, i105);
        return bitmapA;
    }
}
