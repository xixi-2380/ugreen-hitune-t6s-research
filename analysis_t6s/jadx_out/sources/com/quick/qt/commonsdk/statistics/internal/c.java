package com.quick.qt.commonsdk.statistics.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Base64;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.baidu.location.LocationClientOption;
import com.quick.qt.analytics.CoreProtocol;
import com.quick.qt.analytics.pro.be;
import com.quick.qt.analytics.pro.g;
import com.quick.qt.analytics.pro.u;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.config.FieldManager;
import com.quick.qt.commonsdk.debug.UMLog;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMEnvelopeBuild;
import com.quick.qt.commonsdk.framework.UMWorkDispatch;
import com.quick.qt.commonsdk.internal.crash.UMCrashManager;
import com.quick.qt.commonsdk.sm.CryptoProvider;
import com.quick.qt.commonsdk.statistics.AnalyticsConstants;
import com.quick.qt.commonsdk.statistics.SdkVersion;
import com.quick.qt.commonsdk.statistics.UMServerURL;
import com.quick.qt.commonsdk.statistics.common.DataHelper;
import com.quick.qt.commonsdk.statistics.common.DeviceConfig;
import com.quick.qt.commonsdk.statistics.common.HelperUtils;
import com.quick.qt.commonsdk.statistics.common.MLog;
import com.quick.qt.commonsdk.statistics.idtracking.ImprintHandler;
import com.quick.qt.commonsdk.utils.UMUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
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
public class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f24933e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f24934f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f24935g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24936a = "10.0.0.172";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24937b = 80;
    private Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f24938d;

    public c(Context context) {
        this.c = context;
    }

    private void b() {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(this.c, "domain_p", "");
        String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(this.c, "domain_s", "");
        if (!TextUtils.isEmpty(strImprintProperty)) {
            UMServerURL.DEFAULT_URL = DataHelper.assembleURL(strImprintProperty);
        }
        if (!TextUtils.isEmpty(strImprintProperty2)) {
            UMServerURL.SECONDARY_URL = DataHelper.assembleURL(strImprintProperty2);
        }
        String strImprintProperty3 = UMEnvelopeBuild.imprintProperty(this.c, "oversea_domain_p", "");
        String strImprintProperty4 = UMEnvelopeBuild.imprintProperty(this.c, "oversea_domain_s", "");
        if (!TextUtils.isEmpty(strImprintProperty3)) {
            UMServerURL.OVERSEA_DEFAULT_URL = DataHelper.assembleURL(strImprintProperty3);
        }
        if (!TextUtils.isEmpty(strImprintProperty4)) {
            UMServerURL.OVERSEA_SECONDARY_URL = DataHelper.assembleURL(strImprintProperty4);
        }
        AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.OVERSEA_DEFAULT_URL, UMServerURL.OVERSEA_SECONDARY_URL};
        if (TextUtils.isEmpty(com.quick.qt.commonsdk.statistics.b.f24847b)) {
            return;
        }
        if (com.quick.qt.commonsdk.statistics.b.f24847b.startsWith("460") || com.quick.qt.commonsdk.statistics.b.f24847b.startsWith("461")) {
            AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.DEFAULT_URL, UMServerURL.SECONDARY_URL};
        }
    }

    private void c() {
        if (f24935g) {
            return;
        }
        ImprintHandler.getImprintService(this.c).registImprintCallback(AnalyticsConstants.CFG_FIELD_KEY, new UMImprintChangeCallback() { // from class: com.quick.qt.commonsdk.statistics.internal.c.1
            @Override // com.quick.qt.commonsdk.statistics.internal.UMImprintChangeCallback
            public void onImprintValueChanged(String str, String str2) {
                if (FieldManager.b()) {
                    FieldManager.a().a(c.this.c, str2);
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> apply imprint change and exit: key=" + str + "; value= " + str2);
                    UMWorkDispatch.sendEvent(c.this.c, com.quick.qt.commonsdk.internal.a.w, com.quick.qt.commonsdk.internal.b.a(c.this.c).a(), null);
                }
            }
        });
        f24935g = true;
    }

    private void d() {
        if (f24934f) {
            return;
        }
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 注册零号报文 imprint 应答处理回调。");
        ImprintHandler.getImprintService(this.c).registPreProcessCallback(AnalyticsConstants.ZERO_RESPONSE_FLAG, new UMImprintPreProcessCallback() { // from class: com.quick.qt.commonsdk.statistics.internal.c.2
            @Override // com.quick.qt.commonsdk.statistics.internal.UMImprintPreProcessCallback
            public boolean onPreProcessImprintKey(String str, String str2) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> onImprintValueChanged: key=" + str + "; value= " + str2);
                FieldManager.a().a(c.this.c);
                UMWorkDispatch.sendEvent(c.this.c, com.quick.qt.commonsdk.internal.a.f24797s, com.quick.qt.commonsdk.internal.b.a(c.this.c).a(), null);
                ImprintHandler.getImprintService(c.this.c).a(AnalyticsConstants.ZERO_RESPONSE_FLAG);
                return true;
            }
        });
        ImprintHandler.getImprintService(this.c).registImprintCallback(AnalyticsConstants.CFG_FIELD_KEY, new UMImprintChangeCallback() { // from class: com.quick.qt.commonsdk.statistics.internal.c.3
            @Override // com.quick.qt.commonsdk.statistics.internal.UMImprintChangeCallback
            public void onImprintValueChanged(String str, String str2) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> first onImprintValueChanged: key=" + str + "; value= " + str2);
                FieldManager.a().a(c.this.c, str2);
                UMWorkDispatch.sendEvent(c.this.c, com.quick.qt.commonsdk.internal.a.f24797s, com.quick.qt.commonsdk.internal.b.a(c.this.c).a(), null);
                if (FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25035E)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> recv zcfg response: foregound count timer enabled.");
                    if (!UMWorkDispatch.eventHasExist()) {
                        UMWorkDispatch.sendEventEx(c.this.c, u.a.f24520I, CoreProtocol.getInstance(c.this.c), null, 0L);
                    }
                }
                if (FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25036F)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> recv zcfg response: FirstResumeTrigger disable on privatized version.");
                }
                ImprintHandler.getImprintService(c.this.c).unregistImprintCallback(AnalyticsConstants.CFG_FIELD_KEY, this);
            }
        });
        f24934f = true;
    }

    private boolean e() {
        NetworkInfo activeNetworkInfo;
        String extraInfo;
        if (this.c.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.c.getPackageName()) != 0) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.c.getSystemService("connectivity");
            return (!DeviceConfig.checkPermission(this.c, "android.permission.ACCESS_NETWORK_STATE") || connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() == 1 || (extraInfo = activeNetworkInfo.getExtraInfo()) == null || (!extraInfo.equals("cmwap") && !extraInfo.equals("3gwap") && !extraInfo.equals("uniwap"))) ? false : true;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.c, th);
        }
    }

    public void a(b bVar) {
        this.f24938d = bVar;
    }

    private void a() {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(this.c, "domain_p", "");
        String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(this.c, "domain_s", "");
        if (!TextUtils.isEmpty(strImprintProperty)) {
            UMServerURL.DEFAULT_URL = DataHelper.assembleURL(strImprintProperty);
        }
        if (!TextUtils.isEmpty(strImprintProperty2)) {
            UMServerURL.SECONDARY_URL = DataHelper.assembleURL(strImprintProperty2);
        }
        AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.DEFAULT_URL, UMServerURL.SECONDARY_URL};
    }

    public byte[] a(byte[] bArr, boolean z10, boolean z11, String str) {
        if (SdkVersion.SDK_TYPE == 0) {
            a();
        } else {
            UMServerURL.DEFAULT_URL = UMServerURL.OVERSEA_DEFAULT_URL;
            UMServerURL.SECONDARY_URL = UMServerURL.OVERSEA_SECONDARY_URL;
            b();
        }
        byte[] bArrA = null;
        int i3 = 0;
        while (true) {
            String[] strArr = AnalyticsConstants.APPLOG_URL_LIST;
            if (i3 >= strArr.length) {
                return bArrA;
            }
            String str2 = strArr[i3];
            if (z11) {
                d();
            } else {
                c();
            }
            String strP = d1.p(File.separator, str, o.w(str2));
            bArrA = strP.trim().startsWith("http://") ? a(bArr, strP) : b(bArr, strP);
            if (bArrA != null) {
                b bVar = this.f24938d;
                if (bVar != null) {
                    bVar.onRequestSucceed(z10);
                }
                return bArrA;
            }
            b bVar2 = this.f24938d;
            if (bVar2 != null) {
                bVar2.onRequestFailed();
            }
            i3++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x026e  */
    /* JADX WARN: Code duplicated, block: B:246:0x0371 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x0365 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x0329 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x03a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x039a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x0335 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x017b A[Catch: all -> 0x015d, UnknownHostException -> 0x0162, SSLHandshakeException -> 0x0168, TryCatch #35 {UnknownHostException -> 0x0162, SSLHandshakeException -> 0x0168, all -> 0x015d, blocks: (B:53:0x0156, B:55:0x0159, B:65:0x0171, B:67:0x017b, B:68:0x017e, B:70:0x018c, B:74:0x0197, B:76:0x019d, B:78:0x01a9, B:79:0x01b9, B:80:0x01be, B:64:0x016e), top: B:305:0x0156 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0196  */
    /* JADX WARN: Code duplicated, block: B:76:0x019d A[Catch: all -> 0x015d, UnknownHostException -> 0x0162, SSLHandshakeException -> 0x0168, TryCatch #35 {UnknownHostException -> 0x0162, SSLHandshakeException -> 0x0168, all -> 0x015d, blocks: (B:53:0x0156, B:55:0x0159, B:65:0x0171, B:67:0x017b, B:68:0x017e, B:70:0x018c, B:74:0x0197, B:76:0x019d, B:78:0x01a9, B:79:0x01b9, B:80:0x01be, B:64:0x016e), top: B:305:0x0156 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01a9 A[Catch: all -> 0x015d, UnknownHostException -> 0x0162, SSLHandshakeException -> 0x0168, TryCatch #35 {UnknownHostException -> 0x0162, SSLHandshakeException -> 0x0168, all -> 0x015d, blocks: (B:53:0x0156, B:55:0x0159, B:65:0x0171, B:67:0x017b, B:68:0x017e, B:70:0x018c, B:74:0x0197, B:76:0x019d, B:78:0x01a9, B:79:0x01b9, B:80:0x01be, B:64:0x016e), top: B:305:0x0156 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01b9 A[Catch: all -> 0x015d, UnknownHostException -> 0x0162, SSLHandshakeException -> 0x0168, TryCatch #35 {UnknownHostException -> 0x0162, SSLHandshakeException -> 0x0168, all -> 0x015d, blocks: (B:53:0x0156, B:55:0x0159, B:65:0x0171, B:67:0x017b, B:68:0x017e, B:70:0x018c, B:74:0x0197, B:76:0x019d, B:78:0x01a9, B:79:0x01b9, B:80:0x01be, B:64:0x016e), top: B:305:0x0156 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x01a9, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x03bd: IF  (r8 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:307:?, block:B:233:0x03bd */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.OutputStream, java.util.UUID] */
    public byte[] b(byte[] bArr, String str) {
        byte[] bArr2;
        OutputStream outputStream;
        HttpsURLConnection httpsURLConnection;
        int i3;
        HttpURLConnection httpURLConnection;
        HttpsURLConnection httpsURLConnection2;
        byte[] bArrEncode;
        byte[] bArr3;
        b bVar;
        int responseCode;
        String headerField;
        boolean z10;
        byte[] bArrDecode;
        String headerField2;
        ?? RandomUUID = UUID.randomUUID();
        String string = RandomUUID.toString();
        try {
            try {
                b bVar2 = this.f24938d;
                if (bVar2 != null) {
                    try {
                        bVar2.onRequestStart();
                    } catch (UnknownHostException e10) {
                        e = e10;
                        i3 = 2;
                        outputStream = 0;
                        bArr2 = null;
                        httpsURLConnection = null;
                        UMLog.aq("A_10200", i3, "\\|");
                        be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, e.getMessage(), (byte[]) null);
                        if (outputStream != 0) {
                            try {
                                outputStream.close();
                            } catch (Exception e11) {
                                UMCrashManager.reportCrash(this.c, e11);
                            }
                        }
                        if (httpsURLConnection != null) {
                            try {
                                httpsURLConnection.getInputStream().close();
                            } catch (IOException unused) {
                            }
                            httpsURLConnection.disconnect();
                        }
                        return bArr2;
                    } catch (SSLHandshakeException e12) {
                        e = e12;
                        i3 = 2;
                        outputStream = 0;
                        bArr2 = null;
                        httpsURLConnection = null;
                        UMLog.aq("A_10201", i3, "\\|");
                        be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, e.getMessage(), (byte[]) null);
                        if (outputStream != 0) {
                            try {
                                outputStream.close();
                            } catch (Exception e13) {
                                UMCrashManager.reportCrash(this.c, e13);
                            }
                        }
                        if (httpsURLConnection != null) {
                            try {
                                httpsURLConnection.getInputStream().close();
                            } catch (IOException unused2) {
                            }
                            httpsURLConnection.disconnect();
                        }
                        return bArr2;
                    } catch (Throwable th) {
                        th = th;
                        outputStream = 0;
                        bArr2 = null;
                        httpsURLConnection = null;
                        be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, th.getMessage(), (byte[]) null);
                        if (outputStream != 0) {
                            try {
                                outputStream.close();
                            } catch (Exception e14) {
                                UMCrashManager.reportCrash(this.c, e14);
                            }
                        }
                        if (httpsURLConnection != null) {
                            try {
                                httpsURLConnection.getInputStream().close();
                            } catch (IOException unused3) {
                            }
                            httpsURLConnection.disconnect();
                        }
                        return bArr2;
                    }
                }
                if (e()) {
                    httpsURLConnection2 = (HttpsURLConnection) new URL(str).openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.f24936a, this.f24937b)));
                } else {
                    httpsURLConnection2 = (HttpsURLConnection) new URL(str).openConnection();
                }
                httpsURLConnection = httpsURLConnection2;
                try {
                    if (!f24933e) {
                        try {
                            httpsURLConnection.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                            SSLContext sSLContext = SSLContext.getInstance(SSLSocketFactoryFactory.DEFAULT_PROTOCOL);
                            sSLContext.init(null, null, new SecureRandom());
                            httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                            f24933e = true;
                        } catch (UnknownHostException e15) {
                            e = e15;
                            i3 = 2;
                            outputStream = 0;
                            bArr2 = null;
                            UMLog.aq("A_10200", i3, "\\|");
                            be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, e.getMessage(), (byte[]) null);
                            if (outputStream != 0) {
                                outputStream.close();
                            }
                            if (httpsURLConnection != null) {
                                httpsURLConnection.getInputStream().close();
                                httpsURLConnection.disconnect();
                            }
                            return bArr2;
                        } catch (SSLHandshakeException e16) {
                            e = e16;
                            i3 = 2;
                            outputStream = 0;
                            bArr2 = null;
                            UMLog.aq("A_10201", i3, "\\|");
                            be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, e.getMessage(), (byte[]) null);
                            if (outputStream != 0) {
                                outputStream.close();
                            }
                            if (httpsURLConnection != null) {
                                httpsURLConnection.getInputStream().close();
                                httpsURLConnection.disconnect();
                            }
                            return bArr2;
                        } catch (Throwable th2) {
                            th = th2;
                            outputStream = 0;
                            bArr2 = null;
                            be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, th.getMessage(), (byte[]) null);
                            if (outputStream != 0) {
                                outputStream.close();
                            }
                            if (httpsURLConnection != null) {
                                httpsURLConnection.getInputStream().close();
                                httpsURLConnection.disconnect();
                            }
                            return bArr2;
                        }
                    }
                    httpsURLConnection.setRequestProperty("X-Umeng-UTC", String.valueOf(System.currentTimeMillis()));
                    httpsURLConnection.setRequestProperty("X-Umeng-Sdk", a.a(this.c).b());
                    httpsURLConnection.setRequestProperty("Content-Type", a.a(this.c).a());
                    httpsURLConnection.setRequestProperty("Msg-Type", "envelope/json");
                    httpsURLConnection.setRequestProperty("X-Umeng-Pro-Ver", "1.0.0");
                    if (UMConfigure.needForward()) {
                        httpsURLConnection.setRequestProperty("need-forward", "1");
                    }
                    CryptoProvider cryptoProvider = UMConfigure.getCryptoProvider(this.c);
                    if (cryptoProvider != null) {
                        try {
                            HashMap map = new HashMap();
                            bArrEncode = cryptoProvider.encode(map, bArr);
                            if (bArrEncode != null) {
                                try {
                                    if (map.size() > 0) {
                                        httpsURLConnection.setRequestProperty("dc-args", Base64.encodeToString(new JSONObject(map).toString().getBytes(), 2).trim());
                                    }
                                    httpsURLConnection.setRequestProperty("dc", "1");
                                } catch (Throwable unused4) {
                                }
                            }
                        } catch (Throwable unused5) {
                            bArrEncode = null;
                        }
                        bArr3 = bArrEncode;
                    } else {
                        bArr3 = null;
                    }
                    try {
                        try {
                            httpsURLConnection.setConnectTimeout(30000);
                            httpsURLConnection.setReadTimeout(30000);
                            httpsURLConnection.setRequestMethod("POST");
                            httpsURLConnection.setDoOutput(true);
                            httpsURLConnection.setDoInput(true);
                            try {
                                httpsURLConnection.setUseCaches(false);
                                string = string;
                                try {
                                    be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), str, 1, httpsURLConnection, bArr);
                                    outputStream = httpsURLConnection.getOutputStream();
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (bArr3 != null) {
                                                                try {
                                                                    if (bArr3.length > 1) {
                                                                        outputStream.write(bArr3);
                                                                    }
                                                                    outputStream.flush();
                                                                    httpsURLConnection.connect();
                                                                    bVar = this.f24938d;
                                                                    if (bVar != null) {
                                                                        bVar.onRequestEnd();
                                                                    }
                                                                    responseCode = httpsURLConnection.getResponseCode();
                                                                    headerField = httpsURLConnection.getHeaderField("Content-Type");
                                                                    if (TextUtils.isEmpty(headerField) && headerField.equalsIgnoreCase("application/thrift")) {
                                                                        z10 = true;
                                                                    } else {
                                                                        z10 = false;
                                                                    }
                                                                    String str2 = AnalyticsConstants.OS;
                                                                    if (responseCode == 419) {
                                                                        headerField2 = httpsURLConnection.getHeaderField("dc-error");
                                                                        if (!TextUtils.isEmpty(headerField2)) {
                                                                            MLog.e("recv server error code 419, dc-error: " + headerField2);
                                                                        } else {
                                                                            MLog.e("recv server error code 419. ");
                                                                        }
                                                                    }
                                                                    bArr2 = null;
                                                                    i3 = 2;
                                                                    string = string;
                                                                    be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), httpsURLConnection.getHeaderFields(), responseCode, httpsURLConnection.getResponseMessage(), (byte[]) null);
                                                                    if (responseCode != g.OK.a() && z10) {
                                                                        InputStream inputStream = httpsURLConnection.getInputStream();
                                                                        byte[] streamToByteArray = HelperUtils.readStreamToByteArray(inputStream);
                                                                        if (cryptoProvider == null) {
                                                                            HelperUtils.safeClose(inputStream);
                                                                            try {
                                                                                outputStream.close();
                                                                            } catch (Exception e17) {
                                                                                UMCrashManager.reportCrash(this.c, e17);
                                                                            }
                                                                            try {
                                                                                httpsURLConnection.getInputStream().close();
                                                                            } catch (IOException unused6) {
                                                                            }
                                                                            httpsURLConnection.disconnect();
                                                                            return streamToByteArray;
                                                                        }
                                                                        if (streamToByteArray != null) {
                                                                            try {
                                                                                if (streamToByteArray.length > 1) {
                                                                                    String headerField3 = httpsURLConnection.getHeaderField("dc");
                                                                                    if (TextUtils.isEmpty(headerField3) || !"1".equals(headerField3)) {
                                                                                        bArrDecode = null;
                                                                                    } else {
                                                                                        String headerField4 = httpsURLConnection.getHeaderField("dc-args");
                                                                                        try {
                                                                                            HashMap map2 = new HashMap();
                                                                                            if (!TextUtils.isEmpty(headerField4)) {
                                                                                                a(new JSONObject(new String(Base64.decode(headerField4, 2))), map2);
                                                                                            }
                                                                                            bArrDecode = cryptoProvider.decode(map2, streamToByteArray);
                                                                                        } catch (Throwable th3) {
                                                                                            MLog.e("Exception" + th3.getMessage());
                                                                                            bArrDecode = null;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    bArrDecode = null;
                                                                                }
                                                                            } catch (Throwable th4) {
                                                                                HelperUtils.safeClose(inputStream);
                                                                                throw th4;
                                                                            }
                                                                        } else {
                                                                            bArrDecode = null;
                                                                        }
                                                                        if (bArrDecode != null) {
                                                                            HelperUtils.safeClose(inputStream);
                                                                            try {
                                                                                outputStream.close();
                                                                            } catch (Exception e18) {
                                                                                UMCrashManager.reportCrash(this.c, e18);
                                                                            }
                                                                            try {
                                                                                httpsURLConnection.getInputStream().close();
                                                                            } catch (IOException unused7) {
                                                                            }
                                                                            httpsURLConnection.disconnect();
                                                                            return bArrDecode;
                                                                        }
                                                                        MLog.e("customProvider.decode() return null.");
                                                                        HelperUtils.safeClose(inputStream);
                                                                        try {
                                                                            outputStream.close();
                                                                        } catch (Exception e19) {
                                                                            UMCrashManager.reportCrash(this.c, e19);
                                                                        }
                                                                        try {
                                                                            httpsURLConnection.getInputStream().close();
                                                                        } catch (IOException unused8) {
                                                                        }
                                                                        httpsURLConnection.disconnect();
                                                                        return null;
                                                                    }
                                                                    outputStream.close();
                                                                    httpsURLConnection.getInputStream().close();
                                                                    httpsURLConnection.disconnect();
                                                                    return null;
                                                                } catch (UnknownHostException e20) {
                                                                    e = e20;
                                                                    bArr2 = null;
                                                                    i3 = 2;
                                                                    UMLog.aq("A_10200", i3, "\\|");
                                                                    be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, e.getMessage(), (byte[]) null);
                                                                    if (outputStream != 0) {
                                                                        outputStream.close();
                                                                    }
                                                                    if (httpsURLConnection != null) {
                                                                        httpsURLConnection.getInputStream().close();
                                                                        httpsURLConnection.disconnect();
                                                                    }
                                                                    return bArr2;
                                                                } catch (SSLHandshakeException e21) {
                                                                    e = e21;
                                                                    bArr2 = null;
                                                                    i3 = 2;
                                                                    UMLog.aq("A_10201", i3, "\\|");
                                                                    be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, e.getMessage(), (byte[]) null);
                                                                    if (outputStream != 0) {
                                                                        outputStream.close();
                                                                    }
                                                                    if (httpsURLConnection != null) {
                                                                        httpsURLConnection.getInputStream().close();
                                                                        httpsURLConnection.disconnect();
                                                                    }
                                                                    return bArr2;
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    string = string;
                                                                    bArr2 = null;
                                                                    be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, th.getMessage(), (byte[]) null);
                                                                    if (outputStream != 0) {
                                                                        outputStream.close();
                                                                    }
                                                                    if (httpsURLConnection != null) {
                                                                        httpsURLConnection.getInputStream().close();
                                                                        httpsURLConnection.disconnect();
                                                                    }
                                                                    return bArr2;
                                                                }
                                                            }
                                                            httpsURLConnection.getInputStream().close();
                                                        } catch (IOException unused9) {
                                                        }
                                                        outputStream.close();
                                                    } catch (Exception e22) {
                                                        UMCrashManager.reportCrash(this.c, e22);
                                                    }
                                                    be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), httpsURLConnection.getHeaderFields(), responseCode, httpsURLConnection.getResponseMessage(), (byte[]) null);
                                                    if (responseCode != g.OK.a()) {
                                                    }
                                                    httpsURLConnection.disconnect();
                                                    return null;
                                                } catch (UnknownHostException e23) {
                                                    e = e23;
                                                    UMLog.aq("A_10200", i3, "\\|");
                                                    be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, e.getMessage(), (byte[]) null);
                                                    if (outputStream != 0) {
                                                        outputStream.close();
                                                    }
                                                    if (httpsURLConnection != null) {
                                                        httpsURLConnection.getInputStream().close();
                                                        httpsURLConnection.disconnect();
                                                    }
                                                    return bArr2;
                                                } catch (SSLHandshakeException e24) {
                                                    e = e24;
                                                    UMLog.aq("A_10201", i3, "\\|");
                                                    be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, e.getMessage(), (byte[]) null);
                                                    if (outputStream != 0) {
                                                        outputStream.close();
                                                    }
                                                    if (httpsURLConnection != null) {
                                                        httpsURLConnection.getInputStream().close();
                                                        httpsURLConnection.disconnect();
                                                    }
                                                    return bArr2;
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, th.getMessage(), (byte[]) null);
                                                    if (outputStream != 0) {
                                                        outputStream.close();
                                                    }
                                                    if (httpsURLConnection != null) {
                                                        httpsURLConnection.getInputStream().close();
                                                        httpsURLConnection.disconnect();
                                                    }
                                                    return bArr2;
                                                }
                                                string = string;
                                            } catch (UnknownHostException e25) {
                                                e = e25;
                                                string = string;
                                            } catch (SSLHandshakeException e26) {
                                                e = e26;
                                                string = string;
                                            }
                                            i3 = 2;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            string = string;
                                        }
                                    } catch (UnknownHostException e27) {
                                        e = e27;
                                        i3 = 2;
                                        UMLog.aq("A_10200", i3, "\\|");
                                        be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, e.getMessage(), (byte[]) null);
                                        if (outputStream != 0) {
                                            outputStream.close();
                                        }
                                        if (httpsURLConnection != null) {
                                            httpsURLConnection.getInputStream().close();
                                            httpsURLConnection.disconnect();
                                        }
                                        return bArr2;
                                    } catch (SSLHandshakeException e28) {
                                        e = e28;
                                        i3 = 2;
                                        UMLog.aq("A_10201", i3, "\\|");
                                        be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, e.getMessage(), (byte[]) null);
                                        if (outputStream != 0) {
                                            outputStream.close();
                                        }
                                        if (httpsURLConnection != null) {
                                            httpsURLConnection.getInputStream().close();
                                            httpsURLConnection.disconnect();
                                        }
                                        return bArr2;
                                    }
                                    outputStream.write(bArr);
                                    outputStream.flush();
                                    httpsURLConnection.connect();
                                    bVar = this.f24938d;
                                    if (bVar != null) {
                                        bVar.onRequestEnd();
                                    }
                                    responseCode = httpsURLConnection.getResponseCode();
                                    headerField = httpsURLConnection.getHeaderField("Content-Type");
                                    if (TextUtils.isEmpty(headerField)) {
                                        z10 = false;
                                    } else {
                                        z10 = false;
                                    }
                                    String str3 = AnalyticsConstants.OS;
                                    if (responseCode == 419) {
                                        headerField2 = httpsURLConnection.getHeaderField("dc-error");
                                        if (!TextUtils.isEmpty(headerField2)) {
                                            MLog.e("recv server error code 419, dc-error: " + headerField2);
                                        } else {
                                            MLog.e("recv server error code 419. ");
                                        }
                                    }
                                    bArr2 = null;
                                } catch (UnknownHostException e29) {
                                    e = e29;
                                    string = string;
                                    bArr2 = null;
                                    i3 = 2;
                                    outputStream = bArr2;
                                    UMLog.aq("A_10200", i3, "\\|");
                                    be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, e.getMessage(), (byte[]) null);
                                    if (outputStream != 0) {
                                        outputStream.close();
                                    }
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.getInputStream().close();
                                        httpsURLConnection.disconnect();
                                    }
                                    return bArr2;
                                } catch (SSLHandshakeException e30) {
                                    e = e30;
                                    string = string;
                                    bArr2 = null;
                                    i3 = 2;
                                    outputStream = bArr2;
                                    UMLog.aq("A_10201", i3, "\\|");
                                    be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, e.getMessage(), (byte[]) null);
                                    if (outputStream != 0) {
                                        outputStream.close();
                                    }
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.getInputStream().close();
                                        httpsURLConnection.disconnect();
                                    }
                                    return bArr2;
                                } catch (Throwable th8) {
                                    th = th8;
                                    string = string;
                                    bArr2 = null;
                                    outputStream = bArr2;
                                    be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, th.getMessage(), (byte[]) null);
                                    if (outputStream != 0) {
                                        outputStream.close();
                                    }
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.getInputStream().close();
                                        httpsURLConnection.disconnect();
                                    }
                                    return bArr2;
                                }
                            } catch (UnknownHostException e31) {
                                e = e31;
                            } catch (SSLHandshakeException e32) {
                                e = e32;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                        }
                    } catch (UnknownHostException e33) {
                        e = e33;
                        i3 = 2;
                        bArr2 = null;
                    } catch (SSLHandshakeException e34) {
                        e = e34;
                        i3 = 2;
                        bArr2 = null;
                    }
                } catch (UnknownHostException e35) {
                    e = e35;
                    i3 = 2;
                    bArr2 = null;
                } catch (SSLHandshakeException e36) {
                    e = e36;
                    i3 = 2;
                    bArr2 = null;
                } catch (Throwable th10) {
                    th = th10;
                    bArr2 = null;
                }
            } catch (Throwable th11) {
                if (RandomUUID != 0) {
                    try {
                        RandomUUID.close();
                    } catch (Exception e37) {
                        UMCrashManager.reportCrash(this.c, e37);
                    }
                }
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.getInputStream().close();
                    } catch (IOException unused10) {
                    }
                    httpURLConnection.disconnect();
                    throw th11;
                }
                throw th11;
            }
        } catch (UnknownHostException e38) {
            e = e38;
            i3 = 2;
            bArr2 = null;
            outputStream = 0;
            httpsURLConnection = null;
        } catch (SSLHandshakeException e39) {
            e = e39;
            i3 = 2;
            bArr2 = null;
            outputStream = 0;
            httpsURLConnection = null;
        } catch (Throwable th12) {
            th = th12;
            bArr2 = null;
            outputStream = 0;
            httpsURLConnection = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x017f A[DONT_GENERATE] */
    public byte[] a(byte[] bArr, String str) {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        String string = UUID.randomUUID().toString();
        try {
            b bVar = this.f24938d;
            if (bVar != null) {
                bVar.onRequestStart();
            }
            if (e()) {
                httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.f24936a, this.f24937b)));
            } else {
                httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
            }
            HttpURLConnection httpURLConnection3 = httpURLConnection2;
            try {
                httpURLConnection3.setRequestProperty("X-Umeng-UTC", String.valueOf(System.currentTimeMillis()));
                httpURLConnection3.setRequestProperty("X-Umeng-Sdk", a.a(this.c).b());
                httpURLConnection3.setRequestProperty("Msg-Type", "envelope/json");
                httpURLConnection3.setRequestProperty("Content-Type", a.a(this.c).a());
                httpURLConnection3.setRequestProperty("X-Umeng-Pro-Ver", "1.0.0");
                if (UMConfigure.needForward()) {
                    httpURLConnection3.setRequestProperty("need-forward", "1");
                }
                httpURLConnection3.setConnectTimeout(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
                httpURLConnection3.setReadTimeout(30000);
                httpURLConnection3.setRequestMethod("POST");
                httpURLConnection3.setDoOutput(true);
                httpURLConnection3.setDoInput(true);
                httpURLConnection3.setUseCaches(false);
                try {
                    be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), str, 1, (HttpsURLConnection) httpURLConnection3, bArr);
                    OutputStream outputStream = httpURLConnection3.getOutputStream();
                    outputStream.write(bArr);
                    outputStream.flush();
                    outputStream.close();
                    b bVar2 = this.f24938d;
                    if (bVar2 != null) {
                        bVar2.onRequestEnd();
                    }
                    int responseCode = httpURLConnection3.getResponseCode();
                    String headerField = httpURLConnection3.getHeaderField("Content-Type");
                    boolean z10 = !TextUtils.isEmpty(headerField) && headerField.equalsIgnoreCase("application/thrift");
                    if (AnalyticsConstants.UM_DEBUG) {
                        MLog.d("status code : " + responseCode + "; isThrifit:" + z10);
                    }
                    httpURLConnection = httpURLConnection3;
                    try {
                        be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), httpURLConnection3.getHeaderFields(), responseCode, httpURLConnection3.getResponseMessage(), (byte[]) null);
                        if (responseCode == 200 && z10) {
                            MLog.i("Send message to " + str);
                            InputStream inputStream = httpURLConnection.getInputStream();
                            try {
                                byte[] streamToByteArray = HelperUtils.readStreamToByteArray(inputStream);
                                HelperUtils.safeClose(inputStream);
                                httpURLConnection.disconnect();
                                return streamToByteArray;
                            } catch (Throwable th) {
                                HelperUtils.safeClose(inputStream);
                                throw th;
                            }
                        }
                        httpURLConnection.disconnect();
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            MLog.e("IOException,Failed to send message.", th);
                            be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, th.getMessage(), (byte[]) null);
                            return null;
                        } finally {
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    string = string;
                    httpURLConnection = httpURLConnection3;
                    MLog.e("IOException,Failed to send message.", th);
                    be.a(UMUtils.getAppkey(this.c), string, System.currentTimeMillis(), (Map<String, List<String>>) null, 0, th.getMessage(), (byte[]) null);
                    return null;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
        }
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
}
