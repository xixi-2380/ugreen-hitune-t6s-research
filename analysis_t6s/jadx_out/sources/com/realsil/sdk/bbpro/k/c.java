package com.realsil.sdk.bbpro.k;

import android.content.Context;
import com.realsil.sdk.bbpro.MultiPeripheralConnectionManager;
import com.realsil.sdk.bbpro.vendor.VendorModelClient;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final Object c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static c f25579d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f25580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f25581b;

    public c(Context context) {
        F6.b.i("initialize VendorModelProxy");
        this.f25580a = context;
        this.f25581b = new ConcurrentHashMap();
        VendorModelClient.initialize(context);
    }

    public static void a(Context context) {
        if (f25579d == null) {
            synchronized (c.class) {
                try {
                    if (f25579d == null) {
                        f25579d = new c(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public VendorModelClient b(String str) {
        return this.f25581b.containsKey(str) ? (VendorModelClient) this.f25581b.get(str) : a(str);
    }

    public static c a() {
        synchronized (c) {
            try {
                if (f25579d == null) {
                    F6.b.k("please call VendorModelProxy.initialize(Context) first");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f25579d;
    }

    public VendorModelClient a(String str) {
        VendorModelClient vendorModelClient = new VendorModelClient(this.f25580a, str);
        vendorModelClient.setup(MultiPeripheralConnectionManager.getInstance(this.f25580a).getPeripheralConnectionManager(str));
        this.f25581b.put(str, vendorModelClient);
        return vendorModelClient;
    }
}
