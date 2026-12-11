package p013b;

import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.Gson;
import com.startburst.sdk.api.IAsrCallback;
import com.startburst.sdk.resp.AsrRes;
import p070f1.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f13725a;

    public a(f fVar) {
        this.f13725a = fVar;
    }

    @Override // p070f1.b
    public final void onAsrResult(String str) {
        IAsrCallback iAsrCallback;
        IAsrCallback iAsrCallback2;
        p169n2.a.b("AsrBtDataManager", "json ==> " + str);
        AsrRes asrRes = (AsrRes) new Gson().fromJson(str, AsrRes.class);
        if (asrRes == null) {
            return;
        }
        int iIntValue = asrRes.getCode().intValue();
        f fVar = this.f13725a;
        if (iIntValue != 200) {
            IAsrCallback iAsrCallback3 = fVar.f13732B;
            if (iAsrCallback3 != null) {
                iAsrCallback3.onRecordError(asrRes.getCode().intValue(), asrRes.getMsg());
                return;
            }
            return;
        }
        if (asrRes.getLastPackage().booleanValue() && (iAsrCallback2 = fVar.f13732B) != null) {
            iAsrCallback2.onLastPackage();
        }
        String textResult = asrRes.getTextResult();
        if (!TextUtils.isEmpty(textResult)) {
            Boolean boolIsDefinite = asrRes.isDefinite();
            for (String str2 : fVar.f13733C) {
            }
            if (boolIsDefinite.booleanValue()) {
                fVar.f13733C.add(textResult);
            }
            IAsrCallback iAsrCallback4 = fVar.f13732B;
            if (iAsrCallback4 != null) {
                iAsrCallback4.onRecognizeText(asrRes);
                int i3 = fVar.f13735E;
            }
            if (boolIsDefinite.booleanValue()) {
                if (fVar.x) {
                    p094h1.a.a().g(asrRes.getDefiniteIndex().intValue(), true, boolIsDefinite.booleanValue(), textResult);
                } else {
                    p094h1.a.a().d(0, asrRes.getDefiniteIndex().intValue(), textResult, boolIsDefinite.booleanValue());
                }
            }
            fVar.getClass();
        }
        if (asrRes.getSpeakerResult() != null && !asrRes.getSpeakerResult().isEmpty() && (iAsrCallback = fVar.f13732B) != null) {
            iAsrCallback.onSpeakerResult(asrRes);
        }
        AsrRes.TranslateResultDTO translateResult = asrRes.getTranslateResult();
        if (translateResult != null) {
            Boolean boolIsDefinite2 = translateResult.isDefinite();
            String text = translateResult.getText();
            if (!TextUtils.isEmpty(text)) {
                for (String str3 : fVar.f13734D) {
                }
                if (boolIsDefinite2.booleanValue()) {
                    fVar.f13734D.add(text);
                }
                IAsrCallback iAsrCallback5 = fVar.f13732B;
                if (iAsrCallback5 != null) {
                    iAsrCallback5.onTranslateText(asrRes);
                }
                String strReplace = (TextUtils.isEmpty(fVar.f13736F) || !text.startsWith(fVar.f13736F)) ? text : text.replace(fVar.f13736F, "");
                fVar.f13736F = text;
                p094h1.a.a().g(translateResult.getDefiniteIndex().intValue(), false, boolIsDefinite2.booleanValue(), strReplace);
            }
        }
        AsrRes.TtsResultDTO ttsResult = asrRes.getTtsResult();
        p169n2.a.b("AsrBtDataManager", "ttsResult--" + ttsResult);
        if (ttsResult != null) {
            byte[] bArrDecode = Base64.decode(ttsResult.getStreamPiece(), 0);
            if (fVar.f13732B != null) {
                p169n2.a.b("AsrBtDataManager", "ttsResult.getTranslateIndex()--" + ttsResult.getTranslateIndex());
                fVar.f13732B.onTtsResult(ttsResult.getTranslateIndex() != null ? ttsResult.getTranslateIndex().intValue() : -1, bArrDecode);
            }
        }
    }

    @Override // p070f1.b
    public final void onClose() {
        f fVar = this.f13725a;
        fVar.f13733C.clear();
        fVar.getClass();
        fVar.f13736F = "";
        IAsrCallback iAsrCallback = fVar.f13732B;
        if (iAsrCallback != null) {
            iAsrCallback.onClose();
        }
    }

    @Override // p070f1.b
    public final void onError(int i3, String str) {
        IAsrCallback iAsrCallback = this.f13725a.f13732B;
        if (iAsrCallback != null) {
            iAsrCallback.onRecordError(i3, str);
        }
    }

    @Override // p070f1.b
    public final void c() {
    }
}
