package com.facebook.imagepipeline.cache;

import R3.v;
import android.bluetooth.BluetoothAdapter;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.facebook.soloader.z;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.util.JL_Log;
import com.polidea.rxandroidble3.RxBleConnection$RxBleConnectionState;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.collections.EmptyList;
import p113i6.s;
import p167n.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements A3.d, F6.a, L7.c, R3.l, bleshadow.dagger.internal.b, u, C0.b, com.ugreen.common.base.f, Ob.i, OnOperationCallback, p276x2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static m f20061b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20062a;

    public /* synthetic */ m(int i3) {
        this.f20062a = i3;
    }

    public static final String d(Uri uri) {
        String string = uri.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        if (string.length() <= 30) {
            return string;
        }
        String strSubstring = string.substring(0, 30);
        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
        return strSubstring.concat("...");
    }

    @Override // com.ugreen.common.base.f
    public boolean a(Object obj, Object obj2) {
        p008a9.c oldItem = (p008a9.c) obj;
        p008a9.c newItem = (p008a9.c) obj2;
        kotlin.jvm.internal.h.g(oldItem, "oldItem");
        kotlin.jvm.internal.h.g(newItem, "newItem");
        return kotlin.jvm.internal.h.b(oldItem.a(), newItem.a());
    }

    @Override // com.ugreen.common.base.f
    public boolean c(Object obj, Object obj2) {
        p008a9.c oldItem = (p008a9.c) obj;
        p008a9.c newItem = (p008a9.c) obj2;
        kotlin.jvm.internal.h.g(oldItem, "oldItem");
        kotlin.jvm.internal.h.g(newItem, "newItem");
        return oldItem.equals(newItem);
    }

    @Override // p276x2.a
    public void f(p276x2.e eVar, Throwable th) {
        Object objA = eVar.a();
        p252u2.a.r(p276x2.b.class, "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(eVar)), objA == null ? null : objA.getClass().getName());
    }

    @Override // p123j1.a
    public Object get() {
        switch (this.f20062a) {
            case 8:
                ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
                p289y3.a.n(executorServiceNewCachedThreadPool);
                return executorServiceNewCachedThreadPool;
            case 12:
                RxBleConnection$RxBleConnectionState rxBleConnection$RxBleConnectionState = RxBleConnection$RxBleConnectionState.DISCONNECTED;
                com.jakewharton.rxrelay3.b bVar = new com.jakewharton.rxrelay3.b();
                if (rxBleConnection$RxBleConnectionState == null) {
                    throw new NullPointerException("defaultValue == null");
                }
                bVar.f22622a.lazySet(rxBleConnection$RxBleConnectionState);
                return bVar;
            case 20:
                return new g6.a(Integer.valueOf(Build.VERSION.SDK_INT).intValue());
            default:
                return new s(BluetoothAdapter.getDefaultAdapter());
        }
    }

    @Override // L7.c
    public String getEventName() {
        return "topWillDisappear";
    }

    @Override // R3.l
    public void k() {
        throw new UnsupportedOperationException();
    }

    @Override // R3.l
    public void l(R3.s sVar) {
        throw new UnsupportedOperationException();
    }

    @Override // F6.a
    public void log(int i3, String str, String str2) {
        switch (i3) {
            case 1:
                Log.v(str, str2);
                break;
            case 2:
                Log.d(str, str2);
                break;
            case 3:
                Log.i(str, str2);
                break;
            case 4:
                Log.w(str, str2);
                break;
            case 5:
                Log.e(str, str2);
                break;
            case 6:
                Log.wtf(str, str2);
                break;
        }
    }

    @Override // L7.c
    public String m() {
        return "onWillDisappear";
    }

    @Override // R3.l
    public v n(int i3, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // A3.d
    public boolean o(UnsatisfiedLinkError unsatisfiedLinkError, com.facebook.soloader.u[] uVarArr) {
        for (com.facebook.soloader.u uVar : uVarArr) {
            if (uVar instanceof z) {
                z zVar = (z) uVar;
                Log.e("SoLoader", "Waiting on SoSource ".concat(uVar.b()));
                File file = zVar.f20423a;
                try {
                    com.facebook.soloader.v.d(file, new File(file, "dso_lock")).close();
                } catch (Exception e10) {
                    Log.e("fb-UnpackingSoSource", "Encountered exception during wait for unpacking trying to acquire file lock for " + zVar.getClass().getName() + " (" + file + "): ", e10);
                }
            }
        }
        return true;
    }

    @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
    public void onFailed(BaseError baseError) {
        JL_Log.e("sen", "syncTime >>> ----------onFailed--------" + baseError);
    }

    @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
    public void onSuccess(Object obj) {
        JL_Log.e("sen", "syncTime >>> ----------onSuccess--------" + ((Boolean) obj));
    }

    @Override // p167n.u
    public boolean p(p167n.j jVar) {
        return false;
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        return !((Boolean) obj).booleanValue();
    }

    public m(kotlin.reflect.jvm.internal.impl.storage.k kVar, EmptyList samWithReceiverResolvers) {
        this.f20062a = 3;
        kotlin.jvm.internal.h.g(samWithReceiverResolvers, "samWithReceiverResolvers");
        String str = kotlin.reflect.jvm.internal.impl.storage.k.f34813d;
        new ConcurrentHashMap(3, 1.0f, 2);
    }

    @Override // p276x2.a
    public void g() {
    }

    @Override // p167n.u
    public void b(p167n.j jVar, boolean z10) {
    }
}
