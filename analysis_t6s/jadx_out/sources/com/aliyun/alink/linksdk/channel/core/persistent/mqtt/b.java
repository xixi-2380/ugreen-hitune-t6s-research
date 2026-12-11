package com.aliyun.alink.linksdk.channel.core.persistent.mqtt;

import D0.c;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.channel.core.a.e;
import com.aliyun.alink.linksdk.channel.core.base.AError;
import com.aliyun.alink.linksdk.channel.core.base.ARequest;
import com.aliyun.alink.linksdk.channel.core.base.AResponse;
import com.aliyun.alink.linksdk.channel.core.base.ASend;
import com.aliyun.alink.linksdk.channel.core.base.IOnCallListener;
import com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeListener;
import com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeRrpcListener;
import com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentConnectState;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentInitParams;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentNet;
import com.aliyun.alink.linksdk.channel.core.persistent.event.PersistentEventDispatcher;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.request.MqttSubscribeRequest;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.request.MqttSubscribeRequestParams;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.request.PersisitentNetParams;
import com.aliyun.alink.linksdk.id2.Id2ItlsSdk;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ALog;
import com.aliyun.alink.linksdk.tools.NetTools;
import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import org.eclipse.paho.client.mqttv3.AlarmMqttPingSender;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttAsyncClient;
import org.eclipse.paho.client.mqttv3.IMqttToken;
import org.eclipse.paho.client.mqttv3.MqttAsyncClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b implements IPersisitentNet {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f15311o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static String[] f15312p = {"register", "regnwl"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f15313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MemoryPersistence f15314b;
    private IMqttAsyncClient c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SSLSocketFactory f15315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MqttConnectOptions f15316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InputStream[] f15317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AtomicBoolean f15318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AtomicBoolean f15319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AtomicBoolean f15320i;
    private PersistentConnectState j;
    private com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private IOnCallListener f15321l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MqttInitParams f15322m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private AtomicBoolean f15323n;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f15337a = new b();
    }

    private void g() {
        try {
            this.f15317f[0] = this.f15313a.getAssets().open("root_r1.crt");
            this.f15317f[1] = this.f15313a.getAssets().open("root_s1.crt");
            this.f15317f[2] = this.f15313a.getAssets().open("root_r6.crt");
            this.f15317f[3] = this.f15313a.getAssets().open("root_e46.crt");
            this.f15317f[4] = this.f15313a.getAssets().open("root_r46.crt");
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "init(),load cert files 2");
        } catch (Exception e10) {
            com.aliyun.alink.linksdk.channel.core.b.a.d("MqttNet", "setCertFile : cannot config cert file：" + e10.getMessage());
        }
        if (MqttConfigure.mqttRootCrtFile != null) {
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "init(), add custom cert file");
            this.f15317f[5] = MqttConfigure.mqttRootCrtFile;
        }
    }

    private void h() {
        try {
            InputStream inputStream = this.f15317f[0];
            if (inputStream != null) {
                inputStream.close();
            }
            InputStream[] inputStreamArr = this.f15317f;
            inputStreamArr[0] = null;
            InputStream inputStream2 = inputStreamArr[1];
            if (inputStream2 != null) {
                inputStream2.close();
            }
            InputStream[] inputStreamArr2 = this.f15317f;
            inputStreamArr2[1] = null;
            InputStream inputStream3 = inputStreamArr2[2];
            if (inputStream3 != null) {
                inputStream3.close();
            }
            InputStream[] inputStreamArr3 = this.f15317f;
            inputStreamArr3[2] = null;
            InputStream inputStream4 = inputStreamArr3[3];
            if (inputStream4 != null) {
                inputStream4.close();
            }
            InputStream[] inputStreamArr4 = this.f15317f;
            inputStreamArr4[3] = null;
            InputStream inputStream5 = inputStreamArr4[4];
            if (inputStream5 != null) {
                inputStream5.close();
            }
            InputStream[] inputStreamArr5 = this.f15317f;
            inputStreamArr5[4] = null;
            InputStream inputStream6 = inputStreamArr5[5];
            if (inputStream6 != null) {
                inputStream6.close();
            }
            this.f15317f[5] = null;
        } catch (Exception e10) {
            com.aliyun.alink.linksdk.channel.core.b.a.d("MqttNet", "close crt file failed" + e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        try {
            this.j = PersistentConnectState.DISCONNECTED;
            this.f15315d = null;
            this.f15322m = null;
            com.aliyun.alink.linksdk.channel.core.b.a.c("MqttNet", "connection lost disconnect by user.");
            PersistentEventDispatcher.getInstance().broadcastMessage(2, null, null, 0, "disconnect success");
        } catch (Exception e10) {
            com.aliyun.alink.linksdk.channel.core.b.a.c("MqttNet", "destroyP(), internal error, e = " + e10.toString());
            e10.printStackTrace();
        }
    }

    private void j() {
        this.f15314b = new MemoryPersistence();
        System.currentTimeMillis();
        String strConcat = MqttConfigure.mqttHost;
        if (TextUtils.isEmpty(strConcat)) {
            strConcat = MqttConfigure.SECURE_MODE == 8 ? MqttConfigure.DEFAULT_ITLS_HOST : "${productKey}.iot-as-mqtt.cn-shanghai.aliyuncs.com:8883";
        }
        if (strConcat.contains("${productKey}")) {
            strConcat = strConcat.replace("${productKey}", MqttConfigure.productKey);
        }
        if (MqttConfigure.SECURE_MODE == 3 && !strConcat.startsWith("tcp://")) {
            strConcat = "tcp://".concat(strConcat);
        } else if (MqttConfigure.SECURE_MODE != 3 && !strConcat.startsWith("ssl://")) {
            strConcat = "ssl://".concat(strConcat);
        }
        String str = strConcat;
        String str2 = MqttConfigure.clientId;
        if (TextUtils.isEmpty(str2)) {
            str2 = MqttConfigure.deviceName + "&" + MqttConfigure.productKey;
        }
        HashMap map = new HashMap();
        map.put("productKey", MqttConfigure.productKey);
        map.put("deviceName", MqttConfigure.deviceName);
        map.put(TmpConstant.KEY_CLIENT_ID, str2);
        String strA = a((String) null, true);
        StringBuilder sbR = c.r(str2, "|securemode=");
        sbR.append(strA.contains("connwl") ? -2 : MqttConfigure.SECURE_MODE);
        sbR.append(",_v=");
        sbR.append(PersistentNet.getInstance().getSDKVersion());
        sbR.append(",lan=Android,os=");
        o.B(sbR, Build.VERSION.RELEASE, ",signmethod=hmacsha1", strA);
        String strP = d1.p(TextUtils.isEmpty(MqttConfigure.extraMqttClientIdItems) ? "" : MqttConfigure.extraMqttClientIdItems, ",ext=1|", sbR);
        String str3 = "";
        String strA2 = "";
        if (!TextUtils.isEmpty(MqttConfigure.deviceSecret)) {
            str3 = MqttConfigure.deviceName + "&" + MqttConfigure.productKey;
            strA2 = a(map, MqttConfigure.deviceSecret);
        } else if (!TextUtils.isEmpty(MqttConfigure.mqttUserName) && !TextUtils.isEmpty(MqttConfigure.mqttPassWord)) {
            str3 = MqttConfigure.mqttUserName;
            strA2 = MqttConfigure.mqttPassWord;
            strP = MqttConfigure.mqttClientId;
        }
        if (!TextUtils.isEmpty(MqttConfigure.clientId) && !TextUtils.isEmpty(MqttConfigure.deviceToken)) {
            str3 = MqttConfigure.deviceName + "&" + MqttConfigure.productKey;
            strA2 = MqttConfigure.deviceToken;
        }
        StringBuilder sbO = d.o("mqttClientConnect mqttUsername:", str3, " mqttPassword:", strA2, " mqttClientId:");
        sbO.append(strP);
        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", sbO.toString());
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(strA2)) {
            this.f15318g.set(false);
            this.f15319h.set(false);
            this.j = PersistentConnectState.CONNECTFAIL;
            PersistentEventDispatcher.getInstance().broadcastMessage(7, null, null, 4201, "create mqtt client error empty username or password");
            return;
        }
        if (this.c != null) {
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "clear mqttAndroidAsyncClient force.");
            try {
                IMqttAsyncClient iMqttAsyncClient = this.c;
                if (iMqttAsyncClient != null) {
                    iMqttAsyncClient.disconnectForcibly();
                }
            } catch (Exception unused) {
            }
            try {
                IMqttAsyncClient iMqttAsyncClient2 = this.c;
                if (iMqttAsyncClient2 != null) {
                    iMqttAsyncClient2.close();
                }
            } catch (Exception unused2) {
            }
            this.c = null;
        }
        try {
            if (MqttConfigure.pingSender != null) {
                com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "use user define timer ping sender.");
                this.c = new e(str, strP, this.f15314b, MqttConfigure.pingSender);
            } else if ("android".equals(MqttConfigure.pingSenderType)) {
                com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "use android timer ping sender.");
                this.c = new e(str, strP, this.f15314b, new AlarmMqttPingSender(this.f15313a));
            } else {
                com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "use java timer ping sender.");
                this.c = new e(str, strP, this.f15314b);
            }
            MqttConnectOptions mqttConnectOptions = new MqttConnectOptions();
            this.f15316e = mqttConnectOptions;
            mqttConnectOptions.setMqttVersion(4);
            this.f15316e.setConnectionTimeout(10);
            if (MqttConfigure.SECURE_MODE == 2 && MqttConfigure.isCheckRootCrt) {
                synchronized (f15311o) {
                    g();
                    try {
                        SSLSocketFactory sSLSocketFactoryK = k();
                        this.f15315d = sSLSocketFactoryK;
                        this.f15316e.setSocketFactory(sSLSocketFactoryK);
                    } catch (Exception e10) {
                        com.aliyun.alink.linksdk.channel.core.b.a.d("MqttNet", "create SSL Socket error" + e10.toString());
                        e10.printStackTrace();
                    }
                }
            }
            this.f15316e.setAutomaticReconnect(MqttConfigure.automaticReconnect);
            this.f15316e.setCleanSession(MqttConfigure.cleanSession);
            this.f15316e.setUserName(str3);
            this.f15316e.setPassword(strA2.toCharArray());
            this.f15316e.setKeepAliveInterval(MqttConfigure.getKeepAliveInterval());
            this.f15316e.setMaxInflight(MqttConfigure.maxInflight);
            this.c.setCallback(this.k);
            final HashMap map2 = new HashMap();
            map2.put("startTime-connect", String.valueOf(System.currentTimeMillis()));
            try {
                this.j = PersistentConnectState.CONNECTING;
                this.c.connect(this.f15316e, null, new IMqttActionListener() { // from class: com.aliyun.alink.linksdk.channel.core.persistent.mqtt.b.6
                    @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
                    public void onFailure(IMqttToken iMqttToken, Throwable th) {
                        com.aliyun.alink.linksdk.channel.core.b.a.d("MqttNet", "mqtt connect onFailure, exce = " + th.toString());
                        b.this.f15318g.set(false);
                        b.this.f15319h.set(false);
                        b.this.j = PersistentConnectState.CONNECTFAIL;
                        map2.put("endTime-connect", String.valueOf(System.currentTimeMillis()));
                        map2.put("result", "0");
                        if (th instanceof MqttException) {
                            MqttException mqttException = (MqttException) th;
                            map2.put(AUserTrack.UTKEY_ERROR_CODE, String.valueOf(mqttException.getReasonCode()));
                            PersistentEventDispatcher.getInstance().broadcastMessage(7, null, null, mqttException.getReasonCode(), mqttException.toString());
                        } else {
                            PersistentEventDispatcher.getInstance().broadcastMessage(7, null, null, 4201, th.toString());
                            map2.put(AUserTrack.UTKEY_ERROR_CODE, String.valueOf(4201));
                        }
                        if (b.this.f15323n.compareAndSet(false, true)) {
                            com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a.c.a("mqtt-connect", map2);
                        }
                    }

                    @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
                    public void onSuccess(IMqttToken iMqttToken) {
                        com.aliyun.alink.linksdk.channel.core.b.a.b("MqttNet", "mqtt connect onSuccess");
                        if (b.this.f15318g.compareAndSet(true, false)) {
                            b.this.f15319h.set(true);
                            b.this.j = PersistentConnectState.CONNECTED;
                            map2.put("endTime-connect", String.valueOf(System.currentTimeMillis()));
                            map2.put("result", "1");
                            if (b.this.f15323n.compareAndSet(false, true)) {
                                com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a.c.a("mqtt-connect", map2);
                            }
                        }
                    }
                });
                com.aliyun.alink.linksdk.channel.core.b.a.b("MqttNet", "mqtt client connect..," + str);
            } catch (MqttException e11) {
                com.aliyun.alink.linksdk.channel.core.b.a.d("MqttNet", " mqtt client connect error,e" + e11.toString());
                e11.printStackTrace();
                this.f15318g.set(false);
                this.f15319h.set(false);
                this.j = PersistentConnectState.CONNECTFAIL;
                PersistentEventDispatcher.getInstance().broadcastMessage(7, null, null, e11.getReasonCode(), e11.toString());
            } catch (Exception e12) {
                com.aliyun.alink.linksdk.channel.core.b.a.d("MqttNet", " mqtt client connect error,e" + e12.toString());
                e12.printStackTrace();
                this.f15318g.set(false);
                this.f15319h.set(false);
                this.j = PersistentConnectState.CONNECTFAIL;
                PersistentEventDispatcher.getInstance().broadcastMessage(7, null, null, 4201, e12.toString());
            }
        } catch (Exception e13) {
            com.aliyun.alink.linksdk.channel.core.b.a.d("MqttNet", "create mqtt client error,e" + e13.toString());
            e13.printStackTrace();
            this.f15319h.set(false);
            this.f15318g.set(false);
            this.j = PersistentConnectState.CONNECTFAIL;
            PersistentEventDispatcher.getInstance().broadcastMessage(7, null, null, 4201, "create mqtt client error,e" + e13.toString());
        }
    }

    private SSLSocketFactory k() throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f15317f[0]);
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        X509Certificate x509Certificate = null;
        while (bufferedInputStream.available() > 0) {
            x509Certificate = (X509Certificate) certificateFactory.generateCertificate(bufferedInputStream);
        }
        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        keyStore.load(null, null);
        keyStore.setCertificateEntry("crt 0", x509Certificate);
        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(this.f15317f[1]);
        while (bufferedInputStream2.available() > 0) {
            x509Certificate = (X509Certificate) certificateFactory.generateCertificate(bufferedInputStream2);
        }
        keyStore.setCertificateEntry("crt 1", x509Certificate);
        BufferedInputStream bufferedInputStream3 = new BufferedInputStream(this.f15317f[2]);
        while (bufferedInputStream3.available() > 0) {
            x509Certificate = (X509Certificate) certificateFactory.generateCertificate(bufferedInputStream3);
        }
        keyStore.setCertificateEntry("crt 2", x509Certificate);
        BufferedInputStream bufferedInputStream4 = new BufferedInputStream(this.f15317f[3]);
        while (bufferedInputStream4.available() > 0) {
            x509Certificate = (X509Certificate) certificateFactory.generateCertificate(bufferedInputStream4);
        }
        keyStore.setCertificateEntry("crt 3", x509Certificate);
        BufferedInputStream bufferedInputStream5 = new BufferedInputStream(this.f15317f[4]);
        while (bufferedInputStream5.available() > 0) {
            x509Certificate = (X509Certificate) certificateFactory.generateCertificate(bufferedInputStream5);
        }
        keyStore.setCertificateEntry("crt 4", x509Certificate);
        InputStream inputStream = this.f15317f[5];
        if (inputStream != null) {
            keyStore.setCertificateEntry("crt 5", (X509Certificate) certificateFactory.generateCertificate(inputStream));
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "load custom cert");
        }
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init(keyStore);
        SSLContext sSLContext = SSLContext.getInstance("TLSv1.2");
        sSLContext.init(null, trustManagerFactory.getTrustManagers(), null);
        return sSLContext.getSocketFactory();
    }

    @Override // com.aliyun.alink.linksdk.channel.core.base.INet
    public ASend asyncSend(ARequest aRequest, IOnCallListener iOnCallListener) {
        com.aliyun.alink.linksdk.channel.core.persistent.mqtt.send.b bVar = new com.aliyun.alink.linksdk.channel.core.persistent.mqtt.send.b(aRequest, iOnCallListener);
        new com.aliyun.alink.linksdk.channel.core.persistent.mqtt.send.c().asyncSend(bVar);
        return bVar;
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void destroy() {
        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "destroy()");
        this.f15323n.set(false);
        try {
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "before destroy with no params." + System.currentTimeMillis());
            destroy(OkHttpUtils.DEFAULT_MILLISECONDS, null, new IMqttActionListener() { // from class: com.aliyun.alink.linksdk.channel.core.persistent.mqtt.b.1
                @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
                public void onSuccess(IMqttToken iMqttToken) {
                }

                @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
                public void onFailure(IMqttToken iMqttToken, Throwable th) {
                }
            });
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "after destroy with no params." + System.currentTimeMillis());
        } catch (MqttException e10) {
            com.aliyun.alink.linksdk.channel.core.b.a.c("MqttNet", "destroy exception=" + e10);
        }
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void disconnect(final IMqttActionListener iMqttActionListener) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "disconnect() called with: quiesceTimeout = [5000], callback = [" + iMqttActionListener + "] " + hashCode());
        if (iMqttActionListener == null || iMqttActionListener != null) {
            if (this.f15318g.get()) {
                if (iMqttActionListener != null) {
                    iMqttActionListener.onFailure(null, new IllegalStateException("Please wait for init done."));
                    return;
                }
                return;
            }
            this.f15318g.set(false);
            this.f15319h.set(false);
            if (!this.f15320i.compareAndSet(false, true)) {
                if (iMqttActionListener != null) {
                    iMqttActionListener.onFailure(null, new IllegalStateException("Please wait for last disconnect to finish."));
                    return;
                }
                return;
            }
            if (c() == null) {
                com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "disconnect(), client is null");
                this.f15320i.set(false);
                com.aliyun.alink.linksdk.channel.core.b.a.b("MqttNet", "mqtt disconnect finished and callback=" + iMqttActionListener + " onFailure. " + hashCode());
                if (iMqttActionListener != null) {
                    iMqttActionListener.onSuccess(null);
                    return;
                }
                return;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            try {
                com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "disconnect");
                this.c.disconnect(5000L, null, new IMqttActionListener() { // from class: com.aliyun.alink.linksdk.channel.core.persistent.mqtt.b.3
                    @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
                    public void onFailure(IMqttToken iMqttToken, Throwable th) {
                        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "onFailure() called with: iMqttToken = [" + iMqttToken + "], throwable = [" + th + "], callback = [" + iMqttActionListener + "]");
                        if (atomicBoolean.compareAndSet(false, true)) {
                            b.this.i();
                            b.this.f15320i.set(false);
                            com.aliyun.alink.linksdk.channel.core.b.a.b("MqttNet", "mqtt disconnect finished and callback onFailure. " + hashCode());
                            IMqttActionListener iMqttActionListener2 = iMqttActionListener;
                            if (iMqttActionListener2 != null) {
                                iMqttActionListener2.onFailure(iMqttToken, th);
                            }
                        }
                        CountDownLatch countDownLatch2 = countDownLatch;
                        if (countDownLatch2 != null) {
                            countDownLatch2.countDown();
                        }
                    }

                    @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
                    public void onSuccess(IMqttToken iMqttToken) {
                        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "onSuccess() called with: iMqttToken = [" + iMqttToken + "], callback = [" + iMqttActionListener + "]");
                        if (atomicBoolean.compareAndSet(false, true)) {
                            b.this.i();
                            b.this.f15320i.set(false);
                            IMqttActionListener iMqttActionListener2 = iMqttActionListener;
                            if (iMqttActionListener2 != null) {
                                iMqttActionListener2.onSuccess(iMqttToken);
                            }
                        }
                        CountDownLatch countDownLatch2 = countDownLatch;
                        if (countDownLatch2 != null) {
                            countDownLatch2.countDown();
                        }
                    }
                });
                com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "disconnected");
                try {
                    countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
                if (!atomicBoolean.compareAndSet(false, true)) {
                    this.f15320i.set(false);
                    return;
                }
                i();
                this.f15320i.set(false);
                com.aliyun.alink.linksdk.channel.core.b.a.b("MqttNet", "mqtt disconnect finished and callback success. " + hashCode());
                if (iMqttActionListener != null) {
                    iMqttActionListener.onSuccess(null);
                }
            } catch (Exception e11) {
                com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "disconnected(), error, e = " + e11.toString());
                if (atomicBoolean.compareAndSet(false, true)) {
                    this.f15320i.set(false);
                    i();
                    com.aliyun.alink.linksdk.channel.core.b.a.b("MqttNet", "mqtt disconnect finished and callback failure. " + hashCode());
                    if (iMqttActionListener != null) {
                        iMqttActionListener.onFailure(null, e11);
                    }
                }
                countDownLatch.countDown();
            }
        }
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void dynamicRegister(final Context context, PersistentInitParams persistentInitParams, final IOnCallListener iOnCallListener) {
        String str;
        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "mqttDynamicRegister() called with: persistentInitParams = [" + persistentInitParams + "], listener = [" + iOnCallListener + "]");
        this.f15314b = new MemoryPersistence();
        this.f15313a = context;
        if (!(persistentInitParams instanceof MqttInitParams)) {
            if (iOnCallListener != null) {
                AError aError = new AError();
                aError.setMsg("init params should be instance of MqttInitParams.");
                iOnCallListener.onFailed(null, aError);
                return;
            }
            return;
        }
        MqttInitParams mqttInitParams = (MqttInitParams) persistentInitParams;
        if (!mqttInitParams.checkValid() || TextUtils.isEmpty(mqttInitParams.productSecret) || TextUtils.isEmpty(a(mqttInitParams.registerType, false))) {
            if (iOnCallListener != null) {
                AError aError2 = new AError();
                aError2.setMsg("init params invalid.");
                iOnCallListener.onFailed(null, aError2);
                return;
            }
            return;
        }
        MqttConfigure.productKey = mqttInitParams.productKey;
        MqttConfigure.deviceName = mqttInitParams.deviceName;
        MqttConfigure.productSecret = mqttInitParams.productSecret;
        String strConcat = MqttConfigure.mqttHost;
        if (TextUtils.isEmpty(strConcat)) {
            if (MqttConfigure.SECURE_MODE == 8) {
                if (iOnCallListener != null) {
                    AError aError3 = new AError();
                    aError3.setMsg("init params invalid. itls do not support dynamic register.");
                    iOnCallListener.onFailed(null, aError3);
                    return;
                }
                return;
            }
            strConcat = "${productKey}.iot-as-mqtt.cn-shanghai.aliyuncs.com:8883";
        }
        if (strConcat.contains("${productKey}")) {
            strConcat = strConcat.replace("${productKey}", MqttConfigure.productKey);
        }
        if (MqttConfigure.SECURE_MODE == 3 && !strConcat.startsWith("tcp://")) {
            strConcat = "tcp://".concat(strConcat);
        } else if (MqttConfigure.SECURE_MODE != 3 && !strConcat.startsWith("ssl://")) {
            strConcat = "ssl://".concat(strConcat);
        }
        String str2 = MqttConfigure.clientId;
        if (TextUtils.isEmpty(str2)) {
            str2 = MqttConfigure.deviceName + "&" + MqttConfigure.productKey;
        }
        String strB = com.aliyun.alink.linksdk.channel.core.b.c.b();
        HashMap map = new HashMap();
        map.put("productKey", MqttConfigure.productKey);
        map.put("deviceName", MqttConfigure.deviceName);
        map.put("random", strB);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append("|securemode=");
        sb2.append(MqttConfigure.SECURE_MODE);
        c.C(sb2, a(mqttInitParams.registerType, false), ",random=", strB, ",signmethod=hmacsha1");
        if (TextUtils.isEmpty(MqttConfigure.registerInstanceId)) {
            str = "";
        } else {
            str = ",instanceId=" + MqttConfigure.registerInstanceId;
        }
        String strP = d1.p(str, "|", sb2);
        String str3 = MqttConfigure.deviceName + "&" + MqttConfigure.productKey;
        String strA = a(map, MqttConfigure.productSecret);
        StringBuilder sbO = d.o("mqttClientConnect mqttUsername:", str3, " mqttPassword:", strA, " mqttClientId:");
        sbO.append(strP);
        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", sbO.toString());
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(strA)) {
            this.f15318g.set(false);
            this.f15319h.set(false);
            if (iOnCallListener != null) {
                AError aError4 = new AError();
                aError4.setMsg("create mqtt client error empty username or password");
                iOnCallListener.onFailed(null, aError4);
                return;
            }
            return;
        }
        if (this.c != null) {
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "clear mqttAndroidAsyncClient force.");
            try {
                IMqttAsyncClient iMqttAsyncClient = this.c;
                if (iMqttAsyncClient != null) {
                    iMqttAsyncClient.disconnectForcibly();
                }
            } catch (Exception unused) {
            }
            try {
                IMqttAsyncClient iMqttAsyncClient2 = this.c;
                if (iMqttAsyncClient2 != null) {
                    iMqttAsyncClient2.close();
                }
            } catch (Exception unused2) {
            }
            this.c = null;
        }
        try {
            this.c = new e(strConcat, strP, this.f15314b);
            MqttConnectOptions mqttConnectOptions = new MqttConnectOptions();
            this.f15316e = mqttConnectOptions;
            mqttConnectOptions.setMqttVersion(4);
            if (MqttConfigure.SECURE_MODE == 2 && MqttConfigure.isCheckRootCrt) {
                synchronized (f15311o) {
                    g();
                    try {
                        SSLSocketFactory sSLSocketFactoryK = k();
                        this.f15315d = sSLSocketFactoryK;
                        this.f15316e.setSocketFactory(sSLSocketFactoryK);
                    } catch (Exception e10) {
                        com.aliyun.alink.linksdk.channel.core.b.a.d("MqttNet", "create SSL Socket error" + e10.toString());
                        e10.printStackTrace();
                    }
                }
            }
            this.f15316e.setAutomaticReconnect(false);
            this.f15316e.setCleanSession(MqttConfigure.cleanSession);
            this.f15316e.setUserName(str3);
            this.f15316e.setPassword(strA.toCharArray());
            this.f15316e.setKeepAliveInterval(MqttConfigure.getKeepAliveInterval());
            this.f15316e.setMaxInflight(MqttConfigure.maxInflight);
            this.c.setCallback(this.k);
            this.f15321l = iOnCallListener;
            try {
                com.aliyun.alink.linksdk.channel.core.b.a.b("MqttNet", "dynamicRegister mqtt client connect..." + strConcat);
                this.c.connect(this.f15316e, null, new IMqttActionListener() { // from class: com.aliyun.alink.linksdk.channel.core.persistent.mqtt.b.5
                    @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
                    public void onFailure(IMqttToken iMqttToken, Throwable th) {
                        com.aliyun.alink.linksdk.channel.core.b.a.d("MqttNet", "dynamicRegister mqtt connect onFailure, exce = " + th.toString());
                        if (th instanceof MqttException) {
                            MqttException mqttException = (MqttException) th;
                            if (iOnCallListener != null) {
                                AError aError5 = new AError();
                                aError5.setCode(mqttException.getReasonCode());
                                aError5.setMsg(mqttException.toString());
                                iOnCallListener.onFailed(null, aError5);
                                return;
                            }
                            return;
                        }
                        if (iOnCallListener != null) {
                            AError aError6 = new AError();
                            if (NetTools.isAvailable(context)) {
                                aError6.setCode(4201);
                                aError6.setMsg("dynamicRegister mqtt connect failed. " + th.toString());
                            } else {
                                aError6.setCode(4101);
                                aError6.setMsg("dynamicRegister mqtt connect failed, invalid network. " + th.toString());
                            }
                            iOnCallListener.onFailed(null, aError6);
                        }
                    }

                    @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
                    public void onSuccess(IMqttToken iMqttToken) {
                        com.aliyun.alink.linksdk.channel.core.b.a.b("MqttNet", "dynamicRegister mqtt connect onSuccess");
                    }
                });
            } catch (MqttException e11) {
                com.aliyun.alink.linksdk.channel.core.b.a.d("MqttNet", " dynamicRegister mqtt connect error,e" + e11.toString());
                e11.printStackTrace();
                if (iOnCallListener != null) {
                    AError aError5 = new AError();
                    aError5.setCode(e11.getReasonCode());
                    aError5.setMsg("dynamicRegister mqtt connect exception, " + e11.toString());
                    iOnCallListener.onFailed(null, aError5);
                }
            } catch (Exception e12) {
                com.aliyun.alink.linksdk.channel.core.b.a.d("MqttNet", "dynamicRegister mqtt connect error,e" + e12.toString());
                e12.printStackTrace();
                if (iOnCallListener != null) {
                    AError aError6 = new AError();
                    if (NetTools.isAvailable(context)) {
                        aError6.setCode(4201);
                        aError6.setMsg("dynamicRegister mqtt connect exception. " + e12.toString());
                    } else {
                        aError6.setCode(4101);
                        aError6.setMsg("dynamicRegister mqtt connect exception, invalid network. " + e12.toString());
                    }
                    iOnCallListener.onFailed(null, aError6);
                }
            }
        } catch (Exception e13) {
            com.aliyun.alink.linksdk.channel.core.b.a.d("MqttNet", "create mqtt client error,e" + e13.toString());
            e13.printStackTrace();
            if (iOnCallListener != null) {
                AError aError7 = new AError();
                aError7.setMsg("create mqtt client error " + e13.toString());
                iOnCallListener.onFailed(null, aError7);
            }
        }
    }

    public SSLSocketFactory f() {
        return this.f15315d;
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public PersistentConnectState getConnectState() {
        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "getConnectState()");
        if (c() == null) {
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "getConnectState() client is empty");
            this.j = PersistentConnectState.DISCONNECTED;
        } else {
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "getConnectState() paho state = " + a().d());
            this.j = a().d() ? PersistentConnectState.CONNECTED : PersistentConnectState.DISCONNECTED;
        }
        return this.j;
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void init(Context context, PersistentInitParams persistentInitParams) {
        PersistentConnectState persistentConnectState;
        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "init()");
        if (this.f15318g.get() || this.f15319h.get() || (persistentConnectState = this.j) == PersistentConnectState.CONNECTING || persistentConnectState == PersistentConnectState.CONNECTED) {
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "init(), already init, ignore init call!");
            this.j = PersistentConnectState.CONNECTFAIL;
            PersistentEventDispatcher.getInstance().broadcastMessage(7, null, null, 4300, "is initing or inited.");
            return;
        }
        if (context != null && persistentInitParams != null && (persistentInitParams instanceof MqttInitParams)) {
            MqttInitParams mqttInitParams = (MqttInitParams) persistentInitParams;
            if (mqttInitParams.checkValid()) {
                if (this.f15320i.get()) {
                    com.aliyun.alink.linksdk.channel.core.b.a.d("MqttNet", "is deiniting, return");
                    this.j = PersistentConnectState.CONNECTFAIL;
                    PersistentEventDispatcher.getInstance().broadcastMessage(7, null, null, 4302, "mqtt is deiniting");
                    return;
                }
                this.f15318g.set(true);
                this.f15319h.set(false);
                this.f15313a = context;
                this.f15322m = mqttInitParams;
                LoggerFactory.setLogger(com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a.b.class.getName());
                MqttInitParams mqttInitParams2 = this.f15322m;
                MqttConfigure.productKey = mqttInitParams2.productKey;
                MqttConfigure.productSecret = mqttInitParams2.productSecret;
                MqttConfigure.deviceName = mqttInitParams2.deviceName;
                MqttConfigure.deviceSecret = mqttInitParams2.deviceSecret;
                MqttConfigure.cleanSession = !mqttInitParams2.receiveOfflineMsg;
                int i3 = mqttInitParams2.secureMode;
                MqttConfigure.SECURE_MODE = i3;
                if (i3 == 8) {
                    Id2ItlsSdk.init(context);
                }
                j();
                return;
            }
        }
        com.aliyun.alink.linksdk.channel.core.b.a.d("MqttNet", "init error ,params error");
        this.j = PersistentConnectState.CONNECTFAIL;
        PersistentEventDispatcher.getInstance().broadcastMessage(7, null, null, 4301, "init error ,params error");
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public boolean isDeiniting() {
        return this.f15320i.get();
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void openLog(boolean z10) {
        if (z10) {
            ALog.setLevel((byte) 1);
        } else {
            ALog.setLevel((byte) 4);
        }
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void reconnect() throws MqttException {
        IMqttAsyncClient iMqttAsyncClient = this.c;
        if (iMqttAsyncClient == null || !(iMqttAsyncClient instanceof MqttAsyncClient)) {
            return;
        }
        ((MqttAsyncClient) iMqttAsyncClient).reconnect();
    }

    @Override // com.aliyun.alink.linksdk.channel.core.base.INet
    public void retry(ASend aSend) {
        new com.aliyun.alink.linksdk.channel.core.persistent.mqtt.send.c().asyncSend(aSend);
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void subscribe(String str, IOnSubscribeListener iOnSubscribeListener) {
        if (TextUtils.isEmpty(str)) {
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "subscribe, topic is empty");
            return;
        }
        MqttSubscribeRequest mqttSubscribeRequest = new MqttSubscribeRequest();
        mqttSubscribeRequest.topic = str;
        mqttSubscribeRequest.isSubscribe = true;
        new com.aliyun.alink.linksdk.channel.core.persistent.mqtt.send.c().asyncSend(new com.aliyun.alink.linksdk.channel.core.persistent.mqtt.send.b(mqttSubscribeRequest, iOnSubscribeListener));
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void subscribeRrpc(String str, final IOnSubscribeRrpcListener iOnSubscribeRrpcListener) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "subscribeRrpc(),topic = " + str);
        if (TextUtils.isEmpty(str) || iOnSubscribeRrpcListener == null) {
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "subscribeRrpc(), params error");
            return;
        }
        subscribe(str, new IOnSubscribeListener() { // from class: com.aliyun.alink.linksdk.channel.core.persistent.mqtt.b.4
            @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeListener
            public boolean needUISafety() {
                return iOnSubscribeRrpcListener.needUISafety();
            }

            @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeListener
            public void onFailed(String str2, AError aError) {
                iOnSubscribeRrpcListener.onSubscribeFailed(str2, aError);
            }

            @Override // com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeListener
            public void onSuccess(String str2) {
                iOnSubscribeRrpcListener.onSubscribeSuccess(str2);
            }
        });
        if (this.k != null) {
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "subscribeRrpc(), registerRrpcListener");
            this.k.a(str, iOnSubscribeRrpcListener);
        }
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void unSubscribe(String str, IOnSubscribeListener iOnSubscribeListener) {
        if (TextUtils.isEmpty(str)) {
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "unSubscribe, topic is empty");
            return;
        }
        MqttSubscribeRequest mqttSubscribeRequest = new MqttSubscribeRequest();
        mqttSubscribeRequest.topic = str;
        mqttSubscribeRequest.isSubscribe = false;
        new com.aliyun.alink.linksdk.channel.core.persistent.mqtt.send.c().asyncSend(new com.aliyun.alink.linksdk.channel.core.persistent.mqtt.send.b(mqttSubscribeRequest, iOnSubscribeListener));
    }

    private b() {
        this.f15317f = new InputStream[6];
        this.f15318g = new AtomicBoolean(false);
        this.f15319h = new AtomicBoolean(false);
        this.f15320i = new AtomicBoolean(false);
        this.j = PersistentConnectState.DISCONNECTED;
        this.k = new com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a();
        this.f15321l = null;
        this.f15323n = new AtomicBoolean(false);
        LoggerFactory.setLogger(com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a.b.class.getName());
    }

    public PersistentInitParams b() {
        return this.f15322m;
    }

    public IMqttAsyncClient c() {
        return this.c;
    }

    public boolean d() {
        try {
            IMqttAsyncClient iMqttAsyncClient = this.c;
            if (iMqttAsyncClient != null) {
                return iMqttAsyncClient.isConnected();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public Context e() {
        return this.f15313a;
    }

    public static b a() {
        return a.f15337a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        try {
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "closeConnect " + str);
            IMqttAsyncClient iMqttAsyncClient = this.c;
            if (iMqttAsyncClient != null) {
                iMqttAsyncClient.close();
            }
        } catch (Exception e10) {
            com.aliyun.alink.linksdk.channel.core.b.a.c("MqttNet", "closeConnect e = " + e10.toString());
            e10.printStackTrace();
        }
        this.c = null;
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void destroy(long j, Object obj, Object obj2) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "destroyP() called with: quiesceTimeout = [" + j + "], userContext = [" + obj + "], callback = [" + obj2 + "] " + hashCode());
        if (obj2 instanceof IMqttActionListener) {
            final IMqttActionListener iMqttActionListener = (IMqttActionListener) obj2;
            if (this.f15318g.get()) {
                iMqttActionListener.onFailure(null, new IllegalStateException("Please wait for init done."));
                return;
            }
            this.f15318g.set(false);
            this.f15319h.set(false);
            if (this.f15320i.compareAndSet(false, true)) {
                if (c() == null) {
                    com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "destroyP(), client is null");
                    a("onClientNull -> closeConnect callback=" + iMqttActionListener);
                    this.f15320i.set(false);
                    com.aliyun.alink.linksdk.channel.core.b.a.b("MqttNet", "mqtt disconnect finished and callback=" + iMqttActionListener + " onFailure. " + hashCode());
                    iMqttActionListener.onSuccess(null);
                    return;
                }
                try {
                    MemoryPersistence memoryPersistence = this.f15314b;
                    if (memoryPersistence != null) {
                        memoryPersistence.close();
                    }
                } catch (Exception unused) {
                }
                this.f15314b = null;
                synchronized (f15311o) {
                    h();
                }
                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                try {
                    com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "destroyP->disconnect");
                    this.c.disconnect(j, obj, new IMqttActionListener() { // from class: com.aliyun.alink.linksdk.channel.core.persistent.mqtt.b.2
                        @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
                        public void onFailure(IMqttToken iMqttToken, Throwable th) {
                            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "onFailure() called with: iMqttToken = [" + iMqttToken + "], throwable = [" + th + "], callback = [" + iMqttActionListener + "]");
                            b bVar = b.this;
                            StringBuilder sb2 = new StringBuilder("onFailure -> closeConnect callback = ");
                            sb2.append(iMqttActionListener);
                            sb2.append(", hasCallback = ");
                            sb2.append(atomicBoolean);
                            bVar.a(sb2.toString());
                            if (atomicBoolean.compareAndSet(false, true)) {
                                b.this.i();
                                b.this.f15320i.set(false);
                                com.aliyun.alink.linksdk.channel.core.b.a.b("MqttNet", "mqtt disconnect finished and callback onFailure. " + hashCode());
                                IMqttActionListener iMqttActionListener2 = iMqttActionListener;
                                if (iMqttActionListener2 != null) {
                                    iMqttActionListener2.onFailure(iMqttToken, th);
                                }
                            }
                            CountDownLatch countDownLatch2 = countDownLatch;
                            if (countDownLatch2 != null) {
                                countDownLatch2.countDown();
                            }
                        }

                        @Override // org.eclipse.paho.client.mqttv3.IMqttActionListener
                        public void onSuccess(IMqttToken iMqttToken) {
                            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "onSuccess() called with: iMqttToken = [" + iMqttToken + "], callback = [" + iMqttActionListener + "]");
                            b.this.a("onSuccess -> closeConnect callback = " + iMqttActionListener + ", hasCallback = " + atomicBoolean);
                            if (atomicBoolean.compareAndSet(false, true)) {
                                b.this.i();
                                b.this.f15320i.set(false);
                                IMqttActionListener iMqttActionListener2 = iMqttActionListener;
                                if (iMqttActionListener2 != null) {
                                    iMqttActionListener2.onSuccess(iMqttToken);
                                }
                            }
                            CountDownLatch countDownLatch2 = countDownLatch;
                            if (countDownLatch2 != null) {
                                countDownLatch2.countDown();
                            }
                        }
                    });
                    com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "destroyP->disconnected");
                    try {
                        countDownLatch.await(j, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException e10) {
                        e10.printStackTrace();
                    }
                    if (atomicBoolean.compareAndSet(false, true)) {
                        a("onSuccess -> closeConnect callback = " + iMqttActionListener + ", hasCallback = " + atomicBoolean);
                        i();
                        this.f15320i.set(false);
                        com.aliyun.alink.linksdk.channel.core.b.a.b("MqttNet", "mqtt disconnect finished and callback success. " + hashCode());
                        iMqttActionListener.onSuccess(null);
                        return;
                    }
                    this.f15320i.set(false);
                    return;
                } catch (Exception e11) {
                    com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "destroyP(), error, e = " + e11.toString());
                    e11.printStackTrace();
                    a("onFailure exception -> closeConnect callback=" + iMqttActionListener + ", hasCallback = " + atomicBoolean);
                    if (atomicBoolean.compareAndSet(false, true)) {
                        this.f15320i.set(false);
                        i();
                        com.aliyun.alink.linksdk.channel.core.b.a.b("MqttNet", "mqtt disconnect finished and callback failure. " + hashCode());
                        iMqttActionListener.onFailure(null, e11);
                    }
                    countDownLatch.countDown();
                    return;
                }
            }
            iMqttActionListener.onFailure(null, new IllegalStateException("Please wait for last deiniting to finish."));
        }
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void subscribe(String str, PersisitentNetParams persisitentNetParams, IOnSubscribeListener iOnSubscribeListener) {
        if (TextUtils.isEmpty(str)) {
            com.aliyun.alink.linksdk.channel.core.b.a.a("MqttNet", "subscribe, topic is empty");
            return;
        }
        MqttSubscribeRequest mqttSubscribeRequest = new MqttSubscribeRequest();
        mqttSubscribeRequest.topic = str;
        mqttSubscribeRequest.isSubscribe = true;
        if (persisitentNetParams != null && (persisitentNetParams instanceof MqttSubscribeRequestParams)) {
            mqttSubscribeRequest.subscribeRequestParams = (MqttSubscribeRequestParams) persisitentNetParams;
        }
        new com.aliyun.alink.linksdk.channel.core.persistent.mqtt.send.c().asyncSend(new com.aliyun.alink.linksdk.channel.core.persistent.mqtt.send.b(mqttSubscribeRequest, iOnSubscribeListener));
    }

    public void a(PersistentConnectState persistentConnectState) {
        this.j = persistentConnectState;
    }

    public void a(String str, MqttMessage mqttMessage) {
        if ((!"/ext/regnwl".equals(str) && !"/ext/register".equals(str)) || mqttMessage == null || mqttMessage.getPayload() == null || this.f15321l == null) {
            return;
        }
        AResponse aResponse = new AResponse();
        aResponse.data = mqttMessage.getPayload();
        this.f15321l.onSuccess(null, aResponse);
        this.f15321l = null;
    }

    private String a(String str, boolean z10) {
        if (z10 && MqttConfigure.SECURE_MODE == 8) {
            return ",authtype=id2";
        }
        if (z10) {
            if (TextUtils.isEmpty(MqttConfigure.deviceToken) || TextUtils.isEmpty(MqttConfigure.clientId)) {
                return "";
            }
            return ",authType=connwl";
        }
        if (!TextUtils.isEmpty(str) && !f15312p[0].equals(str)) {
            if (!f15312p[1].equals(str)) {
                return "";
            }
            return ",authType=regnwl";
        }
        return ",authType=register";
    }

    private String a(Map<String, String> map, String str) {
        if (map != null && !TextUtils.isEmpty(str)) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            Arrays.sort(strArr);
            StringBuilder sb2 = new StringBuilder();
            for (String str2 : strArr) {
                if (!TmpConstant.KEY_SIGN_VALUE.equalsIgnoreCase(str2)) {
                    sb2.append(str2);
                    sb2.append(map.get(str2));
                }
            }
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes("utf-8"), MqttConfigure.SIGN_METHOD);
                Mac mac = Mac.getInstance(secretKeySpec.getAlgorithm());
                mac.init(secretKeySpec);
                return a(mac.doFinal(sb2.toString().getBytes("utf-8")));
            } catch (Exception e10) {
                com.aliyun.alink.linksdk.channel.core.b.a.d("MqttNet", "hmacSign error, e" + e10.toString());
                e10.printStackTrace();
            }
        }
        return null;
    }

    public static final String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length);
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() < 2) {
                stringBuffer.append(0);
            }
            stringBuffer.append(hexString.toUpperCase());
        }
        return stringBuffer.toString();
    }
}
