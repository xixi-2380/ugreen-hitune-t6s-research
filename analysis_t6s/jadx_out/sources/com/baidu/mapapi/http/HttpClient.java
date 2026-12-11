package com.baidu.mapapi.http;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.JNIInitializer;
import com.baidu.mapapi.common.Logger;
import com.baidu.mapsdkplatform.comapi.util.i;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class HttpClient {
    public static boolean isHttpsEnable = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    HttpURLConnection f17287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17288b = null;
    private String c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f17291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ProtoResultCallback f17292g;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum HttpStateError {
        NO_ERROR,
        NETWORK_ERROR,
        INNER_ERROR,
        REQUEST_ERROR,
        SERVER_ERROR
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static abstract class ProtoResultCallback {
        public abstract void onFailed(HttpStateError httpStateError);

        public abstract void onSuccess(String str);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    public HttpClient(String str, ProtoResultCallback protoResultCallback) {
        this.f17291f = str;
        this.f17292g = protoResultCallback;
    }

    private HttpURLConnection a() {
        HttpURLConnection httpURLConnection;
        try {
            URL url = new URL(this.f17288b);
            if (isHttpsEnable) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                httpsURLConnection.setHostnameVerifier(new a());
                httpURLConnection = httpsURLConnection;
            } else {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            }
            httpURLConnection.setRequestMethod(this.f17291f);
            httpURLConnection.setDoOutput(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setConnectTimeout(this.f17289d);
            httpURLConnection.setReadTimeout(this.f17290e);
            return httpURLConnection;
        } catch (Exception e10) {
            Log.e("HttpClient", "url connect failed");
            if (Logger.debugEnable()) {
                e10.printStackTrace();
                return null;
            }
            Logger.logW("HttpClient", e10.getMessage());
            return null;
        }
    }

    public static String getAuthToken() {
        return i.c;
    }

    public static String getPhoneInfo() {
        return i.e();
    }

    public boolean checkNetwork() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) JNIInitializer.getCachedContext().getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                return networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isAvailable();
        } catch (Exception e10) {
            if (Logger.debugEnable()) {
                e10.printStackTrace();
            } else {
                Logger.logW("HttpClient", e10.getMessage());
            }
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public void request(String str) throws Throwable {
        ?? r3;
        Throwable th;
        ?? r5;
        BufferedReader bufferedReader;
        Exception e10;
        ?? r8;
        HttpStateError httpStateError;
        String str2 = "Get response from server failed, http response code=";
        String str3 = "responseCode is: ";
        this.f17288b = str;
        if (!checkNetwork()) {
            this.f17292g.onFailed(HttpStateError.NETWORK_ERROR);
            return;
        }
        HttpURLConnection httpURLConnectionA = a();
        this.f17287a = httpURLConnectionA;
        if (httpURLConnectionA == null) {
            Log.e("HttpClient", "url connection failed");
            this.f17292g.onFailed(HttpStateError.INNER_ERROR);
            return;
        }
        if (TextUtils.isEmpty(this.f17288b)) {
            this.f17292g.onFailed(HttpStateError.REQUEST_ERROR);
            return;
        }
        try {
            this.f17287a.connect();
            try {
                try {
                    int responseCode = this.f17287a.getResponseCode();
                    try {
                        if (200 != responseCode) {
                            Log.e("HttpClient", "responseCode is: " + responseCode);
                            if (responseCode >= 500) {
                                httpStateError = HttpStateError.SERVER_ERROR;
                            } else {
                                httpStateError = responseCode >= 400 ? HttpStateError.REQUEST_ERROR : HttpStateError.INNER_ERROR;
                            }
                            if (Logger.debugEnable()) {
                                Logger.logW("HttpClient", this.f17287a.getErrorStream().toString());
                            } else {
                                Logger.logW("HttpClient", "Get response from server failed, http response code=" + responseCode + ", error=" + httpStateError);
                            }
                            this.f17292g.onFailed(httpStateError);
                            HttpURLConnection httpURLConnection = this.f17287a;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                                return;
                            }
                            return;
                        }
                        InputStream inputStream = this.f17287a.getInputStream();
                        bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
                        try {
                            StringBuffer stringBuffer = new StringBuffer();
                            while (true) {
                                int i3 = bufferedReader.read();
                                if (i3 == -1) {
                                    break;
                                } else {
                                    stringBuffer.append((char) i3);
                                }
                            }
                            this.c = stringBuffer.toString();
                            if (inputStream != null) {
                                bufferedReader.close();
                                inputStream.close();
                            }
                            HttpURLConnection httpURLConnection2 = this.f17287a;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            this.f17292g.onSuccess(this.c);
                        } catch (Exception e11) {
                            e10 = e11;
                            r8 = inputStream;
                            if (Logger.debugEnable()) {
                                e10.printStackTrace();
                            } else {
                                Logger.logW("HttpClient", e10.getMessage());
                            }
                            Log.e("HttpClient", "Catch exception. INNER_ERROR", e10);
                            this.f17292g.onFailed(HttpStateError.INNER_ERROR);
                            if (r8 != 0 && bufferedReader != null) {
                                bufferedReader.close();
                                r8.close();
                            }
                            HttpURLConnection httpURLConnection3 = this.f17287a;
                            if (httpURLConnection3 != null) {
                                httpURLConnection3.disconnect();
                            }
                        }
                    } catch (Exception e12) {
                        bufferedReader = null;
                        e10 = e12;
                        r8 = str2;
                    } catch (Throwable th2) {
                        r3 = 0;
                        th = th2;
                        r5 = str2;
                        if (r5 != 0 && r3 != 0) {
                            r3.close();
                            r5.close();
                        }
                        HttpURLConnection httpURLConnection4 = this.f17287a;
                        if (httpURLConnection4 != null) {
                            httpURLConnection4.disconnect();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r5 = str2;
                    r3 = str3;
                }
            } catch (Exception e13) {
                bufferedReader = null;
                e10 = e13;
                r8 = 0;
            } catch (Throwable th4) {
                r3 = 0;
                th = th4;
                r5 = 0;
            }
        } catch (Exception e14) {
            if (Logger.debugEnable()) {
                e14.printStackTrace();
            } else {
                Logger.logW("HttpClient", e14.getMessage());
            }
            Log.e("HttpClient", "Catch connection exception, INNER_ERROR", e14);
            this.f17292g.onFailed(HttpStateError.INNER_ERROR);
        }
    }

    public void setMaxTimeOut(int i3) {
        this.f17289d = i3;
    }

    public void setReadTimeOut(int i3) {
        this.f17290e = i3;
    }
}
