package Ee;

import android.text.TextUtils;
import android.util.Base64;
import com.startburst.sdk.api.IAsrCallback;
import com.startburst.sdk.resp.AsrRes;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements p070f1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IAsrCallback f1444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1445b;
    public final /* synthetic */ boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f1446d;

    public c(d dVar, IAsrCallback iAsrCallback, boolean z10, boolean z11) {
        this.f1446d = dVar;
        this.f1444a = iAsrCallback;
        this.f1445b = z10;
        this.c = z11;
    }

    @Override // p070f1.b
    public final void c() {
        p169n2.a.b(d.k, "onEnd");
        IAsrCallback iAsrCallback = this.f1444a;
        if (iAsrCallback != null) {
            iAsrCallback.onClose();
        }
    }

    @Override // p070f1.b
    public final void onAsrResult(String str) {
        p169n2.a.a("json ==> " + str);
        d dVar = this.f1446d;
        AsrRes asrRes = (AsrRes) dVar.f1454i.fromJson(str, AsrRes.class);
        if (asrRes == null) {
            return;
        }
        int iIntValue = asrRes.getCode().intValue();
        IAsrCallback iAsrCallback = this.f1444a;
        if (iIntValue != 200) {
            if (iAsrCallback != null) {
                iAsrCallback.onRecordError(asrRes.getCode().intValue(), asrRes.getMsg());
                return;
            }
            return;
        }
        if (asrRes.getLastPackage().booleanValue() && iAsrCallback != null) {
            iAsrCallback.onLastPackage();
        }
        String textResult = asrRes.getTextResult();
        if (!TextUtils.isEmpty(textResult)) {
            Boolean boolIsDefinite = asrRes.isDefinite();
            for (String str2 : dVar.f1451f) {
            }
            if (boolIsDefinite.booleanValue()) {
                dVar.f1451f.add(textResult);
            }
            if (iAsrCallback != null) {
                iAsrCallback.onRecognizeText(asrRes);
                int i3 = dVar.c;
            }
            if (boolIsDefinite.booleanValue()) {
                if (this.f1445b) {
                    p094h1.a.a().g(asrRes.getDefiniteIndex().intValue(), true, boolIsDefinite.booleanValue(), textResult);
                } else {
                    p094h1.a.a().d(0, asrRes.getDefiniteIndex().intValue(), textResult, boolIsDefinite.booleanValue());
                }
            }
            dVar.getClass();
        }
        if (asrRes.getSpeakerResult() != null && !asrRes.getSpeakerResult().isEmpty() && iAsrCallback != null) {
            iAsrCallback.onSpeakerResult(asrRes);
        }
        AsrRes.TranslateResultDTO translateResult = asrRes.getTranslateResult();
        if (translateResult != null) {
            Boolean boolIsDefinite2 = translateResult.isDefinite();
            String text = translateResult.getText();
            if (!TextUtils.isEmpty(text)) {
                for (String str3 : dVar.f1452g) {
                }
                if (boolIsDefinite2.booleanValue()) {
                    dVar.f1452g.add(text);
                }
                if (iAsrCallback != null) {
                    iAsrCallback.onTranslateText(asrRes);
                    int i10 = dVar.c;
                }
                String strReplace = (TextUtils.isEmpty(dVar.f1453h) || !text.startsWith(dVar.f1453h)) ? text : text.replace(dVar.f1453h, "");
                dVar.f1453h = text;
                p094h1.a.a().g(translateResult.getDefiniteIndex().intValue(), false, boolIsDefinite2.booleanValue(), strReplace);
            }
        }
        AsrRes.TtsResultDTO ttsResult = asrRes.getTtsResult();
        if (ttsResult == null || !this.c) {
            return;
        }
        byte[] bArrDecode = Base64.decode(ttsResult.getStreamPiece(), 0);
        String str4 = d.k;
        p058e3.a.c(new StringBuilder("ttsResult-ttsBytes-"), bArrDecode.length, str4);
        if (iAsrCallback != null) {
            p169n2.a.b(str4, "ttsResult.getTranslateIndex()--" + ttsResult.getTranslateIndex());
            iAsrCallback.onTtsResult(ttsResult.getTranslateIndex() != null ? ttsResult.getTranslateIndex().intValue() : -1, bArrDecode);
        }
    }

    @Override // p070f1.b
    public final void onClose() {
        p169n2.a.b(d.k, "onClose");
    }

    @Override // p070f1.b
    public final void onError(int i3, String str) {
        IAsrCallback iAsrCallback = this.f1444a;
        if (iAsrCallback != null) {
            iAsrCallback.onRecordError(i3, str);
        }
    }
}
