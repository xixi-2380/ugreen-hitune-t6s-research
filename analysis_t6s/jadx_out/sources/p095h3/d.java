package p095h3;

import Dc.f;
import Lc.m;
import Lc.n;
import Oa.b;
import Ob.e;
import Qd.x;
import T.l;
import Vc.g;
import Y0.J;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.d1;
import com.facebook.drawee.drawable.p;
import com.facebook.drawee.drawable.r;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import com.google.common.hash.i;
import com.ugreen.aiaudio.contract.AiAudioSource;
import com.ugreen.aiaudio.contract.B0;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.vendor.joygem.JoyGemRecordingMode;
import com.ugreen.aiaudio.vendor.joygem.q;
import com.ugreen.data.DeviceBean;
import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.profile.processing.PresetType;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.a;
import n0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f30784a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f30785b;
    public static boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static a f30786d;

    public static p A(TypedArray typedArray, int i3) {
        switch (typedArray.getInt(i3, -2)) {
            case -1:
                return null;
            case 0:
                return r.f20022i;
            case 1:
                return r.f20021h;
            case 2:
                return r.f20019f;
            case 3:
                return r.f20020g;
            case 4:
                return r.f20016b;
            case 5:
                return r.f20017d;
            case 6:
                return r.c;
            case 7:
                return r.j;
            case 8:
                return r.f20018e;
            default:
                throw new RuntimeException("XML attribute not specified!");
        }
    }

    public static final String B(Object obj) {
        h.g(obj, "<this>");
        return obj.getClass().getSimpleName();
    }

    public static c C(AppCompatTextView appCompatTextView) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            return new c(androidx.core.os.a.e(appCompatTextView));
        }
        TextPaint textPaint = new TextPaint(appCompatTextView.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = appCompatTextView.getBreakStrategy();
        int hyphenationFrequency = appCompatTextView.getHyphenationFrequency();
        if (appCompatTextView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i3 < 28 || (appCompatTextView.getInputType() & 15) != 3) {
            boolean z10 = appCompatTextView.getLayoutDirection() == 1;
            switch (appCompatTextView.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case 6:
                    break;
                case 7:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z10) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(androidx.core.os.a.c(DecimalFormatSymbols.getInstance(appCompatTextView.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new c(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    public static final int F(int i3, int i10) {
        return (i3 >> i10) & 31;
    }

    public static final boolean G(Oa.a state, MimiUser mimiUser) {
        h.g(state, "state");
        return state.f3916a != null && h.b(state.f3917b, b.f3918a) && mimiUser == null;
    }

    public static final boolean H(Oa.a state, MimiUser mimiUser) {
        h.g(state, "state");
        MimiUser mimiUser2 = (MimiUser) state.f3916a;
        return (mimiUser2 == null || mimiUser2.getAnonymous() || !h.b(state.f3917b, b.f3918a) || mimiUser == null || !mimiUser.getAnonymous()) ? false : true;
    }

    public static final g I(ArrayList arrayList) {
        g gVar = new g();
        for (Object obj : arrayList) {
            n nVar = (n) obj;
            if (nVar != null && nVar != m.f3262b) {
                gVar.add(obj);
            }
        }
        return gVar;
    }

    public static boolean J(long j, Ae.c cVar, Queue queue, AtomicLong atomicLong, e eVar) {
        boolean asBoolean;
        boolean asBoolean2;
        long j2 = j & Long.MIN_VALUE;
        while (true) {
            if (j2 != j) {
                try {
                    asBoolean = eVar.getAsBoolean();
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    asBoolean = true;
                }
                if (asBoolean) {
                    break;
                }
                Object objPoll = queue.poll();
                if (objPoll == null) {
                    cVar.onComplete();
                    return true;
                }
                cVar.onNext(objPoll);
                j2++;
            } else {
                try {
                    asBoolean2 = eVar.getAsBoolean();
                } catch (Throwable th2) {
                    com.facebook.imagepipeline.nativecode.b.j0(th2);
                    asBoolean2 = true;
                }
                if (asBoolean2) {
                    break;
                }
                if (queue.isEmpty()) {
                    cVar.onComplete();
                    return true;
                }
                j = atomicLong.get();
                if (j == j2) {
                    long jAddAndGet = atomicLong.addAndGet(-(j2 & Long.MAX_VALUE));
                    if ((Long.MAX_VALUE & jAddAndGet) == 0) {
                        return false;
                    }
                    j2 = jAddAndGet & Long.MIN_VALUE;
                    j = jAddAndGet;
                } else {
                    continue;
                }
            }
        }
        return true;
    }

    public static final int M(InputStream inputStream, int i3, boolean z10) throws IOException {
        int i10;
        int i11 = 0;
        for (int i12 = 0; i12 < i3; i12++) {
            int i13 = inputStream.read();
            if (i13 == -1) {
                throw new IOException("no more bytes");
            }
            if (z10) {
                i10 = (i13 & 255) << (i12 * 8);
            } else {
                i11 <<= 8;
                i10 = i13 & 255;
            }
            i11 |= i10;
        }
        return i11;
    }

    public static final JoyGemRecordingMode N(B0 request) {
        h.g(request, "request");
        if (request.f26966b == AiAudioSource.PHONE_MIC) {
            return JoyGemRecordingMode.PHONE;
        }
        int i3 = request.f26965a;
        if (i3 == 3) {
            return JoyGemRecordingMode.CALL;
        }
        return (i3 == 4 || i3 == 6) ? JoyGemRecordingMode.DEVICE_TRANSLATION : JoyGemRecordingMode.DEVICE;
    }

    public static final G O(B0 request, JoyGemRecordingMode mode) {
        String str;
        String str2;
        h.g(request, "request");
        h.g(mode, "mode");
        int i3 = request.f26965a;
        boolean z10 = i3 == 6;
        String str3 = "und";
        if (z10) {
            str = "und";
        } else {
            String str4 = request.f26967d;
            if (str4 == null) {
                return new E(new C1464q("JoyGem recording requires source language"));
            }
            str = str4;
        }
        boolean z11 = i3 == 1 || mode == JoyGemRecordingMode.DEVICE || mode == JoyGemRecordingMode.CALL;
        if (z10) {
            str2 = str3;
        } else if (z11) {
            str2 = str;
        } else {
            str3 = request.f26968e;
            if (str3 == null) {
                return new E(new C1464q("JoyGem translation recording requires target language"));
            }
            str2 = str3;
        }
        JoyGemRecordingMode joyGemRecordingMode = JoyGemRecordingMode.PHONE;
        return new F(new q(mode, str, str2, mode == joyGemRecordingMode && i3 != 1, mode == joyGemRecordingMode || (mode == JoyGemRecordingMode.DEVICE_TRANSLATION && i3 == 6), z10));
    }

    public static void Q(TextView textView, int i3) {
        com.bumptech.glide.e.f(i3);
        if (Build.VERSION.SDK_INT >= 28) {
            androidx.core.os.a.g(textView, i3);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i10 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i3 > Math.abs(i10)) {
            textView.setPadding(textView.getPaddingLeft(), i3 + i10, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void R(TextView textView, int i3) {
        com.bumptech.glide.e.f(i3);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i10 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i3 > Math.abs(i10)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i3 - i10);
        }
    }

    public static void S(TextView textView, int i3) {
        com.bumptech.glide.e.f(i3);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i3 != fontMetricsInt) {
            textView.setLineSpacing(i3 - fontMetricsInt, 1.0f);
        }
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.util.Map] */
    public static final DeviceBean V(p008a9.a aVar) {
        h.g(aVar, "<this>");
        String deviceName = aVar.f7366a;
        String str = aVar.f7367b;
        int i3 = 0;
        p022b9.g gVar = aVar.c;
        if (gVar != null) {
            try {
                String strA = p289y3.a.A(deviceName, aVar.f7369e);
                if (strA != null && strA.length() != 0) {
                    str = strA;
                }
            } catch (Exception e10) {
                Log.w("DeviceBeanConverter", "Failed to parse classic MAC", e10);
            }
        }
        String str2 = str;
        String str3 = aVar.f7366a;
        Integer numR = gVar != null ? gVar.getProductType() : null;
        h.g(deviceName, "deviceName");
        Map map = (Map) com.ugreen.common.a.f27541a.get("Earphone");
        Object obj = map != null ? map.get(deviceName) : null;
        Map map2 = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map2 != null ? map2.get("ISBLE") : null;
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        return new DeviceBean(i3, null, str2, str3, numR, Boolean.valueOf(bool != null ? bool.booleanValue() : false), aVar.f7367b, aVar.f7366a, gVar != null ? Integer.valueOf(gVar.getCategoryId()) : null, gVar != null ? gVar.getImage() : null, gVar != null ? gVar.getSerialNo() : null, null, aVar.f7368d, aVar.f7370f, null, aVar.f7371g, 16386, null);
    }

    public static x W(x xVar) {
        x xVarA = xVar;
        for (int i3 = 1; i3 < xVar.g(); i3++) {
            xVarA = xVarA.r().a(xVar);
        }
        return xVarA;
    }

    public static ActionMode.Callback X(ActionMode.Callback callback) {
        return (!(callback instanceof p204q0.h) || Build.VERSION.SDK_INT < 26) ? callback : ((p204q0.h) callback).f37349a;
    }

    public static ActionMode.Callback Y(ActionMode.Callback callback, TextView textView) {
        int i3 = Build.VERSION.SDK_INT;
        return (i3 < 26 || i3 > 27 || (callback instanceof p204q0.h) || callback == null) ? callback : new p204q0.h(callback, textView);
    }

    public static final T.d i(Context context) {
        U.a aVarA;
        float f10 = context.getResources().getConfiguration().fontScale;
        if (((Boolean) T.h.f4790a.getValue()).booleanValue() || (aVarA = U.b.a(f10)) == null) {
            aVarA = new l(f10);
        }
        return new T.d(context.getResources().getDisplayMetrics().density, f10, aVarA);
    }

    public static final long j(int i3) {
        long j = (((long) i3) << 32) | (((long) 0) & 4294967295L);
        int i10 = J.a.f2835n;
        return j;
    }

    public static final StackTraceElement k(String str, Exception exc) {
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        return new StackTraceElement("_COROUTINE.".concat(str), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }

    public static final String l(PresetType presetType) {
        int i3 = p247tb.c.f37752a[presetType.ordinal()];
        if (i3 == 1) {
            return "soft";
        }
        if (i3 == 2) {
            return "rec";
        }
        if (i3 == 3) {
            return "rich";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static void m(Throwable th) {
        boolean z10 = (th == null || (th instanceof RuntimeException) || (th instanceof Error)) ? false : true;
        String str = "Not a checked exception: " + th;
        Object[] objArr = new Object[0];
        if (!z10) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static final Collection n(Collection collection, Collection collection2) {
        h.g(collection2, "collection");
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == null) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    public static final void o(int i3, int i10) {
        if (i3 > i10) {
            throw new IndexOutOfBoundsException(d1.l(i3, i10, "toIndex (", ") is greater than size (", ")."));
        }
    }

    public static Qd.q r(Qd.h hVar, byte[] bArr) {
        x xVarM;
        x xVarH = hVar.h(BigInteger.valueOf(bArr[bArr.length - 1] & 1));
        x xVarH2 = hVar.h(new BigInteger(1, bArr));
        if (!W(xVarH2).equals(hVar.f4339b)) {
            xVarH2 = xVarH2.b();
        }
        if (xVarH2.k()) {
            xVarM = hVar.c.q();
        } else {
            x xVarA = xVarH2.r().i().m(hVar.c).a(hVar.f4339b).a(xVarH2);
            if (!xVarA.k()) {
                x xVarH3 = hVar.h(Qd.a.f4323a);
                Random random = new Random();
                int iG = xVarA.g();
                while (true) {
                    x xVarH4 = hVar.h(new BigInteger(iG, random));
                    x xVarA2 = xVarA;
                    x xVarA3 = xVarH3;
                    for (int i3 = 1; i3 <= iG - 1; i3++) {
                        x xVarR = xVarA2.r();
                        xVarA3 = xVarA3.r().a(xVarR.m(xVarH4));
                        xVarA2 = xVarR.a(xVarA);
                    }
                    if (!xVarA2.k()) {
                        xVarA = null;
                        break;
                    }
                    if (!xVarA3.r().a(xVarA3).k()) {
                        xVarA = xVarA3;
                        break;
                    }
                }
            }
            if (xVarA != null) {
                if (!W(xVarA).equals(xVarH)) {
                    xVarA = xVarA.b();
                }
                xVarM = xVarH2.m(xVarA);
            } else {
                xVarM = null;
            }
        }
        if (xVarM != null) {
            return hVar.p(xVarH2.w(), xVarM.w());
        }
        throw new IllegalArgumentException("Invalid point compression");
    }

    public static InvocationHandler s() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = androidx.core.os.a.f();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                throw new RuntimeException(e10);
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static View t(int i3, View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View viewFindViewById = viewGroup.getChildAt(i10).findViewById(i3);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        return null;
    }

    public static final kotlin.reflect.jvm.internal.impl.name.b u(f fVar, int i3) {
        h.g(fVar, "<this>");
        return kotlin.reflect.jvm.internal.impl.name.g.g(fVar.b(i3), fVar.a(i3));
    }

    public static Drawable v(Context context, TypedArray typedArray, int i3) {
        int resourceId = typedArray.getResourceId(i3, 0);
        if (resourceId == 0) {
            return null;
        }
        return context.getDrawable(resourceId);
    }

    public static Set w() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static final kotlin.reflect.jvm.internal.impl.name.h y(f fVar, int i3) {
        h.g(fVar, "<this>");
        return kotlin.reflect.jvm.internal.impl.name.h.d(fVar.getString(i3));
    }

    public static M2.d z(M2.b bVar) {
        if (bVar.f3334p == null) {
            bVar.f3334p = new M2.d();
        }
        return bVar.f3334p;
    }

    public float D(View view) {
        if (f30784a) {
            try {
                return J.a(view);
            } catch (NoSuchMethodError unused) {
                f30784a = false;
            }
        }
        return view.getAlpha();
    }

    public abstract Class E();

    @Override // com.google.common.hash.w
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public i c(byte[] bArr) {
        return e(0, bArr.length, bArr);
    }

    public abstract i L(char c10);

    public void P(G7.e eVar, ReadableMap readableMap) {
        eVar.A();
        if (readableMap.hasKey("shouldCancelWhenOutside")) {
            eVar.f2189z = readableMap.getBoolean("shouldCancelWhenOutside");
        }
        if (readableMap.hasKey(ViewProps.ENABLED)) {
            boolean z10 = readableMap.getBoolean(ViewProps.ENABLED);
            if (eVar.f2172e != null && eVar.j != z10) {
                UiThreadUtil.runOnUiThread(new G7.c(0, eVar));
            }
            eVar.j = z10;
        }
        if (readableMap.hasKey("hitSlop")) {
            if (readableMap.getType("hitSlop") == ReadableType.Number) {
                float pixelFromDIP = PixelUtil.toPixelFromDIP(readableMap.getDouble("hitSlop"));
                eVar.C(pixelFromDIP, pixelFromDIP, pixelFromDIP, pixelFromDIP, Float.NaN, Float.NaN);
            } else {
                ReadableMap map = readableMap.getMap("hitSlop");
                h.d(map);
                float pixelFromDIP2 = map.hasKey("horizontal") ? PixelUtil.toPixelFromDIP(map.getDouble("horizontal")) : Float.NaN;
                float pixelFromDIP3 = pixelFromDIP2;
                float pixelFromDIP4 = map.hasKey("vertical") ? PixelUtil.toPixelFromDIP(map.getDouble("vertical")) : Float.NaN;
                float pixelFromDIP5 = pixelFromDIP4;
                if (map.hasKey(ViewProps.LEFT)) {
                    pixelFromDIP2 = PixelUtil.toPixelFromDIP(map.getDouble(ViewProps.LEFT));
                }
                if (map.hasKey(ViewProps.TOP)) {
                    pixelFromDIP4 = PixelUtil.toPixelFromDIP(map.getDouble(ViewProps.TOP));
                }
                if (map.hasKey(ViewProps.RIGHT)) {
                    pixelFromDIP3 = PixelUtil.toPixelFromDIP(map.getDouble(ViewProps.RIGHT));
                }
                if (map.hasKey(ViewProps.BOTTOM)) {
                    pixelFromDIP5 = PixelUtil.toPixelFromDIP(map.getDouble(ViewProps.BOTTOM));
                }
                float pixelFromDIP6 = map.hasKey("width") ? PixelUtil.toPixelFromDIP(map.getDouble("width")) : Float.NaN;
                eVar.C(pixelFromDIP2, pixelFromDIP4, pixelFromDIP3, pixelFromDIP5, pixelFromDIP6, map.hasKey("height") ? PixelUtil.toPixelFromDIP(map.getDouble("height")) : Float.NaN);
            }
        }
        if (readableMap.hasKey("needsPointerData")) {
            eVar.f2182q = readableMap.getBoolean("needsPointerData");
        }
        if (readableMap.hasKey("manualActivation")) {
            eVar.f2187v = readableMap.getBoolean("manualActivation");
        }
        if (readableMap.hasKey("mouseButton")) {
            eVar.f2164E = readableMap.getInt("mouseButton");
        }
    }

    public void T(View view, float f10) {
        if (f30784a) {
            try {
                J.b(view, f10);
                return;
            } catch (NoSuchMethodError unused) {
                f30784a = false;
            }
        }
        view.setAlpha(f10);
    }

    public void U(View view, int i3) {
        if (!c) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f30785b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            c = true;
        }
        Field field = f30785b;
        if (field != null) {
            try {
                f30785b.setInt(view, i3 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    @Override // com.google.common.hash.w
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public i d(CharSequence charSequence, Charset charset) {
        return c(charSequence.toString().getBytes(charset));
    }

    public abstract G7.e p(ReactApplicationContext reactApplicationContext);

    public abstract I7.b q(G7.e eVar);

    public abstract String x();
}
