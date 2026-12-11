package com.quick.qt.commonsdk.stateless;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.be;
import com.quick.qt.analytics.pro.g;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMEnvelopeBuild;
import com.quick.qt.commonsdk.internal.crash.UMCrashManager;
import com.quick.qt.commonsdk.statistics.SdkVersion;
import com.quick.qt.commonsdk.statistics.common.DataHelper;
import com.quick.qt.commonsdk.statistics.common.DeviceConfig;
import com.quick.qt.commonsdk.statistics.common.MLog;
import com.quick.qt.commonsdk.statistics.common.ULog;
import com.quick.qt.commonsdk.utils.UMUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24839a = "10.0.0.172";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24840b = 80;
    private Context c;

    public c(Context context) {
        this.c = context;
    }

    private void a() {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(this.c, "sl_domain_p", "");
        if (TextUtils.isEmpty(strImprintProperty)) {
            return;
        }
        a.f24827i = DataHelper.assembleStatelessURL(strImprintProperty);
    }

    private void b() {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(this.c, "sl_domain_p", "");
        String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(this.c, "oversea_sl_domain_p", "");
        if (!TextUtils.isEmpty(strImprintProperty)) {
            a.f24826h = DataHelper.assembleStatelessURL(strImprintProperty);
        }
        if (!TextUtils.isEmpty(strImprintProperty2)) {
            a.k = DataHelper.assembleStatelessURL(strImprintProperty2);
        }
        a.f24827i = a.k;
        if (TextUtils.isEmpty(com.quick.qt.commonsdk.statistics.b.f24847b)) {
            return;
        }
        if (com.quick.qt.commonsdk.statistics.b.f24847b.startsWith("460") || com.quick.qt.commonsdk.statistics.b.f24847b.startsWith("461")) {
            a.f24827i = a.f24826h;
        }
    }

    private boolean c() {
        NetworkInfo activeNetworkInfo;
        String extraInfo;
        Context context = this.c;
        if (context == null || context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.c.getPackageName()) != 0) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.c.getSystemService("connectivity");
            return (!DeviceConfig.checkPermission(this.c, "android.permission.ACCESS_NETWORK_STATE") || connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() == 1 || (extraInfo = activeNetworkInfo.getExtraInfo()) == null || (!extraInfo.equals("cmwap") && !extraInfo.equals("3gwap") && !extraInfo.equals("uniwap"))) ? false : true;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.c, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01b1 A[Catch: IOException -> 0x01b8, TRY_ENTER, TryCatch #3 {IOException -> 0x01b8, blocks: (B:61:0x01b1, B:62:0x01b5, B:70:0x01e0), top: B:91:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01e0 A[Catch: IOException -> 0x01b8, TRY_ENTER, TRY_LEAVE, TryCatch #3 {IOException -> 0x01b8, blocks: (B:61:0x01b1, B:62:0x01b5, B:70:0x01e0), top: B:91:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x01db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public boolean a(byte[] bArr, String str, String str2, String str3) {
        HttpsURLConnection httpsURLConnection;
        InputStream inputStream;
        HttpsURLConnection httpsURLConnection2;
        boolean z10;
        ?? outputStream = az.aP;
        String string = UUID.randomUUID().toString();
        if (bArr != null && str != null) {
            if (SdkVersion.SDK_TYPE == 0) {
                a();
            } else {
                a.f24826h = a.k;
                b();
            }
            String str4 = a.f24827i;
            if (!TextUtils.isEmpty(str2)) {
                str4 = str2;
            }
            try {
                try {
                    try {
                        if (c()) {
                            httpsURLConnection2 = (HttpsURLConnection) new URL(str4 + File.separator + str).openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.f24839a, this.f24840b)));
                        } else {
                            httpsURLConnection2 = (HttpsURLConnection) new URL(str4 + File.separator + str).openConnection();
                        }
                        httpsURLConnection = httpsURLConnection2;
                        try {
                            httpsURLConnection.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                            SSLContext sSLContext = SSLContext.getInstance(SSLSocketFactoryFactory.DEFAULT_PROTOCOL);
                            sSLContext.init(null, null, new SecureRandom());
                            httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                            httpsURLConnection.setRequestProperty("X-Umeng-UTC", String.valueOf(System.currentTimeMillis()));
                            httpsURLConnection.setRequestProperty("Msg-Type", "envelope/json");
                            httpsURLConnection.setRequestProperty("Content-Type", az.aP + str3);
                            if (UMConfigure.needForward()) {
                                httpsURLConnection.setRequestProperty("need-forward", "1");
                            }
                            httpsURLConnection.setConnectTimeout(30000);
                            httpsURLConnection.setReadTimeout(30000);
                            httpsURLConnection.setRequestMethod("POST");
                            httpsURLConnection.setDoOutput(true);
                            httpsURLConnection.setDoInput(true);
                            httpsURLConnection.setUseCaches(false);
                            try {
                                be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), str2, 1, httpsURLConnection, bArr);
                                outputStream = httpsURLConnection.getOutputStream();
                                try {
                                    outputStream.write(bArr);
                                    outputStream.flush();
                                    httpsURLConnection.connect();
                                    int responseCode = httpsURLConnection.getResponseCode();
                                    str4 = null;
                                    try {
                                        be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), httpsURLConnection.getHeaderFields(), responseCode, httpsURLConnection.getResponseMessage(), (byte[]) null);
                                        if (responseCode == g.OK.a()) {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> send stateless message success : " + a.f24827i + "/" + str);
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        try {
                                            outputStream.close();
                                        } catch (Exception unused) {
                                        }
                                        try {
                                            httpsURLConnection.getInputStream().close();
                                        } catch (IOException unused2) {
                                        }
                                        httpsURLConnection.disconnect();
                                        return z10;
                                    } catch (SSLHandshakeException e10) {
                                        e = e10;
                                        MLog.e("SSLHandshakeException, Failed to send message.", e);
                                        be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, e.getMessage(), (byte[]) null);
                                        if (outputStream != 0) {
                                            try {
                                                outputStream.close();
                                            } catch (Exception unused3) {
                                            }
                                        }
                                        if (httpsURLConnection != null) {
                                            inputStream = httpsURLConnection.getInputStream();
                                            outputStream = outputStream;
                                            inputStream.close();
                                            httpsURLConnection.disconnect();
                                        }
                                        return str4;
                                    } catch (Throwable th) {
                                        th = th;
                                        MLog.e("Exception,Failed to send message.", th);
                                        be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, th.getMessage(), (byte[]) null);
                                        if (outputStream != 0) {
                                            try {
                                                outputStream.close();
                                            } catch (Exception unused4) {
                                            }
                                        }
                                        if (httpsURLConnection != null) {
                                            inputStream = httpsURLConnection.getInputStream();
                                            outputStream = outputStream;
                                            inputStream.close();
                                            httpsURLConnection.disconnect();
                                        }
                                        return str4;
                                    }
                                } catch (SSLHandshakeException e11) {
                                    e = e11;
                                    str4 = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    str4 = null;
                                }
                            } catch (SSLHandshakeException e12) {
                                e = e12;
                                string = string;
                                str4 = null;
                                outputStream = 0;
                                MLog.e("SSLHandshakeException, Failed to send message.", e);
                                be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, e.getMessage(), (byte[]) null);
                                if (outputStream != 0) {
                                    outputStream.close();
                                }
                                if (httpsURLConnection != null) {
                                    inputStream = httpsURLConnection.getInputStream();
                                    outputStream = outputStream;
                                    inputStream.close();
                                    httpsURLConnection.disconnect();
                                }
                                return str4;
                            } catch (Throwable th3) {
                                th = th3;
                                string = string;
                                str4 = null;
                                outputStream = 0;
                                MLog.e("Exception,Failed to send message.", th);
                                be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, th.getMessage(), (byte[]) null);
                                if (outputStream != 0) {
                                    outputStream.close();
                                }
                                if (httpsURLConnection != null) {
                                    inputStream = httpsURLConnection.getInputStream();
                                    outputStream = outputStream;
                                    inputStream.close();
                                    httpsURLConnection.disconnect();
                                }
                                return str4;
                            }
                        } catch (SSLHandshakeException e13) {
                            e = e13;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (IOException unused5) {
                        httpsURLConnection.disconnect();
                        return str4;
                    }
                } catch (SSLHandshakeException e14) {
                    e = e14;
                    str4 = null;
                    outputStream = 0;
                    httpsURLConnection = null;
                } catch (Throwable th5) {
                    th = th5;
                    str4 = null;
                    outputStream = 0;
                    httpsURLConnection = null;
                }
            } catch (Throwable th6) {
                if (outputStream != 0) {
                    try {
                        outputStream.close();
                    } catch (Exception unused6) {
                    }
                }
                if (httpsURLConnection != null) {
                    try {
                        httpsURLConnection.getInputStream().close();
                    } catch (IOException unused7) {
                    }
                    httpsURLConnection.disconnect();
                    throw th6;
                }
                throw th6;
            }
        } else {
            ULog.i("walle", "[stateless] sendMessage, envelopeByte == null || path == null ");
            return false;
        }
    }
}
