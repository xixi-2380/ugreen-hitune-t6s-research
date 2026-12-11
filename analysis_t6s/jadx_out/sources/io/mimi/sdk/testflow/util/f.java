package io.mimi.sdk.testflow.util;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.media.AudioManager;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.C;
import kotlin.collections.u;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import kotlinx.coroutines.B;
import kotlinx.coroutines.L;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements B {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f32541n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.android.d f32543b;
    public final IntentFilter c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BluetoothAdapter f32544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f32545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f32547g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f32548h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B6.a f32549i;
    public BluetoothProfile j;
    public x0 k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ y[] f32540m = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(f.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.facebook.imagepipeline.cache.g f32539l = new com.facebook.imagepipeline.cache.g(23);

    public f(Context context) {
        this.f32542a = context;
        Zc.e eVar = L.f35054a;
        this.f32543b = m.f35302a;
        IntentFilter intentFilter = new IntentFilter();
        String[] strArr = {"android.media.AUDIO_BECOMING_NOISY", "android.intent.action.HEADSET_PLUG", "android.hardware.usb.action.USB_DEVICE_ATTACHED", "android.hardware.usb.action.USB_DEVICE_DETACHED", "android.bluetooth.device.action.ACL_CONNECTED", "android.bluetooth.device.action.ACL_DISCONNECTED", "android.bluetooth.adapter.action.STATE_CHANGED"};
        for (int i3 = 0; i3 < 7; i3++) {
            intentFilter.addAction(strArr[i3]);
        }
        this.c = intentFilter;
        p031c5.e eVar2 = Qa.b.f4319b;
        this.f32549i = new B6.a(this, 18);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0075 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0076 A[RETURN] */
    public static boolean c(Context context) {
        Object systemService = context.getSystemService("usb");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.hardware.usb.UsbManager");
        Collection<UsbDevice> collectionValues = ((UsbManager) systemService).getDeviceList().values();
        kotlin.jvm.internal.h.f(collectionValues, "deviceList.values");
        for (Object obj : collectionValues) {
            UsbDevice it = (UsbDevice) obj;
            kotlin.jvm.internal.h.f(it, "it");
            p119ic.i iVarD0 = p000a.a.D0(0, it.getInterfaceCount());
            ArrayList arrayList = new ArrayList(u.h0(iVarD0));
            Iterator it2 = iVarD0.iterator();
            while (((p119ic.h) it2).c) {
                arrayList.add(Integer.valueOf(it.getInterface(((C) it2).nextInt()).getInterfaceClass()));
            }
            if (arrayList.contains(1)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    @Override // kotlinx.coroutines.B
    public final kotlin.coroutines.h J() {
        return this.f32543b;
    }

    public final Qa.b a() {
        p031c5.e eVar = Qa.b.f4319b;
        return p031c5.e.y(this, f32540m[0]);
    }

    public final boolean b() {
        BluetoothAdapter bluetoothAdapter = this.f32544d;
        if (bluetoothAdapter != null) {
            return bluetoothAdapter.getProfileConnectionState(1) == 2 || R5.a.C(bluetoothAdapter);
        }
        return false;
    }

    public final void d(Boolean bool, Boolean bool2, Boolean bool3, boolean z10) {
        g gVar;
        p031c5.e.t(a().f4320a, 4, "onPluggedChanged(wired: " + bool + ", usb: " + bool2 + ", wireless: " + bool3 + ')', null);
        boolean z11 = true;
        boolean z12 = this.f32546f || this.f32547g || this.f32548h || f32541n;
        if (bool != null) {
            this.f32546f = bool.booleanValue();
        }
        if (bool2 != null) {
            this.f32547g = bool2.booleanValue();
        }
        if (bool3 != null) {
            this.f32548h = bool3.booleanValue();
        }
        if (!this.f32546f && !this.f32547g && !this.f32548h && !f32541n) {
            z11 = false;
        }
        p031c5.e.t(a().f4320a, 4, "prevConnected: " + z12 + " / currentConnected: " + z11, null);
        if ((z12 != z11 || z10) && (gVar = this.f32545e) != null) {
            gVar.a(z11);
        }
    }

    public final void e(g listener) {
        boolean zB;
        kotlin.jvm.internal.h.g(listener, "listener");
        Context context = this.f32542a;
        Object systemService = context.getSystemService("bluetooth");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        this.f32544d = ((BluetoothManager) systemService).getAdapter();
        this.f32545e = listener;
        Object systemService2 = context.getSystemService("audio");
        kotlin.jvm.internal.h.e(systemService2, "null cannot be cast to non-null type android.media.AudioManager");
        Boolean boolValueOf = Boolean.valueOf(R5.a.E((AudioManager) systemService2));
        Boolean boolValueOf2 = Boolean.valueOf(c(context));
        if (Build.VERSION.SDK_INT >= 31) {
            zB = p000a.a.X(context) && b();
        } else {
            zB = b();
        }
        d(boolValueOf, boolValueOf2, Boolean.valueOf(zB), true);
        context.registerReceiver(this.f32549i, this.c);
    }

    public final void f() {
        BluetoothAdapter bluetoothAdapter;
        if (this.f32545e == null) {
            return;
        }
        this.f32542a.unregisterReceiver(this.f32549i);
        x0 x0Var = this.k;
        if (x0Var != null) {
            x0Var.a(null);
        }
        BluetoothProfile bluetoothProfile = this.j;
        if (bluetoothProfile != null && (bluetoothAdapter = this.f32544d) != null) {
            bluetoothAdapter.closeProfileProxy(1, bluetoothProfile);
        }
        this.f32546f = false;
        this.f32547g = false;
        this.f32548h = false;
        this.f32544d = null;
        this.f32545e = null;
    }
}
