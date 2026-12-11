package Ee;

import B4.C0165e;
import B4.z;
import android.content.Context;
import android.text.TextUtils;
import com.doubaosdk.doubaoagentsdk.AiAgentSdk;
import com.doubaosdk.doubaoagentsdk.callback.BtMsgCallback;
import com.doubaosdk.doubaoagentsdk.callback.IFileSaveCallback;
import com.doubaosdk.doubaoagentsdk.callback.OnBtInitStateListener;
import com.google.gson.Gson;
import com.realsil.sdk.bbpro.params.Mmi;
import com.startburst.sdk.api.IAsrCallback;
import com.startburst.sdk.api.IConnectionCallback;
import com.startburst.sdk.api.ISpeekerListCallback;
import com.startburst.sdk.api.ISplitRequestCallback;
import com.startburst.sdk.api.IStartBurstDeviceApi;
import com.startburst.sdk.api.ITextSummaryCallback;
import com.startburst.sdk.api.ITextToImageCallback;
import com.startburst.sdk.api.IVoiceChatCallback;
import com.startburst.sdk.api.OnDeviceRecordStateListener;
import com.startburst.sdk.core.feed.aigc.TextToImageManager;
import com.startburst.sdk.req.LanguageType;
import com.startburst.sdk.req.TTsFormat;
import com.startburst.sdk.req.TTsType;
import com.startburst.sdk.req.VcRequest;
import com.startburst.sdk.req.VcSpeeker;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.sse.RealEventSource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements IStartBurstDeviceApi {
    public static final d j = new d();
    public static final String k = "StartBurstApiImpl";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f1447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f1448b;
    public int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f1449d = new b(this, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IConnectionCallback f1450e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f1451f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f1452g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f1453h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Gson f1454i = new Gson();

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void cancelTextToImage(String str) {
        TextToImageManager.getInstance().cancelTextToImage(str);
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void cancleSummaryBytext() {
        p pVarA = p.a();
        RealEventSource realEventSource = pVarA.f1542g;
        if (realEventSource != null) {
            realEventSource.cancel();
            pVarA.f1542g = null;
        }
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void cancleTranslateSplit() {
        p pVarA = p.a();
        RealEventSource realEventSource = pVarA.f1542g;
        if (realEventSource != null) {
            realEventSource.cancel();
            pVarA.f1542g = null;
        }
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void enableSpeakerSeparate(boolean z10) {
        a.a().f1434g = z10;
        if (h.f1460q == null) {
            h.f1460q = new h();
        }
        h.f1460q.f1466g = z10;
        if (i.f1474q == null) {
            i.f1474q = new i();
        }
        i.f1474q.f1480g = z10;
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final List getChatCache() {
        return null;
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final String getDeviceName() {
        return Oe.b.f3949i;
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void getVcSpeekerList(ISpeekerListCallback iSpeekerListCallback) {
        if (!Oe.b.f3948h) {
            p169n2.a.b(k, "not Authentication-");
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
        p169n2.a.b("VoiceChatWs", "getSpeekerList--" + json);
        nVarA.f(json);
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final boolean hasAuthentication() {
        return Oe.b.f3948h;
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void initBtHandler(OnBtInitStateListener onBtInitStateListener) {
        Oe.b.f3951m = 0L;
        Oe.b.k = null;
        Oe.b.f3953o = null;
        Oe.b.j = null;
        Oe.b.f3949i = null;
        Oe.b.f3950l = null;
        Oe.b.f3948h = false;
        AiAgentSdk.getInstance().initBtMsg(onBtInitStateListener);
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final boolean isConnected() {
        return Oe.b.a(this.f1447a).f3954a;
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void queryByTaskId(String str, ITextToImageCallback iTextToImageCallback) {
        TextToImageManager.getInstance().queryByTaskId(str, iTextToImageCallback);
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void release() {
        p169n2.a.b(k, "release 123");
        Oe.b.a(this.f1447a).disconnect();
        p013b.f.a().d();
        AiAgentSdk.getInstance().closeBtMsg();
        n.a().b(1002, this.f1447a);
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void setAsrResultType(int i3) {
        this.c = i3;
        p013b.f.a().f13735E = i3;
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void setBtMsgCallBack(BtMsgCallback btMsgCallback) {
        AiAgentSdk.getInstance().setBtMsgCallback(btMsgCallback);
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void setConnectionCallback(IConnectionCallback iConnectionCallback) {
        this.f1450e = iConnectionCallback;
        Oe.b.a(this.f1447a).addLpConnectStateCallback(this.f1449d);
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void setDeviceAsrCallback(IAsrCallback iAsrCallback) {
        p013b.f.a().f13732B = iAsrCallback;
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void setDeviceTranslateLanguage(LanguageType languageType, LanguageType languageType2) {
        p013b.f fVarA = p013b.f.a();
        fVarA.getClass();
        fVarA.c = languageType.getLanguage();
        fVarA.f13742d = languageType2.getLanguage();
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void setOnDeviceRecordStateListener(OnDeviceRecordStateListener onDeviceRecordStateListener) {
        p013b.f.a().f13752p = onDeviceRecordStateListener;
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void setVcSpeeker(VcSpeeker vcSpeeker) {
        n nVarA = n.a();
        nVarA.getClass();
        p169n2.a.b("VoiceChatWs", "setVcSpeeker--" + new Gson().toJson(vcSpeeker));
        if (Oe.b.f3948h) {
            nVarA.f1523n = System.currentTimeMillis() + "";
            nVarA.f1512A = vcSpeeker;
        }
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void setVoiceChatLanguage(LanguageType languageType) {
        n.a().f1530u = languageType;
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void setupVoiceChatCallback(IVoiceChatCallback iVoiceChatCallback) {
        n.a().f1532y = iVoiceChatCallback;
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void startA2DPTranslate(LanguageType languageType, LanguageType languageType2) {
        setDeviceTranslateLanguage(languageType, languageType2);
        p013b.f.a().getClass();
        p169n2.a.b("AsrBtDataManager", "startA2DPTranslate--");
        p094h1.a.a().h(72, new byte[]{48, 0});
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void startDeviceRecord(int i3) {
        p013b.f.a().b(i3, null);
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void startPlayTtsAudio(int i3) {
        p013b.m mVarA = p013b.m.a();
        mVarA.getClass();
        p169n2.a.b("VoiceChatBtDataManager", "startPlayAudio ttsDialogId -> " + i3);
        p169n2.a.b("VoiceChatBtDataManager", "MSG_TTS_START--, current dialogId -> " + mVarA.f13773f + ", ttsDialogId -> " + i3);
        int i10 = mVarA.f13773f;
        if (i10 != i3) {
            return;
        }
        mVarA.f13771d = true;
        p094h1.a.a().h(74, p078fc.b.j(new byte[]{8, 0}, p078fc.b.q(i10, 4)));
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void startRecordAsr() {
        startRecordAsr(null);
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void startTextToImage(String str, int i3, int i10, int i11, ITextToImageCallback iTextToImageCallback) {
        TextToImageManager.getInstance().startTextToImage(str, i3, i10, i11, iTextToImageCallback);
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void stopA2DPTranslate() {
        p013b.f.a().getClass();
        p169n2.a.b("AsrBtDataManager", "stopA2DPTranslate--");
        p094h1.a.a().h(72, new byte[]{Mmi.AU_MMI_AV_PLAY_PAUSE, 0});
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void stopDeviceRecord(int i3) {
        p013b.f fVarA = p013b.f.a();
        fVarA.getClass();
        p169n2.a.b("AsrBtDataManager", "stopDeviceRecord, type = " + i3);
        if (!p094h1.a.a().f30748p) {
            IAsrCallback iAsrCallback = fVarA.f13732B;
            if (iAsrCallback != null) {
                iAsrCallback.onRecordError(1003, "Device Not Init");
                return;
            }
            return;
        }
        byte[] bArr = new byte[2];
        if (i3 == 1) {
            bArr[0] = 2;
        } else if (i3 == 3) {
            bArr[0] = Mmi.AU_MMI_AV_PLAY_PAUSE;
        } else {
            bArr[0] = 14;
        }
        bArr[1] = 0;
        p094h1.a.a().h(72, bArr);
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void stopPlayTtsAudio(int i3) {
        p013b.m mVarA = p013b.m.a();
        mVarA.getClass();
        p169n2.a.b("VoiceChatBtDataManager", "stopPlayAudio ttsDialogId -> " + i3);
        p169n2.a.b("VoiceChatBtDataManager", "MSG_TTS_END--, current dialogId -> " + mVarA.f13773f + ", ttsDialogId -> " + i3);
        int i10 = mVarA.f13773f;
        if (i10 != i3) {
            return;
        }
        p094h1.a.a().h(74, p078fc.b.j(new byte[]{10, 0}, p078fc.b.q(i10, 4)));
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void stopRecordAsr() {
        p169n2.a.b(k, "stop record asr...");
        l lVar = this.f1448b;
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

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void stopVoiceChat(int i3) {
        p013b.m mVarA = p013b.m.a();
        mVarA.getClass();
        p169n2.a.b("VoiceChatBtDataManager", "stopVoiceChat");
        p094h1.a.a().h(74, p078fc.b.j(new byte[]{6, 0}, p078fc.b.q(i3, 4)));
        n.a().h();
        mVarA.f13771d = false;
        mVarA.f13772e = false;
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void summaryByText(String str, LanguageType languageType, ITextSummaryCallback iTextSummaryCallback) {
        StringBuilder sbS = D0.c.s("summaryByText--", str, "--");
        sbS.append(p013b.o.a().f13781d);
        p169n2.a.b(k, sbS.toString());
        if (p013b.o.a().f13781d) {
            if (iTextSummaryCallback != null) {
                iTextSummaryCallback.onError(1001, "有任务进行中");
            }
        } else if (!Oe.b.f3948h) {
            if (iTextSummaryCallback != null) {
                iTextSummaryCallback.onError(1002, "Not Authentication");
            }
        } else {
            p013b.o oVarA = p013b.o.a();
            C0165e c0165e = new C0165e(iTextSummaryCallback, 1);
            oVarA.f13781d = true;
            oVarA.f13785h = c0165e;
            J.c.c(oVarA.f13783f, new p013b.h(oVarA, str));
        }
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void summaryBytextWithSplit(String str, ISplitRequestCallback iSplitRequestCallback) {
        if (Oe.b.f3948h) {
            p pVarA = p.a();
            pVarA.f1543h = iSplitRequestCallback;
            J.c.c(pVarA.f1538b, new o(pVarA, str));
        } else if (iSplitRequestCallback != null) {
            iSplitRequestCallback.onError(1002, "Not Authentication");
        }
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void translateByText(String str, LanguageType languageType, LanguageType languageType2, ITextSummaryCallback iTextSummaryCallback) {
        if (p013b.o.a().f13781d) {
            if (iTextSummaryCallback != null) {
                iTextSummaryCallback.onError(1001, "有任务进行中");
            }
        } else {
            if (!Oe.b.f3948h) {
                if (iTextSummaryCallback != null) {
                    iTextSummaryCallback.onError(1002, "Not Authentication");
                    return;
                }
                return;
            }
            p013b.o oVarA = p013b.o.a();
            G1.b bVar = new G1.b(iTextSummaryCallback, 3);
            oVarA.f13781d = true;
            oVarA.f13785h = bVar;
            oVarA.f13786i = true;
            oVarA.k = languageType2;
            oVarA.j = languageType;
            J.c.c(oVarA.f13783f, new p013b.h(oVarA, str));
        }
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void translateBytextWithSplit(String str, LanguageType languageType, LanguageType languageType2, ISplitRequestCallback iSplitRequestCallback) {
        if (Oe.b.f3948h) {
            p.a().b(str, languageType, languageType2, iSplitRequestCallback);
        } else if (iSplitRequestCallback != null) {
            iSplitRequestCallback.onError(1002, "Not Authentication");
        }
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void startDeviceRecord(int i3, String str) {
        p013b.f.a().b(i3, str);
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void startRecordAsr(IAsrCallback iAsrCallback) {
        startRecordAsr(false, LanguageType.ZH_CN, LanguageType.EN_US, 1.0f, iAsrCallback);
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void startDeviceRecord(int i3, boolean z10, LanguageType languageType, LanguageType languageType2, boolean z11, TTsFormat tTsFormat, TTsType tTsType, float f10, String str) {
        p013b.f fVarA = p013b.f.a();
        fVarA.getClass();
        p169n2.a.b("AsrBtDataManager", "startDeviceRecord-2-");
        if (!Oe.b.f3948h) {
            IAsrCallback iAsrCallback = fVarA.f13732B;
            if (iAsrCallback != null) {
                iAsrCallback.onRecordError(1002, "Not Authentication");
                return;
            }
            return;
        }
        if (!p094h1.a.a().f30748p) {
            IAsrCallback iAsrCallback2 = fVarA.f13732B;
            if (iAsrCallback2 != null) {
                iAsrCallback2.onRecordError(1003, "Device Not Init");
                return;
            }
            return;
        }
        fVarA.c = languageType.getLanguage();
        fVarA.f13742d = languageType2.getLanguage();
        fVarA.x = z10;
        fVarA.w = z11;
        fVarA.f13759y = tTsFormat;
        fVarA.f13760z = tTsType;
        fVarA.f13731A = str;
        byte[] bArr = new byte[2];
        if (i3 == 1) {
            bArr[0] = 0;
        } else if (i3 == 2) {
            bArr[0] = 12;
        }
        bArr[1] = 0;
        p094h1.a.a().h(72, bArr);
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void startRecordAsr(boolean z10, LanguageType languageType, LanguageType languageType2, float f10, IAsrCallback iAsrCallback) {
        startRecordAsr(z10, languageType, languageType2, false, TTsFormat.MP3, TTsType.STREAM, null, f10, iAsrCallback);
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void startRecordAsr(boolean z10, LanguageType languageType, LanguageType languageType2, boolean z11, TTsFormat tTsFormat, TTsType tTsType, String str, float f10, IAsrCallback iAsrCallback) {
        String language;
        String language2;
        String str2;
        String str3 = k;
        p169n2.a.b(str3, "start record asr...");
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
            }
        }
        if (T4.c.a(this.f1447a, "android.permission.RECORD_AUDIO") != 0) {
            if (iAsrCallback != null) {
                iAsrCallback.onRecordError(1000, "没有授予录音权限");
                return;
            }
            return;
        }
        if (!Oe.b.f3948h) {
            if (iAsrCallback != null) {
                iAsrCallback.onRecordError(1002, "Not Authentication ");
                return;
            }
            return;
        }
        if (a.a().f1439n) {
            p169n2.a.b(str3, "is starting...");
            return;
        }
        if (this.f1448b == null) {
            this.f1448b = new l();
        }
        if (a.a() != null) {
            this.f1451f.clear();
            this.f1452g.clear();
            String str4 = "";
            this.f1453h = "";
            if (languageType == null || languageType2 == null) {
                language = "";
                language2 = language;
            } else {
                language = languageType.getLanguage();
                language2 = languageType2.getLanguage();
            }
            if (TextUtils.isEmpty(language) || TextUtils.isEmpty(language2)) {
                str2 = "";
            } else {
                str4 = language2;
                str2 = language;
            }
            a.a().c(z10, str2, str4, z11, tTsType.getValue(), tTsFormat.getType(), str, "raw", null, f10, new c(this, iAsrCallback, z10, z11));
        }
        this.f1448b.a(new G1.d(iAsrCallback, 5));
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void cancleFileTask() {
    }

    @Override // com.startburst.sdk.api.IStartBurstDeviceApi
    public final void setAudioSaveCallback(IFileSaveCallback iFileSaveCallback) {
    }
}
