package com.baidu.location.e;

import java.net.URL;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f16842h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16843i = 1;
    public String j = null;
    public Map<String, Object> k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f16844l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f16845m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte[] f16846n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f16847o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f16848p = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f16840g = com.baidu.location.e.a.f16791f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f16838a = "10.0.0.172";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f16839b = 80;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected static int f16841q = 0;

    public static class a implements HostnameVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private URL f16849a;

        public a(URL url) {
            this.f16849a = url;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return this.f16849a.getHost().equals(str);
        }
    }

    public void a(ExecutorService executorService) {
        try {
            executorService.execute(new i(this));
        } catch (Throwable unused) {
            a(false);
        }
    }

    public abstract void a(boolean z10);

    public abstract void b();

    public void b(boolean z10) {
        try {
            new h(this, z10).start();
        } catch (Throwable unused) {
            a(false);
        }
    }

    public void e(String str) {
        try {
            new l(this, str).start();
        } catch (Throwable unused) {
            a(false);
        }
    }

    public void a(ExecutorService executorService, String str) {
        try {
            executorService.execute(new m(this, str));
        } catch (Throwable unused) {
            a(false);
        }
    }

    public void a(ExecutorService executorService, boolean z10, String str) {
        try {
            executorService.execute(new j(this, str, z10));
        } catch (Throwable unused) {
            a(false);
        }
    }

    public void a(boolean z10, String str) {
        try {
            new k(this, str, z10).start();
        } catch (Throwable unused) {
            a(false);
        }
    }
}
