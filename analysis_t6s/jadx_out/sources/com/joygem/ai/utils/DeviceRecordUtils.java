package com.joygem.ai.utils;

import com.joygem.ai.callback.AsrTranslateCallback;
import com.joygem.ai.callback.AsrTranslateData;
import com.startburst.sdk.resp.AsrRes;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u0003R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/joygem/ai/utils/DeviceRecordUtils;", "", "<init>", "()V", "Lcom/startburst/sdk/resp/AsrRes;", "asrRes", "Lcom/joygem/ai/callback/AsrTranslateCallback;", "asrTranslateCallback", "Lkotlin/m;", "onRecognizeText", "(Lcom/startburst/sdk/resp/AsrRes;Lcom/joygem/ai/callback/AsrTranslateCallback;)V", "p0", "onTranslateText", "resetPram", "", "currentRtsIndex", "I", "currentOffSet", "", "currentSid", "Ljava/lang/String;", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceRecordUtils {
    private static volatile int currentOffSet;
    private static volatile int currentRtsIndex;
    public static final DeviceRecordUtils INSTANCE = new DeviceRecordUtils();
    private static volatile String currentSid = "";

    private DeviceRecordUtils() {
    }

    public final void onRecognizeText(AsrRes asrRes, AsrTranslateCallback asrTranslateCallback) {
        h.g(asrRes, "asrRes");
        h.g(asrTranslateCallback, "asrTranslateCallback");
        Integer definiteIndex = asrRes.getDefiniteIndex();
        h.d(definiteIndex);
        int iIntValue = definiteIndex.intValue();
        String requestId = asrRes.getRequestId();
        if (!h.b(currentSid, requestId) && currentSid.length() > 0) {
            currentOffSet = currentRtsIndex + 1 + currentOffSet;
        }
        h.d(requestId);
        currentSid = requestId;
        currentRtsIndex = iIntValue;
        Boolean boolIsDefinite = asrRes.isDefinite();
        int i3 = iIntValue + currentOffSet;
        String textResult = asrRes.getTextResult();
        h.d(textResult);
        asrTranslateCallback.onRecognizeText(new AsrTranslateData(boolIsDefinite, i3, textResult));
    }

    public final void onTranslateText(AsrRes p3, AsrTranslateCallback asrTranslateCallback) {
        h.g(p3, "p0");
        h.g(asrTranslateCallback, "asrTranslateCallback");
        AsrRes.TranslateResultDTO translateResult = p3.getTranslateResult();
        Integer definiteIndex = translateResult != null ? translateResult.getDefiniteIndex() : null;
        h.d(definiteIndex);
        int iIntValue = definiteIndex.intValue();
        AsrRes.TranslateResultDTO translateResult2 = p3.getTranslateResult();
        Boolean boolIsDefinite = translateResult2 != null ? translateResult2.isDefinite() : null;
        int i3 = iIntValue + currentOffSet;
        AsrRes.TranslateResultDTO translateResult3 = p3.getTranslateResult();
        h.d(translateResult3);
        String text = translateResult3.getText();
        h.f(text, "getText(...)");
        asrTranslateCallback.onTranslateText(new AsrTranslateData(boolIsDefinite, i3, text));
    }

    public final void resetPram() {
        currentRtsIndex = 0;
        currentSid = "";
        currentOffSet = 0;
    }
}
