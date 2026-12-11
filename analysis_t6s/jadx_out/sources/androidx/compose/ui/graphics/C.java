package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.os.Build;
import android.util.DisplayMetrics;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P f11108a = new P();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f11109b;
    public static Method c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f11110d;

    public static final C0721d a(C0723f c0723f) {
        Canvas canvas = AbstractC0722e.f11237a;
        C0721d c0721d = new C0721d();
        c0721d.f11234a = new Canvas(AbstractC0724g.a(c0723f));
        return c0721d;
    }

    public static final long b(float f10, float f11, float f12, float f13, androidx.compose.ui.graphics.colorspace.c cVar) {
        float fB = cVar.b(0);
        if (f10 <= cVar.a(0) && fB <= f10) {
            float fB2 = cVar.b(1);
            if (f11 <= cVar.a(1) && fB2 <= f11) {
                float fB3 = cVar.b(2);
                if (f12 <= cVar.a(2) && fB3 <= f12 && CropImageView.DEFAULT_ASPECT_RATIO <= f13 && f13 <= 1.0f) {
                    if (cVar.c()) {
                        long j = (((long) ((((((int) ((f10 * 255.0f) + 0.5f)) << 16) | (((int) ((f13 * 255.0f) + 0.5f)) << 24)) | (((int) ((f11 * 255.0f) + 0.5f)) << 8)) | ((int) ((f12 * 255.0f) + 0.5f)))) & 4294967295L) << 32;
                        int i3 = C0737u.f11264g;
                        return j;
                    }
                    long j2 = cVar.f11171b;
                    int i10 = androidx.compose.ui.graphics.colorspace.b.f11169e;
                    if (((int) (j2 >> 32)) != 3) {
                        throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
                    }
                    int i11 = cVar.c;
                    if (i11 == -1) {
                        throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
                    }
                    short sA = B.a(f10);
                    long jA = ((((long) B.a(f11)) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((((long) sA) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) B.a(f12)) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16) | ((((long) ((int) ((Math.max(CropImageView.DEFAULT_ASPECT_RATIO, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i11) & 63);
                    int i12 = C0737u.f11264g;
                    return jA;
                }
            }
        }
        throw new IllegalArgumentException(("red = " + f10 + ", green = " + f11 + ", blue = " + f12 + ", alpha = " + f13 + " outside the range for " + cVar).toString());
    }

    public static final long c(long j) {
        long j2 = (j & 4294967295L) << 32;
        int i3 = C0737u.f11264g;
        return j2;
    }

    public static long d(int i3, int i10, int i11) {
        long j = ((long) (((((i3 & 255) << 16) | (-16777216)) | ((i10 & 255) << 8)) | (i11 & 255))) << 32;
        int i12 = C0737u.f11264g;
        return j;
    }

    public static C0723f e(int i3, int i10, int i11) {
        Bitmap bitmapCreateBitmap;
        androidx.compose.ui.graphics.colorspace.o oVar = androidx.compose.ui.graphics.colorspace.d.c;
        Bitmap.Config configB = AbstractC0724g.b(i11);
        if (Build.VERSION.SDK_INT >= 26) {
            bitmapCreateBitmap = AbstractC0728k.b(i3, i10, i11, true, oVar);
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i3, i10, configB);
            bitmapCreateBitmap.setHasAlpha(true);
        }
        return new C0723f(bitmapCreateBitmap);
    }

    public static final C4.u f() {
        return new C4.u(new Paint(7));
    }

    public static final C0726i g() {
        return new C0726i(new Path());
    }

    public static final long h(float f10, float f11) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
        int i3 = c0.c;
        return jFloatToRawIntBits;
    }

    public static final float i(int i3, int i10, float[] fArr, float[] fArr2) {
        int i11 = i3 * 4;
        return (fArr[i11 + 3] * fArr2[12 + i10]) + (fArr[i11 + 2] * fArr2[8 + i10]) + (fArr[i11 + 1] * fArr2[4 + i10]) + (fArr[i11] * fArr2[i10]);
    }

    public static final long j(long j, long j2) {
        float f10;
        float f11;
        long jA = C0737u.a(j, C0737u.f(j2));
        float fD = C0737u.d(j2);
        float fD2 = C0737u.d(jA);
        float f12 = 1.0f - fD2;
        float f13 = (fD * f12) + fD2;
        float fH = C0737u.h(jA);
        float fH2 = C0737u.h(j2);
        float f14 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (f13 == CropImageView.DEFAULT_ASPECT_RATIO) {
            f10 = 0.0f;
        } else {
            f10 = (((fH2 * fD) * f12) + (fH * fD2)) / f13;
        }
        float fG = C0737u.g(jA);
        float fG2 = C0737u.g(j2);
        if (f13 == CropImageView.DEFAULT_ASPECT_RATIO) {
            f11 = 0.0f;
        } else {
            f11 = (((fG2 * fD) * f12) + (fG * fD2)) / f13;
        }
        float fE = C0737u.e(jA);
        float fE2 = C0737u.e(j2);
        if (f13 != CropImageView.DEFAULT_ASPECT_RATIO) {
            f14 = (((fE2 * fD) * f12) + (fE * fD2)) / f13;
        }
        return b(f10, f11, f14, f13, C0737u.f(j2));
    }

    public static void k(Canvas canvas, boolean z10) {
        Method method;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            C0736t.f11259a.a(canvas, z10);
            return;
        }
        if (!f11110d) {
            try {
                if (i3 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f11109b = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    c = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f11109b = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    c = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = f11109b;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = c;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f11110d = true;
        }
        if (z10) {
            try {
                Method method4 = f11109b;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z10 || (method = c) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static final androidx.compose.ui.p l(androidx.compose.ui.p pVar, Function1 function1) {
        return pVar.f0(new BlockGraphicsLayerElement(function1));
    }

    public static androidx.compose.ui.p m(androidx.compose.ui.p pVar, float f10, float f11, float f12, float f13, float f14, W w, boolean z10, int i3) {
        float f15 = (i3 & 1) != 0 ? 1.0f : f10;
        float f16 = (i3 & 2) != 0 ? 1.0f : f11;
        float f17 = (i3 & 4) != 0 ? 1.0f : f12;
        float f18 = (i3 & 32) != 0 ? 0.0f : f13;
        float f19 = (i3 & 256) != 0 ? 0.0f : f14;
        long j = c0.f11162b;
        W w3 = (i3 & 2048) != 0 ? f11108a : w;
        boolean z11 = (i3 & 4096) != 0 ? false : z10;
        long j2 = E.f11111a;
        return pVar.f0(new GraphicsLayerElement(f15, f16, f17, f18, f19, j, w3, z11, j2, j2));
    }

    public static final long n(long j, long j2, float f10) {
        androidx.compose.ui.graphics.colorspace.k kVar = androidx.compose.ui.graphics.colorspace.d.f11188t;
        long jA = C0737u.a(j, kVar);
        long jA2 = C0737u.a(j2, kVar);
        float fD = C0737u.d(jA);
        float fH = C0737u.h(jA);
        float fG = C0737u.g(jA);
        float fE = C0737u.e(jA);
        float fD2 = C0737u.d(jA2);
        float fH2 = C0737u.h(jA2);
        float fG2 = C0737u.g(jA2);
        float fE2 = C0737u.e(jA2);
        return C0737u.a(b(ve.a.K(fH, fH2, f10), ve.a.K(fG, fG2, f10), ve.a.K(fE, fE2, f10), ve.a.K(fD, fD2, f10), kVar), C0737u.f(j2));
    }

    public static final float o(long j) {
        androidx.compose.ui.graphics.colorspace.c cVarF = C0737u.f(j);
        if (!androidx.compose.ui.graphics.colorspace.b.a(cVarF.f11171b, androidx.compose.ui.graphics.colorspace.b.f11166a)) {
            throw new IllegalArgumentException(("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) androidx.compose.ui.graphics.colorspace.b.b(cVarF.f11171b))).toString());
        }
        androidx.compose.ui.graphics.colorspace.l lVar = ((androidx.compose.ui.graphics.colorspace.o) cVarF).f11224p;
        double dB = lVar.b(C0737u.h(j));
        float fB = (float) ((lVar.b(C0737u.e(j)) * 0.0722d) + (lVar.b(C0737u.g(j)) * 0.7152d) + (dB * 0.2126d));
        if (fB <= CropImageView.DEFAULT_ASPECT_RATIO) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        if (fB >= 1.0f) {
            return 1.0f;
        }
        return fB;
    }

    public static final void p(Matrix matrix, float[] fArr) {
        float f10 = fArr[2];
        if (f10 == CropImageView.DEFAULT_ASPECT_RATIO) {
            float f11 = fArr[6];
            if (f11 == CropImageView.DEFAULT_ASPECT_RATIO && fArr[10] == 1.0f && fArr[14] == CropImageView.DEFAULT_ASPECT_RATIO) {
                float f12 = fArr[8];
                if (f12 == CropImageView.DEFAULT_ASPECT_RATIO && fArr[9] == CropImageView.DEFAULT_ASPECT_RATIO && fArr[11] == CropImageView.DEFAULT_ASPECT_RATIO) {
                    float f13 = fArr[0];
                    float f14 = fArr[1];
                    float f15 = fArr[3];
                    float f16 = fArr[4];
                    float f17 = fArr[5];
                    float f18 = fArr[7];
                    float f19 = fArr[12];
                    float f20 = fArr[13];
                    float f21 = fArr[15];
                    fArr[0] = f13;
                    fArr[1] = f16;
                    fArr[2] = f19;
                    fArr[3] = f14;
                    fArr[4] = f17;
                    fArr[5] = f20;
                    fArr[6] = f15;
                    fArr[7] = f18;
                    fArr[8] = f21;
                    matrix.setValues(fArr);
                    fArr[0] = f13;
                    fArr[1] = f14;
                    fArr[2] = f10;
                    fArr[3] = f15;
                    fArr[4] = f16;
                    fArr[5] = f17;
                    fArr[6] = f11;
                    fArr[7] = f18;
                    fArr[8] = f12;
                    return;
                }
            }
        }
        throw new IllegalArgumentException("Android does not support arbitrary transforms");
    }

    public static final void q(Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        float f13 = fArr[3];
        float f14 = fArr[4];
        float f15 = fArr[5];
        float f16 = fArr[6];
        float f17 = fArr[7];
        float f18 = fArr[8];
        fArr[0] = f10;
        fArr[1] = f13;
        fArr[2] = 0.0f;
        fArr[3] = f16;
        fArr[4] = f11;
        fArr[5] = f14;
        fArr[6] = 0.0f;
        fArr[7] = f17;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f12;
        fArr[13] = f15;
        fArr[14] = 0.0f;
        fArr[15] = f18;
    }

    public static final Shader.TileMode r(int i3) {
        if (i3 == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (i3 == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i3 == 2) {
            return Shader.TileMode.MIRROR;
        }
        if (i3 == 3) {
            return Build.VERSION.SDK_INT >= 31 ? b0.f11161a.b() : Shader.TileMode.CLAMP;
        }
        return Shader.TileMode.CLAMP;
    }

    public static final int s(long j) {
        float[] fArr = androidx.compose.ui.graphics.colorspace.d.f11172a;
        return (int) (C0737u.a(j, androidx.compose.ui.graphics.colorspace.d.c) >>> 32);
    }
}
