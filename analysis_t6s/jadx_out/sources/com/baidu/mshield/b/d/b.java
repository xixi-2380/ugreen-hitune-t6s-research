package com.baidu.mshield.b.d;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import com.baidu.mshield.ac.F;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<String, SSLSocketFactory> f18373a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f18374b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HttpURLConnection f18375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f18376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f18377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f18378g;
    public byte[] c = new byte[1024];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f18379h = 120000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f18380i = 120000;
    public boolean j = false;
    public boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f18381l = "";

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements X509TrustManager {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public X509TrustManager f18382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public X509TrustManagerExtensions f18383b = null;
        public String c;

        public a(b bVar, X509TrustManager x509TrustManager, String str) {
            this.f18382a = x509TrustManager;
            this.c = str;
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            this.f18382a.checkClientTrusted(x509CertificateArr, str);
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            com.baidu.mshield.b.c.a.b("... checkServerTrusted ...");
            try {
                com.baidu.mshield.b.c.a.b("checkServerTrusted host=" + this.c);
                if (this.f18383b == null) {
                    this.f18383b = new X509TrustManagerExtensions(this.f18382a);
                }
                this.f18383b.checkServerTrusted(x509CertificateArr, str, this.c);
            } catch (Throwable th) {
                com.baidu.mshield.b.c.a.b("... checkServerTrusted .error ...");
                com.baidu.mshield.b.c.a.a(th);
                for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                    if ((cause instanceof CertificateExpiredException) || (cause instanceof CertificateNotYetValidException)) {
                        return;
                    }
                }
                if (th instanceof CertificateException) {
                    com.baidu.mshield.b.c.a.b("  throw e;");
                    throw th;
                }
                com.baidu.mshield.b.c.a.b("  throw new CertificateException();...");
                throw new CertificateException();
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return this.f18382a.getAcceptedIssuers();
        }
    }

    public b(Context context, Handler handler) {
        this.f18374b = context.getApplicationContext();
    }

    public final void a(HttpsURLConnection httpsURLConnection, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.f18381l = str;
            }
            Map<String, SSLSocketFactory> map = f18373a;
            SSLSocketFactory sSLSocketFactory = map.get(this.f18381l);
            if (sSLSocketFactory != null) {
                httpsURLConnection.setHostnameVerifier(org.apache.http.conn.ssl.SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                httpsURLConnection.setSSLSocketFactory(sSLSocketFactory);
                return;
            }
            SSLContext sSLContext = SSLContext.getInstance(SSLSocketFactoryFactory.DEFAULT_PROTOCOL);
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length >= 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    sSLContext.init(null, new TrustManager[]{new a(this, (X509TrustManager) trustManager, this.f18381l)}, new SecureRandom());
                    SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
                    if (TextUtils.isEmpty(this.f18381l)) {
                        httpsURLConnection.setHostnameVerifier(org.apache.http.conn.ssl.SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                    } else {
                        map.put(this.f18381l, socketFactory);
                        httpsURLConnection.setHostnameVerifier(new c(this));
                    }
                    httpsURLConnection.setSSLSocketFactory(socketFactory);
                    return;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
        }
    }

    public final String b() {
        try {
            Method declaredMethod = F.class.getDeclaredMethod("getInstance", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Method declaredMethod2 = F.class.getDeclaredMethod("gzd", Context.class);
            declaredMethod2.setAccessible(true);
            return (String) declaredMethod2.invoke(objInvoke, this.f18374b);
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
            return "";
        }
    }

    public final InputStream c(String str, String str2) throws Throwable {
        if (!com.baidu.mshield.b.a.d.b(this.f18374b)) {
            throw new NetworkErrorException("requestFromServerStream no network");
        }
        HttpURLConnection httpURLConnectionA = a((Map<String, String>) null, str2);
        this.f18375d = httpURLConnectionA;
        if (httpURLConnectionA == null || httpURLConnectionA.getResponseCode() != 200) {
            return null;
        }
        if (str == null) {
            if ("gzip".equalsIgnoreCase(this.f18375d.getContentEncoding())) {
                this.j = true;
            } else {
                this.j = false;
            }
            return this.f18375d.getInputStream();
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(this.f18375d.getOutputStream());
        bufferedOutputStream.write(com.baidu.mshield.b.a.c.a(str.getBytes()));
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
        if ("gzip".equalsIgnoreCase(this.f18375d.getContentEncoding())) {
            this.j = true;
        } else {
            this.j = false;
        }
        return this.f18375d.getInputStream();
    }

    public final void b(String str, String str2) {
        this.f18376e = str;
        this.f18377f = str2;
        try {
            this.f18381l = new URL(str2).getHost();
        } catch (MalformedURLException e10) {
            com.baidu.mshield.b.c.a.a(e10);
        }
    }

    public final byte[] b(InputStream inputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i3 = inputStream.read(this.c);
            if (i3 != -1) {
                byteArrayOutputStream.write(this.c, 0, i3);
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            }
        }
    }

    public final String a(InputStream inputStream) throws Throwable {
        byte[] bArrB;
        if (inputStream == null || (bArrB = b(inputStream)) == null) {
            return null;
        }
        if (this.j) {
            bArrB = com.baidu.mshield.b.a.c.b(bArrB);
        }
        if (bArrB == null) {
            return null;
        }
        return new String(bArrB);
    }

    public String a(String str, String str2) throws Throwable {
        InputStream inputStreamC;
        e.a();
        try {
            try {
                try {
                    b("GET", str);
                    inputStreamC = c(null, str2);
                    if (inputStreamC == null) {
                        if (inputStreamC != null) {
                            try {
                                inputStreamC.close();
                            } catch (Throwable th) {
                                com.baidu.mshield.b.c.a.a(th);
                            }
                        }
                        HttpURLConnection httpURLConnection = this.f18375d;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                            this.f18375d = null;
                        }
                        e.b();
                        return null;
                    }
                    try {
                        String strA = a(inputStreamC);
                        try {
                            inputStreamC.close();
                            HttpURLConnection httpURLConnection2 = this.f18375d;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                                this.f18375d = null;
                            }
                        } catch (Throwable th2) {
                            com.baidu.mshield.b.c.a.a(th2);
                        }
                        e.b();
                        return strA;
                    } catch (Throwable th3) {
                        th = th3;
                        if (inputStreamC != null) {
                            try {
                                inputStreamC.close();
                            } catch (Throwable th4) {
                                com.baidu.mshield.b.c.a.a(th4);
                                throw th;
                            }
                        }
                        HttpURLConnection httpURLConnection3 = this.f18375d;
                        if (httpURLConnection3 != null) {
                            httpURLConnection3.disconnect();
                            this.f18375d = null;
                        }
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    inputStreamC = null;
                }
            } catch (Throwable th6) {
                com.baidu.mshield.b.c.a.a(th6);
                return "";
            }
            com.baidu.mshield.b.c.a.a(th6);
            return "";
        } finally {
            e.b();
        }
    }

    public final HttpURLConnection a(Map<String, String> map, String str) throws Throwable {
        int i3;
        HttpURLConnection httpURLConnection = null;
        String property = null;
        httpURLConnection = null;
        if (this.k) {
            return null;
        }
        if (!TextUtils.isEmpty(this.f18376e) && !TextUtils.isEmpty(this.f18377f)) {
            if (!this.f18376e.equals("POST") && !this.f18376e.equals("GET")) {
                this.f18376e = "POST";
            }
            URL url = new URL(this.f18377f);
            if (com.baidu.mshield.b.a.d.a(this.f18374b)) {
                i3 = 80;
            } else {
                property = System.getProperties().getProperty("http.proxyHost");
                String property2 = System.getProperties().getProperty("http.proxyPort");
                if (TextUtils.isEmpty(property2)) {
                    i3 = -1;
                } else {
                    try {
                        i3 = Integer.parseInt(property2);
                    } catch (Throwable unused) {
                        i3 = -1;
                    }
                }
            }
            if (property != null && i3 > 0) {
                httpURLConnection = (HttpURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, InetSocketAddress.createUnresolved(property, i3)));
            } else {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            }
            if ("https".equals(url.getProtocol())) {
                a((HttpsURLConnection) httpURLConnection, str);
            }
            httpURLConnection.setRequestMethod(this.f18376e);
            httpURLConnection.setDoInput(true);
            if ("POST".equals(this.f18376e)) {
                httpURLConnection.setDoOutput(true);
            }
            this.f18378g = com.baidu.mshield.b.f.e.a(b());
            com.baidu.mshield.b.c.a.a("sdkhttputilcuid====" + this.f18378g);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setConnectTimeout(this.f18379h);
            httpURLConnection.setReadTimeout(this.f18380i);
            httpURLConnection.setRequestProperty("x-device-id", this.f18378g);
            String str2 = com.baidu.mshield.b.a.a.f18367a;
            String strC = com.baidu.mshield.b.a.d.c(this.f18374b);
            if (!TextUtils.isEmpty(str)) {
                httpURLConnection.setRequestProperty("Host", str);
            }
            String strI = androidx.media3.common.d.i("mshield/", str2, "/", strC, "/4.1.4");
            com.baidu.mshield.b.c.a.a("useragent==" + strI);
            httpURLConnection.setRequestProperty("User-Agent", strI);
            httpURLConnection.setRequestProperty(HttpHeaders.Names.PRAGMA, "no-cache");
            httpURLConnection.setRequestProperty("Accept", "*/*");
            httpURLConnection.setRequestProperty("Content-Type", HttpHeaders.Values.APPLICATION_X_WWW_FORM_URLENCODED);
            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
            httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().getLanguage());
            httpURLConnection.setRequestProperty("x-sdk-ver", "mshield/4.1.4");
            httpURLConnection.setRequestProperty("x-plu-ver", "x0/4.1.4");
            httpURLConnection.setRequestProperty("x-app-ver", this.f18374b.getPackageName() + "/" + strC);
            StringBuilder sb2 = new StringBuilder("android/");
            sb2.append(Build.VERSION.RELEASE);
            httpURLConnection.setRequestProperty("x-sys-ver", sb2.toString());
            httpURLConnection.setRequestProperty("x-sys-dev", Build.MANUFACTURER + "/" + Build.MODEL);
            httpURLConnection.setRequestProperty("x-api-ver", String.valueOf(Build.VERSION.SDK_INT));
            if (map != null) {
                for (String str3 : map.keySet()) {
                    httpURLConnection.setRequestProperty(str3, map.get(str3));
                }
            }
        }
        return httpURLConnection;
    }

    public String a(String str) throws Throwable {
        return a(str, "");
    }

    public String a(String str, byte[] bArr) throws Throwable {
        return a(str, "", bArr);
    }

    public String a(String str, String str2, byte[] bArr) throws Throwable {
        InputStream inputStreamA;
        e.a();
        try {
            b("POST", str);
            try {
                inputStreamA = a(bArr, str2);
                if (inputStreamA == null) {
                    if (inputStreamA != null) {
                        inputStreamA.close();
                    }
                    HttpURLConnection httpURLConnection = this.f18375d;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                        this.f18375d = null;
                    }
                    e.b();
                    return null;
                }
                try {
                    String strA = a(inputStreamA);
                    inputStreamA.close();
                    HttpURLConnection httpURLConnection2 = this.f18375d;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                        this.f18375d = null;
                    }
                    e.b();
                    return strA;
                } catch (Throwable th) {
                    th = th;
                    if (inputStreamA != null) {
                        inputStreamA.close();
                    }
                    HttpURLConnection httpURLConnection3 = this.f18375d;
                    if (httpURLConnection3 != null) {
                        httpURLConnection3.disconnect();
                        this.f18375d = null;
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStreamA = null;
            }
        } catch (Throwable th3) {
            e.b();
            throw th3;
        }
    }

    public final InputStream a(byte[] bArr, String str) throws Throwable {
        if (com.baidu.mshield.b.a.d.b(this.f18374b)) {
            HttpURLConnection httpURLConnectionA = a((Map<String, String>) null, str);
            this.f18375d = httpURLConnectionA;
            if (httpURLConnectionA == null) {
                return null;
            }
            if (bArr == null) {
                if ("gzip".equalsIgnoreCase(httpURLConnectionA.getContentEncoding())) {
                    this.j = true;
                } else {
                    this.j = false;
                }
                return this.f18375d.getInputStream();
            }
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(this.f18375d.getOutputStream());
            bufferedOutputStream.write(bArr);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            int responseCode = this.f18375d.getResponseCode();
            try {
                com.baidu.mshield.b.c.a.b("httpcode:" + responseCode);
                com.baidu.mshield.b.c.a.b("httpcontent:" + this.f18375d.getContent());
                com.baidu.mshield.b.c.a.b("httpresponse:" + this.f18375d.getResponseMessage());
            } catch (Throwable th) {
                com.baidu.mshield.b.c.a.a(th);
            }
            if ("gzip".equalsIgnoreCase(this.f18375d.getContentEncoding())) {
                this.j = true;
            } else {
                this.j = false;
            }
            if (responseCode == 200) {
                return this.f18375d.getInputStream();
            }
            throw new d(responseCode);
        }
        throw new NetworkErrorException("requestFromServerStreamByte no network");
    }

    public String a() {
        return this.f18378g;
    }
}
