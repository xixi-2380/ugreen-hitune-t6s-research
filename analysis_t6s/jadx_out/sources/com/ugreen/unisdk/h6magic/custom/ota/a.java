package com.ugreen.unisdk.h6magic.custom.ota;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.compose.ui.text.android.s;
import androidx.compose.ui.text.android.u;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.exoplayer2.AbstractC1141j;
import com.quick.qt.analytics.pro.ak;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.N;
import com.ugreen.aiaudio.contract.O;
import com.ugreen.common.h;
import com.ugreen.fitcloudsdk.l;
import com.ugreen.iot.ui.user.UserWebViewActivity;
import com.yalantis.ucrop.view.CropImageView;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import io.reactivex.rxjava3.exceptions.UndeliverableException;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.zip.CRC32;
import kotlin.collections.y;
import kotlin.reflect.jvm.internal.impl.descriptors.C;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.load.kotlin.j;
import kotlin.reflect.jvm.internal.impl.load.kotlin.n;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.t0;
import p201pc.B;
import p286y0.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile l f29876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile com.ugreen.iot.mimi.data.d f29877b;
    public static androidx.compose.ui.graphics.vector.e c;

    public static final float A(Layout layout, int i3, Paint paint) {
        float width;
        float width2;
        s sVar = u.f12220a;
        if (layout.getEllipsisCount(i3) <= 0) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        if (layout.getParagraphDirection(i3) != -1 || layout.getWidth() >= layout.getLineRight(i3)) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i3) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i3) + layout.getLineStart(i3)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i3);
        if ((paragraphAlignment != null ? Q.d.f4130a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i3);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i3);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }

    public static final long C(File file) throws Throwable {
        CRC32 crc32 = new CRC32();
        byte[] bArr = new byte[1024];
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                while (true) {
                    try {
                        int i3 = fileInputStream2.read(bArr);
                        if (i3 == -1) {
                            break;
                        }
                        crc32.update(bArr, 0, i3);
                    } catch (IOException unused) {
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return crc32.getValue();
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                }
                fileInputStream2.close();
                fileInputStream2.close();
            } catch (IOException unused3) {
            }
        } catch (IOException unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
        return crc32.getValue();
    }

    public static final int I(int i3, int i10, int i11) {
        if (i11 > 0) {
            if (i3 < i10) {
                int i12 = i10 % i11;
                if (i12 < 0) {
                    i12 += i11;
                }
                int i13 = i3 % i11;
                if (i13 < 0) {
                    i13 += i11;
                }
                int i14 = (i12 - i13) % i11;
                if (i14 < 0) {
                    i14 += i11;
                }
                return i10 - i14;
            }
        } else {
            if (i11 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i3 > i10) {
                int i15 = -i11;
                int i16 = i3 % i15;
                if (i16 < 0) {
                    i16 += i15;
                }
                int i17 = i10 % i15;
                if (i17 < 0) {
                    i17 += i15;
                }
                int i18 = (i16 - i17) % i15;
                if (i18 < 0) {
                    i18 += i15;
                }
                return i18 + i10;
            }
        }
        return i10;
    }

    public static boolean K() {
        w2.c cVar = h.f27662b;
        String strI = AbstractC1141j.i(h.b(cVar.q(), "cur_info").i(ak.f23976a), "-info", cVar.q()).i(com.ugreen.common.g.f27638R);
        if (strI == null) {
            strI = "";
        }
        return strI.length() > 0;
    }

    public static Intent L(Context context, boolean z10) {
        kotlin.jvm.internal.h.g(context, "context");
        Intent intent = new Intent(context, (Class<?>) UserWebViewActivity.class);
        intent.putExtra("type", 12);
        intent.putExtra("title", "");
        intent.putExtra("forceMerge", z10);
        return intent;
    }

    public static boolean N(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static final boolean O(int i3, int i10, T2.d dVar) {
        if (dVar == null) {
            return ((float) ((int) (((float) i3) * 1.3333334f))) >= 2048.0f && ((int) (((float) i10) * 1.3333334f)) >= 2048;
        }
        return ((int) (((float) i3) * 1.3333334f)) >= dVar.f4814a && ((int) (((float) i10) * 1.3333334f)) >= dVar.f4815b;
    }

    public static final boolean P(Z2.g gVar, T2.d dVar) {
        if (gVar == null) {
            return false;
        }
        gVar.C();
        int i3 = gVar.c;
        if (i3 == 90 || i3 == 270) {
            gVar.C();
            int i10 = gVar.f6491f;
            gVar.C();
            return O(i10, gVar.f6490e, dVar);
        }
        gVar.C();
        int i11 = gVar.f6490e;
        gVar.C();
        return O(i11, gVar.f6491f, dVar);
    }

    public static t0 S(InterfaceC1962c interfaceC1962c, p051dc.a aVar) {
        if (aVar != null) {
            return new t0(aVar, interfaceC1962c);
        }
        throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties.lazySoft must not be null");
    }

    public static long T(long j, long j2) {
        long j3 = j * j2;
        if (((j | j2) >>> 31) == 0 || j3 / j == j2) {
            return j3;
        }
        return Long.MAX_VALUE;
    }

    public static void V(Throwable th) {
        l lVar = f29876a;
        if (th == null) {
            th = io.reactivex.rxjava3.internal.util.d.b("onError called with a null Throwable.");
        } else if (!(th instanceof OnErrorNotImplementedException) && !(th instanceof MissingBackpressureException) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof CompositeException)) {
            th = new UndeliverableException(th);
        }
        if (lVar != null) {
            try {
                lVar.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
            }
        }
        th.printStackTrace();
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static long W(AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j3 = j2 - j;
            if (j3 < 0) {
                V(new IllegalStateException(o.i(j3, "More produced than requested: ")));
                j3 = 0;
            }
        } while (!atomicLong.compareAndSet(j2, j3));
        return j3;
    }

    public static long X(AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j3 = j2 - j;
            if (j3 < 0) {
                V(new IllegalStateException(o.i(j3, "More produced than requested: ")));
                j3 = 0;
            }
        } while (!atomicLong.compareAndSet(j2, j3));
        return j3;
    }

    public static final void Y(tc.c cVar, tc.b from, InterfaceC1964e scopeOwner, kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(cVar, "<this>");
        kotlin.jvm.internal.h.g(from, "from");
        kotlin.jvm.internal.h.g(scopeOwner, "scopeOwner");
        kotlin.jvm.internal.h.g(name, "name");
        if (cVar == tc.c.f37757a) {
            return;
        }
        from.getLocation();
    }

    public static final void Z(tc.c cVar, tc.b from, C scopeOwner, kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(cVar, "<this>");
        kotlin.jvm.internal.h.g(from, "from");
        kotlin.jvm.internal.h.g(scopeOwner, "scopeOwner");
        kotlin.jvm.internal.h.g(name, "name");
        ((B) scopeOwner).f37178f.b();
        kotlin.jvm.internal.h.f(name.b(), "asString(...)");
        if (cVar == tc.c.f37757a) {
            return;
        }
        from.getLocation();
    }

    public static float a(float f10) {
        return f10 <= 0.04045f ? f10 / 12.92f : (float) Math.pow((f10 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float b(float f10) {
        return f10 <= 0.0031308f ? f10 * 12.92f : (float) ((Math.pow(f10, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static byte[] b0() {
        byte[] bArrArray = ByteBuffer.allocate(3).order(ByteOrder.BIG_ENDIAN).put((byte) -96).put((byte) 1).put((byte) 0).array();
        kotlin.jvm.internal.h.f(bArrArray, "array(...)");
        return bArrArray;
    }

    public static void c(String str, String str2, String str3) {
        p169n2.a.b(str3, str + str2);
    }

    public static int c0(int i3, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i3});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static long d(AtomicLong atomicLong, long j) {
        long j2;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j2, f(j2, j)));
        return j2;
    }

    public static G d0(int i3) {
        if (i3 == 0) {
            return new F(new N(O.f27014a));
        }
        if (i3 == 1) {
            return new F(new N(O.f27015b));
        }
        if (i3 != 2) {
            return i3 != 3 ? new E(new C1464q(p167n.B.b(i3, "Unknown legacy AI type: "))) : new F(new N(O.f27016d));
        }
        return new F(new N(O.c));
    }

    public static long e(AtomicLong atomicLong, long j) {
        long j2;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j2, f(j2, j)));
        return j2;
    }

    public static G e0(String type) {
        kotlin.jvm.internal.h.g(type, "type");
        if (type.equals(O.f27014a)) {
            return new F(0);
        }
        if (type.equals(O.f27015b)) {
            return new F(1);
        }
        if (type.equals(O.c)) {
            return new F(2);
        }
        return type.equals(O.f27016d) ? new F(3) : new E(new C1464q("Unknown AI type: ".concat(type)));
    }

    public static long f(long j, long j2) {
        long j3 = j + j2;
        if (j3 < 0) {
            return Long.MAX_VALUE;
        }
        return j3;
    }

    public static final Object g(Object possiblyPrimitiveType, boolean z10) {
        JvmPrimitiveType jvmPrimitiveType;
        kotlin.jvm.internal.h.g(possiblyPrimitiveType, "possiblyPrimitiveType");
        if (!z10) {
            return possiblyPrimitiveType;
        }
        kotlin.reflect.jvm.internal.impl.load.kotlin.o oVar = (kotlin.reflect.jvm.internal.impl.load.kotlin.o) possiblyPrimitiveType;
        if (!(oVar instanceof n) || (jvmPrimitiveType = ((n) oVar).f34354i) == null) {
            return oVar;
        }
        String strD = Jc.b.b(jvmPrimitiveType.getWrapperFqName()).d();
        kotlin.jvm.internal.h.f(strD, "getInternalName(...)");
        return j.d(strD);
    }

    public static void j(FileDescriptor fileDescriptor) {
        try {
            i.a(fileDescriptor);
        } catch (Exception unused) {
            Log.e("ExifInterfaceUtils", "Error closing fd.");
        }
    }

    public static void k(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] l(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            jArr[i3] = iArr[i3];
        }
        return jArr;
    }

    public static void m(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i3 = inputStream.read(bArr);
            if (i3 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i3);
            }
        }
    }

    public static void n(p286y0.b bVar, p286y0.c cVar, int i3) throws IOException {
        byte[] bArr = new byte[8192];
        while (i3 > 0) {
            int iMin = Math.min(i3, 8192);
            int i10 = bVar.read(bArr, 0, iMin);
            if (i10 != iMin) {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
            i3 -= i10;
            cVar.write(bArr, 0, i10);
        }
    }

    public static C8.e o(int i3) {
        return new C8.e(1, i3, i3, 0);
    }

    public static byte[] p(long j) {
        byte[] bArrArray = ByteBuffer.allocate(6).order(ByteOrder.BIG_ENDIAN).put((byte) -95).put((byte) 4).putInt((int) j).array();
        kotlin.jvm.internal.h.f(bArrArray, "array(...)");
        return bArrArray;
    }

    public static C8.e q(int i3, int i10) {
        return new C8.e(0, i3, i10, 0);
    }

    public static int r(double d10, int i3) {
        double dPow = d10 * Math.pow(2.0d, i3);
        return (int) (d10 >= 0.0d ? dPow + 0.5d : dPow - 0.5d);
    }

    public static int s(int i3, float f10, int i10) {
        if (i3 == i10 || f10 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            return i3;
        }
        if (f10 >= 1.0f) {
            return i10;
        }
        float f11 = ((i3 >> 24) & 255) / 255.0f;
        float f12 = ((i10 >> 24) & 255) / 255.0f;
        float fA = a(((i3 >> 16) & 255) / 255.0f);
        float fA2 = a(((i3 >> 8) & 255) / 255.0f);
        float fA3 = a((i3 & 255) / 255.0f);
        float fA4 = a(((i10 >> 16) & 255) / 255.0f);
        float fA5 = a(((i10 >> 8) & 255) / 255.0f);
        float fA6 = a((i10 & 255) / 255.0f);
        float fA7 = d1.a(f12, f11, f10, f11);
        float fA8 = d1.a(fA4, fA, f10, fA);
        float fA9 = d1.a(fA5, fA2, f10, fA2);
        float fA10 = d1.a(fA6, fA3, f10, fA3);
        float fB = b(fA8) * 255.0f;
        float fB2 = b(fA9) * 255.0f;
        return Math.round(b(fA10) * 255.0f) | (Math.round(fB) << 16) | (Math.round(fA7 * 255.0f) << 24) | (Math.round(fB2) << 8);
    }

    public static final HashSet t(Iterable iterable) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Set setF = ((Lc.n) it.next()).f();
            if (setF == null) {
                return null;
            }
            y.l0(setF, hashSet);
        }
        return hashSet;
    }

    public static ColorStateList u(Context context, TypedArray typedArray, int i3) {
        int resourceId;
        ColorStateList colorStateListD;
        return (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0 || (colorStateListD = T4.c.d(resourceId, context)) == null) ? typedArray.getColorStateList(i3) : colorStateListD;
    }

    public static ColorStateList v(Context context, com.ugreen.unisdk.h6magic.jl.operate.c cVar, int i3) {
        int resourceId;
        ColorStateList colorStateListD;
        TypedArray typedArray = (TypedArray) cVar.c;
        return (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0 || (colorStateListD = T4.c.d(resourceId, context)) == null) ? cVar.o(i3) : colorStateListD;
    }

    public static int x(Context context, TypedArray typedArray, int i3, int i10) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i3, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i3, i10);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i10);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static Drawable y(Context context, TypedArray typedArray, int i3) {
        int resourceId;
        Drawable drawableV;
        return (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0 || (drawableV = kotlin.reflect.full.a.v(resourceId, context)) == null) ? typedArray.getDrawable(i3) : drawableV;
    }

    public static final float z(Layout layout, int i3, Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i3);
        s sVar = u.f12220a;
        if (layout.getEllipsisCount(i3) <= 0 || layout.getParagraphDirection(i3) != 1 || lineLeft >= CropImageView.DEFAULT_ASPECT_RATIO) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i3) + layout.getLineStart(i3)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i3);
        if ((paragraphAlignment == null ? -1 : Q.d.f4130a[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - fMeasureText;
        }
        return width + fAbs;
    }

    public abstract int B();

    public abstract int D();

    public abstract int E();

    public abstract int F();

    public abstract int G(View view);

    public abstract int H(CoordinatorLayout coordinatorLayout);

    public abstract int J();

    public abstract boolean M(float f10);

    public abstract boolean Q(View view);

    public abstract boolean R(float f10, float f11);

    public abstract void U(p199pa.a aVar);

    public abstract boolean a0(View view, float f10);

    public abstract void f0(ViewGroup.MarginLayoutParams marginLayoutParams, int i3);

    public abstract void g0(ViewGroup.MarginLayoutParams marginLayoutParams, int i3, int i10);

    public abstract int h(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract float i(int i3);

    public abstract int w(ViewGroup.MarginLayoutParams marginLayoutParams);
}
