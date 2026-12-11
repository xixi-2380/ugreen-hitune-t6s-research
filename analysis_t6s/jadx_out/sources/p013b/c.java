package p013b;

import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.Gson;
import com.startburst.sdk.api.IAsrCallback;
import com.startburst.sdk.resp.AsrRes;
import p070f1.b;
import p169n2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f13727a;

    public c(f fVar) {
        this.f13727a = fVar;
    }

    @Override // p070f1.b
    public final void onAsrResult(String str) {
        IAsrCallback iAsrCallback;
        IAsrCallback iAsrCallback2;
        a.b("AsrBtDataManager", "iWsAsrCallbackRight--json ==> " + str);
        AsrRes asrRes = (AsrRes) new Gson().fromJson(str, AsrRes.class);
        if (asrRes == null) {
            return;
        }
        int iIntValue = asrRes.getCode().intValue();
        f fVar = this.f13727a;
        if (iIntValue != 200) {
            IAsrCallback iAsrCallback3 = fVar.f13732B;
            if (iAsrCallback3 != null) {
                iAsrCallback3.onRecordError(asrRes.getCode().intValue(), asrRes.getMsg());
                return;
            }
            return;
        }
        String textResult = asrRes.getTextResult();
        if (!TextUtils.isEmpty(textResult)) {
            Boolean boolIsDefinite = asrRes.isDefinite();
            for (String str2 : fVar.f13733C) {
            }
            IAsrCallback iAsrCallback4 = fVar.f13732B;
            if (iAsrCallback4 != null) {
                iAsrCallback4.onStereoRecognizeText(2, asrRes);
            }
            if (boolIsDefinite.booleanValue() && !fVar.x) {
                p094h1.a.a().d(2, asrRes.getDefiniteIndex().intValue(), textResult, boolIsDefinite.booleanValue());
            }
        }
        if (asrRes.getSpeakerResult() != null && !asrRes.getSpeakerResult().isEmpty() && (iAsrCallback2 = fVar.f13732B) != null) {
            iAsrCallback2.onStereoSpeakerResult(2, asrRes);
        }
        AsrRes.TranslateResultDTO translateResult = asrRes.getTranslateResult();
        if (translateResult != null) {
            translateResult.isDefinite();
            if (!TextUtils.isEmpty(translateResult.getText()) && (iAsrCallback = fVar.f13732B) != null) {
                iAsrCallback.onStereoTranslateText(2, asrRes);
            }
        }
        AsrRes.TtsResultDTO ttsResult = asrRes.getTtsResult();
        a.b("AsrBtDataManager", "ttsResult--" + ttsResult);
        if (ttsResult != null) {
            byte[] bArrDecode = Base64.decode(ttsResult.getStreamPiece(), 0);
            if (fVar.f13732B != null) {
                a.b("AsrBtDataManager", "ttsResult.getTranslateIndex()--" + ttsResult.getTranslateIndex());
                fVar.f13732B.onStereoTtsResult(2, ttsResult.getTranslateIndex() != null ? ttsResult.getTranslateIndex().intValue() : -1, bArrDecode);
            }
        }
    }

    @Override // p070f1.b
    public final void onClose() {
        IAsrCallback iAsrCallback = this.f13727a.f13732B;
        if (iAsrCallback != null) {
            iAsrCallback.onClose();
        }
    }

    @Override // p070f1.b
    public final void onError(int i3, String str) {
        IAsrCallback iAsrCallback = this.f13727a.f13732B;
        if (iAsrCallback != null) {
            iAsrCallback.onRecordError(i3, str);
        }
    }

    @Override // p070f1.b
    public final void c() {
    }
}
