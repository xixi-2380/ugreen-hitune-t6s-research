package com.th3rdwave.safeareacontext;

import C4.AbstractC0166a;
import Nb.t;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.util.TypedValue;
import android.view.View;
import androidx.compose.ui.text.A;
import androidx.fragment.app.M;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.map.CoordType;
import com.ugreen.iot.R;
import com.ugreen.iot.base.MyApplication;
import com.ugreen.iot.ui.map.MapLocationActivity;
import com.ugreen.rnmodule.ear.controller.o;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.operators.observable.ObservableScalarXMap$ScalarDisposable;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.reflect.jvm.internal.A0;
import kotlin.reflect.jvm.internal.C2038j;
import kotlin.reflect.jvm.internal.C2039k;
import kotlin.reflect.jvm.internal.C2040l;
import kotlin.reflect.jvm.internal.C2041m;
import kotlin.reflect.jvm.internal.C2042n;
import kotlin.reflect.jvm.internal.D;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.f0;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1968i;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmMethodSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.U;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.k0;
import kotlin.reflect.jvm.internal.y0;
import org.json.JSONArray;
import org.json.JSONObject;
import p129jc.n;
import p129jc.q;
import p129jc.r;
import p129jc.s;
import p129jc.u;
import p129jc.v;
import p129jc.w;
import p129jc.x;
import p129jc.z;
import p167n.B;
import p201pc.AbstractC2180m;
import p201pc.H;
import p201pc.Q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Method f26795a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static S9.a f26796b = null;
    public static com.ugreen.unisdk.h6magic.jl.operate.c c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static S9.b f26797d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static He.d f26798e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static o f26799f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile com.ugreen.aiisolate.d f26800g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f26801h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static ScheduledExecutorService f26802i;
    public static androidx.compose.ui.graphics.vector.e j;

    public static File A(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i3 = 0; i3 < 100; i3++) {
            File file = new File(cacheDir, str + i3);
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static byte[] D(String str) {
        if (p078fc.b.I(str)) {
            return new byte[0];
        }
        try {
            int length = str.length();
            byte[] bArr = new byte[length / 2];
            String upperCase = str.toUpperCase();
            char[] charArray = upperCase.toCharArray();
            if (length % 2 == 1) {
                return new byte[0];
            }
            for (int i3 = 0; i3 < length; i3++) {
                char c10 = charArray[i3];
                if ((c10 < '0' || c10 > '9') && (c10 < 'A' || c10 > 'F')) {
                    return new byte[0];
                }
            }
            int i10 = length / 2;
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = i11 * 2;
                bArr[i11] = (byte) ((Character.digit(upperCase.charAt(i12), 16) << 4) + Character.digit(upperCase.charAt(i12 + 1), 16));
            }
            return bArr;
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    public static boolean E() {
        try {
            return Class.forName("android.os.Looper").getDeclaredMethod("getMainLooper", null).invoke(null, null) != null;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return false;
        }
    }

    public static MappedByteBuffer F(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (IOException unused) {
        }
    }

    public static p210q8.i G(p034c8.e eVar) {
        eVar.getClass();
        Application application = eVar.f14159a;
        return new p210q8.i(application, eVar.f14160b, eVar, application.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS));
    }

    public static l9.c N(M m2) {
        Application application = m2.getApplication();
        MyApplication myApplication = application instanceof MyApplication ? (MyApplication) application : null;
        if (myApplication == null) {
            return null;
        }
        A9.b bVar = myApplication.f28340a;
        if (bVar != null && bVar.f143d) {
            return bVar;
        }
        if (bVar != null) {
            bVar.f();
        }
        A9.b bVar2 = new A9.b();
        Context applicationContext = m2.getApplicationContext();
        kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
        bVar2.d(applicationContext);
        if (bVar2.f143d) {
            myApplication.f28340a = bVar2;
            return bVar2;
        }
        myApplication.f28340a = null;
        return bVar2;
    }

    public static final void O(X1.b bVar, androidx.compose.foundation.text2.input.i iVar, androidx.compose.foundation.text2.input.i iVar2, androidx.compose.foundation.text2.input.g gVar, boolean z10) {
        if (gVar.g() > 1) {
            androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) iVar;
            androidx.compose.foundation.text2.input.j jVar2 = (androidx.compose.foundation.text2.input.j) iVar2;
            bVar.I(new v.a(0, jVar.f9708a.toString(), jVar2.f9708a.toString(), jVar.f9709b, jVar2.f9709b, 0L, false, 32));
            return;
        }
        if (gVar.g() == 1) {
            long jA = gVar.a();
            long jH = gVar.h();
            if (A.c(jA) && A.c(jH)) {
                return;
            }
            androidx.compose.foundation.text2.input.j jVar3 = (androidx.compose.foundation.text2.input.j) iVar;
            androidx.compose.foundation.text2.input.j jVar4 = (androidx.compose.foundation.text2.input.j) iVar2;
            bVar.I(new v.a(A.f(jA), jVar3.f9708a.subSequence(A.f(jA), A.e(jA)).toString(), jVar4.f9708a.subSequence(A.f(jH), A.e(jH)).toString(), jVar3.f9709b, jVar4.f9709b, 0L, z10, 32));
        }
    }

    public static void P(IllegalStateException illegalStateException) {
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.e("MapLocation", illegalStateException.getMessage());
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.jvm.internal.h.f(threadCurrentThread, "currentThread(...)");
        Log.i("DiffCode", "domestic crashReport");
        CrashReport.postCatchedException(illegalStateException, threadCurrentThread);
    }

    public static TypedValue Q(int i3, Context context) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i3, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean R(Context context, int i3, boolean z10) {
        TypedValue typedValueQ = Q(i3, context);
        if (typedValueQ == null || typedValueQ.type != 18) {
            return z10;
        }
        return typedValueQ.data != 0;
    }

    public static TypedValue S(Context context, int i3, String str) {
        TypedValue typedValueQ = Q(i3, context);
        if (typedValueQ != null) {
            return typedValueQ;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i3)));
    }

    public static boolean T(int i3) {
        return f26801h <= i3;
    }

    public static void U(M m2, Double d10, Double d11, CoordType coordType, String str, String str2) {
        IllegalStateException illegalStateExceptionC = c(N(m2));
        if (illegalStateExceptionC != null) {
            Handler handler = I9.a.f2762a;
            I9.a.a(m2, m2.getString(R.string.map_network_unavailable));
            P(illegalStateExceptionC);
            return;
        }
        Intent intent = new Intent(m2, (Class<?>) MapLocationActivity.class);
        if (d10 != null && d11 != null) {
            intent.putExtra("extra_latitude", d10.doubleValue());
            intent.putExtra("extra_longitude", d11.doubleValue());
            if (coordType == null) {
                coordType = CoordType.BD09;
            }
            intent.putExtra("extra_coord_type", coordType.name());
        }
        if (str != null && str.length() != 0) {
            intent.putExtra("extra_device_name", str);
        }
        if (str2 != null && str2.length() != 0) {
            intent.putExtra("extra_mac", str2);
        }
        m2.startActivity(intent);
    }

    public static JSONArray V(ReadableArray readableArray) {
        Object objValueOf;
        if (readableArray == null) {
            return new JSONArray();
        }
        JSONArray jSONArray = new JSONArray();
        int size = readableArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            switch (X9.a.f5762a[readableArray.getType(i3).ordinal()]) {
                case 1:
                    objValueOf = JSONObject.NULL;
                    break;
                case 2:
                    objValueOf = Boolean.valueOf(readableArray.getBoolean(i3));
                    break;
                case 3:
                    objValueOf = Double.valueOf(readableArray.getDouble(i3));
                    break;
                case 4:
                    objValueOf = readableArray.getString(i3);
                    break;
                case 5:
                    objValueOf = W(readableArray.getMap(i3));
                    break;
                case 6:
                    objValueOf = V(readableArray.getArray(i3));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            jSONArray.put(objValueOf);
        }
        return jSONArray;
    }

    public static JSONObject W(ReadableMap readableMap) {
        Object objValueOf;
        if (readableMap == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            switch (X9.a.f5762a[readableMap.getType(strNextKey).ordinal()]) {
                case 1:
                    objValueOf = JSONObject.NULL;
                    break;
                case 2:
                    objValueOf = Boolean.valueOf(readableMap.getBoolean(strNextKey));
                    break;
                case 3:
                    objValueOf = Double.valueOf(readableMap.getDouble(strNextKey));
                    break;
                case 4:
                    objValueOf = readableMap.getString(strNextKey);
                    break;
                case 5:
                    objValueOf = W(readableMap.getMap(strNextKey));
                    break;
                case 6:
                    objValueOf = V(readableMap.getArray(strNextKey));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            try {
                jSONObject.put(strNextKey, objValueOf);
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    public static List X(ReadableArray readableArray) {
        Object objValueOf;
        if (readableArray == null) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        int size = readableArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            switch (X9.a.f5762a[readableArray.getType(i3).ordinal()]) {
                case 1:
                    objValueOf = null;
                    break;
                case 2:
                    objValueOf = Boolean.valueOf(readableArray.getBoolean(i3));
                    break;
                case 3:
                    objValueOf = Double.valueOf(readableArray.getDouble(i3));
                    break;
                case 4:
                    objValueOf = readableArray.getString(i3);
                    break;
                case 5:
                    objValueOf = Y(readableArray.getMap(i3));
                    break;
                case 6:
                    objValueOf = X(readableArray.getArray(i3));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            if (objValueOf != null) {
                arrayList.add(objValueOf);
            }
        }
        return arrayList;
    }

    public static LinkedHashMap Y(ReadableMap readableMap) {
        Object objValueOf;
        if (readableMap == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            switch (X9.a.f5762a[readableMap.getType(strNextKey).ordinal()]) {
                case 1:
                    objValueOf = null;
                    break;
                case 2:
                    objValueOf = Boolean.valueOf(readableMap.getBoolean(strNextKey));
                    break;
                case 3:
                    objValueOf = Double.valueOf(readableMap.getDouble(strNextKey));
                    break;
                case 4:
                    objValueOf = readableMap.getString(strNextKey);
                    break;
                case 5:
                    objValueOf = Y(readableMap.getMap(strNextKey));
                    break;
                case 6:
                    objValueOf = X(readableMap.getArray(strNextKey));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            if (objValueOf != null) {
                linkedHashMap.put(strNextKey, objValueOf);
            }
        }
        return linkedHashMap;
    }

    public static LinkedHashMap Z(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            String strValueOf = "";
            switch (X9.a.f5762a[readableMap.getType(strNextKey).ordinal()]) {
                case 1:
                    break;
                case 2:
                    strValueOf = String.valueOf(readableMap.getBoolean(strNextKey));
                    break;
                case 3:
                    double d10 = readableMap.getDouble(strNextKey);
                    long j2 = (long) d10;
                    strValueOf = d10 != j2 ? String.valueOf(d10) : String.valueOf(j2);
                    break;
                case 4:
                    String string = readableMap.getString(strNextKey);
                    if (string != null) {
                        strValueOf = string;
                    }
                    break;
                case 5:
                    strValueOf = W(readableMap.getMap(strNextKey)).toString();
                    kotlin.jvm.internal.h.f(strValueOf, "toString(...)");
                    break;
                case 6:
                    strValueOf = V(readableMap.getArray(strNextKey)).toString();
                    kotlin.jvm.internal.h.d(strValueOf);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            linkedHashMap.put(strNextKey, strValueOf);
        }
        return linkedHashMap;
    }

    public static String a(byte b10) {
        return B.b(b10, "config2_");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    /* JADX WARN: Type inference failed for: r0v40, types: [java.lang.Object, kotlin.Lazy] */
    public static final p129jc.f b(f0 f0Var, boolean z10) {
        C2038j c2038j;
        Method method;
        p129jc.f qVar;
        JvmProtoBuf$JvmMethodSignature setter;
        p129jc.f sVar;
        Method methodG;
        if (D.f33925a.matches(f0Var.l().f34913i)) {
            return z.f33616a;
        }
        kotlin.reflect.jvm.internal.impl.name.b bVar = y0.f34972a;
        com.facebook.imagepipeline.nativecode.b bVarB = y0.b(f0Var.l().g());
        boolean z11 = false;
        if (bVarB instanceof C2041m) {
            C2041m c2041m = (C2041m) bVarB;
            Dc.f fVar = c2041m.f34920e;
            JvmProtoBuf$JvmPropertySignature jvmProtoBuf$JvmPropertySignature = c2041m.f34919d;
            if (z10) {
                if (jvmProtoBuf$JvmPropertySignature.hasGetter()) {
                    setter = jvmProtoBuf$JvmPropertySignature.getGetter();
                } else {
                    setter = null;
                }
            } else if (jvmProtoBuf$JvmPropertySignature.hasSetter()) {
                setter = jvmProtoBuf$JvmPropertySignature.getSetter();
            } else {
                setter = null;
            }
            Method methodD = setter != null ? f0Var.l().f34911g.d(fVar.getString(setter.getName()), fVar.getString(setter.getDesc())) : null;
            if (methodD != null) {
                if (!Modifier.isStatic(methodD.getModifiers())) {
                    sVar = f0Var.j() ? new q(methodD, z(f0Var)) : new u(methodD);
                } else if (f0Var.l().g().getAnnotations().m(A0.f33920a)) {
                    int i3 = 4;
                    sVar = f0Var.j() ? new r(methodD, z11, i3) : new u(methodD, true, i3, 1 == true ? 1 : 0);
                } else {
                    sVar = f0Var.j() ? new s(methodD, z(f0Var)) : new u(methodD, z11, 6, 2);
                }
                qVar = sVar;
            } else if (Gc.g.e(f0Var.l().g()) && kotlin.jvm.internal.h.b(f0Var.l().g().getVisibility(), AbstractC1973n.f34074d)) {
                Class clsY = com.bumptech.glide.d.Y(f0Var.l().g().g());
                if (clsY == null || (methodG = com.bumptech.glide.d.G(clsY, f0Var.l().g())) == null) {
                    throw new KotlinReflectionInternalError("Underlying property of inline class " + f0Var.l() + " should have a field");
                }
                qVar = f0Var.j() ? new w(methodG, z(f0Var)) : new x(methodG, kotlin.reflect.full.a.H(methodG.getDeclaringClass()));
            } else {
                Field field = (Field) f0Var.l().k.getValue();
                if (field == null) {
                    throw new KotlinReflectionInternalError("No accessors or field is found for property " + f0Var.l());
                }
                qVar = j(f0Var, z10, field);
            }
        } else if (bVarB instanceof C2039k) {
            qVar = j(f0Var, z10, ((C2039k) bVarB).f34909b);
        } else {
            if (!(bVarB instanceof C2040l)) {
                if (!(bVarB instanceof C2042n)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (z10) {
                    c2038j = ((C2042n) bVarB).f34925b;
                } else {
                    c2038j = ((C2042n) bVarB).c;
                    if (c2038j == null) {
                        throw new KotlinReflectionInternalError("No setter found for property " + f0Var.l());
                    }
                }
                D d10 = f0Var.l().f34911g;
                Fc.e eVar = c2038j.f34904d;
                Method methodD2 = d10.d(eVar.f2076d, eVar.f2077e);
                if (methodD2 != null) {
                    Modifier.isStatic(methodD2.getModifiers());
                    return f0Var.j() ? new q(methodD2, z(f0Var)) : new u(methodD2);
                }
                throw new KotlinReflectionInternalError("No accessor found for property " + f0Var.l());
            }
            if (z10) {
                method = ((C2040l) bVarB).f34915b;
            } else {
                C2040l c2040l = (C2040l) bVarB;
                method = c2040l.c;
                if (method == null) {
                    throw new KotlinReflectionInternalError("No source found for setter of Java method property: " + c2040l.f34915b);
                }
            }
            qVar = f0Var.j() ? new q(method, z(f0Var)) : new u(method);
        }
        return com.bumptech.glide.d.v(qVar, f0Var.k(), false);
    }

    public static boolean b0(t tVar, Ob.h hVar, Nb.r rVar) {
        if (!(rVar instanceof Ob.j)) {
            return false;
        }
        try {
            Object obj = ((Ob.j) rVar).get();
            if (obj == null) {
                EmptyDisposable.complete(tVar);
                return true;
            }
            try {
                Object objApply = hVar.apply(obj);
                Objects.requireNonNull(objApply, "The mapper returned a null ObservableSource");
                Nb.r rVar2 = (Nb.r) objApply;
                if (!(rVar2 instanceof Ob.j)) {
                    rVar2.subscribe(tVar);
                    return true;
                }
                try {
                    Object obj2 = ((Ob.j) rVar2).get();
                    if (obj2 == null) {
                        EmptyDisposable.complete(tVar);
                        return true;
                    }
                    ObservableScalarXMap$ScalarDisposable observableScalarXMap$ScalarDisposable = new ObservableScalarXMap$ScalarDisposable(tVar, obj2);
                    tVar.onSubscribe(observableScalarXMap$ScalarDisposable);
                    observableScalarXMap$ScalarDisposable.run();
                    return true;
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    EmptyDisposable.error(th, tVar);
                    return true;
                }
            } catch (Throwable th2) {
                com.facebook.imagepipeline.nativecode.b.j0(th2);
                EmptyDisposable.error(th2, tVar);
                return true;
            }
        } catch (Throwable th3) {
            com.facebook.imagepipeline.nativecode.b.j0(th3);
            EmptyDisposable.error(th3, tVar);
            return true;
        }
    }

    public static IllegalStateException c(l9.c cVar) {
        if (cVar == null) {
            return new IllegalStateException("Map location service is not initialized before opening map page");
        }
        A9.b bVar = (A9.b) cVar;
        if (bVar.f143d) {
            return null;
        }
        return new IllegalStateException("Map location service initialization failed before opening map page", bVar.f144e);
    }

    public static void c0(String str, String str2) {
        if (T(2)) {
            android.util.Log.v(str, str2);
        }
    }

    public static String d(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("");
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                hexString = "0".concat(hexString);
            }
            sb2.append(hexString);
        }
        return sb2.toString().toUpperCase().trim();
    }

    public static void d0(String str, String str2) {
        if (T(5)) {
            android.util.Log.w(str, str2);
        }
    }

    public static String e(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("");
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                hexString = "0".concat(hexString);
            }
            sb2.append(hexString);
            sb2.append(" ");
        }
        return sb2.toString().toUpperCase().trim();
    }

    public static void h(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final p177nc.g i(p177nc.g first, p177nc.g second) {
        kotlin.jvm.internal.h.g(first, "first");
        kotlin.jvm.internal.h.g(second, "second");
        if (first.isEmpty()) {
            return second;
        }
        return second.isEmpty() ? first : new p177nc.h(new p177nc.g[]{first, second});
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cc  */
    public static final v j(f0 f0Var, boolean z10, Field field) {
        boolean z11;
        J jM = f0Var.l().g();
        InterfaceC1969j interfaceC1969jG = jM.g();
        kotlin.jvm.internal.h.f(interfaceC1969jG, "getContainingDeclaration(...)");
        boolean z12 = true;
        if (Gc.e.l(interfaceC1969jG)) {
            InterfaceC1969j interfaceC1969jG2 = interfaceC1969jG.g();
            if ((Gc.e.n(interfaceC1969jG2, ClassKind.INTERFACE) || Gc.e.n(interfaceC1969jG2, ClassKind.ANNOTATION_CLASS)) && (!(jM instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.r) || !Fc.j.d(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.r) jM).f34719B))) {
                if (Modifier.isStatic(field.getModifiers())) {
                    z11 = false;
                    if (f0Var.l().g().getAnnotations().m(A0.f33920a)) {
                        if (z10) {
                        }
                    }
                    if (z10) {
                        if (f0Var.j()) {
                        }
                    }
                    if (f0Var.j()) {
                    }
                }
            }
        } else if (Modifier.isStatic(field.getModifiers())) {
            z11 = false;
            if (f0Var.l().g().getAnnotations().m(A0.f33920a)) {
                return z10 ? new p129jc.k(field, z11, 2) : new p129jc.o(field, k(f0Var), z11, 2);
            }
            if (z10) {
                return f0Var.j() ? new p129jc.j(field, false) : new p129jc.k(field, z12, 1);
            }
            return f0Var.j() ? new n(field, k(f0Var), false) : new p129jc.o(field, k(f0Var), z12, 1);
        }
        if (z10) {
            return f0Var.j() ? new p129jc.i(field, z(f0Var)) : new p129jc.k(field, z12, 0);
        }
        return f0Var.j() ? new p129jc.m(field, k(f0Var), z(f0Var)) : new p129jc.o(field, k(f0Var), z12, 0);
    }

    public static final boolean k(f0 f0Var) {
        return !U.e(f0Var.l().g().getType());
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Multi-variable type inference failed */
    public static String l(InterfaceC1977s interfaceC1977s, int i3) {
        String strB;
        boolean z10 = (i3 & 1) != 0;
        boolean z11 = (i3 & 2) != 0;
        kotlin.jvm.internal.h.g(interfaceC1977s, "<this>");
        StringBuilder sb2 = new StringBuilder();
        if (z11) {
            if (interfaceC1977s instanceof InterfaceC1968i) {
                strB = "<init>";
            } else {
                strB = ((AbstractC2180m) interfaceC1977s).getName().b();
                kotlin.jvm.internal.h.f(strB, "asString(...)");
            }
            sb2.append(strB);
        }
        sb2.append("(");
        p201pc.u uVarV = interfaceC1977s.V();
        Vc.d dVar = Vc.d.f5386a;
        if (uVarV != null) {
            sb2.append((kotlin.reflect.jvm.internal.impl.load.kotlin.o) com.bumptech.glide.c.D(uVarV.getType(), kotlin.reflect.jvm.internal.impl.load.kotlin.x.k, dVar));
        }
        Iterator it = interfaceC1977s.N().iterator();
        while (it.hasNext()) {
            AbstractC2037w type = ((Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) it.next())).getType();
            kotlin.jvm.internal.h.f(type, "getType(...)");
            sb2.append((kotlin.reflect.jvm.internal.impl.load.kotlin.o) com.bumptech.glide.c.D(type, kotlin.reflect.jvm.internal.impl.load.kotlin.x.k, dVar));
        }
        sb2.append(")");
        if (z10) {
            if (interfaceC1977s instanceof InterfaceC1968i) {
                sb2.append("V");
            } else {
                AbstractC2037w returnType = interfaceC1977s.getReturnType();
                kotlin.jvm.internal.h.d(returnType);
                kotlin.reflect.jvm.internal.impl.name.h hVar = p152lc.i.f35689e;
                if (p152lc.i.C(returnType, p152lc.n.f35729d)) {
                    AbstractC2037w returnType2 = interfaceC1977s.getReturnType();
                    kotlin.jvm.internal.h.d(returnType2);
                    if (!U.e(returnType2) && !(interfaceC1977s instanceof H)) {
                        sb2.append("V");
                    }
                }
                AbstractC2037w returnType3 = interfaceC1977s.getReturnType();
                kotlin.jvm.internal.h.d(returnType3);
                sb2.append((kotlin.reflect.jvm.internal.impl.load.kotlin.o) com.bumptech.glide.c.D(returnType3, kotlin.reflect.jvm.internal.impl.load.kotlin.x.k, dVar));
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }

    public static final String m(InterfaceC1961b interfaceC1961b) {
        kotlin.jvm.internal.h.g(interfaceC1961b, "<this>");
        if (!Gc.e.o(interfaceC1961b)) {
            InterfaceC1969j interfaceC1969jG = interfaceC1961b.g();
            InterfaceC1964e interfaceC1964e = interfaceC1969jG instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1969jG : null;
            if (interfaceC1964e != null && !interfaceC1964e.getName().f34453b) {
                InterfaceC1961b interfaceC1961bA = interfaceC1961b.a();
                L l3 = interfaceC1961bA instanceof L ? (L) interfaceC1961bA : null;
                if (l3 != null) {
                    return com.facebook.imagepipeline.nativecode.b.e0(interfaceC1964e, l(l3, 3));
                }
            }
        }
        return null;
    }

    public static void n(String str) {
        if (kotlin.text.q.N0(str)) {
            throw new IllegalArgumentException("AI operation resource type must not be blank");
        }
    }

    public static final TypeVariance o(Variance variance) {
        int i3 = Pc.g.f4112a[variance.ordinal()];
        if (i3 == 1) {
            return TypeVariance.INV;
        }
        if (i3 == 2) {
            return TypeVariance.IN;
        }
        if (i3 == 3) {
            return TypeVariance.OUT;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static boolean p(File file, Resources resources, int i3) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i3);
            try {
                boolean zQ = q(file, inputStreamOpenRawResource);
                h(inputStreamOpenRawResource);
                return zQ;
            } catch (Throwable th) {
                th = th;
                h(inputStreamOpenRawResource);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenRawResource = null;
        }
    }

    public static boolean q(File file, InputStream inputStream) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i3 = inputStream.read(bArr);
                        if (i3 == -1) {
                            h(fileOutputStream2);
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            return true;
                        }
                        fileOutputStream2.write(bArr, 0, i3);
                    }
                } catch (IOException e10) {
                    e = e10;
                    fileOutputStream = fileOutputStream2;
                    android.util.Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                    h(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    h(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static Lc.n r(String debugName, List scopes) {
        Lc.m mVar;
        kotlin.jvm.internal.h.g(debugName, "debugName");
        kotlin.jvm.internal.h.g(scopes, "scopes");
        Vc.g gVar = new Vc.g();
        Iterator it = scopes.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            mVar = Lc.m.f3262b;
            if (!zHasNext) {
                break;
            }
            Lc.n nVar = (Lc.n) it.next();
            if (nVar != mVar) {
                if (nVar instanceof Lc.a) {
                    y.m0(gVar, ((Lc.a) nVar).c);
                } else {
                    gVar.add(nVar);
                }
            }
        }
        int i3 = gVar.f5390a;
        if (i3 != 0) {
            return i3 != 1 ? new Lc.a(debugName, (Lc.n[]) gVar.toArray(new Lc.n[0])) : (Lc.n) gVar.get(0);
        }
        return mVar;
    }

    public static void s() {
        S9.a aVar = f26796b;
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = c;
        S9.b bVar = f26797d;
        f26796b = null;
        c = null;
        f26797d = null;
        S9.a aVar2 = new S9.a();
        f26796b = aVar2;
        c = new com.ugreen.unisdk.h6magic.jl.operate.c(5, false);
        f26797d = new S9.b();
        if (aVar != null) {
            aVar2.c = aVar.c;
            aVar2.f4694d = aVar.f4694d;
            aVar2.f4695e = aVar.f4695e;
            aVar2.f4696f = aVar.f4696f;
            aVar2.f4697g = aVar.f4697g;
            aVar2.f4698h = aVar.f4698h;
            aVar2.f4699i = aVar.f4699i;
        }
        com.ugreen.unisdk.h6magic.jl.operate.c cVar2 = c;
        if (cVar2 != null && cVar != null) {
            cVar2.f29910b = (com.ugreen.rnmodule.ear.ai.isolate.l) cVar.f29910b;
            cVar2.c = (com.ugreen.rnmodule.rn.h) cVar.c;
            cVar2.f29911d = (K5.d) cVar.f29911d;
        }
        S9.b bVar2 = f26797d;
        if (bVar2 == null || bVar == null) {
            return;
        }
        bVar2.f4702a = bVar.f4702a;
        bVar2.f4703b = bVar.f4703b;
        bVar2.c = bVar.c;
        bVar2.f4704d = bVar.f4704d;
        bVar2.f4705e = bVar.f4705e;
        bVar2.f4706f = bVar.f4706f;
        bVar2.f4707g = bVar.f4707g;
        bVar2.f4708h = bVar.f4708h;
        bVar2.f4709i = bVar.f4709i;
        bVar2.j = bVar.j;
    }

    public static void t(String str, String str2) {
        if (T(3)) {
            android.util.Log.d(str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (T(6)) {
            android.util.Log.e(str, str2);
        }
    }

    public static void x(String str, String str2, Throwable th) {
        if (T(6)) {
            android.util.Log.e(str, str2, th);
        }
    }

    public static S9.a y() {
        if (f26796b == null) {
            f26796b = new S9.a();
        }
        return f26796b;
    }

    public static final Object z(f0 f0Var) {
        k0 k0VarL = f0Var.l();
        return com.bumptech.glide.d.p(k0VarL.j, k0VarL.g());
    }

    public int B(View view) {
        return 0;
    }

    public int C() {
        return 0;
    }

    public abstract void K(int i3);

    public abstract void L(View view, int i3, int i10, int i11, int i12);

    public abstract void M(float f10, float f11, View view);

    public abstract boolean a0(int i3, View view);

    public abstract int f(View view, int i3, int i10);

    public abstract int g(int i3, View view);

    public p044d4.c u(p044d4.e eVar) {
        ByteBuffer byteBuffer = eVar.f3875d;
        byteBuffer.getClass();
        AbstractC0166a.e(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (eVar.b(Integer.MIN_VALUE)) {
            return null;
        }
        return v(eVar, byteBuffer);
    }

    public abstract p044d4.c v(p044d4.e eVar, ByteBuffer byteBuffer);

    public void I() {
    }

    public void H(int i3, int i10) {
    }

    public void J(int i3, View view) {
    }
}
