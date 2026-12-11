package com.realsil.sdk.bbpro;

import android.content.Context;
import com.realsil.sdk.bbpro.core.peripheral.PeripheralManager;
import com.realsil.sdk.bbpro.core.peripheral.PeripheralParameters;
import com.realsil.sdk.bbpro.i.b;
import com.realsil.sdk.bbpro.k.c;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class MultiPeripheralConnectionManager {
    public static BeeProParams c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile MultiPeripheralConnectionManager f25215d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f25216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f25217b = new ConcurrentHashMap();

    public MultiPeripheralConnectionManager(Context context) {
        this.f25216a = context;
        c.a(this.f25216a);
        com.realsil.sdk.bbpro.d.c.a(this.f25216a);
        b.a(this.f25216a);
    }

    public static BeeProParams getBeeProParams() {
        if (c == null) {
            c = new BeeProParams();
        }
        return c;
    }

    public static synchronized MultiPeripheralConnectionManager getInstance(Context context) {
        try {
            if (f25215d == null) {
                synchronized (MultiPeripheralConnectionManager.class) {
                    try {
                        if (f25215d == null) {
                            f25215d = new MultiPeripheralConnectionManager(context.getApplicationContext());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f25215d;
    }

    public final synchronized PeripheralConnectionManager a(String str) {
        PeripheralConnectionManager peripheralConnectionManager;
        F6.b.i("addPeripheralConnectionManager:" + str);
        peripheralConnectionManager = new PeripheralConnectionManager(this.f25216a, str);
        peripheralConnectionManager.initialize(getBeeProParams());
        this.f25217b.put(str, peripheralConnectionManager);
        return peripheralConnectionManager;
    }

    public synchronized PeripheralConnectionManager getPeripheralConnectionManager(String str) {
        if (this.f25217b.containsKey(str)) {
            return (PeripheralConnectionManager) this.f25217b.get(str);
        }
        return a(str);
    }

    public boolean initialize(BeeProParams beeProParams) {
        c = beeProParams;
        F6.b.d("initialize MultiPeripheralConnectionManager:" + getBeeProParams().toString());
        PeripheralManager.getInstance().setupPeripheralParameters(new PeripheralParameters.Builder().serverEnabled(beeProParams.isServerEnabled()).listenA2dp(beeProParams.isListenA2dp()).listenHfp(beeProParams.isListenHfp()).connectA2dp(beeProParams.isConnectA2dp()).syncDataWhenConnected(beeProParams.isSyncDataWhenConnected()).bindHfpDisconnection(beeProParams.isBindHfpDisconnection()).uuid(beeProParams.getUuid()).transport(beeProParams.getTransport()).build());
        return true;
    }

    public synchronized void removePeripheralConnectionManager(String str) {
        PeripheralConnectionManager peripheralConnectionManager;
        try {
            F6.b.i("removePeripheralConnectionManager:" + str);
            if (this.f25217b.containsKey(str) && (peripheralConnectionManager = (PeripheralConnectionManager) this.f25217b.get(str)) != null) {
                peripheralConnectionManager.destroy();
            }
            this.f25217b.remove(str);
        } catch (Throwable th) {
            throw th;
        }
    }
}
