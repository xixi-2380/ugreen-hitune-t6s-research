package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.PreferredColorSpace;
import com.iflytek.sparkchain.utils.DataUtil;
import com.realsil.sdk.dfu.DfuException;
import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final N1.f f19540f = N1.f.a(DecodeFormat.DEFAULT, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final N1.f f19541g = new N1.f("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", null, N1.f.f3512e);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final N1.f f19542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final N1.f f19543i;
    public static final Set j;
    public static final b3.s k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Set f19544l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ArrayDeque f19545m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.a f19546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DisplayMetrics f19547b;
    public final com.bumptech.glide.load.engine.bitmap_recycle.f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f19548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f19549e = u.a();

    static {
        m mVar = m.f19533b;
        Boolean bool = Boolean.FALSE;
        f19542h = N1.f.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        f19543i = N1.f.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        j = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        k = new b3.s(14);
        f19544l = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser$ImageType.JPEG, ImageHeaderParser$ImageType.PNG_A, ImageHeaderParser$ImageType.PNG));
        char[] cArr = p071f2.n.f30308a;
        f19545m = new ArrayDeque(0);
    }

    public o(ArrayList arrayList, DisplayMetrics displayMetrics, com.bumptech.glide.load.engine.bitmap_recycle.a aVar, com.bumptech.glide.load.engine.bitmap_recycle.f fVar) {
        this.f19548d = arrayList;
        p071f2.f.c(displayMetrics, "Argument must not be null");
        this.f19547b = displayMetrics;
        p071f2.f.c(aVar, "Argument must not be null");
        this.f19546a = aVar;
        p071f2.f.c(fVar, "Argument must not be null");
        this.c = fVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        throw r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap c(com.bumptech.glide.load.resource.bitmap.v r9, android.graphics.BitmapFactory.Options r10, com.bumptech.glide.load.resource.bitmap.n r11, com.bumptech.glide.load.engine.bitmap_recycle.a r12) {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r10.inJustDecodeBounds
            if (r1 != 0) goto Lc
            r11.n()
            r9.e()
        Lc:
            int r1 = r10.outWidth
            int r2 = r10.outHeight
            java.lang.String r3 = r10.outMimeType
            java.util.concurrent.locks.Lock r4 = com.bumptech.glide.load.resource.bitmap.A.f19509d
            r4.lock()
            android.graphics.Bitmap r9 = r9.a(r10)     // Catch: java.lang.IllegalArgumentException -> L1f java.lang.Throwable -> L66
            r4.unlock()
            return r9
        L1f:
            r4 = move-exception
            java.io.IOException r5 = new java.io.IOException     // Catch: java.lang.Throwable -> L66
            java.lang.String r6 = "Exception decoding bitmap, outWidth: "
            java.lang.String r7 = ", outHeight: "
            java.lang.String r8 = ", outMimeType: "
            java.lang.StringBuilder r1 = androidx.media3.common.d.l(r1, r2, r6, r7, r8)     // Catch: java.lang.Throwable -> L66
            r1.append(r3)     // Catch: java.lang.Throwable -> L66
            java.lang.String r2 = ", inBitmap: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L66
            android.graphics.Bitmap r2 = r10.inBitmap     // Catch: java.lang.Throwable -> L66
            java.lang.String r2 = d(r2)     // Catch: java.lang.Throwable -> L66
            r1.append(r2)     // Catch: java.lang.Throwable -> L66
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L66
            r5.<init>(r1, r4)     // Catch: java.lang.Throwable -> L66
            r1 = 3
            boolean r1 = android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L66
            if (r1 == 0) goto L50
            java.lang.String r1 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r1, r5)     // Catch: java.lang.Throwable -> L66
        L50:
            android.graphics.Bitmap r0 = r10.inBitmap     // Catch: java.lang.Throwable -> L66
            if (r0 == 0) goto L65
            r12.e(r0)     // Catch: java.io.IOException -> L64 java.lang.Throwable -> L66
            r0 = 0
            r10.inBitmap = r0     // Catch: java.io.IOException -> L64 java.lang.Throwable -> L66
            android.graphics.Bitmap r9 = c(r9, r10, r11, r12)     // Catch: java.io.IOException -> L64 java.lang.Throwable -> L66
            java.util.concurrent.locks.Lock r10 = com.bumptech.glide.load.resource.bitmap.A.f19509d
            r10.unlock()
            return r9
        L64:
            throw r5     // Catch: java.lang.Throwable -> L66
        L65:
            throw r5     // Catch: java.lang.Throwable -> L66
        L66:
            r9 = move-exception
            java.util.concurrent.locks.Lock r10 = com.bumptech.glide.load.resource.bitmap.A.f19509d
            r10.unlock()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.o.c(com.bumptech.glide.load.resource.bitmap.v, android.graphics.BitmapFactory$Options, com.bumptech.glide.load.resource.bitmap.n, com.bumptech.glide.load.engine.bitmap_recycle.a):android.graphics.Bitmap");
    }

    public static String d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static void e(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public final C1042d a(v vVar, int i3, int i10, N1.g gVar, n nVar) {
        ArrayDeque arrayDeque;
        BitmapFactory.Options options;
        byte[] bArr = (byte[]) this.c.c(DataUtil.SIZE_64K, byte[].class);
        synchronized (o.class) {
            arrayDeque = f19545m;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                e(options);
            }
        }
        options.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) gVar.c(f19540f);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) gVar.c(f19541g);
        m mVar = (m) gVar.c(m.f19537g);
        boolean zBooleanValue = ((Boolean) gVar.c(f19542h)).booleanValue();
        N1.f fVar = f19543i;
        try {
            C1042d c1042dB = C1042d.b(b(vVar, options, mVar, decodeFormat, preferredColorSpace, gVar.c(fVar) != null && ((Boolean) gVar.c(fVar)).booleanValue(), i3, i10, zBooleanValue, nVar), this.f19546a);
            e(options);
            synchronized (arrayDeque) {
                arrayDeque.offer(options);
            }
            return c1042dB;
        } finally {
            e(options);
            ArrayDeque arrayDeque2 = f19545m;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(options);
                this.c.i(bArr);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:102:0x023c  */
    /* JADX WARN: Code duplicated, block: B:115:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:163:0x0394  */
    /* JADX WARN: Code duplicated, block: B:85:0x0197  */
    /* JADX WARN: Code duplicated, block: B:86:0x019a  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:97:0x01dd  */
    public final Bitmap b(v vVar, BitmapFactory.Options options, m mVar, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z10, int i3, int i10, boolean z11, n nVar) {
        int i11;
        boolean z12;
        int i12;
        int i13;
        int i14;
        String str;
        String str2;
        com.bumptech.glide.load.engine.bitmap_recycle.a aVar;
        int i15;
        boolean zHasAlpha;
        boolean z13;
        int iRound;
        int i16;
        com.bumptech.glide.load.engine.bitmap_recycle.a aVar2;
        Bitmap bitmap;
        ColorSpace colorSpace;
        Bitmap.Config config;
        int i17;
        int i18;
        int iFloor;
        int iFloor2;
        int iRound2;
        int iRound3;
        double dB;
        double d10;
        int i19;
        int i20;
        double d11;
        int i21;
        int i22 = p071f2.h.f30298b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        options.inJustDecodeBounds = true;
        com.bumptech.glide.load.engine.bitmap_recycle.a aVar3 = this.f19546a;
        c(vVar, options, nVar, aVar3);
        options.inJustDecodeBounds = false;
        int[] iArr = {options.outWidth, options.outHeight};
        int i23 = iArr[0];
        int i24 = iArr[1];
        String str3 = options.outMimeType;
        boolean z14 = (i23 == -1 || i24 == -1) ? false : z10;
        int iG = vVar.g();
        switch (iG) {
            case 3:
            case 4:
                i11 = 180;
                break;
            case 5:
            case 6:
                i11 = 90;
                break;
            case 7:
            case 8:
                i11 = DfuException.ERROR_READ_DEVICE_INFO_ERROR;
                break;
            default:
                i11 = 0;
                break;
        }
        switch (iG) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z12 = true;
                break;
            default:
                z12 = false;
                break;
        }
        if (i3 == Integer.MIN_VALUE) {
            if (i11 != 90) {
                i12 = DfuException.ERROR_READ_DEVICE_INFO_ERROR;
                if (i11 != 270) {
                    i13 = i23;
                }
            } else {
                i12 = DfuException.ERROR_READ_DEVICE_INFO_ERROR;
            }
            i13 = i24;
        } else {
            i12 = DfuException.ERROR_READ_DEVICE_INFO_ERROR;
            i13 = i3;
        }
        if (i10 == Integer.MIN_VALUE) {
            i14 = (i11 == 90 || i11 == i12) ? i23 : i24;
        } else {
            i14 = i10;
        }
        ImageHeaderParser$ImageType imageHeaderParser$ImageTypeJ = vVar.j();
        boolean z15 = z14;
        if (i23 <= 0 || i24 <= 0) {
            str = ", density: ";
            str2 = ", target density: ";
            aVar = aVar3;
            i15 = i13;
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Unable to determine dimensions for: " + imageHeaderParser$ImageTypeJ + " with target [" + i15 + "x" + i14 + "]");
            }
        } else {
            if (i11 == 90 || i11 == 270) {
                i17 = i24;
                i18 = i23;
            } else {
                i18 = i24;
                i17 = i23;
            }
            i15 = i13;
            float fB = mVar.b(i17, i18, i15, i14);
            if (fB <= CropImageView.DEFAULT_ASPECT_RATIO) {
                StringBuilder sb2 = new StringBuilder("Cannot scale with factor: ");
                sb2.append(fB);
                sb2.append(" from: ");
                sb2.append(mVar);
                sb2.append(", source: [");
                androidx.media3.common.d.B(sb2, i23, "x", i24, "], target: [");
                throw new IllegalArgumentException(androidx.compose.foundation.text.o.q(sb2, i15, "x", i14, "]"));
            }
            DownsampleStrategy$SampleSizeRounding downsampleStrategy$SampleSizeRoundingA = mVar.a(i17, i18, i15, i14);
            if (downsampleStrategy$SampleSizeRoundingA == null) {
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            int i25 = i11;
            float f10 = i17;
            int i26 = i17;
            float f11 = i18;
            int i27 = i18;
            int i28 = (int) (((double) (fB * f11)) + 0.5d);
            int i29 = i26 / ((int) (((double) (fB * f10)) + 0.5d));
            int i30 = i27 / i28;
            DownsampleStrategy$SampleSizeRounding downsampleStrategy$SampleSizeRounding = DownsampleStrategy$SampleSizeRounding.MEMORY;
            int iMax = Math.max(1, Integer.highestOneBit(downsampleStrategy$SampleSizeRoundingA == downsampleStrategy$SampleSizeRounding ? Math.max(i29, i30) : Math.min(i29, i30)));
            if (downsampleStrategy$SampleSizeRoundingA == downsampleStrategy$SampleSizeRounding && iMax < 1.0f / fB) {
                iMax <<= 1;
            }
            options.inSampleSize = iMax;
            if (imageHeaderParser$ImageTypeJ == ImageHeaderParser$ImageType.JPEG) {
                float fMin = Math.min(iMax, 8);
                float f12 = f11 / fMin;
                iFloor = (int) Math.ceil(f10 / fMin);
                iFloor2 = (int) Math.ceil(f12);
                int i31 = iMax / 8;
                if (i31 > 0) {
                    iFloor /= i31;
                    iFloor2 /= i31;
                }
            } else {
                if (imageHeaderParser$ImageTypeJ == ImageHeaderParser$ImageType.PNG || imageHeaderParser$ImageTypeJ == ImageHeaderParser$ImageType.PNG_A) {
                    float f13 = iMax;
                    float f14 = f11 / f13;
                    iFloor = (int) Math.floor(f10 / f13);
                    iFloor2 = (int) Math.floor(f14);
                } else if (imageHeaderParser$ImageTypeJ.isWebp()) {
                    float f15 = iMax;
                    iRound3 = Math.round(f10 / f15);
                    iRound2 = Math.round(f11 / f15);
                } else if (i26 % iMax == 0 && i27 % iMax == 0) {
                    iRound3 = i26 / iMax;
                    iRound2 = i27 / iMax;
                } else {
                    options.inJustDecodeBounds = true;
                    c(vVar, options, nVar, aVar3);
                    options.inJustDecodeBounds = false;
                    int[] iArr2 = {options.outWidth, options.outHeight};
                    int i32 = iArr2[0];
                    iRound2 = iArr2[1];
                    iRound3 = i32;
                }
                aVar = aVar3;
                dB = mVar.b(iRound3, iRound2, i15, i14);
                if (dB <= 1.0d) {
                    d10 = dB;
                } else {
                    d10 = 1.0d / dB;
                }
                int iRound4 = (int) Math.round(d10 * 2.147483647E9d);
                int i33 = (int) ((((double) iRound4) * dB) + 0.5d);
                float f16 = i33 / iRound4;
                i19 = iMax;
                i20 = iRound2;
                options.inTargetDensity = (int) (((dB / ((double) f16)) * ((double) i33)) + 0.5d);
                if (dB <= 1.0d) {
                    d11 = dB;
                } else {
                    d11 = 1.0d / dB;
                }
                int iRound5 = (int) Math.round(d11 * 2.147483647E9d);
                options.inDensity = iRound5;
                i21 = options.inTargetDensity;
                if (i21 > 0 || iRound5 <= 0 || i21 == iRound5) {
                    options.inTargetDensity = 0;
                    options.inDensity = 0;
                } else {
                    options.inScaled = true;
                }
                if (Log.isLoggable("Downsampler", 2)) {
                    StringBuilder sbL = androidx.media3.common.d.l(i23, i24, "Calculate scaling, source: [", "x", "], degreesToRotate: ");
                    androidx.media3.common.d.B(sbL, i25, ", target: [", i15, "x");
                    androidx.media3.common.d.B(sbL, i14, "], power of two scaled: [", iRound3, "x");
                    sbL.append(i20);
                    sbL.append("], exact scale factor: ");
                    sbL.append(fB);
                    sbL.append(", power of 2 sample size: ");
                    sbL.append(i19);
                    sbL.append(", adjusted scale factor: ");
                    sbL.append(dB);
                    str2 = ", target density: ";
                    sbL.append(str2);
                    sbL.append(options.inTargetDensity);
                    str = ", density: ";
                    sbL.append(str);
                    sbL.append(options.inDensity);
                    Log.v("Downsampler", sbL.toString());
                } else {
                    str = r6;
                    str2 = ", target density: ";
                }
            }
            int i34 = iFloor2;
            iRound3 = iFloor;
            iRound2 = i34;
            aVar = aVar3;
            dB = mVar.b(iRound3, iRound2, i15, i14);
            if (dB <= 1.0d) {
                d10 = dB;
            } else {
                d10 = 1.0d / dB;
            }
            int iRound6 = (int) Math.round(d10 * 2.147483647E9d);
            int i35 = (int) ((((double) iRound6) * dB) + 0.5d);
            float f17 = i35 / iRound6;
            i19 = iMax;
            i20 = iRound2;
            options.inTargetDensity = (int) (((dB / ((double) f17)) * ((double) i35)) + 0.5d);
            if (dB <= 1.0d) {
                d11 = dB;
            } else {
                d11 = 1.0d / dB;
            }
            int iRound7 = (int) Math.round(d11 * 2.147483647E9d);
            options.inDensity = iRound7;
            i21 = options.inTargetDensity;
            if (i21 > 0) {
                options.inTargetDensity = 0;
                options.inDensity = 0;
            } else {
                options.inTargetDensity = 0;
                options.inDensity = 0;
            }
            if (Log.isLoggable("Downsampler", 2)) {
                StringBuilder sbL2 = androidx.media3.common.d.l(i23, i24, "Calculate scaling, source: [", "x", "], degreesToRotate: ");
                androidx.media3.common.d.B(sbL2, i25, ", target: [", i15, "x");
                androidx.media3.common.d.B(sbL2, i14, "], power of two scaled: [", iRound3, "x");
                sbL2.append(i20);
                sbL2.append("], exact scale factor: ");
                sbL2.append(fB);
                sbL2.append(", power of 2 sample size: ");
                sbL2.append(i19);
                sbL2.append(", adjusted scale factor: ");
                sbL2.append(dB);
                str2 = ", target density: ";
                sbL2.append(str2);
                sbL2.append(options.inTargetDensity);
                str = ", density: ";
                sbL2.append(str);
                sbL2.append(options.inDensity);
                Log.v("Downsampler", sbL2.toString());
            } else {
                str = r6;
                str2 = ", target density: ";
            }
        }
        boolean zB = this.f19549e.b(i15, i14, z15, z12);
        if (zB) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        if (zB) {
            z13 = true;
        } else if (decodeFormat != DecodeFormat.PREFER_ARGB_8888) {
            try {
                zHasAlpha = vVar.j().hasAlpha();
            } catch (IOException e10) {
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + decodeFormat, e10);
                }
                zHasAlpha = false;
            }
            Bitmap.Config config2 = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
            options.inPreferredConfig = config2;
            if (config2 == Bitmap.Config.RGB_565) {
                z13 = true;
                options.inDither = true;
            } else {
                z13 = true;
            }
        } else {
            z13 = true;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        }
        int i36 = Build.VERSION.SDK_INT;
        if (i23 < 0 || i24 < 0 || !z11) {
            int i37 = options.inTargetDensity;
            float f18 = (i37 <= 0 || (i16 = options.inDensity) <= 0 || i37 == i16) ? false : z13 ? i37 / options.inDensity : 1.0f;
            int i38 = options.inSampleSize;
            float f19 = i38;
            int iCeil = (int) Math.ceil(i23 / f19);
            int iCeil2 = (int) Math.ceil(i24 / f19);
            iRound = Math.round(iCeil * f18);
            int iRound8 = Math.round(iCeil2 * f18);
            if (Log.isLoggable("Downsampler", 2)) {
                StringBuilder sbL3 = androidx.media3.common.d.l(iRound, iRound8, "Calculated target [", "x", "] for source [");
                androidx.media3.common.d.B(sbL3, i23, "x", i24, "], sampleSize: ");
                sbL3.append(i38);
                sbL3.append(", targetDensity: ");
                sbL3.append(options.inTargetDensity);
                sbL3.append(str);
                sbL3.append(options.inDensity);
                sbL3.append(", density multiplier: ");
                sbL3.append(f18);
                Log.v("Downsampler", sbL3.toString());
            }
            i14 = iRound8;
        } else {
            iRound = i15;
        }
        Bitmap bitmap2 = null;
        if (iRound <= 0 || i14 <= 0) {
            aVar2 = aVar;
        } else {
            if (i36 < 26) {
                config = null;
            } else if (options.inPreferredConfig == Bitmap.Config.HARDWARE) {
                aVar2 = aVar;
            } else {
                config = options.outConfig;
            }
            if (config == null) {
                config = options.inPreferredConfig;
            }
            com.bumptech.glide.load.engine.bitmap_recycle.a aVar4 = aVar;
            options.inBitmap = aVar4.c(iRound, i14, config);
            aVar2 = aVar4;
        }
        if (preferredColorSpace != null) {
            if (i36 >= 28) {
                options.inPreferredColorSpace = ColorSpace.get(preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut() ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else if (i36 >= 26) {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap bitmapC = c(vVar, options, nVar, aVar2);
        nVar.a(bitmapC, aVar2);
        if (Log.isLoggable("Downsampler", 2)) {
            StringBuilder sb3 = new StringBuilder("Decoded ");
            sb3.append(d(bitmapC));
            sb3.append(" from [");
            sb3.append(i23);
            sb3.append("x");
            androidx.compose.foundation.text.o.z(i24, "] ", str3, " with inBitmap ", sb3);
            sb3.append(d(options.inBitmap));
            sb3.append(" for [");
            sb3.append(i3);
            sb3.append("x");
            sb3.append(i10);
            sb3.append("], sample size: ");
            sb3.append(options.inSampleSize);
            sb3.append(str);
            sb3.append(options.inDensity);
            sb3.append(str2);
            sb3.append(options.inTargetDensity);
            sb3.append(", thread: ");
            sb3.append(Thread.currentThread().getName());
            sb3.append(", duration: ");
            sb3.append(p071f2.h.a(jElapsedRealtimeNanos));
            Log.v("Downsampler", sb3.toString());
        }
        if (bitmapC != null) {
            bitmapC.setDensity(this.f19547b.densityDpi);
            switch (iG) {
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    Matrix matrix = new Matrix();
                    switch (iG) {
                        case 2:
                            matrix.setScale(-1.0f, 1.0f);
                            break;
                        case 3:
                            matrix.setRotate(180.0f);
                            break;
                        case 4:
                            matrix.setRotate(180.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            break;
                        case 5:
                            matrix.setRotate(90.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            break;
                        case 6:
                            matrix.setRotate(90.0f);
                            break;
                        case 7:
                            matrix.setRotate(-90.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            break;
                        case 8:
                            matrix.setRotate(-90.0f);
                            break;
                    }
                    RectF rectF = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, bitmapC.getWidth(), bitmapC.getHeight());
                    matrix.mapRect(rectF);
                    Bitmap bitmapF = aVar2.f(Math.round(rectF.width()), Math.round(rectF.height()), bitmapC.getConfig() != null ? bitmapC.getConfig() : Bitmap.Config.ARGB_8888);
                    matrix.postTranslate(-rectF.left, -rectF.top);
                    bitmapF.setHasAlpha(bitmapC.hasAlpha());
                    A.a(bitmapC, bitmapF, matrix);
                    bitmap = bitmapF;
                    break;
                default:
                    bitmap = bitmapC;
                    break;
            }
            boolean zEquals = bitmapC.equals(bitmap);
            bitmap2 = bitmap;
            if (!zEquals) {
                aVar2.e(bitmapC);
                bitmap2 = bitmap;
            }
        }
        return bitmap2;
    }
}
