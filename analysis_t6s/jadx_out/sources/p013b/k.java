package p013b;

import C4.w;
import Ee.n;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.startburst.sdk.api.BaseOpusDecoder;
import com.startburst.sdk.api.IVoiceChatCallback;
import com.startburst.sdk.req.VcRequest;
import p078fc.b;
import p144l1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f13766a;

    public k(l lVar) {
        this.f13766a = lVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        a aVar;
        l lVar = this.f13766a;
        m mVar = lVar.f13768b;
        super.handleMessage(message);
        p058e3.a.c(new StringBuilder("handleMessage, msg.what -> "), message.what, "VoiceChatBtDataManager");
        Object obj = message.obj;
        byte[] bArr = null;
        int iIntValue = -1;
        if (obj instanceof a) {
            aVar = (a) obj;
            w wVar = aVar.f35446b;
            if (wVar != null) {
                bArr = wVar.f646b;
            }
        } else {
            iIntValue = obj instanceof Integer ? ((Integer) obj).intValue() : -1;
            aVar = null;
        }
        int i3 = message.what;
        if (i3 == 0) {
            p169n2.a.b("VoiceChatBtDataManager", "receiver--data--MSG_START");
            byte[] bArr2 = new byte[3];
            bArr2[0] = 1;
            if ((bArr[1] & 255) == 1) {
                int i10 = bArr[2] & 255;
                String str = lVar.f13767a[i10];
                mVar.f13771d = true;
                String str2 = (i10 == 1 || i10 == 2) ? "opus" : "raw";
                int i11 = bArr[3] & 255;
                byte[] bArr3 = new byte[2];
                System.arraycopy(bArr, 4, bArr3, 0, 2);
                int iV = b.v(bArr3);
                byte[] bArr4 = new byte[4];
                System.arraycopy(bArr, 6, bArr4, 0, 4);
                mVar.f13773f = b.v(bArr4);
                n.a().c(mVar.f13773f, str, str2, i11, iV);
                bArr2[1] = 0;
                mVar.f13772e = true;
                int length = bArr.length - 1;
                System.arraycopy(bArr, 1, new byte[length], 0, length);
                mVar.f13775h = i11;
                mVar.f13776i = iV;
                BaseOpusDecoder baseOpusDecoder = mVar.f13774g;
                if (baseOpusDecoder == null) {
                    p169n2.a.b("VoiceChatBtDataManager", "opusDecoder is null");
                } else {
                    baseOpusDecoder.setPCMDataListener(new j(mVar));
                }
            } else {
                bArr2[1] = 1;
            }
            bArr2[1] = 0;
            p094h1.a.a().e(74, aVar.f35445a.f13865d, bArr2);
            return;
        }
        if (i3 == 2) {
            p169n2.a.b("VoiceChatBtDataManager", "receiver--data--MSG_SEND_AUDIO");
            int length2 = bArr.length - 1;
            byte[] bArr5 = new byte[length2];
            System.arraycopy(bArr, 1, bArr5, 0, length2);
            mVar.c = b.i(mVar.c, bArr5);
            int i12 = mVar.f13775h;
            int i13 = i12 != 0 ? (mVar.f13776i * 2) / i12 : 16;
            int i14 = 7680 / i13;
            p169n2.a.b("VoiceChatBtDataManager", "audioChannels--1");
            p169n2.a.b("VoiceChatBtDataManager", "audioSendIntervalMs--240");
            p169n2.a.b("VoiceChatBtDataManager", "opusInputPackageSize--" + mVar.f13775h);
            p169n2.a.b("VoiceChatBtDataManager", "opusOutputPackageSize--" + mVar.f13776i);
            p169n2.a.b("VoiceChatBtDataManager", "pcmToOpusRate--" + i13);
            p169n2.a.b("VoiceChatBtDataManager", "pcmThresholdSize--7680");
            p169n2.a.b("VoiceChatBtDataManager", "opusThresholdSize--" + i14);
            if (mVar.c.length < i14 || !mVar.f13772e) {
                return;
            }
            n.a().g(mVar.c);
            BaseOpusDecoder.DecoderConfig decoderConfig = new BaseOpusDecoder.DecoderConfig();
            decoderConfig.sampleRate = 16000;
            decoderConfig.numChannels = 1;
            decoderConfig.encodedFrameLength = mVar.f13775h;
            decoderConfig.originalSamplesPerFrame = mVar.f13776i;
            if (mVar.f13774g != null) {
                p169n2.a.b("VoiceChatBtDataManager", "MSG_AUDIO_DATA-对话单声道解码");
                mVar.f13774g.decode(decoderConfig, 1, 1, mVar.c);
            }
            mVar.c = new byte[0];
            return;
        }
        if (i3 == 4) {
            p169n2.a.b("VoiceChatBtDataManager", "receiver--data--MSG_STOP_SEND_AUDIO");
            if (mVar.c.length > 0) {
                n.a().g(mVar.c);
                mVar.c = new byte[0];
            }
            p094h1.a.a().e(74, aVar.f35445a.f13865d, b.j(new byte[]{5, 0}, b.q(mVar.f13773f, 4)));
            n.a().i();
        } else {
            if (i3 != 6) {
                if (i3 == 8) {
                    p169n2.a.b("VoiceChatBtDataManager", "MSG_TTS_START--, current dialogId -> " + mVar.f13773f + ", ttsDialogId -> " + iIntValue);
                    int i15 = mVar.f13773f;
                    if (i15 != iIntValue) {
                        return;
                    }
                    p094h1.a.a().h(74, b.j(new byte[]{8, 0}, b.q(i15, 4)));
                    return;
                }
                if (i3 == 10) {
                    p169n2.a.b("VoiceChatBtDataManager", "MSG_TTS_END--, current dialogId -> " + mVar.f13773f + ", ttsDialogId -> " + iIntValue);
                    int i16 = mVar.f13773f;
                    if (i16 != iIntValue) {
                        return;
                    }
                    p094h1.a.a().h(74, b.j(new byte[]{10, 0}, b.q(i16, 4)));
                    return;
                }
                if (i3 != 13) {
                    return;
                }
                n nVarA = n.a();
                int i17 = mVar.f13773f;
                if (TextUtils.isEmpty(nVarA.f1519h)) {
                    return;
                }
                IVoiceChatCallback iVoiceChatCallback = nVarA.f1532y;
                if (iVoiceChatCallback != null) {
                    iVoiceChatCallback.OnStateChange("prefetch", i17);
                }
                VcRequest vcRequest = new VcRequest();
                vcRequest.setType("prefetch");
                vcRequest.setDialogId(i17);
                String json = new Gson().toJson(vcRequest);
                p169n2.a.b("VoiceChatWs", "prefetch--" + json);
                nVarA.f(json);
                return;
            }
            p169n2.a.b("VoiceChatBtDataManager", "receiver--data--MSG_STOP");
            p094h1.a.a().e(74, aVar.f35445a.f13865d, new byte[]{7, 0});
            n.a().h();
            mVar.f13771d = false;
        }
        mVar.f13772e = false;
    }
}
