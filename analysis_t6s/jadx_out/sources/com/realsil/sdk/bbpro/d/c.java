package com.realsil.sdk.bbpro.d;

import android.content.Context;
import com.realsil.sdk.bbpro.MultiPeripheralConnectionManager;
import com.realsil.sdk.bbpro.equalizer.EqModelClient;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final Object c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static c f25417d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f25418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f25419b;

    public c(Context context) {
        F6.b.i("initialize EqModelProxy");
        this.f25418a = context;
        this.f25419b = new ConcurrentHashMap();
        EqModelClient.initialize(context);
    }

    public static void a(Context context) {
        if (f25417d == null) {
            synchronized (c.class) {
                try {
                    if (f25417d == null) {
                        f25417d = new c(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public EqModelClient b(String str) {
        return this.f25419b.containsKey(str) ? (EqModelClient) this.f25419b.get(str) : a(str);
    }

    public static c a() {
        synchronized (c) {
            try {
                if (f25417d == null) {
                    F6.b.k("please call EqModelProxy.initialize(Context) first");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f25417d;
    }

    public EqModelClient a(String str) {
        EqModelClient eqModelClient = new EqModelClient(this.f25418a, str);
        eqModelClient.setup(MultiPeripheralConnectionManager.getInstance(this.f25418a).getPeripheralConnectionManager(str));
        this.f25419b.put(str, eqModelClient);
        return eqModelClient;
    }
}
