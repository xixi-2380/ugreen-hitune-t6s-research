package J;

import J.c;
import T.o;
import V8.b;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.ExtractedText;
import androidx.activity.F;
import androidx.activity.G;
import androidx.compose.ui.text.input.w;
import androidx.media3.common.d;
import b3.s;
import com.doubaosdk.doubaoagentsdk.AiAgentSdk;
import com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback;
import com.facebook.react.ReactApplication;
import com.google.android.exoplayer2.AbstractC1141j;
import com.journeyapps.barcodescanner.j;
import com.quick.qt.analytics.pro.ak;
import com.realsil.sdk.core.bluetooth.connection.le.f;
import com.startburst.sdk.resp.AuthInfoRes;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.th3rdwave.safeareacontext.g;
import com.ugreen.common.l;
import com.ugreen.iot.R;
import io.mimi.sdk.profile.m;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.n;
import kotlin.reflect.jvm.internal.impl.descriptors.I;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.load.java.AbstractC1986b;
import kotlin.reflect.jvm.internal.impl.load.java.C;
import kotlin.reflect.jvm.internal.impl.load.java.C1987c;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.C2020e;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.U;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.W;
import kotlin.reflect.jvm.internal.impl.types.checker.p;
import kotlin.text.q;
import kotlin.text.x;
import p107i.C1751d;
import p107i.C1754g;
import p107i.DialogInterfaceC1755h;
import p128ja.k;
import p130jd.AbstractC1919n;
import p130jd.C1913h;
import p130jd.P;
import p130jd.b0;
import p152lc.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static float f2838a = 10.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static float f2839b = 1.0f;
    public static boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f2840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static DialogInterfaceC1755h f2841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static V8.b f2842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static androidx.compose.ui.graphics.vector.e f2843g;

    public static byte[] A(Bd.a aVar, AbstractC1919n abstractC1919n) {
        try {
            return new ud.c(aVar, abstractC1919n.e(), null, null).g();
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] B(Bd.a aVar, AbstractC1919n abstractC1919n) {
        try {
            P p3 = new P(abstractC1919n.e().g(), 0);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C1913h c1913h = new C1913h(2);
            c1913h.a(aVar);
            c1913h.a(p3);
            b0 b0Var = new b0(c1913h, 0);
            b0Var.f33656d = -1;
            b0Var.k(byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.Map] */
    public static final String C(InterfaceC1977s interfaceC1977s) {
        h hVar;
        InterfaceC1962c interfaceC1962cE = i.y(interfaceC1977s) ? E(interfaceC1977s) : null;
        if (interfaceC1962cE != null) {
            InterfaceC1962c interfaceC1962cK = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.k(interfaceC1962cE);
            if (interfaceC1962cK instanceof J) {
                i.y(interfaceC1962cK);
                InterfaceC1962c interfaceC1962cB = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.b(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.k(interfaceC1962cK), C1987c.f34153d);
                if (interfaceC1962cB != null && (hVar = (h) kotlin.reflect.jvm.internal.impl.load.java.e.f34168a.get(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g(interfaceC1962cB))) != null) {
                    return hVar.b();
                }
            } else if (interfaceC1962cK instanceof L) {
                int i3 = AbstractC1986b.f34151l;
                LinkedHashMap linkedHashMap = C.f34148i;
                String strM = g.m((L) interfaceC1962cK);
                h hVar2 = strM == null ? null : (h) linkedHashMap.get(strM);
                if (hVar2 != null) {
                    return hVar2.b();
                }
            }
        }
        return null;
    }

    public static final long D(KeyEvent keyEvent) {
        return p095h3.d.j(keyEvent.getKeyCode());
    }

    public static final InterfaceC1962c E(InterfaceC1962c interfaceC1962c) {
        kotlin.jvm.internal.h.g(interfaceC1962c, "<this>");
        if (!C.j.contains(interfaceC1962c.getName()) && !kotlin.reflect.jvm.internal.impl.load.java.e.f34170d.contains(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.k(interfaceC1962c).getName())) {
            return null;
        }
        if ((interfaceC1962c instanceof J) || (interfaceC1962c instanceof I)) {
            return kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.b(interfaceC1962c, C1987c.f34155f);
        }
        if (interfaceC1962c instanceof L) {
            return kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.b(interfaceC1962c, C1987c.f34156g);
        }
        return null;
    }

    public static final InterfaceC1962c F(InterfaceC1962c interfaceC1962c) {
        kotlin.jvm.internal.h.g(interfaceC1962c, "<this>");
        InterfaceC1962c interfaceC1962cE = E(interfaceC1962c);
        if (interfaceC1962cE != null) {
            return interfaceC1962cE;
        }
        int i3 = kotlin.reflect.jvm.internal.impl.load.java.d.f34159l;
        h name = interfaceC1962c.getName();
        kotlin.jvm.internal.h.f(name, "getName(...)");
        if (kotlin.reflect.jvm.internal.impl.load.java.d.b(name)) {
            return kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.b(interfaceC1962c, C1987c.f34157h);
        }
        return null;
    }

    public static final int G(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static boolean H(int[] iArr, int[] iArr2) {
        for (int i3 = 4; i3 >= 0; i3--) {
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

    public static final boolean I(InterfaceC1964e interfaceC1964e, InterfaceC1962c specialCallableDescriptor) {
        kotlin.jvm.internal.h.g(interfaceC1964e, "<this>");
        kotlin.jvm.internal.h.g(specialCallableDescriptor, "specialCallableDescriptor");
        InterfaceC1969j interfaceC1969jG = specialCallableDescriptor.g();
        kotlin.jvm.internal.h.e(interfaceC1969jG, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        A aL = ((InterfaceC1964e) interfaceC1969jG).l();
        kotlin.jvm.internal.h.f(aL, "getDefaultType(...)");
        for (InterfaceC1964e interfaceC1964eJ = Gc.e.j(interfaceC1964e); interfaceC1964eJ != null; interfaceC1964eJ = Gc.e.j(interfaceC1964eJ)) {
            if (!(interfaceC1964eJ instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.c)) {
                A aL2 = interfaceC1964eJ.l();
                if (aL2 == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "subtype", "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure", "findCorrespondingSupertype"));
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                W wG = null;
                arrayDeque.add(new p(aL2, null));
                K kS = aL.s();
                while (!arrayDeque.isEmpty()) {
                    p pVar = (p) arrayDeque.poll();
                    AbstractC2037w abstractC2037wG = pVar.f34871a;
                    K kS2 = abstractC2037wG.s();
                    if (kS2 == null) {
                        kotlin.reflect.jvm.internal.impl.types.checker.h.a(3);
                        throw null;
                    }
                    if (kS == null) {
                        kotlin.reflect.jvm.internal.impl.types.checker.h.a(4);
                        throw null;
                    }
                    if (kS2.equals(kS)) {
                        boolean zT = abstractC2037wG.t();
                        for (p pVar2 = pVar.f34872b; pVar2 != null; pVar2 = pVar2.f34872b) {
                            AbstractC2037w abstractC2037w = pVar2.f34871a;
                            List listP = abstractC2037w.p();
                            C2020e c2020e = kotlin.reflect.jvm.internal.impl.types.L.f34837b;
                            if (listP != null && listP.isEmpty()) {
                                abstractC2037wG = new S(c2020e.f(abstractC2037w.s(), abstractC2037w.p())).g(abstractC2037wG, Variance.INVARIANT);
                                break;
                            }
                            Iterator it = listP.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    abstractC2037wG = new S(c2020e.f(abstractC2037w.s(), abstractC2037w.p())).g(abstractC2037wG, Variance.INVARIANT);
                                    break;
                                }
                                Variance varianceA = ((N) it.next()).a();
                                Variance variance = Variance.INVARIANT;
                                if (varianceA != variance) {
                                    abstractC2037wG = (AbstractC2037w) R5.a.e(new S(com.facebook.imagepipeline.nativecode.b.r0(c2020e.f(abstractC2037w.s(), abstractC2037w.p()))).g(abstractC2037wG, variance)).f4593b;
                                    break;
                                }
                            }
                            zT = zT || abstractC2037w.t();
                        }
                        K kS3 = abstractC2037wG.s();
                        if (kS3 == null) {
                            kotlin.reflect.jvm.internal.impl.types.checker.h.a(3);
                            throw null;
                        }
                        if (kS3.equals(kS)) {
                            wG = U.g(abstractC2037wG, zT);
                            break;
                        }
                        throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + kotlin.reflect.jvm.internal.impl.types.checker.h.n(kS3) + ", \n\nsupertype: " + kotlin.reflect.jvm.internal.impl.types.checker.h.n(kS) + " \n" + kS3.equals(kS));
                    }
                    for (AbstractC2037w abstractC2037w2 : kS2.r()) {
                        kotlin.jvm.internal.h.d(abstractC2037w2);
                        arrayDeque.add(new p(abstractC2037w2, pVar));
                    }
                }
                if (wG != null) {
                    return !i.y(interfaceC1964eJ);
                }
            }
        }
        return false;
    }

    public static Continuation J(Continuation continuation) {
        Continuation<Object> continuationIntercepted;
        kotlin.jvm.internal.h.g(continuation, "<this>");
        ContinuationImpl continuationImpl = continuation instanceof ContinuationImpl ? (ContinuationImpl) continuation : null;
        return (continuationImpl == null || (continuationIntercepted = continuationImpl.intercepted()) == null) ? continuation : continuationIntercepted;
    }

    public static boolean K(int i3) {
        return i3 != 0 && p093h0.b.e(i3) > 0.5d;
    }

    public static boolean L(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i3 = 1; i3 < 5; i3++) {
            if (iArr[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean M(int[] iArr) {
        for (int i3 = 0; i3 < 5; i3++) {
            if (iArr[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    public static int N(int i3, float f10, int i10) {
        return p093h0.b.g(p093h0.b.i(i10, Math.round(Color.alpha(i10) * f10)), i3);
    }

    public static final DialogInterfaceC1755h O(Context ctx, int i3, int i10, int i11, int i12, p051dc.a aVar, p051dc.a onNegative, p051dc.a aVar2) {
        kotlin.jvm.internal.h.g(ctx, "ctx");
        kotlin.jvm.internal.h.g(onNegative, "onNegative");
        C1754g c1754g = new C1754g(ctx, R.style.Dialog_Mimi);
        c1754g.b(i3);
        c1754g.a(i10);
        c1754g.setNegativeButton(i12, new m(onNegative, 1));
        c1754g.setPositiveButton(i11, new com.journeyapps.barcodescanner.i(aVar));
        C1751d c1751d = c1754g.f30957a;
        if (aVar2 != null) {
            c1751d.f30921n = new j(aVar2, 3);
        } else {
            c1751d.f30920m = false;
        }
        DialogInterfaceC1755h dialogInterfaceC1755hCreate = c1754g.create();
        f2841e = dialogInterfaceC1755hCreate;
        kotlin.jvm.internal.h.d(dialogInterfaceC1755hCreate);
        return dialogInterfaceC1755hCreate;
    }

    public static /* synthetic */ DialogInterfaceC1755h P(Context context, int i3, int i10, int i11, int i12, p051dc.a aVar, p051dc.a aVar2, int i13) {
        if ((i13 & 16) != 0) {
            i12 = R.string.mimi_generic_action_cancel;
        }
        return O(context, i3, i10, i11, i12, aVar, aVar2, aVar2);
    }

    public static void Q(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) iArr2[0]) & 4294967295L;
        long j2 = ((long) iArr2[1]) & 4294967295L;
        long j3 = ((long) iArr2[2]) & 4294967295L;
        long j9 = ((long) iArr2[3]) & 4294967295L;
        long j10 = ((long) iArr2[4]) & 4294967295L;
        long j11 = ((long) iArr[0]) & 4294967295L;
        int i3 = 1;
        long j12 = j11 * j;
        iArr3[0] = (int) j12;
        char c10 = ' ';
        long j13 = (j12 >>> 32) + (j11 * j2);
        iArr3[1] = (int) j13;
        long j14 = (j13 >>> 32) + (j11 * j3);
        iArr3[2] = (int) j14;
        long j15 = (j14 >>> 32) + (j11 * j9);
        iArr3[3] = (int) j15;
        long j16 = (j11 * j10) + (j15 >>> 32);
        iArr3[4] = (int) j16;
        int i10 = 5;
        iArr3[5] = (int) (j16 >>> 32);
        while (true) {
            int i11 = i3;
            if (i11 >= i10) {
                return;
            }
            long j17 = ((long) iArr[i11]) & 4294967295L;
            long j18 = (j17 * j) + (((long) iArr3[i11]) & 4294967295L);
            iArr3[i11] = (int) j18;
            i3 = i11 + 1;
            char c11 = c10;
            long j19 = (j17 * j2) + (((long) iArr3[i3]) & 4294967295L) + (j18 >>> c10);
            iArr3[i3] = (int) j19;
            int i12 = i11 + 2;
            long j20 = j10;
            long j21 = (j17 * j3) + (((long) iArr3[i12]) & 4294967295L) + (j19 >>> c11);
            iArr3[i12] = (int) j21;
            long j22 = j21 >>> c11;
            int i13 = i11 + 3;
            long j23 = (j17 * j9) + (((long) iArr3[i13]) & 4294967295L) + j22;
            iArr3[i13] = (int) j23;
            long j24 = j23 >>> c11;
            int i14 = i11 + 4;
            long j25 = (j17 * j20) + (((long) iArr3[i14]) & 4294967295L) + j24;
            iArr3[i14] = (int) j25;
            iArr3[i11 + 5] = (int) (j25 >>> c11);
            c10 = c11;
            j10 = j20;
            i10 = 5;
        }
    }

    public static int R(int[] iArr, int[] iArr2, int[] iArr3) {
        int i3 = 0;
        long j = 4294967295L;
        long j2 = ((long) iArr2[0]) & 4294967295L;
        long j3 = ((long) iArr2[1]) & 4294967295L;
        long j9 = ((long) iArr2[2]) & 4294967295L;
        long j10 = ((long) iArr2[3]) & 4294967295L;
        long j11 = ((long) iArr2[4]) & 4294967295L;
        long j12 = 0;
        while (i3 < 5) {
            long j13 = j;
            long j14 = ((long) iArr[i3]) & j13;
            int i10 = i3;
            long j15 = (j14 * j2) + (((long) iArr3[i3]) & j13);
            iArr3[i10] = (int) j15;
            int i11 = i10 + 1;
            long j16 = (j14 * j3) + (((long) iArr3[i11]) & j13) + (j15 >>> 32);
            iArr3[i11] = (int) j16;
            int i12 = i10 + 2;
            long j17 = (j14 * j9) + (((long) iArr3[i12]) & j13) + (j16 >>> 32);
            iArr3[i12] = (int) j17;
            int i13 = i10 + 3;
            long j18 = (j14 * j10) + (((long) iArr3[i13]) & j13) + (j17 >>> 32);
            iArr3[i13] = (int) j18;
            int i14 = i10 + 4;
            long j19 = (j14 * j11) + (((long) iArr3[i14]) & j13) + (j18 >>> 32);
            iArr3[i14] = (int) j19;
            int i15 = i10 + 5;
            long j20 = (j19 >>> 32) + (((long) iArr3[i15]) & j13) + j12;
            iArr3[i15] = (int) j20;
            j12 = j20 >>> 32;
            j = j13;
            j2 = j2;
            i3 = i11;
        }
        return (int) j12;
    }

    public static void S(p182o4.a aVar) {
        aVar.k = -3.4028235E38f;
        aVar.j = Integer.MIN_VALUE;
        CharSequence charSequence = aVar.f36234a;
        if (charSequence instanceof Spanned) {
            if (!(charSequence instanceof Spannable)) {
                aVar.f36234a = SpannableString.valueOf(charSequence);
            }
            CharSequence charSequence2 = aVar.f36234a;
            charSequence2.getClass();
            Spannable spannable = (Spannable) charSequence2;
            for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                if ((obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan)) {
                    spannable.removeSpan(obj);
                }
            }
        }
    }

    public static final com.ugreen.rnmodule.rn.m T(ReactApplication reactApplication) {
        com.ugreen.rnmodule.rn.m mVar = reactApplication instanceof com.ugreen.rnmodule.rn.m ? (com.ugreen.rnmodule.rn.m) reactApplication : null;
        if (mVar != null) {
            return mVar;
        }
        throw new IllegalStateException("Application must implement UgreenReactNativeHostAccessor (see MyApplication)");
    }

    public static float U(int i3, int i10, int i11, float f10) {
        float f11;
        if (f10 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i3 == 0) {
            f11 = i11;
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    return -3.4028235E38f;
                }
                return f10;
            }
            f11 = i10;
        }
        return f10 * f11;
    }

    public static void V(Drawable drawable, int i3) {
        drawable.setTint(i3);
    }

    public static void W(String str) {
        boolean z10 = l.f27667a;
        Log.i("SPPUtil", str);
    }

    public static void X(int[] iArr, int[] iArr2) {
        long j = ((long) iArr[0]) & 4294967295L;
        int i3 = 10;
        int i10 = 0;
        int i11 = 4;
        while (true) {
            int i12 = i11 - 1;
            long j2 = ((long) iArr[i11]) & 4294967295L;
            long j3 = j2 * j2;
            iArr2[i3 - 1] = (i10 << 31) | ((int) (j3 >>> 33));
            i3 -= 2;
            iArr2[i3] = (int) (j3 >>> 1);
            i10 = (int) j3;
            if (i12 <= 0) {
                long j9 = j * j;
                long j10 = (j9 >>> 33) | (((long) (i10 << 31)) & 4294967295L);
                iArr2[0] = (int) j9;
                int i13 = ((int) (j9 >>> 32)) & 1;
                long j11 = ((long) iArr[1]) & 4294967295L;
                long j12 = ((long) iArr2[2]) & 4294967295L;
                long j13 = (j11 * j) + j10;
                int i14 = (int) j13;
                iArr2[1] = i13 | (i14 << 1);
                long j14 = ((long) iArr[2]) & 4294967295L;
                long j15 = ((long) iArr2[3]) & 4294967295L;
                long j16 = ((long) iArr2[4]) & 4294967295L;
                long j17 = (j14 * j) + j12 + (j13 >>> 32);
                int i15 = (int) j17;
                iArr2[2] = (i15 << 1) | (i14 >>> 31);
                long jC = D0.c.c(j14, j11, j17 >>> 32, j15);
                long j18 = j16 + (jC >>> 32);
                long j19 = ((long) iArr[3]) & 4294967295L;
                long j20 = (((long) iArr2[5]) & 4294967295L) + (j18 >>> 32);
                long j21 = j18 & 4294967295L;
                long j22 = (((long) iArr2[6]) & 4294967295L) + (j20 >>> 32);
                long j23 = j20 & 4294967295L;
                long j24 = (j19 * j) + (jC & 4294967295L);
                int i16 = (int) j24;
                iArr2[3] = (i15 >>> 31) | (i16 << 1);
                int i17 = i16 >>> 31;
                long jC2 = D0.c.c(j19, j11, j24 >>> 32, j21);
                long jC3 = D0.c.c(j19, j14, jC2 >>> 32, j23);
                long j25 = j22 + (jC3 >>> 32);
                long j26 = ((long) iArr[4]) & 4294967295L;
                long j27 = (((long) iArr2[7]) & 4294967295L) + (j25 >>> 32);
                long j28 = j25 & 4294967295L;
                long j29 = (((long) iArr2[8]) & 4294967295L) + (j27 >>> 32);
                long j30 = (j26 * j) + (jC2 & 4294967295L);
                int i18 = (int) j30;
                iArr2[4] = i17 | (i18 << 1);
                int i19 = i18 >>> 31;
                long jC4 = D0.c.c(j26, j11, j30 >>> 32, jC3 & 4294967295L);
                long jC5 = D0.c.c(j26, j14, jC4 >>> 32, j28);
                long jC6 = D0.c.c(j26, j19, jC5 >>> 32, j27 & 4294967295L);
                long j31 = j29 + (jC6 >>> 32);
                int i20 = (int) jC4;
                iArr2[5] = (i20 << 1) | i19;
                int i21 = (int) jC5;
                iArr2[6] = (i20 >>> 31) | (i21 << 1);
                int i22 = i21 >>> 31;
                int i23 = (int) jC6;
                iArr2[7] = i22 | (i23 << 1);
                int i24 = i23 >>> 31;
                int i25 = (int) j31;
                iArr2[8] = i24 | (i25 << 1);
                iArr2[9] = ((iArr2[9] + ((int) (j31 >>> 32))) << 1) | (i25 >>> 31);
                return;
            }
            i11 = i12;
        }
    }

    public static int Y(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & 4294967295L) - (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j;
        long j2 = ((((long) iArr[1]) & 4294967295L) - (((long) iArr2[1]) & 4294967295L)) + (j >> 32);
        iArr3[1] = (int) j2;
        long j3 = ((((long) iArr[2]) & 4294967295L) - (((long) iArr2[2]) & 4294967295L)) + (j2 >> 32);
        iArr3[2] = (int) j3;
        long j9 = ((((long) iArr[3]) & 4294967295L) - (((long) iArr2[3]) & 4294967295L)) + (j3 >> 32);
        iArr3[3] = (int) j9;
        long j10 = ((((long) iArr[4]) & 4294967295L) - (((long) iArr2[4]) & 4294967295L)) + (j9 >> 32);
        iArr3[4] = (int) j10;
        return (int) (j10 >> 32);
    }

    public static void Z(int[] iArr, int[] iArr2) {
        long j = (((long) iArr2[0]) & 4294967295L) - (((long) iArr[0]) & 4294967295L);
        iArr2[0] = (int) j;
        long j2 = ((((long) iArr2[1]) & 4294967295L) - (((long) iArr[1]) & 4294967295L)) + (j >> 32);
        iArr2[1] = (int) j2;
        long j3 = ((((long) iArr2[2]) & 4294967295L) - (((long) iArr[2]) & 4294967295L)) + (j2 >> 32);
        iArr2[2] = (int) j3;
        long j9 = ((((long) iArr2[3]) & 4294967295L) - (((long) iArr[3]) & 4294967295L)) + (j3 >> 32);
        iArr2[3] = (int) j9;
        iArr2[4] = (int) (((((long) iArr2[4]) & 4294967295L) - (4294967295L & ((long) iArr[4]))) + (j9 >> 32));
    }

    public static final long a(float f10, float f11) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
        int i3 = o.c;
        return jFloatToRawIntBits;
    }

    public static BigInteger a0(int[] iArr) {
        byte[] bArr = new byte[20];
        for (int i3 = 0; i3 < 5; i3++) {
            int i10 = iArr[i3];
            if (i10 != 0) {
                org.bouncycastle.util.d.n(i10, (4 - i3) << 2, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void b(Context context) {
        kotlin.jvm.internal.h.g(context, "context");
        if (f2840d) {
            return;
        }
        f2840d = true;
        s sVar = new s(26);
        synchronized (p195p6.a.class) {
            try {
                if (p195p6.a.f37123a == null) {
                    p195p6.a.f37123a = context.getApplicationContext();
                }
                F6.b.j("com.realtek.sdk:rtk-core:1.7.29", true);
                p195p6.a.f37124b = sVar;
                p195p6.a.c = true;
                p195p6.a.f37125d = true;
                F6.b.f1716a = "OTA";
                F6.b.f1717b = true;
                F6.b.c = 1;
                F6.b.d(sVar.toString());
                if (t6.c.f37741q == null) {
                    t6.c.o(p195p6.a.f37123a);
                }
                if (f.f25842q == null) {
                    f.o(p195p6.a.f37123a);
                }
                t6.b.g(p195p6.a.f37123a);
                StringBuilder sb2 = new StringBuilder("DeviceInfo{");
                sb2.append("SDK_INT: " + Build.VERSION.SDK_INT);
                sb2.append("\nDevice name: " + Build.DEVICE);
                sb2.append("\nAndroid Version: " + Build.VERSION.RELEASE);
                sb2.append("\nManufacture: " + Build.MANUFACTURER);
                sb2.append("\nModel: " + Build.MODEL);
                sb2.append("\nsupportedABIS: " + Arrays.toString(Build.SUPPORTED_ABIS));
                sb2.append("}");
                F6.b.d(sb2.toString());
            } catch (Throwable th) {
                throw th;
            }
        }
        F6.b.f1718d = new com.reactnativecommunity.webview.i(6);
    }

    public static p281x9.e b0(Integer num) {
        Object obj = null;
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        for (Object obj2 : t.b0(p281x9.d.f38434b, p281x9.c.f38433b)) {
            if (((p281x9.e) obj2).f38435a == iIntValue) {
                obj = obj2;
                break;
            }
        }
        return (p281x9.e) obj;
    }

    public static void c(Context context, IAuthInfoGetCallback iAuthInfoGetCallback) {
        long j = Oe.b.f3951m;
        String str = Oe.b.k;
        String str2 = Oe.b.f3952n;
        String str3 = Oe.b.f3953o;
        String str4 = Oe.b.j;
        String str5 = Oe.b.f3949i;
        p169n2.a.a("get auth info... time==> " + j);
        boolean z10 = System.currentTimeMillis() > j;
        Oe.b bVarA = Oe.b.a(context);
        p169n2.a.a("update auth info... hasExpire==> " + z10);
        if (z10) {
            bVarA.updateToken(new p056e1.h(iAuthInfoGetCallback, 2));
            return;
        }
        AuthInfoRes authInfoRes = new AuthInfoRes();
        authInfoRes.setExpireTime(Long.valueOf(j));
        authInfoRes.setToken(str);
        authInfoRes.setAppId(str2);
        authInfoRes.setProductKey(str4);
        authInfoRes.setDeviceName(str5);
        authInfoRes.setBusinessSign(str3);
        iAuthInfoGetCallback.onAuthInfoLoad(authInfoRes);
    }

    public static p281x9.j c0(Integer num) {
        p281x9.j jVar = null;
        Object obj = null;
        if (num != null) {
            int iIntValue = num.intValue();
            p281x9.i iVar = p281x9.i.f38439b;
            for (Object obj2 : t.b0(iVar, p281x9.h.f38438b, p281x9.g.f38437b)) {
                if (((p281x9.j) obj2).f38440a == iIntValue) {
                    obj = obj2;
                    break;
                }
            }
            jVar = (p281x9.j) obj;
            if (jVar == null) {
                return iVar;
            }
        }
        return jVar;
    }

    public static void d(AuthInfoRes authInfoRes) {
        Oe.b.f3951m = 0L;
        Oe.b.k = null;
        Oe.b.f3953o = null;
        Oe.b.j = null;
        Oe.b.f3949i = null;
        Oe.b.f3950l = null;
        Oe.b.f3948h = false;
        A3.a.u0().w0(authInfoRes.getProductKey() + "###" + authInfoRes.getDeviceName(), "");
        AiAgentSdk.getInstance().getAgent().checkFgsState(new p183o6.a(2));
    }

    public static final ExtractedText d0(w wVar) {
        ExtractedText extractedText = new ExtractedText();
        String str = wVar.f12344a.f12237a;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = wVar.f12345b;
        extractedText.selectionStart = androidx.compose.ui.text.A.f(j);
        extractedText.selectionEnd = androidx.compose.ui.text.A.e(j);
        extractedText.flags = !q.A0(wVar.f12344a.f12237a, '\n') ? 1 : 0;
        return extractedText;
    }

    public static final void e(int i3, String str) {
        String message = "TabScreen [" + i3 + "] emits event: " + str;
        kotlin.jvm.internal.h.g(message, "message");
    }

    public static final String e0(byte[] bArr, final boolean z10) {
        kotlin.jvm.internal.h.g(bArr, "<this>");
        return kotlin.collections.p.D0(bArr, "", new Function1() { // from class: V8.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int iByteValue = ((Byte) obj).byteValue() & 255;
                F0.a.l(16);
                String string = Integer.toString(iByteValue, 16);
                kotlin.jvm.internal.h.f(string, "toString(...)");
                String lowerCase = q.R0(2, string).toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.h.f(lowerCase, "toLowerCase(...)");
                return lowerCase.concat(z10 ? " " : "");
            }
        });
    }

    public static int f(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j;
        long j2 = (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (j >>> 32);
        iArr3[1] = (int) j2;
        long j3 = (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (j2 >>> 32);
        iArr3[2] = (int) j3;
        long j9 = (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (j3 >>> 32);
        iArr3[3] = (int) j9;
        long j10 = (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L) + (j9 >>> 32);
        iArr3[4] = (int) j10;
        return (int) (j10 >>> 32);
    }

    public static final Class f0(ClassLoader classLoader, String fqName) {
        kotlin.jvm.internal.h.g(fqName, "fqName");
        try {
            return Class.forName(fqName, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static int g(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L) + (((long) iArr3[0]) & 4294967295L);
        iArr3[0] = (int) j;
        long j2 = (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (((long) iArr3[1]) & 4294967295L) + (j >>> 32);
        iArr3[1] = (int) j2;
        long j3 = (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (((long) iArr3[2]) & 4294967295L) + (j2 >>> 32);
        iArr3[2] = (int) j3;
        long j9 = (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (((long) iArr3[3]) & 4294967295L) + (j3 >>> 32);
        iArr3[3] = (int) j9;
        long j10 = (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L) + (((long) iArr3[4]) & 4294967295L) + (j9 >>> 32);
        iArr3[4] = (int) j10;
        return (int) (j10 >>> 32);
    }

    public static Object g0(Function2 function2, Object obj, final Continuation continuation) {
        kotlin.jvm.internal.h.g(function2, "<this>");
        final kotlin.coroutines.h context = continuation.getContext();
        Object obj2 = context == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(continuation) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(continuation);
                kotlin.jvm.internal.h.e(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object result) {
                kotlin.f.b(result);
                return result;
            }
        } : new ContinuationImpl(continuation, context) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(continuation, context);
                kotlin.jvm.internal.h.e(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object result) {
                kotlin.f.b(result);
                return result;
            }
        };
        n.e(2, function2);
        return function2.invoke(obj, obj2);
    }

    public static void h(F f10, androidx.p011lifecycle.C c10, Function1 function1) {
        kotlin.jvm.internal.h.g(f10, "<this>");
        f10.a(c10, new G(function1));
    }

    public static boolean h0(String mac, String uuid, byte[] bArr) {
        kotlin.jvm.internal.h.g(mac, "mac");
        kotlin.jvm.internal.h.g(uuid, "uuid");
        String strE0 = e0(bArr, true);
        StringBuilder sbO = androidx.media3.common.d.o("spp mac:", mac, ", uuid", uuid, ", write:");
        sbO.append(strE0);
        W(sbO.toString());
        V8.b bVarC = V8.a.c(mac, uuid);
        if (bVarC == null || !bVarC.d()) {
            return false;
        }
        bVarC.g(bArr);
        return true;
    }

    public static void i(Appendable appendable, Object obj, Function1 function1) {
        kotlin.jvm.internal.h.g(appendable, "<this>");
        if (function1 != null) {
            appendable.append((CharSequence) function1.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            appendable.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            appendable.append(((Character) obj).charValue());
        } else {
            appendable.append(obj.toString());
        }
    }

    public static void j(boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException();
        }
    }

    public static void k(boolean z10) {
        if (!z10) {
            throw new IllegalStateException();
        }
    }

    public static String l(String countryCode) {
        kotlin.jvm.internal.h.g(countryCode, "countryCode");
        MMKV mmkvI = AbstractC1141j.i(com.ugreen.common.b.f27550a.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q());
        List list = com.ugreen.common.g.f27641a;
        return String.valueOf(mmkvI.j("ugreen_home_email", ""));
    }

    public static String m(String countryCode) {
        kotlin.jvm.internal.h.g(countryCode, "countryCode");
        MMKV mmkvI = AbstractC1141j.i(com.ugreen.common.b.f27550a.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q());
        List list = com.ugreen.common.g.f27641a;
        return String.valueOf(mmkvI.j("ugreen_home_website", ""));
    }

    public static String n(String countryCode) {
        kotlin.jvm.internal.h.g(countryCode, "countryCode");
        MMKV mmkvI = AbstractC1141j.i(com.ugreen.common.b.f27550a.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q());
        List list = com.ugreen.common.g.f27641a;
        return String.valueOf(mmkvI.j("ugreen_home_mobile", ""));
    }

    public static int o(int i3, int i10) {
        return p093h0.b.i(i3, (Color.alpha(i3) * i10) / 255);
    }

    public static void p(Context context, final String mac, String uuid, final Function1 function1) {
        BluetoothDevice remoteDevice;
        kotlin.jvm.internal.h.g(mac, "mac");
        kotlin.jvm.internal.h.g(uuid, "uuid");
        W("spp connect mac:".concat(mac));
        try {
            if (!BluetoothAdapter.checkBluetoothAddress(mac)) {
                W("spp connect aborted, invalid mac address: ".concat(mac));
                function1.invoke(Boolean.FALSE);
                return;
            }
            p128ja.a aVar = k.f33532b;
            if (aVar == null || (remoteDevice = (BluetoothDevice) aVar.f33506f.get(mac)) == null) {
                BluetoothAdapter adapter = ((BluetoothManager) context.getSystemService(BluetoothManager.class)).getAdapter();
                kotlin.jvm.internal.h.f(adapter, "getAdapter(...)");
                remoteDevice = adapter.getRemoteDevice(mac);
            }
            BluetoothDevice bluetoothDevice = remoteDevice;
            W("spp connect device: " + (bluetoothDevice != null ? bluetoothDevice.getName() : null) + "-" + (bluetoothDevice != null ? bluetoothDevice.getAddress() : null));
            if (bluetoothDevice == null) {
                W("spp connect aborted, device is null. mac:".concat(mac));
                function1.invoke(Boolean.FALSE);
            } else {
                final int i3 = 0;
                Function1 function2 = new Function1() { // from class: ja.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i10 = i3;
                        kotlin.m mVar = kotlin.m.f33901a;
                        Function1 function3 = function1;
                        String str = mac;
                        switch (i10) {
                            case 0:
                                b connect = (b) obj;
                                kotlin.jvm.internal.h.g(connect, "connect");
                                c.f2842f = connect;
                                String strK = D0.c.k("spp connect success:", str);
                                boolean z10 = l.f27667a;
                                Log.i("SPPUtil", strK);
                                function3.invoke(Boolean.TRUE);
                                break;
                            default:
                                Exception e10 = (Exception) obj;
                                kotlin.jvm.internal.h.g(e10, "e");
                                String strH = d.h("spp connect fail:", str, ", e:", e10.getMessage());
                                boolean z11 = l.f27667a;
                                Log.i("SPPUtil", strH);
                                e10.printStackTrace();
                                function3.invoke(Boolean.FALSE);
                                break;
                        }
                        return mVar;
                    }
                };
                final int i10 = 1;
                V8.a.a(context, bluetoothDevice, uuid, false, function2, new Function1() { // from class: ja.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i11 = i10;
                        kotlin.m mVar = kotlin.m.f33901a;
                        Function1 function3 = function1;
                        String str = mac;
                        switch (i11) {
                            case 0:
                                b connect = (b) obj;
                                kotlin.jvm.internal.h.g(connect, "connect");
                                c.f2842f = connect;
                                String strK = D0.c.k("spp connect success:", str);
                                boolean z10 = l.f27667a;
                                Log.i("SPPUtil", strK);
                                function3.invoke(Boolean.TRUE);
                                break;
                            default:
                                Exception e10 = (Exception) obj;
                                kotlin.jvm.internal.h.g(e10, "e");
                                String strH = d.h("spp connect fail:", str, ", e:", e10.getMessage());
                                boolean z11 = l.f27667a;
                                Log.i("SPPUtil", strH);
                                e10.printStackTrace();
                                function3.invoke(Boolean.FALSE);
                                break;
                        }
                        return mVar;
                    }
                });
            }
        } catch (Exception e10) {
            W("spp connect exception mac:" + mac + ", e:" + e10.getMessage());
            e10.printStackTrace();
            function1.invoke(Boolean.FALSE);
        }
    }

    public static void q(int i3, int[] iArr, int[] iArr2) {
        iArr2[i3] = iArr[0];
        iArr2[i3 + 1] = iArr[1];
        iArr2[i3 + 2] = iArr[2];
        iArr2[i3 + 3] = iArr[3];
        iArr2[i3 + 4] = iArr[4];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Continuation r(final Function2 function2, final Object obj, final Continuation completion) {
        kotlin.jvm.internal.h.g(function2, "<this>");
        kotlin.jvm.internal.h.g(completion, "completion");
        if (function2 instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) function2).create(obj, completion);
        }
        final kotlin.coroutines.h context = completion.getContext();
        return context == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(completion, function2, obj) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3
            final /* synthetic */ Object $receiver$inlined;
            final /* synthetic */ Function2 $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(completion);
                this.$this_createCoroutineUnintercepted$inlined = function2;
                this.$receiver$inlined = obj;
                kotlin.jvm.internal.h.e(completion, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object result) {
                int i3 = this.label;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("This coroutine had already completed");
                    }
                    this.label = 2;
                    kotlin.f.b(result);
                    return result;
                }
                this.label = 1;
                kotlin.f.b(result);
                kotlin.jvm.internal.h.e(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                Function2 function3 = this.$this_createCoroutineUnintercepted$inlined;
                n.e(2, function3);
                return function3.invoke(this.$receiver$inlined, this);
            }
        } : new ContinuationImpl(completion, context, function2, obj) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4
            final /* synthetic */ Object $receiver$inlined;
            final /* synthetic */ Function2 $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(completion, context);
                this.$this_createCoroutineUnintercepted$inlined = function2;
                this.$receiver$inlined = obj;
                kotlin.jvm.internal.h.e(completion, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object result) {
                int i3 = this.label;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("This coroutine had already completed");
                    }
                    this.label = 2;
                    kotlin.f.b(result);
                    return result;
                }
                this.label = 1;
                kotlin.f.b(result);
                kotlin.jvm.internal.h.e(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                Function2 function3 = this.$this_createCoroutineUnintercepted$inlined;
                n.e(2, function3);
                return function3.invoke(this.$receiver$inlined, this);
            }
        };
    }

    public static boolean s(String mac, String uuid) {
        kotlin.jvm.internal.h.g(mac, "mac");
        kotlin.jvm.internal.h.g(uuid, "uuid");
        W("spp disconnect mac: ".concat(mac));
        ConcurrentHashMap concurrentHashMap = V8.a.f5354a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (x.v0((String) entry.getKey(), mac, false)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        if (!it.hasNext()) {
            return false;
        }
        ((V8.b) ((Map.Entry) it.next()).getValue()).a();
        return true;
    }

    public static boolean t(int[] iArr, int[] iArr2) {
        for (int i3 = 4; i3 >= 0; i3--) {
            if (iArr[i3] != iArr2[i3]) {
                return false;
            }
        }
        return true;
    }

    public static int[] u(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 160) {
            throw new IllegalArgumentException();
        }
        int[] iArr = new int[5];
        for (int i3 = 0; i3 < 5; i3++) {
            iArr[i3] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    public static int v(int[] iArr) {
        return iArr[0] & 1;
    }

    public static CoroutineSingletons w() {
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    public static int x(int i3, View view) {
        Context context = view.getContext();
        TypedValue typedValueS = g.S(view.getContext(), i3, view.getClass().getCanonicalName());
        int i10 = typedValueS.resourceId;
        return i10 != 0 ? context.getColor(i10) : typedValueS.data;
    }

    public static int y(Context context, int i3, int i10) {
        Integer numValueOf;
        TypedValue typedValueQ = g.Q(i3, context);
        if (typedValueQ != null) {
            int i11 = typedValueQ.resourceId;
            numValueOf = Integer.valueOf(i11 != 0 ? context.getColor(i11) : typedValueQ.data);
        } else {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i10;
    }

    public abstract void z(J1.b bVar, float f10, float f11);
}
