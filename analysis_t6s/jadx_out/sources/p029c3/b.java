package p029c3;

import I1.k;
import Q2.c;
import Z2.g;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import androidx.core.util.d;
import b3.e;
import b3.l;
import b3.q;
import com.facebook.imagepipeline.cache.m;
import com.facebook.imagepipeline.platform.PreverificationHelper;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p206q2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f13979d = {-1, -39};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f13980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PreverificationHelper f13981b;
    public final d c;

    public b(e eVar, d dVar, a aVar) {
        this.f13981b = Build.VERSION.SDK_INT >= 26 ? new PreverificationHelper() : null;
        this.f13980a = eVar;
        if (eVar instanceof l) {
            aVar.getClass();
        }
        this.c = dVar;
    }

    public static BitmapFactory.Options e(g gVar, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = gVar.f6492g;
        options.inJustDecodeBounds = true;
        options.inDither = true;
        boolean z10 = Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE;
        if (!z10) {
            options.inPreferredConfig = config;
        }
        options.inMutable = true;
        BitmapFactory.decodeStream(gVar.m(), null, options);
        if (options.outWidth == -1 || options.outHeight == -1) {
            throw new IllegalArgumentException();
        }
        if (z10) {
            options.inPreferredConfig = config;
        }
        options.inJustDecodeBounds = false;
        return options;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    @Override // p029c3.d
    public final p276x2.b a(g gVar, Bitmap.Config config, int i3, ColorSpace colorSpace) {
        boolean z10;
        p276x2.b bVar = gVar.f6487a;
        c cVar = gVar.f6488b;
        if (cVar == Q2.b.f4175a || cVar == Q2.b.f4183l) {
            bVar.getClass();
            q qVar = (q) bVar.n();
            if (i3 >= 2 && qVar.c(i3 - 2) == -1 && qVar.c(i3 - 1) == -39) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = true;
        }
        BitmapFactory.Options optionsE = e(gVar, config);
        InputStream inputStreamM = gVar.m();
        inputStreamM.getClass();
        if (gVar.n() > i3) {
            inputStreamM = new p299z2.a(inputStreamM, i3);
        }
        if (!z10) {
            inputStreamM = new p299z2.b(f13979d, inputStreamM);
        }
        boolean z11 = optionsE.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            try {
                p276x2.c cVarC = c(inputStreamM, optionsE, colorSpace);
                try {
                    inputStreamM.close();
                    return cVarC;
                } catch (IOException e10) {
                    e10.printStackTrace();
                    return cVarC;
                }
            } catch (Throwable th) {
                try {
                    inputStreamM.close();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
                throw th;
            }
        } catch (RuntimeException e12) {
            if (!z11) {
                throw e12;
            }
            p276x2.b bVarA = a(gVar, Bitmap.Config.ARGB_8888, i3, colorSpace);
            try {
                inputStreamM.close();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
            return bVarA;
        }
    }

    @Override // p029c3.d
    public final p276x2.b b(g gVar, Bitmap.Config config) {
        BitmapFactory.Options optionsE = e(gVar, config);
        boolean z10 = optionsE.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            InputStream inputStreamM = gVar.m();
            inputStreamM.getClass();
            return c(inputStreamM, optionsE, null);
        } catch (RuntimeException e10) {
            if (z10) {
                return b(gVar, Bitmap.Config.ARGB_8888);
            }
            throw e10;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final p276x2.c c(InputStream inputStream, BitmapFactory.Options options, ColorSpace colorSpace) {
        Bitmap bitmap;
        PreverificationHelper preverificationHelper;
        m mVar = p276x2.b.f38362f;
        int i3 = options.outWidth;
        int i10 = options.outHeight;
        int i11 = Build.VERSION.SDK_INT;
        e eVar = this.f13980a;
        if (i11 < 26 || (preverificationHelper = this.f13981b) == null || !preverificationHelper.shouldUseHardwareBitmapConfig(options.inPreferredConfig)) {
            bitmap = (Bitmap) eVar.mo510get(d(options, i3, i10));
            if (bitmap == null) {
                throw new NullPointerException("BitmapPool.get returned null");
            }
        } else {
            options.inMutable = false;
            bitmap = null;
        }
        options.inBitmap = bitmap;
        if (i11 >= 26) {
            if (colorSpace == null) {
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            options.inPreferredColorSpace = colorSpace;
        }
        d dVar = this.c;
        ByteBuffer byteBufferAllocate = (ByteBuffer) dVar.acquire();
        if (byteBufferAllocate == null) {
            k kVar = w2.a.f38072a;
            byteBufferAllocate = ByteBuffer.allocate(16384);
        }
        try {
            try {
                try {
                    options.inTempStorage = byteBufferAllocate.array();
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                    dVar.release(byteBufferAllocate);
                    if (bitmap == null || bitmap == bitmapDecodeStream) {
                        return p276x2.b.B(bitmapDecodeStream, eVar, mVar);
                    }
                    eVar.release(bitmap);
                    if (bitmapDecodeStream != null) {
                        bitmapDecodeStream.recycle();
                    }
                    throw new IllegalStateException();
                } catch (IllegalArgumentException e10) {
                    if (bitmap != null) {
                        eVar.release(bitmap);
                    }
                    try {
                        inputStream.reset();
                        Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStream);
                        if (bitmapDecodeStream2 == null) {
                            throw e10;
                        }
                        p276x2.c cVarB = p276x2.b.B(bitmapDecodeStream2, p192p2.c.g(), mVar);
                        dVar.release(byteBufferAllocate);
                        return cVarB;
                    } catch (IOException unused) {
                        throw e10;
                    }
                }
            } catch (RuntimeException e11) {
                if (bitmap != null) {
                    eVar.release(bitmap);
                }
                throw e11;
            }
        } catch (Throwable th) {
            dVar.release(byteBufferAllocate);
            throw th;
        }
    }

    public abstract int d(BitmapFactory.Options options, int i3, int i10);
}
