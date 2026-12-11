package G2;

import C4.D;
import C4.G;
import C4.v;
import C4.w;
import Cd.i;
import Cd.j;
import I1.k;
import Qd.q;
import Qd.r;
import Qd.x;
import T.m;
import T.n;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.graphics.Color;
import android.os.Looper;
import android.view.WindowInsets;
import androidx.compose.ui.node.U;
import androidx.core.view.C0896t;
import androidx.core.view.I0;
import androidx.core.view.L0;
import com.aliyun.alink.linksdk.tmp.device.deviceshadow.MemoryLruHelper;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.facebook.react.ReactPackage;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.ParserException;
import com.swmansion.rnscreens.C1384c;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.Inflater;
import kotlin.Result;
import kotlin.collections.C;
import kotlin.collections.p;
import kotlin.collections.t;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.f;
import kotlin.coroutines.g;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.load.kotlin.s;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import p130jd.C1922q;
import p281x9.A;
import p281x9.o;
import p281x9.u;
import p281x9.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static e f2106a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f2107b = false;
    public static boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f2108d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f2109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f2110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Class f2111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f2112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Field f2113i;
    public static boolean j;
    public static Field k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f2114l;

    public static boolean A(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i3 = 1; i3 < 4; i3++) {
            if (iArr[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    public static final boolean B(long j2) {
        n[] nVarArr = m.f4798b;
        return (j2 & 1095216660480L) == 0;
    }

    public static boolean C(int[] iArr) {
        for (int i3 = 0; i3 < 4; i3++) {
            if (iArr[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    public static h D(f fVar, g key) {
        kotlin.jvm.internal.h.g(key, "key");
        return kotlin.jvm.internal.h.b(fVar.getKey(), key) ? EmptyCoroutineContext.INSTANCE : fVar;
    }

    public static void E(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = 4294967295L;
        long j3 = ((long) iArr2[0]) & 4294967295L;
        int i3 = 1;
        long j9 = ((long) iArr2[1]) & 4294967295L;
        long j10 = ((long) iArr2[2]) & 4294967295L;
        long j11 = ((long) iArr2[3]) & 4294967295L;
        long j12 = ((long) iArr[0]) & 4294967295L;
        long j13 = j12 * j3;
        iArr3[0] = (int) j13;
        long j14 = (j12 * j9) + (j13 >>> 32);
        iArr3[1] = (int) j14;
        long j15 = (j12 * j10) + (j14 >>> 32);
        iArr3[2] = (int) j15;
        long j16 = (j12 * j11) + (j15 >>> 32);
        iArr3[3] = (int) j16;
        iArr3[4] = (int) (j16 >>> 32);
        for (int i10 = 4; i3 < i10; i10 = 4) {
            long j17 = ((long) iArr[i3]) & j2;
            long j18 = (j17 * j3) + (((long) iArr3[i3]) & j2);
            iArr3[i3] = (int) j18;
            int i11 = i3 + 1;
            long j19 = j2;
            long j20 = (j17 * j9) + (((long) iArr3[i11]) & j19) + (j18 >>> 32);
            iArr3[i11] = (int) j20;
            int i12 = i3 + 2;
            long j21 = (j17 * j10) + (((long) iArr3[i12]) & j19) + (j20 >>> 32);
            iArr3[i12] = (int) j21;
            long j22 = j21 >>> 32;
            int i13 = i3 + 3;
            long j23 = (j17 * j11) + (((long) iArr3[i13]) & j19) + j22;
            iArr3[i13] = (int) j23;
            iArr3[i3 + 4] = (int) (j23 >>> 32);
            i3 = i11;
            j2 = j19;
        }
    }

    public static final long F(float f10, long j2) {
        long jFloatToIntBits = j2 | (((long) Float.floatToIntBits(f10)) & 4294967295L);
        n[] nVarArr = m.f4798b;
        return jFloatToIntBits;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    public static ArrayList G(w wVar) {
        char c10;
        ArrayList arrayList;
        boolean z10;
        int i3;
        Object fVar;
        w wVar2 = wVar;
        ArrayList arrayList2 = null;
        arrayList2 = null;
        arrayList2 = null;
        if (wVar2.q() == 0) {
            char c11 = 7;
            wVar2.B(7);
            int iF = wVar2.f();
            boolean z11 = true;
            if (iF == 1684433976) {
                w wVar3 = new w(0, (byte) 0);
                Inflater inflater = new Inflater(true);
                try {
                    if (!G.o(wVar2, wVar3, inflater)) {
                        inflater.end();
                        return null;
                    }
                    inflater.end();
                    wVar2 = wVar3;
                } catch (Throwable th) {
                    inflater.end();
                    throw th;
                }
            } else if (iF == 1918990112) {
            }
            ArrayList arrayList3 = new ArrayList();
            int i10 = wVar2.c;
            int i11 = wVar2.f647d;
            while (i10 < i11) {
                int iF2 = wVar2.f() + i10;
                if (iF2 > i10 && iF2 <= i11) {
                    if (wVar2.f() == 1835365224) {
                        int iF3 = wVar2.f();
                        if (iF3 > 10000) {
                            c10 = c11;
                            ArrayList arrayList4 = arrayList2;
                            arrayList = arrayList4;
                            z10 = z11;
                            i3 = i11;
                            fVar = arrayList4;
                        } else {
                            float[] fArr = new float[iF3];
                            for (int i12 = 0; i12 < iF3; i12++) {
                                fArr[i12] = Float.intBitsToFloat(wVar2.f());
                            }
                            int iF4 = wVar2.f();
                            if (iF4 > 32000) {
                                c10 = c11;
                                ArrayList arrayList5 = arrayList2;
                                arrayList = arrayList5;
                                z10 = z11;
                                i3 = i11;
                                fVar = arrayList5;
                            } else {
                                double dLog = Math.log(2.0d);
                                c10 = c11;
                                ArrayList arrayList6 = arrayList2;
                                int iCeil = (int) Math.ceil(Math.log(((double) iF3) * 2.0d) / dLog);
                                z10 = z11;
                                byte[] bArr = wVar2.f646b;
                                v vVar = new v(bArr, bArr.length);
                                int i13 = 8;
                                vVar.n(wVar2.c * 8);
                                float[] fArr2 = new float[iF4 * 5];
                                int i14 = 5;
                                int[] iArr = new int[5];
                                ArrayList arrayList7 = arrayList6;
                                int i15 = 0;
                                int i16 = 0;
                                while (true) {
                                    if (i15 < iF4) {
                                        int i17 = i13;
                                        int i18 = 0;
                                        while (true) {
                                            if (i18 < i14) {
                                                int i19 = iArr[i18];
                                                int iH = vVar.h(iCeil);
                                                int i20 = ((iH >> 1) ^ (-(iH & 1))) + i19;
                                                if (i20 < iF3 && i20 >= 0) {
                                                    fArr2[i16] = fArr[i20];
                                                    iArr[i18] = i20;
                                                    i18++;
                                                    i16++;
                                                    i14 = 5;
                                                }
                                            } else {
                                                i15++;
                                                i13 = i17;
                                                i14 = 5;
                                            }
                                        }
                                    } else {
                                        int i21 = i13;
                                        vVar.n(((vVar.c * 8) + vVar.f643d + 7) & (-8));
                                        int i22 = 32;
                                        int iH2 = vVar.h(32);
                                        D[] dArr = new D[iH2];
                                        int i23 = 0;
                                        while (true) {
                                            if (i23 < iH2) {
                                                int i24 = i21;
                                                int iH3 = vVar.h(i24);
                                                int iH4 = vVar.h(i24);
                                                int iH5 = vVar.h(i22);
                                                if (iH5 <= 128000) {
                                                    int i25 = iH2;
                                                    float[] fArr3 = fArr2;
                                                    int iCeil2 = (int) Math.ceil(Math.log(((double) iF4) * 2.0d) / dLog);
                                                    float[] fArr4 = new float[iH5 * 3];
                                                    float[] fArr5 = new float[iH5 * 2];
                                                    i3 = i11;
                                                    int i26 = 0;
                                                    int i27 = 0;
                                                    while (true) {
                                                        if (i26 < iH5) {
                                                            int iH6 = vVar.h(iCeil2);
                                                            v vVar2 = vVar;
                                                            int i28 = ((iH6 >> 1) ^ (-(iH6 & 1))) + i27;
                                                            if (i28 >= 0 && i28 < iF4) {
                                                                int i29 = i26 * 3;
                                                                int i30 = i28 * 5;
                                                                fArr4[i29] = fArr3[i30];
                                                                fArr4[i29 + 1] = fArr3[i30 + 1];
                                                                fArr4[i29 + 2] = fArr3[i30 + 2];
                                                                int i31 = i26 * 2;
                                                                fArr5[i31] = fArr3[i30 + 3];
                                                                fArr5[i31 + 1] = fArr3[i30 + 4];
                                                                i26++;
                                                                i27 = i28;
                                                                vVar = vVar2;
                                                            }
                                                        } else {
                                                            dArr[i23] = new D(iH3, iH4, fArr4, fArr5);
                                                            i23++;
                                                            iH2 = i25;
                                                            fArr2 = fArr3;
                                                            i11 = i3;
                                                            vVar = vVar;
                                                            i22 = 32;
                                                            i21 = 8;
                                                        }
                                                    }
                                                }
                                                fVar = arrayList7;
                                                arrayList = arrayList7;
                                            } else {
                                                i3 = i11;
                                                fVar = new E4.f(dArr);
                                                arrayList = arrayList7;
                                            }
                                        }
                                    }
                                    i3 = i11;
                                    fVar = arrayList7;
                                    arrayList = arrayList7;
                                }
                            }
                        }
                        if (fVar == null) {
                            return arrayList;
                        }
                        arrayList3.add(fVar);
                    } else {
                        c10 = c11;
                        arrayList = arrayList2;
                        z10 = z11;
                        i3 = i11;
                    }
                    wVar2.A(iF2);
                    i10 = iF2;
                    c11 = c10;
                    z11 = z10;
                    arrayList2 = arrayList;
                    i11 = i3;
                }
            }
            return arrayList3;
        }
        return arrayList2;
    }

    public static h H(h context, f fVar) {
        kotlin.jvm.internal.h.g(context, "context");
        return context == EmptyCoroutineContext.INSTANCE ? fVar : (h) context.fold(fVar, new kotlin.coroutines.e(0));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009d  */
    public static String I(String str, BigInteger bigInteger, Pd.d dVar) {
        q qVarJ;
        StringBuffer stringBuffer = new StringBuffer();
        String str2 = org.bouncycastle.util.h.f36694a;
        q qVar = dVar.c;
        int iSignum = bigInteger.signum();
        if (iSignum != 0) {
            boolean zL = qVar.l();
            Qd.h hVar = qVar.f4353a;
            if (zL) {
                qVarJ = qVar.f4353a.j();
            } else {
                BigInteger bigIntegerAbs = bigInteger.abs();
                BigInteger bigInteger2 = hVar.f4340d;
                int i3 = bigInteger2 == null ? hVar.i() + 1 : bigInteger2.bitLength();
                if (bigIntegerAbs.bitLength() > i3) {
                    throw new IllegalStateException("fixed-point comb doesn't support scalars larger than the curve order");
                }
                r rVar = (r) hVar.m(qVar, "bc_fixed_point", new A3.a(24, hVar, qVar));
                x xVar = rVar.f4358b;
                int i10 = rVar.c;
                int i11 = ((i3 + i10) - 1) / i10;
                q qVarJ2 = hVar.j();
                int i12 = i10 * i11;
                int[] iArrA = com.facebook.imagepipeline.nativecode.b.A(bigIntegerAbs, i12);
                int i13 = i12 - 1;
                for (int i14 = 0; i14 < i11; i14++) {
                    int i15 = 0;
                    for (int i16 = i13 - i14; i16 >= 0; i16 -= i11) {
                        int i17 = iArrA[i16 >>> 5] >>> (i16 & 31);
                        i15 = ((i15 ^ (i17 >>> 1)) << 1) ^ i17;
                    }
                    qVarJ2 = qVarJ2.v(xVar.l(i15));
                }
                qVarJ = qVarJ2.a(rVar.f4357a);
                if (iSignum <= 0) {
                    qVarJ = qVarJ.n();
                }
                if (!qVarJ.k(false, false)) {
                    throw new IllegalStateException("Invalid result");
                }
            }
        } else {
            qVarJ = qVar.f4353a.j();
        }
        q qVarO = qVarJ.o();
        stringBuffer.append(str);
        stringBuffer.append(" Private Key [");
        stringBuffer.append(n(qVarO, dVar));
        stringBuffer.append("]");
        stringBuffer.append(str2);
        stringBuffer.append("            X: ");
        qVarO.b();
        stringBuffer.append(qVarO.f4354b.w().toString(16));
        stringBuffer.append(str2);
        stringBuffer.append("            Y: ");
        stringBuffer.append(qVarO.e().w().toString(16));
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }

    public static void J(s sVar, Annotation annotation) {
        Class clsC = ve.a.C(ve.a.A(annotation));
        kotlin.reflect.jvm.internal.impl.load.kotlin.q qVarC = sVar.c(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(clsC), new p224rc.a(annotation));
        if (qVarC != null) {
            K(qVarC, annotation, clsC);
        }
    }

    public static void K(kotlin.reflect.jvm.internal.impl.load.kotlin.q qVar, Annotation annotation, Class cls) {
        C0896t c0896tK = kotlin.jvm.internal.h.k(cls.getDeclaredMethods());
        while (c0896tK.hasNext()) {
            Method method = (Method) c0896tK.next();
            try {
                Object objInvoke = method.invoke(annotation, null);
                kotlin.jvm.internal.h.d(objInvoke);
                kotlin.reflect.jvm.internal.impl.name.h hVarE = kotlin.reflect.jvm.internal.impl.name.h.e(method.getName());
                Class<?> enclosingClass = objInvoke.getClass();
                if (enclosingClass.equals(Class.class)) {
                    qVar.o(hVarE, f((Class) objInvoke));
                } else if (p224rc.c.f37535a.contains(enclosingClass)) {
                    qVar.q(hVarE, objInvoke);
                } else {
                    List list = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.f34101a;
                    if (Enum.class.isAssignableFrom(enclosingClass)) {
                        if (!enclosingClass.isEnum()) {
                            enclosingClass = enclosingClass.getEnclosingClass();
                        }
                        kotlin.jvm.internal.h.d(enclosingClass);
                        qVar.g(hVarE, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(enclosingClass), kotlin.reflect.jvm.internal.impl.name.h.e(((Enum) objInvoke).name()));
                    } else if (Annotation.class.isAssignableFrom(enclosingClass)) {
                        Class<?>[] interfaces = enclosingClass.getInterfaces();
                        kotlin.jvm.internal.h.f(interfaces, "getInterfaces(...)");
                        Class cls2 = (Class) p.K0(interfaces);
                        kotlin.jvm.internal.h.d(cls2);
                        kotlin.reflect.jvm.internal.impl.load.kotlin.q qVarF = qVar.f(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(cls2), hVarE);
                        if (qVarF != null) {
                            K(qVarF, (Annotation) objInvoke, cls2);
                        }
                    } else {
                        if (!enclosingClass.isArray()) {
                            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + objInvoke);
                        }
                        kotlin.reflect.jvm.internal.impl.load.kotlin.r rVarZ = qVar.z(hVarE);
                        if (rVarZ != null) {
                            Class<?> componentType = enclosingClass.getComponentType();
                            int i3 = 0;
                            if (componentType.isEnum()) {
                                kotlin.reflect.jvm.internal.impl.name.b bVarA = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(componentType);
                                Object[] objArr = (Object[]) objInvoke;
                                int length = objArr.length;
                                while (i3 < length) {
                                    Object obj = objArr[i3];
                                    kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
                                    rVarZ.w0(bVarA, kotlin.reflect.jvm.internal.impl.name.h.e(((Enum) obj).name()));
                                    i3++;
                                }
                            } else if (componentType.equals(Class.class)) {
                                Object[] objArr2 = (Object[]) objInvoke;
                                int length2 = objArr2.length;
                                while (i3 < length2) {
                                    Object obj2 = objArr2[i3];
                                    kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                                    rVarZ.I0(f((Class) obj2));
                                    i3++;
                                }
                            } else if (Annotation.class.isAssignableFrom(componentType)) {
                                Object[] objArr3 = (Object[]) objInvoke;
                                int length3 = objArr3.length;
                                while (i3 < length3) {
                                    Object obj3 = objArr3[i3];
                                    kotlin.reflect.jvm.internal.impl.load.kotlin.q qVarX = rVarZ.X(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(componentType));
                                    if (qVarX != null) {
                                        kotlin.jvm.internal.h.e(obj3, "null cannot be cast to non-null type kotlin.Annotation");
                                        K(qVarX, (Annotation) obj3, componentType);
                                    }
                                    i3++;
                                }
                            } else {
                                Object[] objArr4 = (Object[]) objInvoke;
                                int length4 = objArr4.length;
                                while (i3 < length4) {
                                    rVarZ.v0(objArr4[i3]);
                                    i3++;
                                }
                            }
                            rVarZ.visitEnd();
                        }
                    }
                }
            } catch (IllegalAccessException unused) {
            }
        }
        qVar.visitEnd();
    }

    public static kotlin.reflect.jvm.internal.impl.name.h L(kotlin.reflect.jvm.internal.impl.name.h hVar, String str, String str2, int i3) {
        char cCharAt;
        char cCharAt2;
        Object next;
        boolean z10 = (i3 & 4) != 0;
        if ((i3 & 8) != 0) {
            str2 = null;
        }
        if (!hVar.f34453b) {
            String strC = hVar.c();
            if (kotlin.text.x.v0(strC, str, false) && strC.length() != str.length() && ('a' > (cCharAt = strC.charAt(str.length())) || cCharAt >= '{')) {
                if (str2 != null) {
                    return kotlin.reflect.jvm.internal.impl.name.h.e(str2.concat(kotlin.text.q.T0(strC, str)));
                }
                if (!z10) {
                    return hVar;
                }
                String strT0 = kotlin.text.q.T0(strC, str);
                if (strT0.length() != 0 && com.bumptech.glide.d.S(0, strT0)) {
                    if (strT0.length() != 1 && com.bumptech.glide.d.S(1, strT0)) {
                        Iterator it = kotlin.text.q.G0(strT0).iterator();
                        do {
                            if (!((p119ic.h) it).c) {
                                next = null;
                                break;
                            }
                            next = ((C) it).next();
                        } while (com.bumptech.glide.d.S(((Number) next).intValue(), strT0));
                        Integer num = (Integer) next;
                        if (num != null) {
                            int iIntValue = num.intValue() - 1;
                            String strSubstring = strT0.substring(0, iIntValue);
                            kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
                            String strA0 = com.bumptech.glide.d.a0(strSubstring);
                            String strSubstring2 = strT0.substring(iIntValue);
                            kotlin.jvm.internal.h.f(strSubstring2, "substring(...)");
                            strT0 = strA0.concat(strSubstring2);
                        } else {
                            strT0 = com.bumptech.glide.d.a0(strT0);
                        }
                    } else if (strT0.length() != 0 && 'A' <= (cCharAt2 = strT0.charAt(0)) && cCharAt2 < '[') {
                        char lowerCase = Character.toLowerCase(cCharAt2);
                        String strSubstring3 = strT0.substring(1);
                        kotlin.jvm.internal.h.f(strSubstring3, "substring(...)");
                        strT0 = lowerCase + strSubstring3;
                    }
                }
                if (kotlin.reflect.jvm.internal.impl.name.h.f(strT0)) {
                    return kotlin.reflect.jvm.internal.impl.name.h.e(strT0);
                }
            }
        }
        return null;
    }

    public static String M(String str, q qVar, Pd.d dVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String str2 = org.bouncycastle.util.h.f36694a;
        stringBuffer.append(str);
        stringBuffer.append(" Public Key [");
        stringBuffer.append(n(qVar, dVar));
        stringBuffer.append("]");
        stringBuffer.append(str2);
        stringBuffer.append("            X: ");
        qVar.b();
        stringBuffer.append(qVar.f4354b.w().toString(16));
        stringBuffer.append(str2);
        stringBuffer.append("            Y: ");
        stringBuffer.append(qVar.e().w().toString(16));
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }

    public static G1.d N(w wVar, boolean z10, boolean z11) throws ParserException {
        if (z10) {
            Y(3, wVar, false);
        }
        wVar.o((int) wVar.i(), com.google.common.base.h.c);
        long jI = wVar.i();
        String[] strArr = new String[(int) jI];
        for (int i3 = 0; i3 < jI; i3++) {
            strArr[i3] = wVar.o((int) wVar.i(), com.google.common.base.h.c);
        }
        if (z11 && (wVar.q() & 1) == 0) {
            throw ParserException.createForMalformedContainer("framing bit expected to be set", null);
        }
        return new G1.d(strArr, 15);
    }

    public static final p093h0.c O(C1384c c1384c, int i3, WindowInsets windowInsets, boolean z10) {
        if (windowInsets == null) {
            return p093h0.c.f30714e;
        }
        I0 i10 = L0.g(c1384c, windowInsets).f12715a;
        if (z10) {
            p093h0.c cVarH = i10.h(i3);
            kotlin.jvm.internal.h.d(cVarH);
            return cVarH;
        }
        p093h0.c cVarG = i10.g(i3);
        kotlin.jvm.internal.h.d(cVarG);
        return cVarG;
    }

    public static void P(int[] iArr, int[] iArr2) {
        long j2 = ((long) iArr[0]) & 4294967295L;
        int i3 = 8;
        int i10 = 0;
        int i11 = 3;
        while (true) {
            int i12 = i11 - 1;
            long j3 = ((long) iArr[i11]) & 4294967295L;
            long j9 = j3 * j3;
            iArr2[i3 - 1] = (i10 << 31) | ((int) (j9 >>> 33));
            i3 -= 2;
            iArr2[i3] = (int) (j9 >>> 1);
            i10 = (int) j9;
            if (i12 <= 0) {
                long j10 = j2 * j2;
                long j11 = (j10 >>> 33) | (((long) (i10 << 31)) & 4294967295L);
                iArr2[0] = (int) j10;
                int i13 = ((int) (j10 >>> 32)) & 1;
                long j12 = ((long) iArr[1]) & 4294967295L;
                long j13 = ((long) iArr2[2]) & 4294967295L;
                long j14 = (j12 * j2) + j11;
                int i14 = (int) j14;
                iArr2[1] = i13 | (i14 << 1);
                int i15 = i14 >>> 31;
                long j15 = ((long) iArr[2]) & 4294967295L;
                long j16 = ((long) iArr2[3]) & 4294967295L;
                long j17 = ((long) iArr2[4]) & 4294967295L;
                long j18 = (j15 * j2) + j13 + (j14 >>> 32);
                int i16 = (int) j18;
                iArr2[2] = i15 | (i16 << 1);
                long jC = D0.c.c(j15, j12, j18 >>> 32, j16);
                long j19 = j17 + (jC >>> 32);
                long j20 = ((long) iArr[3]) & 4294967295L;
                long j21 = (((long) iArr2[5]) & 4294967295L) + (j19 >>> 32);
                long j22 = (((long) iArr2[6]) & 4294967295L) + (j21 >>> 32);
                long j23 = (j2 * j20) + (jC & 4294967295L);
                int i17 = (int) j23;
                iArr2[3] = (i16 >>> 31) | (i17 << 1);
                long jC2 = D0.c.c(j20, j12, j23 >>> 32, j19 & 4294967295L);
                long jC3 = D0.c.c(j20, j15, jC2 >>> 32, j21 & 4294967295L);
                long j24 = j22 + (jC3 >>> 32);
                int i18 = (int) jC2;
                iArr2[4] = (i17 >>> 31) | (i18 << 1);
                int i19 = i18 >>> 31;
                int i20 = (int) (jC3 & 4294967295L);
                iArr2[5] = i19 | (i20 << 1);
                int i21 = i20 >>> 31;
                int i22 = (int) j24;
                iArr2[6] = i21 | (i22 << 1);
                iArr2[7] = (i22 >>> 31) | ((iArr2[7] + ((int) (j24 >>> 32))) << 1);
                return;
            }
            i11 = i12;
        }
    }

    public static int Q(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = (((long) iArr[0]) & 4294967295L) - (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j2;
        long j3 = ((((long) iArr[1]) & 4294967295L) - (((long) iArr2[1]) & 4294967295L)) + (j2 >> 32);
        iArr3[1] = (int) j3;
        long j9 = ((((long) iArr[2]) & 4294967295L) - (((long) iArr2[2]) & 4294967295L)) + (j3 >> 32);
        iArr3[2] = (int) j9;
        long j10 = ((((long) iArr[3]) & 4294967295L) - (((long) iArr2[3]) & 4294967295L)) + (j9 >> 32);
        iArr3[3] = (int) j10;
        return (int) (j10 >> 32);
    }

    public static p273wc.a R(TypeUsage typeUsage, boolean z10, kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.G g3, int i3) {
        boolean z11 = (i3 & 1) != 0 ? false : z10;
        boolean z12 = (i3 & 2) == 0;
        if ((i3 & 4) != 0) {
            g3 = null;
        }
        kotlin.jvm.internal.h.g(typeUsage, "<this>");
        return new p273wc.a(typeUsage, z12, z11, g3 != null ? ve.a.S(g3) : null, 34);
    }

    public static String S(int i3) {
        Object[] objArr = {Integer.valueOf(Color.red(i3)), Integer.valueOf(Color.green(i3)), Integer.valueOf(Color.blue(i3)), Double.valueOf(((double) Color.alpha(i3)) / 255.0d)};
        int i10 = G.f575a;
        return String.format(Locale.US, "rgba(%d,%d,%d,%.3f)", objArr);
    }

    public static o T(Integer num) {
        o oVar = null;
        Object obj = null;
        if (num != null) {
            int iIntValue = num.intValue();
            p281x9.m mVar = p281x9.m.f38447d;
            for (Object obj2 : t.b0(p281x9.n.f38448b, p281x9.m.c, mVar, p281x9.m.f38446b)) {
                if (((o) obj2).f38449a == iIntValue) {
                    obj = obj2;
                    break;
                }
            }
            oVar = (o) obj;
            if (oVar == null) {
                return mVar;
            }
        }
        return oVar;
    }

    public static p281x9.p U(Integer num) {
        if (num == null || num.intValue() != 1) {
            return null;
        }
        return p281x9.p.f38450a;
    }

    public static A V(Integer num) {
        Object obj = null;
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        for (Object obj2 : t.b0(u.f38454b, p281x9.r.f38451b, p281x9.v.f38455b, p281x9.s.f38452b, p281x9.t.f38453b)) {
            if (((p281x9.w) obj2).f38456a == iIntValue) {
                obj = obj2;
                break;
            }
        }
        p281x9.w wVar = (p281x9.w) obj;
        return wVar != null ? wVar : z.f38462a;
    }

    public static final long W(long j2, long j3) {
        int iD;
        int iF = androidx.compose.ui.text.A.f(j2);
        int iE = androidx.compose.ui.text.A.e(j2);
        if (androidx.compose.ui.text.A.f(j3) >= androidx.compose.ui.text.A.e(j2) || androidx.compose.ui.text.A.f(j2) >= androidx.compose.ui.text.A.e(j3)) {
            if (iE > androidx.compose.ui.text.A.f(j3)) {
                iF -= androidx.compose.ui.text.A.d(j3);
                iD = androidx.compose.ui.text.A.d(j3);
                iE -= iD;
            }
        } else if (androidx.compose.ui.text.A.a(j3, j2)) {
            iF = androidx.compose.ui.text.A.f(j3);
            iE = iF;
        } else {
            if (androidx.compose.ui.text.A.a(j2, j3)) {
                iD = androidx.compose.ui.text.A.d(j3);
            } else {
                int iF2 = androidx.compose.ui.text.A.f(j3);
                if (iF >= androidx.compose.ui.text.A.e(j3) || iF2 > iF) {
                    iE = androidx.compose.ui.text.A.f(j3);
                } else {
                    iF = androidx.compose.ui.text.A.f(j3);
                    iD = androidx.compose.ui.text.A.d(j3);
                }
            }
            iE -= iD;
        }
        return androidx.compose.ui.text.x.b(iF, iE);
    }

    public static void X() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("Must be called from the main thread.");
        }
    }

    public static boolean Y(int i3, w wVar, boolean z10) throws ParserException {
        if (wVar.b() < 7) {
            if (z10) {
                return false;
            }
            int iB = wVar.b();
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("too short header: ");
            sb2.append(iB);
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
        if (wVar.q() != i3) {
            if (z10) {
                return false;
            }
            String strValueOf = String.valueOf(Integer.toHexString(i3));
            throw ParserException.createForMalformedContainer(strValueOf.length() != 0 ? "expected header type ".concat(strValueOf) : new String("expected header type "), null);
        }
        if (wVar.q() == 118 && wVar.q() == 111 && wVar.q() == 114 && wVar.q() == 98 && wVar.q() == 105 && wVar.q() == 115) {
            return true;
        }
        if (z10) {
            return false;
        }
        throw ParserException.createForMalformedContainer("expected characters 'vorbis'", null);
    }

    public static int a(int i3, int i10) {
        return androidx.compose.foundation.text.o.c(i3, i10, 31);
    }

    public static String b(org.bouncycastle.crypto.d dVar) {
        String strB = dVar.b();
        int iIndexOf = strB.indexOf(45);
        if (iIndexOf <= 0 || strB.startsWith("SHA3")) {
            return strB;
        }
        return strB.substring(0, iIndexOf) + strB.substring(iIndexOf + 1);
    }

    public static final boolean c(String str) {
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (kotlin.jvm.internal.h.i(cCharAt, 128) >= 0 || Character.isLetter(cCharAt)) {
                return true;
            }
        }
        return false;
    }

    public static final String d(String str) {
        if (str == null) {
            str = "";
        }
        return kotlin.text.q.m1(str, '/');
    }

    public static int e(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L) + (((long) iArr3[0]) & 4294967295L);
        iArr3[0] = (int) j2;
        long j3 = (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (((long) iArr3[1]) & 4294967295L) + (j2 >>> 32);
        iArr3[1] = (int) j3;
        long j9 = (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (((long) iArr3[2]) & 4294967295L) + (j3 >>> 32);
        iArr3[2] = (int) j9;
        long j10 = (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (((long) iArr3[3]) & 4294967295L) + (j9 >>> 32);
        iArr3[3] = (int) j10;
        return (int) (j10 >>> 32);
    }

    public static kotlin.reflect.jvm.internal.impl.resolve.constants.f f(Class cls) {
        int i3 = 0;
        while (cls.isArray()) {
            i3++;
            cls = cls.getComponentType();
        }
        if (!cls.isPrimitive()) {
            kotlin.reflect.jvm.internal.impl.name.b bVarA = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(cls);
            String str = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f33999a;
            kotlin.reflect.jvm.internal.impl.name.c fqName = bVarA.a();
            kotlin.jvm.internal.h.g(fqName, "fqName");
            kotlin.reflect.jvm.internal.impl.name.b bVar = (kotlin.reflect.jvm.internal.impl.name.b) kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f34005h.get(fqName.i());
            if (bVar != null) {
                bVarA = bVar;
            }
            return new kotlin.reflect.jvm.internal.impl.resolve.constants.f(bVarA, i3);
        }
        if (cls.equals(Void.TYPE)) {
            kotlin.reflect.jvm.internal.impl.name.c cVarG = p152lc.n.f35729d.g();
            kotlin.reflect.jvm.internal.impl.name.c cVarE = cVarG.e();
            kotlin.reflect.jvm.internal.impl.name.h hVarF = cVarG.f();
            kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
            return new kotlin.reflect.jvm.internal.impl.resolve.constants.f(new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF), i3);
        }
        PrimitiveType primitiveType = JvmPrimitiveType.get(cls.getName()).getPrimitiveType();
        kotlin.jvm.internal.h.f(primitiveType, "getPrimitiveType(...)");
        if (i3 > 0) {
            kotlin.reflect.jvm.internal.impl.name.c topLevelFqName = primitiveType.getArrayTypeFqName();
            kotlin.jvm.internal.h.g(topLevelFqName, "topLevelFqName");
            kotlin.reflect.jvm.internal.impl.name.c cVarE2 = topLevelFqName.e();
            kotlin.reflect.jvm.internal.impl.name.h hVarF2 = topLevelFqName.f();
            kotlin.jvm.internal.h.f(hVarF2, "shortName(...)");
            return new kotlin.reflect.jvm.internal.impl.resolve.constants.f(new kotlin.reflect.jvm.internal.impl.name.b(cVarE2, hVarF2), i3 - 1);
        }
        kotlin.reflect.jvm.internal.impl.name.c topLevelFqName2 = primitiveType.getTypeFqName();
        kotlin.jvm.internal.h.g(topLevelFqName2, "topLevelFqName");
        kotlin.reflect.jvm.internal.impl.name.c cVarE3 = topLevelFqName2.e();
        kotlin.reflect.jvm.internal.impl.name.h hVarF3 = topLevelFqName2.f();
        kotlin.jvm.internal.h.f(hVarF3, "shortName(...)");
        return new kotlin.reflect.jvm.internal.impl.resolve.constants.f(new kotlin.reflect.jvm.internal.impl.name.b(cVarE3, hVarF3), i3);
    }

    public static void g(ArrayList arrayList) {
        Object objM708constructorimpl;
        ArrayList<ReactPackage> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((ReactPackage) obj).getClass().getName().equals("com.swmansion.rnscreens.RNScreensPackage")) {
                arrayList2.add(obj);
            }
        }
        for (ReactPackage reactPackage : arrayList2) {
            try {
                Field declaredField = reactPackage.getClass().getDeclaredField("screenDummyLayoutHelper");
                declaredField.setAccessible(true);
                if (declaredField.get(reactPackage) != null) {
                    declaredField.set(reactPackage, null);
                    boolean z10 = l.f27667a;
                    Log.d("RnScreensLeakCleaner", "clear screenDummyLayoutHelper: activity destroy");
                }
                objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl != null) {
                boolean z11 = l.f27667a;
                AbstractC1141j.z("clear screenDummyLayoutHelper failed: ", thM711exceptionOrNullimpl.getMessage(), "RnScreensLeakCleaner");
            }
        }
    }

    public static void h(int i3, int[] iArr, int[] iArr2) {
        iArr2[i3] = iArr[0];
        iArr2[i3 + 1] = iArr[1];
        iArr2[i3 + 2] = iArr[2];
        iArr2[i3 + 3] = iArr[3];
    }

    public static void i(int i3, long[] jArr, long[] jArr2) {
        jArr2[i3] = jArr[0];
        jArr2[i3 + 1] = jArr[1];
    }

    public static final androidx.core.util.d j(U poolFactory) {
        kotlin.jvm.internal.h.g(poolFactory, "poolFactory");
        int i3 = ((b3.t) poolFactory.f11666b).c.f13840d;
        androidx.core.util.e eVar = new androidx.core.util.e(i3);
        for (int i10 = 0; i10 < i3; i10++) {
            k kVar = w2.a.f38072a;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16384);
            kotlin.jvm.internal.h.f(byteBufferAllocate, "allocate(...)");
            eVar.release(byteBufferAllocate);
        }
        return eVar;
    }

    public static String k(String str) {
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(AbstractC1141j.b(5, str), str));
        sb2.append(".");
        sb2.append(str);
        sb2.append(",.");
        sb2.append(str);
        sb2.append(" *");
        return sb2.toString();
    }

    public static boolean l(BluetoothHeadset bluetoothHeadset, BluetoothDevice bluetoothDevice) {
        try {
            Object objInvoke = BluetoothHeadset.class.getMethod("disconnect", BluetoothDevice.class).invoke(bluetoothHeadset, bluetoothDevice);
            kotlin.jvm.internal.h.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) objInvoke).booleanValue();
        } catch (IllegalAccessException e10) {
            e10.printStackTrace();
            return false;
        } catch (NoSuchMethodException e11) {
            e11.printStackTrace();
            return false;
        } catch (InvocationTargetException e12) {
            e12.printStackTrace();
            return false;
        }
    }

    public static Object m(f fVar, Object obj, Function2 operation) {
        kotlin.jvm.internal.h.g(operation, "operation");
        return operation.invoke(obj, fVar);
    }

    public static String n(q qVar, Pd.d dVar) {
        Qd.h hVar = dVar.f4115a;
        q qVar2 = dVar.c;
        char[] cArr = org.bouncycastle.util.d.f36692a;
        int i3 = 0;
        byte[] bArrH = qVar.h(false);
        if (hVar == null) {
            Dd.l lVar = new Dd.l();
            lVar.update(bArrH, 0, bArrH.length);
            byte[] bArr = new byte[20];
            lVar.k(0, 20, bArr);
            StringBuffer stringBuffer = new StringBuffer();
            while (i3 != 20) {
                if (i3 > 0) {
                    stringBuffer.append(":");
                }
                stringBuffer.append(cArr[(bArr[i3] >>> 4) & 15]);
                stringBuffer.append(cArr[bArr[i3] & 15]);
                i3++;
            }
            return stringBuffer.toString();
        }
        byte[] bArrF = org.bouncycastle.util.d.f(bArrH, hVar.f4339b.f(), hVar.c.f(), qVar2.h(false));
        Dd.l lVar2 = new Dd.l();
        lVar2.update(bArrF, 0, bArrF.length);
        byte[] bArr2 = new byte[20];
        lVar2.k(0, 20, bArr2);
        StringBuffer stringBuffer2 = new StringBuffer();
        while (i3 != 20) {
            if (i3 > 0) {
                stringBuffer2.append(":");
            }
            stringBuffer2.append(cArr[(bArr2[i3] >>> 4) & 15]);
            stringBuffer2.append(cArr[bArr2[i3] & 15]);
            i3++;
        }
        return stringBuffer2.toString();
    }

    public static f o(f fVar, g key) {
        kotlin.jvm.internal.h.g(key, "key");
        if (kotlin.jvm.internal.h.b(fVar.getKey(), key)) {
            return fVar;
        }
        return null;
    }

    public static String p(C1922q c1922q) {
        String strC = (String) Cd.f.c.get(c1922q);
        if (strC == null) {
            strC = (String) p274wd.e.c.get(c1922q);
        }
        if (strC == null) {
            strC = (String) p238sd.a.f37699b.get(c1922q);
        }
        if (strC == null) {
            strC = (String) p284xd.a.c.get(c1922q);
        }
        if (strC == null) {
            strC = (String) p141kd.a.c.get(c1922q);
        }
        if (strC == null) {
            strC = p178nd.b.c(c1922q);
        }
        if (strC == null) {
            strC = (String) p202pd.a.c.get(c1922q);
        }
        return strC == null ? (String) Ed.b.f1426d.get(c1922q) : strC;
    }

    public static Id.m q(Ld.a aVar, Pd.d dVar) {
        if (!(dVar instanceof Pd.b)) {
            return new Id.m(dVar.f4115a, dVar.c, dVar.f4117d, dVar.f4118e, dVar.f4116b);
        }
        Pd.b bVar = (Pd.b) dVar;
        s(bVar.f4113f);
        return new Id.n(bVar.f4115a, bVar.c, bVar.f4117d, bVar.f4118e, bVar.f4116b);
    }

    public static i r(C1922q c1922q) {
        j jVar = (j) Ed.b.c.get(c1922q);
        i iVarB = jVar == null ? null : jVar.b();
        return iVarB == null ? p195p6.a.u(c1922q) : iVarB;
    }

    public static C1922q s(String str) {
        C1922q c1922q = null;
        if (str == null || str.length() < 1) {
            return null;
        }
        int iIndexOf = str.indexOf(32);
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf + 1);
        }
        char cCharAt = str.charAt(0);
        if (cCharAt >= '0' && cCharAt <= '2') {
            try {
                c1922q = new C1922q(str);
            } catch (Exception unused) {
            }
        }
        if (c1922q != null) {
            return c1922q;
        }
        C1922q c1922qD = (C1922q) Cd.f.f743a.get(org.bouncycastle.util.h.c(str));
        if (c1922qD == null) {
            c1922qD = (C1922q) p274wd.e.f38272a.get(org.bouncycastle.util.h.c(str));
        }
        if (c1922qD == null) {
            c1922qD = (C1922q) p238sd.a.f37698a.get(org.bouncycastle.util.h.e(str));
        }
        if (c1922qD == null) {
            c1922qD = (C1922q) p284xd.a.f38483a.get(org.bouncycastle.util.h.c(str));
        }
        if (c1922qD == null) {
            c1922qD = (C1922q) p141kd.a.f33818a.get(org.bouncycastle.util.h.c(str));
        }
        if (c1922qD == null) {
            c1922qD = p178nd.b.d(str);
        }
        if (c1922qD == null) {
            c1922qD = (C1922q) p202pd.a.f37321a.get(org.bouncycastle.util.h.c(str));
        }
        return (c1922qD == null && str.equals("curve25519")) ? p166md.a.f35961a : c1922qD;
    }

    public static int t(Ld.a aVar, BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger != null) {
            return bigInteger.bitLength();
        }
        Pd.d dVarA = ((org.bouncycastle.jce.provider.a) aVar).a();
        return dVarA == null ? bigInteger2.bitLength() : dVarA.f4117d.bitLength();
    }

    public static int u(List list, InputStream inputStream, com.bumptech.glide.load.engine.bitmap_recycle.f fVar) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new com.bumptech.glide.load.resource.bitmap.w(inputStream, fVar);
        }
        inputStream.mark(MemoryLruHelper.MAX_LRU_SIZE);
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                int iA = ((N1.c) list.get(i3)).a(inputStream, fVar);
                inputStream.reset();
                if (iA != -1) {
                    return iA;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return -1;
    }

    public static final long v(double d10) {
        return F((float) d10, 4294967296L);
    }

    public static final long w(int i3) {
        return F(i3, 4294967296L);
    }

    public static ImageHeaderParser$ImageType x(List list, InputStream inputStream, com.bumptech.glide.load.engine.bitmap_recycle.f fVar) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new com.bumptech.glide.load.resource.bitmap.w(inputStream, fVar);
        }
        inputStream.mark(MemoryLruHelper.MAX_LRU_SIZE);
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeD = ((N1.c) list.get(i3)).d(inputStream);
                inputStream.reset();
                if (imageHeaderParser$ImageTypeD != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeD;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static ImageHeaderParser$ImageType y(List list, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeB = ((N1.c) list.get(i3)).b(byteBuffer);
                AtomicReference atomicReference = p071f2.a.f30288a;
                if (imageHeaderParser$ImageTypeB != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeB;
                }
            } catch (Throwable th) {
                AtomicReference atomicReference2 = p071f2.a.f30288a;
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static boolean z(int[] iArr, int[] iArr2) {
        for (int i3 = 3; i3 >= 0; i3--) {
            int i10 = iArr[i3] ^ Integer.MIN_VALUE;
            int i11 = Integer.MIN_VALUE ^ iArr2[i3];
            if (i10 < i11) {
                return false;
            }
            if (i10 > i11) {
                return true;
            }
        }
        return true;
    }
}
