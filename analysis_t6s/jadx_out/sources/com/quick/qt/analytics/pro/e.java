package com.quick.qt.analytics.pro;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import com.quick.qt.commonsdk.sm.CryptoProvider;
import com.quick.qt.commonsdk.statistics.common.HelperUtils;
import com.quick.qt.commonsdk.statistics.common.MLog;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24268a = "HttpClient";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24269b;
    private a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, String> f24270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f24271e;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum a {
        POST,
        GET
    }

    public e(String str, a aVar, Map<String, String> map, f fVar) {
        this.f24269b = str;
        this.c = aVar;
        this.f24270d = map;
        this.f24271e = fVar;
    }

    private static void a(JSONObject jSONObject, Map<String, String> map) {
        if (map == null || jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.optString(next));
        }
    }

    /* JADX WARN: Code duplicated, block: B:149:0x027b  */
    /* JADX WARN: Code duplicated, block: B:196:0x03c0 A[Catch: all -> 0x03e4, TRY_LEAVE, TryCatch #3 {all -> 0x03e4, blocks: (B:194:0x03bc, B:196:0x03c0, B:202:0x03ed, B:204:0x03f1), top: B:217:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:201:0x03e9 A[PHI: r10
  0x03e9: PHI (r10v7 ??) = (r10v6 ??), (r10v8 ??) binds: [B:200:0x03e7, B:205:0x0414] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:204:0x03f1 A[Catch: all -> 0x03e4, TRY_LEAVE, TryCatch #3 {all -> 0x03e4, blocks: (B:194:0x03bc, B:196:0x03c0, B:202:0x03ed, B:204:0x03f1), top: B:217:0x000f }] */
    /* JADX WARN: Instruction removed from duplicated block: B:196:0x03c0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:204:0x03f1, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x03e5: MOVE (r12 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:199:0x03e5 */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.net.HttpURLConnection, java.net.URLConnection, javax.net.ssl.HttpsURLConnection] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r12v34, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r6v34, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    public String a(int i3, String str) {
        ?? r12;
        ?? r10;
        HttpURLConnection httpURLConnection;
        int i10;
        CryptoProvider cryptoProvider;
        ?? r5;
        ?? r13;
        String string = UUID.randomUUID().toString();
        try {
            try {
                try {
                    r10 = (HttpsURLConnection) new URL(this.f24269b).openConnection();
                    try {
                        try {
                            r10.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                            SSLContext sSLContext = SSLContext.getInstance(SSLSocketFactoryFactory.DEFAULT_PROTOCOL);
                            sSLContext.init(null, null, new SecureRandom());
                            r10.setSSLSocketFactory(sSLContext.getSocketFactory());
                            Map<String, String> map = this.f24270d;
                            if (map != null) {
                                try {
                                    if (!map.isEmpty()) {
                                        for (String str2 : this.f24270d.keySet()) {
                                            if (!TextUtils.isEmpty(str2)) {
                                                r10.setRequestProperty(str2, this.f24270d.get(str2));
                                            }
                                        }
                                    }
                                } catch (SocketTimeoutException e10) {
                                    e = e10;
                                    if (this.f24271e != null) {
                                        this.f24271e.onRequestFailed(new Throwable(d.Timeout.a() + e.getMessage()));
                                    }
                                    if (r10 != 0) {
                                        r10.disconnect();
                                    }
                                    return null;
                                } catch (UnknownHostException e11) {
                                    e = e11;
                                    if (this.f24271e != null) {
                                        this.f24271e.onRequestFailed(new Throwable(d.UnKnownHostException.a() + e.getMessage()));
                                    }
                                    if (r10 != 0) {
                                        r10.disconnect();
                                    }
                                    return null;
                                }
                            }
                            r10.setConnectTimeout(i3);
                            r10.setReadTimeout(i3);
                            r12 = "1";
                            if (this.c == a.POST) {
                                r10.setRequestMethod("POST");
                                r10.setDoOutput(true);
                                r10.setDoInput(true);
                                r10.setDefaultUseCaches(false);
                                i10 = 1;
                                be.a(UMConfigure.sAppkey, string, System.currentTimeMillis(), this.f24269b, 1, (HttpsURLConnection) r10, str);
                                if (!TextUtils.isEmpty(str)) {
                                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(r10.getOutputStream());
                                    outputStreamWriter.write(str);
                                    outputStreamWriter.flush();
                                    outputStreamWriter.close();
                                }
                                r10.connect();
                                cryptoProvider = null;
                                r5 = r10;
                            } else {
                                i10 = 1;
                                r10.setRequestMethod("GET");
                                cryptoProvider = UMConfigure.getCryptoProvider(UMGlobalContext.getAppContext());
                                be.a(UMConfigure.sAppkey, string, System.currentTimeMillis(), this.f24269b, 0, (HttpsURLConnection) r10, str);
                                r5 = r10;
                                if (cryptoProvider != null) {
                                    try {
                                        HashMap map2 = new HashMap();
                                        cryptoProvider.encode(map2, null);
                                        if (map2.size() > 0) {
                                            r5.setRequestProperty("dc-args", Base64.encodeToString(new JSONObject(map2).toString().getBytes(), 0).trim());
                                        }
                                        r5.setRequestProperty("dc", "1");
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            try {
                                try {
                                    f fVar = this.f24271e;
                                    if (fVar != null) {
                                        try {
                                            fVar.onStartRequest();
                                        } catch (SocketTimeoutException e12) {
                                            e = e12;
                                            r10 = r5;
                                            if (this.f24271e != null) {
                                                this.f24271e.onRequestFailed(new Throwable(d.Timeout.a() + e.getMessage()));
                                            }
                                            if (r10 != 0) {
                                                r10.disconnect();
                                            }
                                        } catch (UnknownHostException e13) {
                                            e = e13;
                                            r10 = r5;
                                            if (this.f24271e != null) {
                                                this.f24271e.onRequestFailed(new Throwable(d.UnKnownHostException.a() + e.getMessage()));
                                            }
                                            if (r10 != 0) {
                                                r10.disconnect();
                                            }
                                        }
                                    }
                                    int responseCode = r5.getResponseCode();
                                    if (responseCode == 419) {
                                        String headerField = r5.getHeaderField("dc-error");
                                        if (TextUtils.isEmpty(headerField)) {
                                            MLog.e("recv server error code 419. ");
                                        } else {
                                            MLog.e("recv server error code 419, dc-error: " + headerField);
                                        }
                                    }
                                    try {
                                        if (responseCode == g.OK.a()) {
                                            InputStream inputStream = r5.getInputStream();
                                            byte[] streamToByteArray = HelperUtils.readStreamToByteArray(inputStream);
                                            String str3 = "";
                                            try {
                                                try {
                                                    if (cryptoProvider == null) {
                                                        if (streamToByteArray != null && streamToByteArray.length > i10) {
                                                            str3 = new String(streamToByteArray);
                                                        }
                                                        String str4 = str3;
                                                        f fVar2 = this.f24271e;
                                                        if (fVar2 != null) {
                                                            fVar2.onRequestSuccess(str4);
                                                        }
                                                        ?? r8 = r5;
                                                        try {
                                                            try {
                                                                try {
                                                                    be.a(UMConfigure.sAppkey, string, System.currentTimeMillis(), r8.getHeaderFields(), responseCode, str4, (byte[]) null);
                                                                    HelperUtils.safeClose(inputStream);
                                                                    r8.disconnect();
                                                                    return str4;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    HelperUtils.safeClose(inputStream);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                        }
                                                    } else {
                                                        if (streamToByteArray == null || streamToByteArray.length <= i10) {
                                                            r12 = r5;
                                                        } else {
                                                            String headerField2 = r5.getHeaderField("dc");
                                                            if (TextUtils.isEmpty(headerField2) || !"1".equals(headerField2)) {
                                                                r12 = r5;
                                                            } else {
                                                                String headerField3 = r5.getHeaderField("dc-args");
                                                                try {
                                                                    HashMap map3 = new HashMap();
                                                                    r13 = r12;
                                                                    if (!TextUtils.isEmpty(headerField3)) {
                                                                        r13 = 0;
                                                                        a(new JSONObject(new String(Base64.decode(headerField3, 0))), map3);
                                                                    }
                                                                    byte[] bArrDecode = cryptoProvider.decode(map3, streamToByteArray);
                                                                    try {
                                                                        if (bArrDecode != null && bArrDecode.length > i10) {
                                                                            String str5 = new String(bArrDecode);
                                                                            f fVar3 = this.f24271e;
                                                                            if (fVar3 != null) {
                                                                                fVar3.onRequestSuccess(str5);
                                                                            }
                                                                            ?? r14 = r5;
                                                                            be.a(UMConfigure.sAppkey, string, System.currentTimeMillis(), r14.getHeaderFields(), responseCode, str5, (byte[]) null);
                                                                            HelperUtils.safeClose(inputStream);
                                                                            r14.disconnect();
                                                                            return str5;
                                                                        }
                                                                        ?? r15 = r5;
                                                                        MLog.e("customProvider.decode() return null.");
                                                                        f fVar4 = this.f24271e;
                                                                        if (fVar4 != null) {
                                                                            fVar4.onRequestSuccess("");
                                                                        }
                                                                        be.a(UMConfigure.sAppkey, string, System.currentTimeMillis(), r15.getHeaderFields(), responseCode, r15.getResponseMessage(), (byte[]) null);
                                                                        HelperUtils.safeClose(inputStream);
                                                                        r15.disconnect();
                                                                        return null;
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                    }
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    r13 = r5;
                                                                }
                                                                MLog.e("Exception" + th.getMessage());
                                                                r12 = r13;
                                                            }
                                                        }
                                                        HelperUtils.safeClose(inputStream);
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                            }
                                        } else {
                                            r12 = r5;
                                            Log.i(f24268a, "Responseonse msg: " + r12.getResponseMessage());
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> Response code: " + r12.getResponseCode());
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> Response msg: " + r12.getResponseMessage());
                                            if (this.f24271e != null) {
                                                this.f24271e.onRequestFailed(new Throwable(d.HttpError.a() + "Http Response Code:" + r12.getResponseCode()));
                                            }
                                        }
                                    } catch (MalformedURLException e14) {
                                        e = e14;
                                        be.a(UMConfigure.sAppkey, string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, e.getMessage(), (byte[]) null);
                                        if (r12 != 0) {
                                        }
                                        return null;
                                    } catch (SocketTimeoutException e15) {
                                        e = e15;
                                        r10 = r12;
                                        if (this.f24271e != null) {
                                            this.f24271e.onRequestFailed(new Throwable(d.Timeout.a() + e.getMessage()));
                                        }
                                        if (r10 != 0) {
                                            r10.disconnect();
                                        }
                                        return null;
                                    } catch (UnknownHostException e16) {
                                        e = e16;
                                        r10 = r12;
                                        if (this.f24271e != null) {
                                            this.f24271e.onRequestFailed(new Throwable(d.UnKnownHostException.a() + e.getMessage()));
                                        }
                                        if (r10 != 0) {
                                            r10.disconnect();
                                        }
                                        return null;
                                    } catch (SSLHandshakeException e17) {
                                        e = e17;
                                        if (this.f24271e != null) {
                                            Throwable th8 = new Throwable(d.SSLException.a() + e.getMessage());
                                            be.a(UMConfigure.sAppkey, string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, e.getMessage(), (byte[]) null);
                                            this.f24271e.onRequestFailed(th8);
                                        }
                                        if (r12 != 0) {
                                        }
                                        return null;
                                    } catch (IOException e18) {
                                        e = e18;
                                        if (this.f24271e != null) {
                                            Throwable th9 = new Throwable(d.IOException.a() + e.getMessage());
                                            be.a(UMConfigure.sAppkey, string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, e.getMessage(), (byte[]) null);
                                            this.f24271e.onRequestFailed(th9);
                                        }
                                        if (r12 != 0) {
                                        }
                                        return null;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        if (this.f24271e != null) {
                                            be.a(UMConfigure.sAppkey, string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, th.getMessage(), (byte[]) null);
                                            this.f24271e.onRequestFailed(th);
                                        }
                                        if (r12 != 0) {
                                        }
                                        return null;
                                    }
                                } catch (SocketTimeoutException e19) {
                                    e = e19;
                                    r12 = r5;
                                } catch (UnknownHostException e20) {
                                    e = e20;
                                    r12 = r5;
                                }
                            } catch (MalformedURLException e21) {
                                e = e21;
                                r12 = r5;
                            } catch (SSLHandshakeException e22) {
                                e = e22;
                                r12 = r5;
                            } catch (IOException e23) {
                                e = e23;
                                r12 = r5;
                            } catch (Throwable th11) {
                                th = th11;
                                r12 = r5;
                            }
                        } catch (SocketTimeoutException e24) {
                            e = e24;
                        } catch (UnknownHostException e25) {
                            e = e25;
                        }
                    } catch (MalformedURLException e26) {
                        e = e26;
                        r12 = r10;
                    } catch (SSLHandshakeException e27) {
                        e = e27;
                        r12 = r10;
                    } catch (IOException e28) {
                        e = e28;
                        r12 = r10;
                    } catch (Throwable th12) {
                        th = th12;
                        r12 = r10;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (MalformedURLException e29) {
                e = e29;
                r12 = 0;
            } catch (SocketTimeoutException e30) {
                e = e30;
                r10 = 0;
            } catch (UnknownHostException e31) {
                e = e31;
                r10 = 0;
            } catch (SSLHandshakeException e32) {
                e = e32;
                r12 = 0;
            } catch (IOException e33) {
                e = e33;
                r12 = 0;
            } catch (Throwable th14) {
                th = th14;
                r12 = 0;
            }
            r12.disconnect();
            return null;
        } catch (Throwable th15) {
            th = th15;
        }
    }
}
