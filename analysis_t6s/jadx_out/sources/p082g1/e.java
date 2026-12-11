package p082g1;

import B4.RunnableC0163c;
import B4.z;
import Ee.b;
import Ee.l;
import Ee.m;
import Ee.n;
import Ee.p;
import T4.c;
import android.content.Context;
import android.media.AudioRecord;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.bumptech.glide.load.resource.bitmap.y;
import com.doubaosdk.doubaoagentsdk.AiAgentSdk;
import com.google.gson.Gson;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.luck.picture.lib.config.PictureMimeType;
import com.reactnativecommunity.webview.i;
import com.startburst.sdk.api.IAsrCallback;
import com.startburst.sdk.api.IConnectionCallback;
import com.startburst.sdk.api.IRegisterCallback;
import com.startburst.sdk.api.ISpeekerListCallback;
import com.startburst.sdk.api.ISplitRequestCallback;
import com.startburst.sdk.api.IStartBurstPhoneApi;
import com.startburst.sdk.api.IVoiceChatCallback;
import com.startburst.sdk.api.IVoiceCloneCallback;
import com.startburst.sdk.common.utils.SignUtils;
import com.startburst.sdk.core.auth.StartBurstAuthImpl;
import com.startburst.sdk.core.translate.FromLanguageType;
import com.startburst.sdk.core.translate.TargetLanguageType;
import com.startburst.sdk.req.LanguageType;
import com.startburst.sdk.req.TTsFormat;
import com.startburst.sdk.req.TTsType;
import com.startburst.sdk.req.VcData;
import com.startburst.sdk.req.VcRequest;
import com.startburst.sdk.req.VcSpeeker;
import java.io.File;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.OkHttpClient;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.logging.HttpLoggingInterceptor;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import p013b.f;
import p169n2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements IStartBurstPhoneApi {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f30468i = new e();
    public static final String j = "StartBurstApiImpl";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f30469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f30470b;
    public final OkHttpClient c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IVoiceChatCallback f30473f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f30471d = new b(this, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IConnectionCallback f30472e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f30474g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f30475h = new ArrayList();

    public e() {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new i(7));
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        if (this.c == null) {
            this.c = new OkHttpClient.Builder().addInterceptor(httpLoggingInterceptor).build();
        }
    }

    public static String a(String str, String str2, String str3, String str4) {
        String str5 = j;
        try {
            String str6 = "deviceName" + str2 + "productKey" + str3 + "random" + str4;
            a.b(str5, " signContent = ".concat(str6));
            return SignUtils.hmacSHA256(str, str6);
        } catch (Exception e10) {
            a.b(str5, "Error generating sign: " + e10.getMessage());
            return "";
        }
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void cancleSplitRequest() {
        p pVarA = p.a();
        RealEventSource realEventSource = pVarA.f1542g;
        if (realEventSource != null) {
            realEventSource.cancel();
            pVarA.f1542g = null;
        }
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void connect(String str, String str2, String str3, String str4) {
        if (!TextUtils.equals(str, Oe.b.f3949i)) {
            Oe.b.k = null;
            Oe.b.f3951m = 0L;
            Oe.b.f3950l = null;
            Oe.b.f3948h = false;
        }
        Oe.b.f3949i = str;
        Oe.b.j = str2;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            messageDigest.update(str2.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            String str5 = j;
            a.b(str5, "decodeStr..." + str4);
            String[] strArrSplit = str4.split("&");
            byte[] bArrR = p078fc.b.r(strArrSplit[1]);
            byte[] bArrR2 = p078fc.b.r(strArrSplit[0]);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDigest, "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArrR));
            Oe.b.f3950l = p078fc.b.s(cipher.doFinal(bArrR2));
            a.b(str5, "ds..." + Oe.b.f3950l);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str6 = Oe.b.j;
            String str7 = Oe.b.f3949i;
            String str8 = String.format("clientId%s.%sdeviceName%sproductKey%stimestamp%d", str6, str7, str7, str6, Long.valueOf(jCurrentTimeMillis));
            a.b(str5, "signContent = ".concat(str8));
            p078fc.b.g(Oe.b.f3950l, str5, new StringBuilder("AliLpImpl.deviceSecret = "));
            String strHmacSHA256 = SignUtils.hmacSHA256(Oe.b.f3950l, str8);
            a.b(str5, "sign = " + strHmacSHA256);
            StartBurstAuthImpl.getInstance().getTokenInfo(str2, str, strHmacSHA256, "hmacsha256", jCurrentTimeMillis, new c(this, str2, str));
        } catch (Exception e10) {
            e10.printStackTrace();
            IConnectionCallback iConnectionCallback = this.f30472e;
            if (iConnectionCallback != null) {
                iConnectionCallback.onIotConnectFailure("ds decode fail", -1001);
            }
        }
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final List getChatCache() {
        return Tb.b.a(VcData.class, A3.a.u0().v0("key_msg_cache"));
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void getVcSpeekerList(ISpeekerListCallback iSpeekerListCallback) {
        if (!Oe.b.f3948h) {
            a.b(j, "not Authentication-");
            if (iSpeekerListCallback != null) {
                iSpeekerListCallback.onResult(new ArrayList());
                return;
            }
            return;
        }
        n nVarA = n.a();
        if (!Oe.b.f3948h) {
            nVarA.getClass();
            if (iSpeekerListCallback != null) {
                iSpeekerListCallback.onResult(new ArrayList());
                return;
            }
            return;
        }
        nVarA.f1533z = iSpeekerListCallback;
        VcRequest vcRequest = new VcRequest();
        vcRequest.setType("speakerList");
        String json = new Gson().toJson(vcRequest);
        a.b("VoiceChatWs", "getSpeekerList--" + json);
        nVarA.f(json);
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final String getVoiceCloneText() {
        if (m.f1497q == null) {
            m.f1497q = new m();
        }
        m mVar = m.f1497q;
        mVar.getClass();
        String[] strArr = mVar.f1500d;
        String str = strArr[new Random().nextInt(strArr.length)];
        mVar.f1506l = str;
        return str;
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final boolean hasAuthentication() {
        return Oe.b.f3948h;
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void register(String str, String str2, byte[] bArr, byte[] bArr2, IRegisterCallback iRegisterCallback) {
        Oe.b.f3949i = str;
        Oe.b.j = str2;
        Arrays.toString(bArr);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            messageDigest.update(str2.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDigest, "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr2));
            byte[] bArrR = p078fc.b.r(p078fc.b.s(cipher.doFinal(bArr)));
            SecretKeySpec secretKeySpec2 = new SecretKeySpec(bArrDigest, "AES");
            Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher2.init(2, secretKeySpec2, new IvParameterSpec(bArrDigest));
            String strS = p078fc.b.s(cipher2.doFinal(bArrR));
            String strValueOf = String.valueOf(System.currentTimeMillis());
            Oe.a.f3940g = strValueOf;
            String strA = a(strS, str, str2, strValueOf);
            a.b(j, "sign = " + strA);
            StartBurstAuthImpl.getInstance().registDevice(str2, str, Oe.a.f3940g, strA, "hmacsha256", new y(26, iRegisterCallback, str2));
        } catch (Exception e10) {
            e10.printStackTrace();
            IConnectionCallback iConnectionCallback = this.f30472e;
            if (iConnectionCallback != null) {
                iConnectionCallback.onIotConnectFailure(e10.getMessage(), -1003);
            }
        }
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void release() {
        a.b(j, "release 456");
        f.a().d();
        AiAgentSdk.getInstance().closeBtMsg();
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void setConnectionCallback(IConnectionCallback iConnectionCallback) {
        this.f30472e = iConnectionCallback;
        Oe.b.a(this.f30469a).addLpConnectStateCallback(this.f30471d);
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void setVcSpeeker(VcSpeeker vcSpeeker) {
        if (!Oe.b.f3948h) {
            a.b(j, "not Authentication-");
            return;
        }
        n nVarA = n.a();
        nVarA.getClass();
        a.b("VoiceChatWs", "setVcSpeeker--" + new Gson().toJson(vcSpeeker));
        if (Oe.b.f3948h) {
            nVarA.f1523n = System.currentTimeMillis() + "";
            nVarA.f1512A = vcSpeeker;
        }
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void setiVoiceCloneCallback(IVoiceCloneCallback iVoiceCloneCallback) {
        if (m.f1497q == null) {
            m.f1497q = new m();
        }
        m.f1497q.f1510p = iVoiceCloneCallback;
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void setupVoiceChatCallback(IVoiceChatCallback iVoiceChatCallback) {
        this.f30473f = iVoiceChatCallback;
        b.a().f30457b = iVoiceChatCallback;
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void startPhoneRecordAsr() {
        startPhoneRecordAsr(null);
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void startPhoneVoiceChat() {
        if (!Oe.b.f3948h) {
            a.b(j, "not Authentication-");
            IVoiceChatCallback iVoiceChatCallback = this.f30473f;
            if (iVoiceChatCallback != null) {
                iVoiceChatCallback.onError(1002, "not Authentication start fail ");
                return;
            }
            return;
        }
        b bVarA = b.a();
        if (c.a(bVarA.f30456a, "android.permission.RECORD_AUDIO") != 0) {
            IVoiceChatCallback iVoiceChatCallback2 = bVarA.f30457b;
            if (iVoiceChatCallback2 != null) {
                iVoiceChatCallback2.onError(1000, "没有授予录音权限");
                return;
            }
            return;
        }
        if (!n.a().f1527r) {
            Me.c.a().b(bVarA.f30456a);
            return;
        }
        a.b("PhoneVoiceChatManager", "VoiceChatWs is starting...");
        IVoiceChatCallback iVoiceChatCallback3 = bVarA.f30457b;
        if (iVoiceChatCallback3 != null) {
            iVoiceChatCallback3.onError(1001, "VoiceChat is starting");
        }
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void startVoiceClone() {
        if (!Oe.b.f3948h) {
            a.b(j, "startVoiceClone-not Authentication-");
            return;
        }
        if (Me.a.f3483f == null) {
            synchronized (Me.a.class) {
                try {
                    if (Me.a.f3483f == null) {
                        Me.a.f3483f = new Me.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Me.a aVar = Me.a.f3483f;
        Context context = this.f30469a;
        aVar.getClass();
        aVar.f3484a = AudioRecord.getMinBufferSize(ErrorCode.ERROR_TTS_INVALID_PARA, 16, 2);
        Log.d("AudioCloneRecorderMan", "bufferSize--" + aVar.f3484a);
        if (c.a(context, "android.permission.RECORD_AUDIO") != 0) {
            Log.d("AudioCloneRecorderMan", "startRecording--no Permission");
        } else {
            aVar.c = new AudioRecord(7, ErrorCode.ERROR_TTS_INVALID_PARA, 16, 2, aVar.f3484a);
            Thread thread = (Thread) aVar.f3486d;
            if (thread != null) {
                thread.interrupt();
                aVar.f3486d = null;
            }
            Thread thread2 = (Thread) aVar.f3486d;
            if (thread2 != null) {
                thread2.interrupt();
                aVar.f3486d = null;
            }
            if (((AudioRecord) aVar.c) != null) {
                aVar.f3485b = true;
                Log.d("AudioCloneRecorderMan", "startRecording--");
                Thread thread3 = new Thread(new RunnableC0163c(aVar, 12), "AudioRecorderThread");
                aVar.f3486d = thread3;
                thread3.start();
            }
        }
        if (m.f1497q == null) {
            m.f1497q = new m();
        }
        m.f1497q.a();
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void stopPhoneRecordAsr() {
        a.b(j, "stop Phone record asr...");
        l lVar = this.f30470b;
        if (lVar == null || !lVar.c) {
            return;
        }
        lVar.c = false;
        try {
            lVar.f1490b.join();
        } catch (InterruptedException e10) {
            e10.printStackTrace();
        }
        new Thread(new z(lVar, 3)).start();
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void stopPhoneVoiceChat() {
        if (!Oe.b.f3948h) {
            a.b(j, "not Authentication-");
            IVoiceChatCallback iVoiceChatCallback = this.f30473f;
            if (iVoiceChatCallback != null) {
                iVoiceChatCallback.onError(1002, "not Authentication stop fail ");
                return;
            }
            return;
        }
        b bVarA = b.a();
        bVarA.getClass();
        Me.c.a().d();
        bVarA.f30461g.removeMessages(104);
        bVarA.c.c();
        n.a().h();
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void stopVoiceClone() {
        AudioRecord audioRecord;
        File filesDir;
        String absolutePath;
        if (!Oe.b.f3948h) {
            a.b(j, "stopVoiceClone-not Authentication-");
            return;
        }
        if (m.f1497q == null) {
            m.f1497q = new m();
        }
        m mVar = m.f1497q;
        mVar.getClass();
        HashMap map = new HashMap();
        map.put("type", "finish");
        String json = new Gson().toJson(map);
        a.b("VoiceCloneWs", "finishSendJson--" + json);
        mVar.c(json);
        mVar.k = true;
        mVar.f1507m = false;
        byte[] bArr = mVar.f1505i;
        String strM = o.m(new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date(System.currentTimeMillis())), PictureMimeType.MP3);
        StringBuilder sb2 = new StringBuilder();
        A3.a aVarU0 = A3.a.u0();
        if (TextUtils.isEmpty((String) aVarU0.c)) {
            StringBuilder sb3 = new StringBuilder();
            if (((Context) aVarU0.f49b) == null) {
                absolutePath = "";
            } else {
                if (!Environment.getExternalStorageState().equals("mounted") || (filesDir = ((Context) aVarU0.f49b).getExternalFilesDir(null)) == null) {
                    filesDir = ((Context) aVarU0.f49b).getFilesDir();
                }
                absolutePath = filesDir.getAbsolutePath();
            }
            aVarU0.c = d1.p(absolutePath, "/startburstsdk/", sb3);
        }
        String strU = o.u(sb2, (String) aVarU0.c, "device/vc/", strM);
        File file = new File(strU);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
        }
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(strU);
            fileOutputStream.write(bArr, 0, bArr.length);
            fileOutputStream.close();
            fileOutputStream.flush();
            mVar.f1505i = new byte[0];
        } catch (Exception e10) {
            a.b("VoiceCloneWs", "saveLog--" + e10.getMessage());
            e10.getMessage();
        }
        if (Me.a.f3483f == null) {
            synchronized (Me.a.class) {
                try {
                    if (Me.a.f3483f == null) {
                        Me.a.f3483f = new Me.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Me.a aVar = Me.a.f3483f;
        aVar.getClass();
        a.b("AudioCloneRecorderMan", "stopRecording--");
        if (!aVar.f3485b || (audioRecord = (AudioRecord) aVar.c) == null) {
            return;
        }
        aVar.f3485b = false;
        audioRecord.stop();
        ((AudioRecord) aVar.c).release();
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void summaryBytextWithSplit(String str, ISplitRequestCallback iSplitRequestCallback) {
        if (Oe.b.f3948h) {
            p pVarA = p.a();
            pVarA.f1543h = iSplitRequestCallback;
            J.c.c(pVarA.f1538b, new Ee.o(pVarA, str));
        } else {
            a.b(j, "summaryBytextWithSplit-not Authentication-");
            if (iSplitRequestCallback != null) {
                iSplitRequestCallback.onError(1002, "Not Authentication");
            }
        }
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void translateBytextWithSplit(String str, LanguageType languageType, LanguageType languageType2, ISplitRequestCallback iSplitRequestCallback) {
        if (Oe.b.f3948h) {
            p.a().b(str, languageType, languageType2, iSplitRequestCallback);
            return;
        }
        a.b(j, "translateBytextWithSplit-not Authentication-");
        if (iSplitRequestCallback != null) {
            iSplitRequestCallback.onError(1002, "Not Authentication");
        }
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void startPhoneRecordAsr(IAsrCallback iAsrCallback) {
        startPhoneRecordAsr(false, LanguageType.ZH_CN, LanguageType.EN_US, iAsrCallback);
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void startPhoneRecordAsr(boolean z10, LanguageType languageType, LanguageType languageType2, IAsrCallback iAsrCallback) {
        startPhoneRecordAsr(z10, languageType, languageType2, false, TTsFormat.MP3, TTsType.STREAM, null, 1.0f, iAsrCallback);
    }

    @Override // com.startburst.sdk.api.IStartBurstPhoneApi
    public final void startPhoneRecordAsr(boolean z10, LanguageType languageType, LanguageType languageType2, boolean z11, TTsFormat tTsFormat, TTsType tTsType, String str, float f10, IAsrCallback iAsrCallback) {
        String str2 = j;
        a.b(str2, "start Phone record asr...");
        if (z10) {
            if (languageType == null || languageType2 == null) {
                if (iAsrCallback != null) {
                    iAsrCallback.onRecordError(1001, "语言类型为空");
                    return;
                }
                return;
            }
            LanguageType languageType3 = LanguageType.AUTO;
            if (languageType == languageType3 || languageType2 == languageType3) {
                if (languageType != languageType2) {
                    if (iAsrCallback != null) {
                        iAsrCallback.onRecordError(1001, "AUTO 时源语言与目标语言都必须为AUTO");
                        return;
                    }
                    return;
                }
            } else if (languageType.getLanguage().equals(languageType2.getLanguage())) {
                if (iAsrCallback != null) {
                    iAsrCallback.onRecordError(1001, "语言类型不能相同");
                    return;
                }
                return;
            } else if (!FromLanguageType.ALL.contains(languageType)) {
                if (iAsrCallback != null) {
                    iAsrCallback.onRecordError(1001, "源语言错误，不在列表中");
                    return;
                }
                return;
            } else if (!TargetLanguageType.ALL.contains(languageType2)) {
                if (iAsrCallback != null) {
                    iAsrCallback.onRecordError(1001, "目标语言错误，不在列表中");
                    return;
                }
                return;
            }
        }
        if (c.a(this.f30469a, "android.permission.RECORD_AUDIO") != 0) {
            if (iAsrCallback != null) {
                iAsrCallback.onRecordError(1000, "没有授予录音权限");
                return;
            }
            return;
        }
        if (!Oe.b.f3948h) {
            a.b(str2, "startPhoneRecordAsr-not Authentication-");
            if (iAsrCallback != null) {
                iAsrCallback.onRecordError(1002, "Not Authentication");
                return;
            }
            return;
        }
        if (Ee.a.a().f1439n) {
            a.b(str2, "asr is starting...");
            return;
        }
        if (this.f30470b == null) {
            this.f30470b = new l();
        }
        if (Ee.a.a() != null) {
            this.f30474g.clear();
            this.f30475h.clear();
            Ee.a.a().c(z10, languageType.getLanguage(), languageType2.getLanguage(), z11, tTsType.getValue(), tTsFormat.getType(), str, "raw", null, f10, new d(this, iAsrCallback, z11));
        }
        this.f30470b.a(new com.ugreen.unisdk.h6magic.custom.ota.e(iAsrCallback, 5));
    }
}
