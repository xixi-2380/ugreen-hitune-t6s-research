package coil.decode;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import coil.p039size.Scale;
import com.alibaba.fastjson.asm.Opcodes;
import com.realsil.sdk.dfu.DfuException;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.D;
import okio.BufferedSource;
import okio.Okio;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f14211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final coil.request.m f14212b;
    public final kotlinx.coroutines.sync.f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ExifOrientationPolicy f14213d;

    public d(v vVar, coil.request.m mVar, kotlinx.coroutines.sync.g gVar, ExifOrientationPolicy exifOrientationPolicy) {
        this.f14211a = vVar;
        this.f14212b = mVar;
        this.c = gVar;
        this.f14213d = exifOrientationPolicy;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:132:0x020f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0224  */
    /* JADX WARN: Code duplicated, block: B:136:0x022d  */
    /* JADX WARN: Code duplicated, block: B:139:0x024a  */
    /* JADX WARN: Code duplicated, block: B:142:0x0253  */
    /* JADX WARN: Code duplicated, block: B:144:0x025d  */
    /* JADX WARN: Code duplicated, block: B:151:0x0277  */
    /* JADX WARN: Code duplicated, block: B:153:0x0285  */
    /* JADX WARN: Code duplicated, block: B:162:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:165:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:167:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:29:0x0087  */
    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0090  */
    public static final f b(d dVar, BitmapFactory.Options options) throws Exception {
        j jVar;
        boolean z10;
        int i3;
        int iMin;
        double dMax;
        Bitmap bitmapDecodeStream;
        Exception exc;
        Matrix matrix;
        float width;
        float height;
        RectF rectF;
        float f10;
        Bitmap.Config config;
        Bitmap bitmapCreateBitmap;
        boolean z11;
        ColorSpace colorSpace;
        p286y0.h hVar;
        int iC;
        boolean z12;
        int i10;
        coil.request.m mVar = dVar.f14212b;
        v vVar = dVar.f14211a;
        b bVar = new b(vVar.l());
        BufferedSource bufferedSourceBuffer = Okio.buffer(bVar);
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(bufferedSourceBuffer.peek().inputStream(), null, options);
        Exception exc2 = bVar.f14208a;
        if (exc2 != null) {
            throw exc2;
        }
        options.inJustDecodeBounds = false;
        Paint paint = l.f14222a;
        String str = options.outMimeType;
        ExifOrientationPolicy exifOrientationPolicy = dVar.f14213d;
        Set set = n.f14224a;
        int i11 = m.f14223a[exifOrientationPolicy.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                hVar = new p286y0.h(new k(bufferedSourceBuffer.peek().inputStream()));
                iC = hVar.c();
                if (iC != 2 || iC == 7 || iC == 4 || iC == 5) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                switch (hVar.c()) {
                    case 3:
                    case 4:
                        i10 = Opcodes.GETFIELD;
                        break;
                    case 5:
                    case 8:
                        i10 = DfuException.ERROR_READ_DEVICE_INFO_ERROR;
                        break;
                    case 6:
                    case 7:
                        i10 = 90;
                        break;
                    default:
                        i10 = 0;
                        break;
                }
                jVar = new j(z12, i10);
            } else {
                jVar = j.c;
            }
        } else if (str == null || !n.f14224a.contains(str)) {
            jVar = j.c;
        } else {
            hVar = new p286y0.h(new k(bufferedSourceBuffer.peek().inputStream()));
            iC = hVar.c();
            if (iC != 2) {
                z12 = true;
            } else {
                z12 = true;
            }
            switch (hVar.c()) {
                case 3:
                case 4:
                    i10 = Opcodes.GETFIELD;
                    break;
                case 5:
                case 8:
                    i10 = DfuException.ERROR_READ_DEVICE_INFO_ERROR;
                    break;
                case 6:
                case 7:
                    i10 = 90;
                    break;
                default:
                    i10 = 0;
                    break;
            }
            jVar = new j(z12, i10);
        }
        int i12 = jVar.f14219b;
        boolean z13 = jVar.f14218a;
        Exception exc3 = bVar.f14208a;
        if (exc3 != null) {
            throw exc3;
        }
        options.inMutable = false;
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 26 && (colorSpace = mVar.c) != null) {
            options.inPreferredColorSpace = colorSpace;
        }
        boolean z14 = mVar.f14420h;
        Context context = mVar.f14414a;
        coil.p039size.f fVar = mVar.f14416d;
        options.inPremultiplied = z14;
        Bitmap.Config config2 = mVar.f14415b;
        if ((z13 || i12 > 0) && (config2 == null || coil.util.a.b(config2))) {
            config2 = Bitmap.Config.ARGB_8888;
        }
        if (mVar.f14419g && config2 == Bitmap.Config.ARGB_8888 && kotlin.jvm.internal.h.b(options.outMimeType, "image/jpeg")) {
            config2 = Bitmap.Config.RGB_565;
        }
        if (i13 >= 26) {
            Bitmap.Config config3 = options.outConfig;
            Bitmap.Config config4 = Bitmap.Config.RGBA_F16;
            if (config3 == config4 && config2 != Bitmap.Config.HARDWARE) {
                config2 = config4;
            }
        }
        options.inPreferredConfig = config2;
        w wVarD = vVar.d();
        try {
            if ((wVarD instanceof x) && kotlin.jvm.internal.h.b(fVar, coil.p039size.f.c)) {
                options.inSampleSize = 1;
                options.inScaled = true;
                options.inDensity = ((x) wVarD).c;
                options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
                context = context;
                z13 = z13;
            } else {
                int i14 = options.outWidth;
                if (i14 <= 0 || (i3 = options.outHeight) <= 0) {
                    options.inSampleSize = 1;
                    z10 = false;
                    options.inScaled = false;
                    bitmapDecodeStream = BitmapFactory.decodeStream(bufferedSourceBuffer.inputStream(), null, options);
                    bufferedSourceBuffer.close();
                    exc = bVar.f14208a;
                    if (exc == null) {
                        throw exc;
                    }
                    if (bitmapDecodeStream != null) {
                        throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                    }
                    bitmapDecodeStream.setDensity(context.getResources().getDisplayMetrics().densityDpi);
                    if (z13 || i12 > 0) {
                        matrix = new Matrix();
                        width = bitmapDecodeStream.getWidth() / 2.0f;
                        height = bitmapDecodeStream.getHeight() / 2.0f;
                        if (z13) {
                            matrix.postScale(-1.0f, 1.0f, width, height);
                        }
                        if (i12 > 0) {
                            matrix.postRotate(i12, width, height);
                        }
                        rectF = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                        matrix.mapRect(rectF);
                        f10 = rectF.left;
                        if (f10 == CropImageView.DEFAULT_ASPECT_RATIO || rectF.top != CropImageView.DEFAULT_ASPECT_RATIO) {
                            matrix.postTranslate(-f10, -rectF.top);
                        }
                        if (i12 != 90 || i12 == 270) {
                            int height2 = bitmapDecodeStream.getHeight();
                            int width2 = bitmapDecodeStream.getWidth();
                            config = bitmapDecodeStream.getConfig();
                            if (config == null) {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(height2, width2, config);
                        } else {
                            int width3 = bitmapDecodeStream.getWidth();
                            int height3 = bitmapDecodeStream.getHeight();
                            Bitmap.Config config5 = bitmapDecodeStream.getConfig();
                            if (config5 == null) {
                                config5 = Bitmap.Config.ARGB_8888;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(width3, height3, config5);
                        }
                        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, l.f14222a);
                        bitmapDecodeStream.recycle();
                        bitmapDecodeStream = bitmapCreateBitmap;
                    }
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmapDecodeStream);
                    if (options.inSampleSize <= 1 || options.inScaled) {
                        z11 = true;
                    } else {
                        z11 = z10;
                    }
                    return new f(bitmapDrawable, z11);
                }
                int i15 = (i12 == 90 || i12 == 270) ? i3 : i14;
                if (i12 != 90 && i12 != 270) {
                    i14 = i3;
                }
                Scale scale = mVar.f14417e;
                coil.p039size.f fVar2 = coil.p039size.f.c;
                int iE = kotlin.jvm.internal.h.b(fVar, fVar2) ? i15 : coil.util.k.e(fVar.f14449a, scale);
                int iE2 = kotlin.jvm.internal.h.b(fVar, fVar2) ? i14 : coil.util.k.e(fVar.f14450b, scale);
                int iHighestOneBit = Integer.highestOneBit(i15 / iE);
                int iHighestOneBit2 = Integer.highestOneBit(i14 / iE2);
                int[] iArr = g.f14217a;
                int i16 = iArr[scale.ordinal()];
                if (i16 == 1) {
                    iMin = Math.min(iHighestOneBit, iHighestOneBit2);
                } else {
                    if (i16 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iMin = Math.max(iHighestOneBit, iHighestOneBit2);
                }
                if (iMin < 1) {
                    iMin = 1;
                }
                options.inSampleSize = iMin;
                double d10 = i15;
                context = context;
                z13 = z13;
                double d11 = iMin;
                double d12 = d10 / d11;
                double d13 = ((double) i14) / d11;
                double d14 = ((double) iE) / d12;
                double d15 = ((double) iE2) / d13;
                int i17 = iArr[scale.ordinal()];
                if (i17 == 1) {
                    dMax = Math.max(d14, d15);
                } else {
                    if (i17 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    dMax = Math.min(d14, d15);
                }
                if (mVar.f14418f && dMax > 1.0d) {
                    dMax = 1.0d;
                }
                boolean z15 = dMax == 1.0d;
                options.inScaled = !z15;
                if (!z15) {
                    if (dMax > 1.0d) {
                        options.inDensity = p078fc.b.W(((double) Integer.MAX_VALUE) / dMax);
                        options.inTargetDensity = Integer.MAX_VALUE;
                    } else {
                        options.inDensity = Integer.MAX_VALUE;
                        options.inTargetDensity = p078fc.b.W(((double) Integer.MAX_VALUE) * dMax);
                    }
                }
            }
            bitmapDecodeStream = BitmapFactory.decodeStream(bufferedSourceBuffer.inputStream(), null, options);
            bufferedSourceBuffer.close();
            exc = bVar.f14208a;
            if (exc == null) {
                throw exc;
            }
            if (bitmapDecodeStream != null) {
                throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
            }
            bitmapDecodeStream.setDensity(context.getResources().getDisplayMetrics().densityDpi);
            if (z13) {
                matrix = new Matrix();
                width = bitmapDecodeStream.getWidth() / 2.0f;
                height = bitmapDecodeStream.getHeight() / 2.0f;
                if (z13) {
                    matrix.postScale(-1.0f, 1.0f, width, height);
                }
                if (i12 > 0) {
                    matrix.postRotate(i12, width, height);
                }
                rectF = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                matrix.mapRect(rectF);
                f10 = rectF.left;
                if (f10 == CropImageView.DEFAULT_ASPECT_RATIO) {
                    matrix.postTranslate(-f10, -rectF.top);
                } else {
                    matrix.postTranslate(-f10, -rectF.top);
                }
                if (i12 != 90) {
                    int height4 = bitmapDecodeStream.getHeight();
                    int width4 = bitmapDecodeStream.getWidth();
                    config = bitmapDecodeStream.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(height4, width4, config);
                } else {
                    int height5 = bitmapDecodeStream.getHeight();
                    int width5 = bitmapDecodeStream.getWidth();
                    config = bitmapDecodeStream.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(height5, width5, config);
                }
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, l.f14222a);
                bitmapDecodeStream.recycle();
                bitmapDecodeStream = bitmapCreateBitmap;
            } else {
                matrix = new Matrix();
                width = bitmapDecodeStream.getWidth() / 2.0f;
                height = bitmapDecodeStream.getHeight() / 2.0f;
                if (z13) {
                    matrix.postScale(-1.0f, 1.0f, width, height);
                }
                if (i12 > 0) {
                    matrix.postRotate(i12, width, height);
                }
                rectF = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                matrix.mapRect(rectF);
                f10 = rectF.left;
                if (f10 == CropImageView.DEFAULT_ASPECT_RATIO) {
                    matrix.postTranslate(-f10, -rectF.top);
                } else {
                    matrix.postTranslate(-f10, -rectF.top);
                }
                if (i12 != 90) {
                    int height6 = bitmapDecodeStream.getHeight();
                    int width6 = bitmapDecodeStream.getWidth();
                    config = bitmapDecodeStream.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(height6, width6, config);
                } else {
                    int height7 = bitmapDecodeStream.getHeight();
                    int width7 = bitmapDecodeStream.getWidth();
                    config = bitmapDecodeStream.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(height7, width7, config);
                }
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, l.f14222a);
                bitmapDecodeStream.recycle();
                bitmapDecodeStream = bitmapCreateBitmap;
            }
            BitmapDrawable bitmapDrawable2 = new BitmapDrawable(context.getResources(), bitmapDecodeStream);
            if (options.inSampleSize <= 1) {
                z11 = true;
            } else {
                z11 = true;
            }
            return new f(bitmapDrawable2, z11);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(bufferedSourceBuffer, th);
                throw th2;
            }
        }
        z10 = false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // coil.decode.i
    public final Object a(Continuation continuation) throws Throwable {
        BitmapFactoryDecoder$decode$1 bitmapFactoryDecoder$decode$1;
        int andDecrement;
        final d dVar;
        Object obj;
        Object obj2;
        Throwable th;
        if (continuation instanceof BitmapFactoryDecoder$decode$1) {
            bitmapFactoryDecoder$decode$1 = (BitmapFactoryDecoder$decode$1) continuation;
            int i3 = bitmapFactoryDecoder$decode$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bitmapFactoryDecoder$decode$1.label = i3 - Integer.MIN_VALUE;
            } else {
                bitmapFactoryDecoder$decode$1 = new BitmapFactoryDecoder$decode$1(this, continuation);
            }
        } else {
            bitmapFactoryDecoder$decode$1 = new BitmapFactoryDecoder$decode$1(this, continuation);
        }
        Object obj3 = bitmapFactoryDecoder$decode$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = bitmapFactoryDecoder$decode$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj3);
                bitmapFactoryDecoder$decode$1.L$0 = this;
                kotlinx.coroutines.sync.f fVar = this.c;
                bitmapFactoryDecoder$decode$1.L$1 = fVar;
                bitmapFactoryDecoder$decode$1.label = 1;
                kotlinx.coroutines.sync.g gVar = (kotlinx.coroutines.sync.g) fVar;
                int i11 = gVar.f35402a;
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = kotlinx.coroutines.sync.g.f35401g;
                do {
                    andDecrement = atomicIntegerFieldUpdater.getAndDecrement(gVar);
                } while (andDecrement > i11);
                Object obj4 = kotlin.m.f33901a;
                if (andDecrement <= 0) {
                    C2122k c2122kT = D.t(J.c.J(bitmapFactoryDecoder$decode$1));
                    try {
                        if (!gVar.a(c2122kT)) {
                            while (true) {
                                int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(gVar);
                                if (andDecrement2 <= i11) {
                                    if (andDecrement2 > 0) {
                                        c2122kT.p(gVar.f35403b, obj4);
                                        break;
                                    }
                                    if (gVar.a(c2122kT)) {
                                        break;
                                    }
                                }
                            }
                        }
                        Object objQ = c2122kT.q();
                        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (objQ != coroutineSingletons2) {
                            objQ = obj4;
                        }
                        if (objQ == coroutineSingletons2) {
                            obj4 = objQ;
                        }
                    } catch (Throwable th2) {
                        c2122kT.A();
                        throw th2;
                    }
                }
                if (obj4 != coroutineSingletons) {
                    dVar = this;
                    obj = gVar;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = (kotlinx.coroutines.sync.f) bitmapFactoryDecoder$decode$1.L$0;
                try {
                    kotlin.f.b(obj3);
                    obj2 = obj2;
                    f fVar2 = (f) obj3;
                    ((kotlinx.coroutines.sync.g) obj2).b();
                    return fVar2;
                } catch (Throwable th3) {
                    th = th3;
                    ((kotlinx.coroutines.sync.g) obj2).b();
                    throw th;
                }
            }
            kotlinx.coroutines.sync.f fVar3 = (kotlinx.coroutines.sync.f) bitmapFactoryDecoder$decode$1.L$1;
            dVar = (d) bitmapFactoryDecoder$decode$1.L$0;
            kotlin.f.b(obj3);
            obj = fVar3;
            p051dc.a aVar = new p051dc.a() { // from class: coil.decode.BitmapFactoryDecoder$decode$2$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public final f invoke() {
                    return d.b(this.this$0, new BitmapFactory.Options());
                }
            };
            bitmapFactoryDecoder$decode$1.L$0 = obj;
            bitmapFactoryDecoder$decode$1.L$1 = null;
            bitmapFactoryDecoder$decode$1.label = 2;
            Object objH = D.H(aVar, bitmapFactoryDecoder$decode$1);
            if (objH != coroutineSingletons) {
                obj2 = obj;
                obj3 = objH;
                f fVar4 = (f) obj3;
                ((kotlinx.coroutines.sync.g) obj2).b();
                return fVar4;
            }
            return coroutineSingletons;
        } catch (Throwable th4) {
            obj2 = obj;
            th = th4;
            ((kotlinx.coroutines.sync.g) obj2).b();
            throw th;
        }
    }
}
