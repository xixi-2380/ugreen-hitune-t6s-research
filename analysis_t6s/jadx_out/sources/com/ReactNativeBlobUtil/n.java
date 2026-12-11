package com.ReactNativeBlobUtil;

import android.util.SparseArray;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.network.CookieJarContainer;
import com.facebook.react.modules.network.ForwardingCookieHandler;
import com.facebook.react.modules.network.OkHttpClientProvider;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.JavaNetCookieJar;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ReactApplicationContext f14523b;
    public static final ThreadPoolExecutor c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadPoolExecutor f14524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f14525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SparseArray f14526f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OkHttpClient f14527a;

    static {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c = new ThreadPoolExecutor(5, 10, 5000L, timeUnit, linkedBlockingQueue);
        new LinkedBlockingQueue();
        f14524d = new ThreadPoolExecutor(2, 10, 5000L, timeUnit, linkedBlockingQueue);
        f14525e = false;
        f14526f = new SparseArray();
    }

    public n(ReactApplicationContext reactApplicationContext) {
        OkHttpClient okHttpClient = OkHttpClientProvider.getOkHttpClient();
        this.f14527a = okHttpClient;
        ((CookieJarContainer) okHttpClient.cookieJar()).setCookieJar(new JavaNetCookieJar(new ForwardingCookieHandler(reactApplicationContext)));
        f14523b = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(new j());
    }
}
