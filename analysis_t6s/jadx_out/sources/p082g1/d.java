package p082g1;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.startburst.sdk.api.IAsrCallback;
import com.startburst.sdk.resp.AsrRes;
import p070f1.b;
import p169n2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IAsrCallback f30466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f30467b;
    public final /* synthetic */ e c;

    public d(e eVar, IAsrCallback iAsrCallback, boolean z10) {
        this.c = eVar;
        this.f30466a = iAsrCallback;
        this.f30467b = z10;
    }

    @Override // p070f1.b
    public final void c() {
        Log.d(e.j, "onEnd");
        IAsrCallback iAsrCallback = this.f30466a;
        if (iAsrCallback != null) {
            iAsrCallback.onClose();
        }
    }

    @Override // p070f1.b
    public final void onAsrResult(String str) {
        a.a("json ==> " + str);
        AsrRes asrRes = (AsrRes) Tb.b.b(AsrRes.class, str);
        if (asrRes == null) {
            return;
        }
        int iIntValue = asrRes.getCode().intValue();
        IAsrCallback iAsrCallback = this.f30466a;
        if (iIntValue != 200) {
            if (iAsrCallback != null) {
                iAsrCallback.onRecordError(asrRes.getCode().intValue(), asrRes.getMsg());
                return;
            }
            return;
        }
        String textResult = asrRes.getTextResult();
        boolean zIsEmpty = TextUtils.isEmpty(textResult);
        e eVar = this.c;
        if (!zIsEmpty) {
            Boolean boolIsDefinite = asrRes.isDefinite();
            for (String str2 : eVar.f30474g) {
            }
            if (boolIsDefinite.booleanValue()) {
                eVar.f30474g.add(textResult);
            }
            if (iAsrCallback != null) {
                eVar.getClass();
                iAsrCallback.onRecognizeText(asrRes);
            }
        }
        AsrRes.TranslateResultDTO translateResult = asrRes.getTranslateResult();
        String str3 = e.j;
        a.b(str3, "translateResult--" + translateResult);
        if (translateResult != null) {
            Boolean boolIsDefinite2 = translateResult.isDefinite();
            String text = translateResult.getText();
            a.b(str3, "translateResultText--" + text);
            if (!TextUtils.isEmpty(text)) {
                for (String str4 : eVar.f30475h) {
                }
                if (boolIsDefinite2.booleanValue()) {
                    eVar.f30475h.add(text);
                }
                if (iAsrCallback != null) {
                    eVar.getClass();
                    iAsrCallback.onTranslateText(asrRes);
                }
            }
        }
        AsrRes.TtsResultDTO ttsResult = asrRes.getTtsResult();
        String str5 = e.j;
        a.b(str5, "ttsResult--" + ttsResult);
        if (ttsResult == null || !this.f30467b) {
            return;
        }
        byte[] bArrDecode = Base64.decode(ttsResult.getStreamPiece(), 0);
        if (iAsrCallback != null) {
            a.b(str5, "ttsResult.getTranslateIndex()--" + ttsResult.getTranslateIndex());
            iAsrCallback.onTtsResult(ttsResult.getTranslateIndex() != null ? ttsResult.getTranslateIndex().intValue() : -1, bArrDecode);
        }
    }

    @Override // p070f1.b
    public final void onClose() {
        Log.d(e.j, "onClose");
    }

    @Override // p070f1.b
    public final void onError(int i3, String str) {
        F0.a.c(i3, "onError  ", e.j);
        IAsrCallback iAsrCallback = this.f30466a;
        if (iAsrCallback != null) {
            iAsrCallback.onRecordError(i3, str);
        }
    }
}
