package com.reactnativecommunity.netinfo;

import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Handler;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.module.annotations.ReactModule;
import p159m6.a;
import p159m6.b;
import p159m6.c;
import p159m6.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@ReactModule(name = NetInfoModule.NAME)
public class NetInfoModule extends ReactContextBaseJavaModule {
    public static final String NAME = "RNCNetInfo";
    private final b mAmazonConnectivityChecker;
    private final c mConnectivityReceiver;
    private int numberOfListeners;

    public NetInfoModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.numberOfListeners = 0;
        this.mConnectivityReceiver = new d(reactApplicationContext);
        this.mAmazonConnectivityChecker = new b(reactApplicationContext, this);
    }

    @ReactMethod
    public void addListener(String str) {
        this.numberOfListeners++;
        this.mConnectivityReceiver.f35879e = true;
    }

    @ReactMethod
    public void getCurrentState(String str, Promise promise) {
        promise.resolve(this.mConnectivityReceiver.a(str));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        d dVar = (d) this.mConnectivityReceiver;
        ConnectivityManager connectivityManager = dVar.f35876a;
        try {
            dVar.k = connectivityManager.getActiveNetwork();
            dVar.d(0);
            connectivityManager.registerDefaultNetworkCallback(dVar.j);
        } catch (SecurityException unused) {
        }
        b bVar = this.mAmazonConnectivityChecker;
        bVar.getClass();
        if (b.a()) {
            a aVar = bVar.f35871a;
            if (!aVar.f35869a) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.amazon.tv.networkmonitor.INTERNET_DOWN");
                intentFilter.addAction("com.amazon.tv.networkmonitor.INTERNET_UP");
                A6.a.c(bVar.f35872b, aVar, intentFilter);
                aVar.f35869a = true;
            }
            if (bVar.f35875f) {
                return;
            }
            Handler handler = new Handler();
            bVar.f35874e = handler;
            bVar.f35875f = true;
            handler.post(bVar.f35873d);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        b bVar = this.mAmazonConnectivityChecker;
        bVar.getClass();
        if (b.a()) {
            if (bVar.f35875f) {
                bVar.f35875f = false;
                bVar.f35874e.removeCallbacksAndMessages(null);
                bVar.f35874e = null;
            }
            a aVar = bVar.f35871a;
            if (aVar.f35869a) {
                bVar.f35872b.unregisterReceiver(aVar);
                aVar.f35869a = false;
            }
        }
        d dVar = (d) this.mConnectivityReceiver;
        dVar.getClass();
        try {
            dVar.f35876a.unregisterNetworkCallback(dVar.j);
        } catch (IllegalArgumentException | SecurityException unused) {
        }
        this.mConnectivityReceiver.f35879e = false;
    }

    public void onAmazonFireDeviceConnectivityChanged(boolean z10) {
        c cVar = this.mConnectivityReceiver;
        cVar.f35883i = Boolean.valueOf(z10);
        cVar.c(cVar.f35880f, cVar.f35881g, cVar.f35882h);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public void onCatalystInstanceDestroy() {
        invalidate();
    }

    @ReactMethod
    public void removeListeners(Integer num) {
        int iIntValue = this.numberOfListeners - num.intValue();
        this.numberOfListeners = iIntValue;
        if (iIntValue == 0) {
            this.mConnectivityReceiver.f35879e = false;
        }
    }
}
