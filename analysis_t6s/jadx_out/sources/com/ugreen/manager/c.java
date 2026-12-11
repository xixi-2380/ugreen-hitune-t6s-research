package com.ugreen.manager;

import D9.d;
import android.content.Context;
import com.quick.qt.analytics.pro.az;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.common.dbmigr.e;
import com.ugreen.common.h;
import com.ugreen.common.l;
import com.ugreen.iot.base.MyApplication;
import com.ugreen.iot.ui.fragment.datamanager.j;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.E;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f29299e = b.f29298a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f29300a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f29301b = "";
    public final MMKV c = h.b(h.f27662b.q(), "cur_info");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E9.a f29302d;

    public final void a(MyApplication context, String countryCode, String language, String str) {
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(countryCode, "countryCode");
        kotlin.jvm.internal.h.g(language, "language");
        if (str != null) {
            this.f29300a = countryCode;
            this.f29301b = language;
            com.ugreen.net.a aVar = com.ugreen.net.a.f29378a;
            String strJ = this.c.j("token", "");
            kotlin.jvm.internal.h.d(strJ);
            LinkedHashMap linkedHashMapP = E.P(new Pair("countryCode", this.f29300a), new Pair(az.f24034N, this.f29301b), new Pair("Authorization", strJ));
            synchronized (aVar) {
                try {
                    if (com.ugreen.net.a.f29379b != null && str.equals(com.ugreen.net.a.c)) {
                        com.ugreen.net.a.f29380d = new ConcurrentHashMap(linkedHashMapP);
                        return;
                    }
                    com.ugreen.net.a.f29380d = new ConcurrentHashMap(linkedHashMapP);
                    OkHttpClient.Builder builder = new OkHttpClient.Builder();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    builder.writeTimeout(120L, timeUnit);
                    builder.readTimeout(60L, timeUnit);
                    builder.addInterceptor(new D9.a(context.getApplicationContext(), new j(17)));
                    Context applicationContext = context.getApplicationContext();
                    kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
                    builder.addInterceptor(new D9.b(applicationContext));
                    builder.addInterceptor(new d(new e(24), com.ugreen.net.a.f29382f, com.ugreen.net.a.f29381e));
                    OkHttpClient okHttpClientBuild = builder.build();
                    try {
                        com.ugreen.net.c cVar = (com.ugreen.net.c) new Retrofit.Builder().baseUrl(str).client(okHttpClientBuild).addConverterFactory(GsonConverterFactory.create()).build().create(com.ugreen.net.c.class);
                        kotlin.jvm.internal.h.g(cVar, "<set-?>");
                        com.ugreen.net.a.f29379b = cVar;
                        com.ugreen.net.a.a(com.ugreen.net.a.f29383g);
                        com.ugreen.net.a.f29383g = okHttpClientBuild;
                        com.ugreen.net.a.c = str;
                    } catch (Exception e10) {
                        com.ugreen.net.a.a(okHttpClientBuild);
                        boolean z10 = l.f27667a;
                        Log.e("ApiClient", "Initialize failed: " + e10.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
