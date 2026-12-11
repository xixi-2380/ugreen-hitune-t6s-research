package com.bumptech.glide;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.media.MediaMetadata;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.foundation.text.AbstractC0498e;
import androidx.core.graphics.BlendModeCompat;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.M0;
import androidx.core.view.N0;
import androidx.core.view.O0;
import androidx.core.view.P0;
import androidx.core.view.Q0;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.location.BDLocation;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.swmansion.rnscreens.C1395n;
import com.swmansion.rnscreens.C1396o;
import com.swmansion.rnscreens.InterfaceC1405y;
import com.swmansion.rnscreens.Screen$WindowTraits;
import com.swmansion.rnscreens.ScreenFragment;
import com.ugreen.aiaudio.contract.C1471u;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.iot.R;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.B;
import kotlin.collections.C;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.collections.y;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.A0;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.C1983y;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1968i;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.S;
import kotlin.reflect.jvm.internal.impl.descriptors.V;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.U;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.text.q;
import kotlin.text.x;
import org.apache.commons.codec.language.Soundex;
import p201pc.P;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f19263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f19264b;
    public static Method c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f19265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Method f19266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f19267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f19268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f19269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static p185oa.b f19270i;
    public static com.ugreen.unisdk.h6magic.jl.operate.c j;
    public static com.ugreen.unisdk.h6magic.custom.ota.g k;

    public static final p224rc.b A(p082g1.a aVar, kotlin.reflect.jvm.internal.impl.name.b classId, Fc.f jvmMetadataVersion) {
        kotlin.jvm.internal.h.g(aVar, "<this>");
        kotlin.jvm.internal.h.g(classId, "classId");
        kotlin.jvm.internal.h.g(jvmMetadataVersion, "jvmMetadataVersion");
        com.ugreen.unisdk.h6magic.custom.ota.e eVarE = aVar.e(classId, jvmMetadataVersion);
        if (eVarE != null) {
            return (p224rc.b) eVarE.f29885b;
        }
        return null;
    }

    public static C1395n B(C1395n c1395n, Screen$WindowTraits screen$WindowTraits) {
        C1395n c1395nM = m(c1395n, screen$WindowTraits);
        if (c1395nM != null) {
            return c1395nM;
        }
        if (l(c1395n, screen$WindowTraits)) {
            return c1395n;
        }
        for (ViewParent container = c1395n.getContainer(); container != null; container = container.getParent()) {
            if (container instanceof C1395n) {
                C1395n c1395n2 = (C1395n) container;
                if (l(c1395n2, screen$WindowTraits)) {
                    return c1395n2;
                }
            }
        }
        return null;
    }

    public static final long C(int i3, int i10) {
        int iMin;
        int iMin2 = Math.min(i3, 262142);
        if (iMin2 < 8191) {
            iMin = Math.min(i10, 262142);
        } else if (iMin2 < 32767) {
            iMin = Math.min(i10, 65534);
        } else {
            iMin = iMin2 < 65535 ? Math.min(i10, 32766) : Math.min(i10, 8190);
        }
        return p192p2.d.c(iMin2, iMin);
    }

    public static final void D(ViewGroup viewGroup, Function1 function1) {
        kotlin.jvm.internal.h.g(viewGroup, "<this>");
        p119ic.i iVarD0 = p000a.a.D0(0, viewGroup.getChildCount());
        ArrayList arrayList = new ArrayList(u.h0(iVarD0));
        Iterator it = iVarD0.iterator();
        while (((p119ic.h) it).c) {
            arrayList.add(viewGroup.getChildAt(((C) it).nextInt()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            function1.invoke(it2.next());
        }
    }

    public static final long E(long j2) {
        return p000a.a.b(F.f.d(j2) / 2.0f, F.f.b(j2) / 2.0f);
    }

    public static final AbstractC2037w F(InterfaceC1962c interfaceC1962c) {
        p201pc.u uVarV = interfaceC1962c.V();
        p201pc.u uVarR = interfaceC1962c.R();
        if (uVarV != null) {
            return uVarV.getType();
        }
        if (uVarR != null) {
            if (interfaceC1962c instanceof InterfaceC1968i) {
                return uVarR.getType();
            }
            InterfaceC1969j interfaceC1969jG = interfaceC1962c.g();
            InterfaceC1964e interfaceC1964e = interfaceC1969jG instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1969jG : null;
            if (interfaceC1964e != null) {
                return interfaceC1964e.l();
            }
        }
        return null;
    }

    public static final Method G(Class cls, InterfaceC1962c descriptor) {
        kotlin.jvm.internal.h.g(descriptor, "descriptor");
        try {
            return cls.getDeclaredMethod("unbox-impl", null);
        } catch (NoSuchMethodException unused) {
            throw new KotlinReflectionInternalError("No unbox method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    public static final ArrayList H(A a2) {
        ArrayList arrayListI = I(AbstractC2018c.b(a2));
        if (arrayListI == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(u.h0(arrayListI));
        Iterator it = arrayListI.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        InterfaceC1966g interfaceC1966gA = a2.s().a();
        kotlin.jvm.internal.h.e(interfaceC1966gA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class clsK = A0.k((InterfaceC1964e) interfaceC1966gA);
        kotlin.jvm.internal.h.d(clsK);
        ArrayList arrayList2 = new ArrayList(u.h0(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsK.getDeclaredMethod((String) it2.next(), null));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public static final ArrayList I(A a2) {
        ?? H2;
        if (!Gc.g.h(a2)) {
            return null;
        }
        InterfaceC1966g interfaceC1966gA = a2.s().a();
        kotlin.jvm.internal.h.e(interfaceC1966gA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        int i3 = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f34642a;
        S sA0 = ((InterfaceC1964e) interfaceC1966gA).a0();
        C1983y c1983y = sA0 instanceof C1983y ? (C1983y) sA0 : null;
        kotlin.jvm.internal.h.d(c1983y);
        ArrayList<Pair> arrayList = c1983y.f34133a;
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            kotlin.reflect.jvm.internal.impl.name.h hVar = (kotlin.reflect.jvm.internal.impl.name.h) pair.component1();
            ArrayList arrayListI = I((A) pair.component2());
            if (arrayListI != null) {
                H2 = new ArrayList(u.h0(arrayListI));
                Iterator it = arrayListI.iterator();
                while (it.hasNext()) {
                    H2.add(hVar.c() + Soundex.SILENT_MARKER + ((String) it.next()));
                }
            } else {
                H2 = kotlin.reflect.full.a.H(hVar.c());
            }
            y.l0(H2, arrayList2);
        }
        return arrayList2;
    }

    public static final p227s0.b J(View view) {
        p227s0.b bVar = (p227s0.b) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (bVar != null) {
            return bVar;
        }
        p227s0.b bVar2 = new p227s0.b();
        view.setTag(R.id.pooling_container_listener_holder_tag, bVar2);
        return bVar2;
    }

    public static int K(int[] iArr, int i3, boolean z10) {
        boolean z11;
        int[] iArr2 = iArr;
        int i10 = 0;
        for (int i11 : iArr2) {
            i10 += i11;
        }
        int length = iArr2.length;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int i15 = length - 1;
            if (i12 >= i15) {
                return i13;
            }
            int i16 = 1 << i12;
            i14 |= i16;
            int i17 = 1;
            while (i17 < iArr2[i12]) {
                int i18 = i10 - i17;
                int i19 = length - i12;
                int i20 = i19 - 2;
                int iQ = q(i18 - 1, i20);
                if (z10 && i14 == 0) {
                    int i21 = i19 - 1;
                    if (i18 - i21 >= i21) {
                        iQ -= q(i18 - i19, i20);
                    }
                }
                boolean z12 = true;
                if (i19 - 1 > 1) {
                    int i22 = i18 - i20;
                    int iQ2 = 0;
                    while (i22 > i3) {
                        iQ2 += q((i18 - i22) - 1, i19 - 3);
                        i22--;
                        z12 = z12;
                    }
                    z11 = z12;
                    iQ -= (i15 - i12) * iQ2;
                } else {
                    z11 = true;
                    if (i18 > i3) {
                        iQ--;
                    }
                }
                i13 += iQ;
                i17++;
                i14 &= ~i16;
                iArr2 = iArr;
            }
            i10 -= i17;
            i12++;
            iArr2 = iArr;
        }
    }

    public static void L(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static com.facebook.datasource.j M(Exception exc) {
        com.facebook.datasource.j jVar = new com.facebook.datasource.j();
        exc.getClass();
        jVar.h(exc, null);
        return jVar;
    }

    public static final E N(String str) {
        return new E(new C1471u("INVALID_TEMPLATE_RESPONSE", "Summary template response is invalid: ".concat(str)));
    }

    public static boolean O() {
        if (Build.VERSION.SDK_INT >= 29) {
            return X0.a.c();
        }
        try {
            if (f19264b == null) {
                f19263a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f19264b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f19264b.invoke(null, Long.valueOf(f19263a))).booleanValue();
        } catch (Exception e10) {
            L("isTagEnabled", e10);
            return false;
        }
    }

    public static boolean P() {
        String string;
        String string2;
        String str = "";
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod(TmpConstant.PROPERTY_IDENTIFIER_GET, String.class, String.class);
            Object objInvoke = method.invoke(null, "hw_sc.build.os.version", "");
            if (objInvoke == null || (string = objInvoke.toString()) == null) {
                string = "";
            }
            Object objInvoke2 = method.invoke(null, "ro.build.version.emui", "");
            if (objInvoke2 != null && (string2 = objInvoke2.toString()) != null) {
                str = string2;
            }
            Ne.b bVar = Ne.d.f3853a;
            bVar.o("Util");
            bVar.e("harmonyVersion=" + string + ",  emuiVersion=" + str, new Object[0]);
            if (string.length() > 0) {
                return x.v0(string, "5.", false);
            }
            String DISPLAY = Build.DISPLAY;
            kotlin.jvm.internal.h.f(DISPLAY, "DISPLAY");
            Locale locale = Locale.getDefault();
            kotlin.jvm.internal.h.f(locale, "getDefault()");
            String lowerCase = DISPLAY.toLowerCase(locale);
            kotlin.jvm.internal.h.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            bVar.o("Util");
            bVar.e("display=".concat(lowerCase), new Object[0]);
            return q.z0(lowerCase, BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_SYSTEM, false) && q.z0(lowerCase, "104.5", false);
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static boolean Q(int i3, long j2) {
        if (j2 >= 0) {
            return j2 < (1 << i3);
        }
        throw new IllegalStateException("index must not be negative");
    }

    public static boolean R(int i3) {
        int type = Character.getType(i3);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean S(int i3, String str) {
        char cCharAt = str.charAt(i3);
        return 'A' <= cCharAt && cCharAt < '[';
    }

    public static PorterDuff.Mode T(BlendModeCompat blendModeCompat) {
        if (blendModeCompat == null) {
            return null;
        }
        switch (p093h0.a.f30712a[blendModeCompat.ordinal()]) {
            case 1:
                return PorterDuff.Mode.CLEAR;
            case 2:
                return PorterDuff.Mode.SRC;
            case 3:
                return PorterDuff.Mode.DST;
            case 4:
                return PorterDuff.Mode.SRC_OVER;
            case 5:
                return PorterDuff.Mode.DST_OVER;
            case 6:
                return PorterDuff.Mode.SRC_IN;
            case 7:
                return PorterDuff.Mode.DST_IN;
            case 8:
                return PorterDuff.Mode.SRC_OUT;
            case 9:
                return PorterDuff.Mode.DST_OUT;
            case 10:
                return PorterDuff.Mode.SRC_ATOP;
            case 11:
                return PorterDuff.Mode.DST_ATOP;
            case 12:
                return PorterDuff.Mode.XOR;
            case 13:
                return PorterDuff.Mode.ADD;
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.OVERLAY;
            case 17:
                return PorterDuff.Mode.DARKEN;
            case 18:
                return PorterDuff.Mode.LIGHTEN;
            default:
                return null;
        }
    }

    public static void U(C1395n c1395n, Activity activity) {
        Boolean bool;
        if (activity == null) {
            return;
        }
        C1395n c1395nB = B(c1395n, Screen$WindowTraits.HIDDEN);
        boolean zBooleanValue = (c1395nB == null || (bool = c1395nB.f26173B) == null) ? false : bool.booleanValue();
        Window window = activity.getWindow();
        UiThreadUtil.runOnUiThread(new N3.h(zBooleanValue, new Q0(window, window.getDecorView()), 8));
    }

    public static void V(C1395n c1395n, Activity activity) {
        AbstractC0880j0 n6;
        AbstractC0880j0 n8;
        Boolean bool;
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        C1395n c1395nB = B(c1395n, Screen$WindowTraits.NAVIGATION_BAR_HIDDEN);
        if (!((c1395nB == null || (bool = c1395nB.f26174C) == null) ? false : bool.booleanValue())) {
            G1.b bVar = new G1.b(window.getDecorView());
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 35) {
                n6 = new P0(window, bVar);
            } else if (i3 >= 30) {
                n6 = new O0(window, bVar);
            } else {
                n6 = i3 >= 26 ? new N0(window, bVar) : new M0(window, bVar);
            }
            n6.m(2);
            return;
        }
        G1.b bVar2 = new G1.b(window.getDecorView());
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            n8 = new P0(window, bVar2);
        } else if (i10 >= 30) {
            n8 = new O0(window, bVar2);
        } else {
            n8 = i10 >= 26 ? new N0(window, bVar2) : new M0(window, bVar2);
        }
        n8.e(2);
        n8.l();
    }

    public static void W(C1395n c1395n, Activity activity, ReactContext reactContext) {
        String statusBarStyle;
        if (activity == null || reactContext == null) {
            return;
        }
        C1395n c1395nB = B(c1395n, Screen$WindowTraits.STYLE);
        if (c1395nB == null || (statusBarStyle = c1395nB.getStatusBarStyle()) == null) {
            statusBarStyle = "light";
        }
        UiThreadUtil.runOnUiThread(new com.facebook.react.modules.statusbar.a(activity, 1, statusBarStyle));
    }

    public static byte[] X(int i3, long j2) {
        byte[] bArr = new byte[i3];
        for (int i10 = i3 - 1; i10 >= 0; i10--) {
            bArr[i10] = (byte) j2;
            j2 >>>= 8;
        }
        return bArr;
    }

    public static final Class Y(InterfaceC1969j interfaceC1969j) {
        if (!(interfaceC1969j instanceof InterfaceC1964e) || !Gc.g.b(interfaceC1969j)) {
            return null;
        }
        InterfaceC1964e interfaceC1964e = (InterfaceC1964e) interfaceC1969j;
        Class clsK = A0.k(interfaceC1964e);
        if (clsK != null) {
            return clsK;
        }
        throw new KotlinReflectionInternalError("Class object for the class " + interfaceC1964e.getName() + " cannot be found (classId=" + kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f((InterfaceC1966g) interfaceC1969j) + ')');
    }

    public static final Class Z(AbstractC2037w abstractC2037w) {
        A aI;
        Class clsY = Y(abstractC2037w.s().a());
        if (clsY == null) {
            return null;
        }
        if (U.e(abstractC2037w) && ((aI = Gc.g.i(abstractC2037w)) == null || U.e(aI) || p152lc.i.E(aI))) {
            return null;
        }
        return clsY;
    }

    public static final long a(float f10, float f11) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
        int i3 = F.f.f1566d;
        return jFloatToRawIntBits;
    }

    public static final String a0(String str) {
        kotlin.jvm.internal.h.g(str, "<this>");
        StringBuilder sb2 = new StringBuilder(str.length());
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if ('A' <= cCharAt && cCharAt < '[') {
                cCharAt = Character.toLowerCase(cCharAt);
            }
            sb2.append(cCharAt);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }

    public static int b(int i3) {
        switch (i3) {
            case ErrorCode.MSP_ERROR_CONFIG_INITIALIZE /* 10128 */:
                return 0;
            case ErrorCode.MSP_ERROR_CREATE_HANDLE /* 10129 */:
                return 1;
            case ErrorCode.MSP_ERROR_CODING_LIB_NOT_LOAD /* 10130 */:
                return 2;
            case ErrorCode.MSP_ERROR_USER_CANCELLED /* 10131 */:
                return 3;
            case ErrorCode.MSP_ERROR_INVALID_OPERATION /* 10132 */:
                return 4;
            case ErrorCode.MSP_ERROR_MESSAGE_NOT_COMPLETE /* 10133 */:
                return 5;
            case 10134:
                return 6;
            case 10135:
                return 7;
            case ErrorCode.MSP_ERROR_USER_ACTIVE_ABORT /* 10136 */:
                return 8;
            default:
                return 254;
        }
    }

    public static final void b0(int i3, String counterName) {
        kotlin.jvm.internal.h.g(counterName, "counterName");
        if (Build.VERSION.SDK_INT >= 29) {
            X0.a.d(i3, c0(counterName));
            return;
        }
        String strC0 = c0(counterName);
        try {
            if (f19266e == null) {
                f19266e = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            }
            f19266e.invoke(null, Long.valueOf(f19263a), strC0, Integer.valueOf(i3));
        } catch (Exception e10) {
            L("traceCounter", e10);
        }
    }

    public static String c0(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    public static void d0(C1395n c1395n, Activity activity, ReactContext reactContext) {
        Integer screenOrientation;
        if (f19267f && activity != null) {
            C1395n c1395nB = B(c1395n, Screen$WindowTraits.ORIENTATION);
            activity.setRequestedOrientation((c1395nB == null || (screenOrientation = c1395nB.getScreenOrientation()) == null) ? -1 : screenOrientation.intValue());
        }
        if (f19268g) {
            W(c1395n, activity, reactContext);
            U(c1395n, activity);
        }
        if (f19269h) {
            V(c1395n, activity);
        }
    }

    public static final void e(StringBuilder sb2, int i3) {
        for (int i10 = 0; i10 < i3; i10++) {
            sb2.append("?");
            if (i10 < i3 - 1) {
                sb2.append(",");
            }
        }
    }

    public static final void f(int i3, String sectionName) {
        kotlin.jvm.internal.h.g(sectionName, "sectionName");
        if (Build.VERSION.SDK_INT >= 29) {
            X0.a.a(i3, c0(sectionName));
            return;
        }
        String strC0 = c0(sectionName);
        try {
            if (c == null) {
                c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            c.invoke(null, Long.valueOf(f19263a), strC0, Integer.valueOf(i3));
        } catch (Exception e10) {
            L("asyncTraceBegin", e10);
        }
    }

    public static final void g(String sectionName) {
        kotlin.jvm.internal.h.g(sectionName, "sectionName");
        Trace.beginSection(c0(sectionName));
    }

    public static final String h(Number number, Number number2) {
        return "Random range is empty: [" + number + ", " + number2 + ").";
    }

    public static long i(int i3, byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("in == null");
        }
        long j2 = 0;
        for (int i10 = 0; i10 < i3; i10++) {
            j2 = (j2 << 8) | ((long) (bArr[i10] & 255));
        }
        return j2;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [kotlin.coroutines.jvm.internal.RestrictedSuspendLambda, kotlin.jvm.functions.Function2] */
    public static final void j(View view) {
        kotlin.jvm.internal.h.g(view, "<this>");
        kotlin.sequences.k kVarI = p289y3.a.I((RestrictedSuspendLambda) AbstractC0880j0.c(view).f12761b);
        while (kVarI.hasNext()) {
            ArrayList arrayList = J((View) kVarI.next()).f37571a;
            for (int iA0 = t.a0(arrayList); -1 < iA0; iA0--) {
                ((androidx.compose.ui.platform.N0) ((p227s0.a) arrayList.get(iA0))).f11856a.c();
            }
        }
    }

    public static final String k(String str) {
        char cCharAt;
        kotlin.jvm.internal.h.g(str, "<this>");
        if (str.length() == 0 || 'a' > (cCharAt = str.charAt(0)) || cCharAt >= '{') {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        sb2.append(Character.toUpperCase(cCharAt));
        sb2.append((CharSequence) str, 1, str.length());
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }

    public static boolean l(C1395n c1395n, Screen$WindowTraits screen$WindowTraits) {
        int i3 = com.swmansion.rnscreens.S.f26109a[screen$WindowTraits.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (c1395n.f26174C == null) {
                            return false;
                        }
                    } else if (c1395n.f26184o == null) {
                        return false;
                    }
                } else if (c1395n.f26173B == null) {
                    return false;
                }
            } else if (c1395n.getStatusBarStyle() == null) {
                return false;
            }
        } else if (c1395n.getScreenOrientation() == null) {
            return false;
        }
        return true;
    }

    public static C1395n m(C1395n c1395n, Screen$WindowTraits screen$WindowTraits) {
        InterfaceC1405y fragmentWrapper;
        if (c1395n == null || (fragmentWrapper = c1395n.getFragmentWrapper()) == null) {
            return null;
        }
        Iterator it = ((ScreenFragment) fragmentWrapper).c.iterator();
        while (it.hasNext()) {
            C1395n topScreen = ((C1396o) it.next()).getTopScreen();
            C1395n c1395nM = m(topScreen, screen$WindowTraits);
            if (c1395nM != null) {
                return c1395nM;
            }
            if (topScreen != null && l(topScreen, screen$WindowTraits)) {
                return topScreen;
            }
        }
        return null;
    }

    public static byte[] n(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("in == null");
        }
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static byte[][] o(byte[][] bArr) {
        if (bArr != null) {
            for (byte[] bArr2 : bArr) {
                if (bArr2 != null) {
                }
            }
            byte[][] bArr3 = new byte[bArr.length][];
            for (int i3 = 0; i3 < bArr.length; i3++) {
                byte[] bArr4 = new byte[bArr[i3].length];
                bArr3[i3] = bArr4;
                byte[] bArr5 = bArr[i3];
                System.arraycopy(bArr5, 0, bArr4, 0, bArr5.length);
            }
            return bArr3;
        }
        throw new NullPointerException("in has null pointers");
    }

    public static final Object p(Object obj, InterfaceC1962c interfaceC1962c) {
        AbstractC2037w abstractC2037wF;
        Class clsZ;
        Method methodG;
        return (((interfaceC1962c instanceof J) && Gc.g.e((V) interfaceC1962c)) || (abstractC2037wF = F(interfaceC1962c)) == null || (clsZ = Z(abstractC2037wF)) == null || (methodG = G(clsZ, interfaceC1962c)) == null) ? obj : methodG.invoke(obj, null);
    }

    public static int q(int i3, int i10) {
        int i11 = i3 - i10;
        if (i11 > i10) {
            i11 = i10;
            i10 = i11;
        }
        int i12 = 1;
        int i13 = 1;
        while (i3 > i10) {
            i12 *= i3;
            if (i13 <= i11) {
                i12 /= i13;
                i13++;
            }
            i3--;
        }
        while (i13 <= i11) {
            i12 /= i13;
            i13++;
        }
        return i12;
    }

    public static void r(int i3, long[] jArr, long[] jArr2) {
        jArr2[i3] = jArr[0];
        jArr2[i3 + 1] = jArr[1];
        jArr2[i3 + 2] = jArr[2];
        jArr2[i3 + 3] = jArr[3];
        jArr2[i3 + 4] = jArr[4];
        jArr2[i3 + 5] = jArr[5];
        jArr2[i3 + 6] = jArr[6];
    }

    public static void s(int i3, byte[] bArr, byte[] bArr2) {
        if (bArr2 == null) {
            throw new NullPointerException("src == null");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("offset hast to be >= 0");
        }
        if (bArr2.length + i3 > bArr.length) {
            throw new IllegalArgumentException("src length + offset must not be greater than size of destination");
        }
        for (int i10 = 0; i10 < bArr2.length; i10++) {
            bArr[i3 + i10] = bArr2[i10];
        }
    }

    public static p165mc.f t(p165mc.c functionClass, boolean z10) {
        String lowerCase;
        kotlin.jvm.internal.h.g(functionClass, "functionClass");
        List list = functionClass.k;
        p165mc.f fVar = new p165mc.f(functionClass, null, CallableMemberDescriptor$Kind.DECLARATION, z10);
        p201pc.u uVarS0 = functionClass.S0();
        EmptyList emptyList = EmptyList.INSTANCE;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Q) obj).F() != Variance.IN_VARIANCE) {
                break;
            }
            arrayList.add(obj);
        }
        r rVarK1 = s.k1(arrayList);
        ArrayList arrayList2 = new ArrayList(u.h0(rVarK1));
        Iterator it = rVarK1.iterator();
        while (true) {
            B b10 = (B) it;
            if (!b10.f33829b.hasNext()) {
                fVar.L1(null, uVarS0, emptyList, emptyList, arrayList2, ((Q) s.K0(list)).l(), Modality.ABSTRACT, AbstractC1973n.f34075e);
                p165mc.f fVar2 = fVar;
                fVar2.x = true;
                return fVar2;
            }
            kotlin.collections.A a2 = (kotlin.collections.A) b10.next();
            int i3 = a2.f33826a;
            Q q3 = (Q) a2.f33827b;
            String strB = q3.getName().b();
            kotlin.jvm.internal.h.f(strB, "asString(...)");
            if (strB.equals("T")) {
                lowerCase = "instance";
            } else if (strB.equals("E")) {
                lowerCase = "receiver";
            } else {
                lowerCase = strB.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.h.f(lowerCase, "toLowerCase(...)");
            }
            p165mc.f fVar3 = fVar;
            kotlin.reflect.jvm.internal.impl.name.h hVarE = kotlin.reflect.jvm.internal.impl.name.h.e(lowerCase);
            A aL = q3.l();
            kotlin.jvm.internal.h.f(aL, "getDefaultType(...)");
            arrayList2.add(new P(fVar3, null, i3, p177nc.f.f36174a, hVarE, aL, false, false, false, null, M.f34062q1));
            fVar = fVar3;
        }
    }

    public static Handler u(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return androidx.core.os.a.a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e10) {
            e = e10;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e11) {
            e = e11;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e12) {
            e = e12;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e13) {
            Throwable cause = e13.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:? A[LOOP:1: B:17:0x004a->B:40:?, LOOP_END, SYNTHETIC] */
    public static final p129jc.f v(p129jc.f fVar, InterfaceC1962c descriptor, boolean z10) {
        List listN;
        AbstractC2037w returnType;
        AbstractC2037w abstractC2037wF;
        Iterator it;
        AbstractC2037w type;
        kotlin.jvm.internal.h.g(descriptor, "descriptor");
        if (!Gc.g.a(descriptor)) {
            List listD0 = descriptor.D0();
            kotlin.jvm.internal.h.f(listD0, "getContextReceiverParameters(...)");
            if (!listD0.isEmpty()) {
                Iterator it2 = listD0.iterator();
                while (it2.hasNext()) {
                    if (Gc.g.g(((p201pc.u) it2.next()).getType())) {
                    }
                }
                listN = descriptor.N();
                kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
                if (!listN.isEmpty()) {
                    returnType = descriptor.getReturnType();
                    if (returnType != null) {
                    }
                }
                it = listN.iterator();
                while (it.hasNext()) {
                    type = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) it.next())).getType();
                    kotlin.jvm.internal.h.f(type, "getType(...)");
                    if (Gc.g.g(type)) {
                    }
                }
                returnType = descriptor.getReturnType();
                if (returnType != null) {
                }
            }
            listN = descriptor.N();
            kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
            if (!listN.isEmpty()) {
                it = listN.iterator();
                while (it.hasNext()) {
                    type = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) it.next())).getType();
                    kotlin.jvm.internal.h.f(type, "getType(...)");
                    if (Gc.g.g(type)) {
                    }
                }
                returnType = descriptor.getReturnType();
                return returnType != null ? fVar : fVar;
            }
            returnType = descriptor.getReturnType();
            if ((returnType != null || !Gc.g.c(returnType)) && ((abstractC2037wF = F(descriptor)) == null || !Gc.g.g(abstractC2037wF))) {
            }
        }
        return new p129jc.B(fVar, descriptor, z10);
    }

    public static Object w(byte[] bArr, Class cls) throws ClassNotFoundException, IOException {
        org.bouncycastle.pqc.crypto.xmss.s sVar = new org.bouncycastle.pqc.crypto.xmss.s(cls, new ByteArrayInputStream(bArr));
        Object object = sVar.readObject();
        if (sVar.available() != 0) {
            throw new IOException("unexpected data found at end of ObjectInputStream");
        }
        if (cls.isInstance(object)) {
            return object;
        }
        throw new IOException("unexpected class found in ObjectInputStream");
    }

    public static final void x(int i3, String sectionName) {
        kotlin.jvm.internal.h.g(sectionName, "sectionName");
        if (Build.VERSION.SDK_INT >= 29) {
            X0.a.b(i3, c0(sectionName));
            return;
        }
        String strC0 = c0(sectionName);
        try {
            if (f19265d == null) {
                f19265d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            f19265d.invoke(null, Long.valueOf(f19263a), strC0, Integer.valueOf(i3));
        } catch (Exception e10) {
            L("asyncTraceEnd", e10);
        }
    }

    public static byte[] y(int i3, int i10, byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("src == null");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("offset hast to be >= 0");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("length hast to be >= 0");
        }
        if (i3 + i10 > bArr.length) {
            throw new IllegalArgumentException("offset + length must not be greater then size of source array");
        }
        byte[] bArr2 = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            bArr2[i11] = bArr[i3 + i11];
        }
        return bArr2;
    }

    public static final long z(long j2, boolean z10, int i3, float f10) {
        int i10 = ((z10 || i3 == 2) && T.a.e(j2)) ? T.a.i(j2) : Integer.MAX_VALUE;
        if (T.a.k(j2) != i10) {
            i10 = p000a.a.p(AbstractC0498e.m(f10), T.a.k(j2), i10);
        }
        return kotlin.reflect.full.a.b(i10, T.a.h(j2), 5);
    }

    public abstract void c(MediaMetadata mediaMetadata, boolean z10);

    public abstract void d(PlaybackState playbackState);
}
