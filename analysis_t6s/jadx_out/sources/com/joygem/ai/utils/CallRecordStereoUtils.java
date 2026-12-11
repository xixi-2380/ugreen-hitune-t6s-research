package com.joygem.ai.utils;

import com.joygem.ai.callback.AsrTranslateData;
import com.joygem.ai.callback.CallRecordAsrTranslateCallback;
import com.startburst.sdk.resp.AsrRes;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u0003R\u0016\u0010\u000e\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\u0016\u0010\u0016\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/joygem/ai/utils/CallRecordStereoUtils;", "", "<init>", "()V", "", "channel", "Lcom/startburst/sdk/resp/AsrRes;", "asrRes", "Lcom/joygem/ai/callback/CallRecordAsrTranslateCallback;", "callRecordAsrTranslateCallback", "Lkotlin/m;", "onStereoRecognizeText", "(ILcom/startburst/sdk/resp/AsrRes;Lcom/joygem/ai/callback/CallRecordAsrTranslateCallback;)V", "resetPram", "currentRtsIndex", "I", "currentOffSet", "", "currentSid", "Ljava/lang/String;", "currentRtsIndex2", "currentOffSet2", "currentSid2", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CallRecordStereoUtils {
    private static volatile int currentOffSet;
    private static volatile int currentOffSet2;
    private static volatile int currentRtsIndex;
    private static volatile int currentRtsIndex2;
    public static final CallRecordStereoUtils INSTANCE = new CallRecordStereoUtils();
    private static volatile String currentSid = "";
    private static volatile String currentSid2 = "";

    private CallRecordStereoUtils() {
    }

    public final void onStereoRecognizeText(int channel, AsrRes asrRes, CallRecordAsrTranslateCallback callRecordAsrTranslateCallback) {
        h.g(asrRes, "asrRes");
        h.g(callRecordAsrTranslateCallback, "callRecordAsrTranslateCallback");
        Integer definiteIndex = asrRes.getDefiniteIndex();
        h.d(definiteIndex);
        int iIntValue = definiteIndex.intValue();
        String requestId = asrRes.getRequestId();
        if (channel == 1) {
            if (!h.b(currentSid, requestId) && currentSid.length() > 0) {
                currentOffSet = currentRtsIndex + 1 + currentOffSet;
            }
            h.d(requestId);
            currentSid = requestId;
            currentRtsIndex = iIntValue;
            Boolean boolIsDefinite = asrRes.isDefinite();
            int i3 = iIntValue + currentOffSet;
            String textResult = asrRes.getTextResult();
            h.f(textResult, "getTextResult(...)");
            callRecordAsrTranslateCallback.onStereoRecognizeText(channel, new AsrTranslateData(boolIsDefinite, i3, textResult));
            return;
        }
        if (!h.b(currentSid2, requestId) && currentSid2.length() > 0) {
            currentOffSet2 = currentRtsIndex2 + 1 + currentOffSet2;
        }
        h.d(requestId);
        currentSid2 = requestId;
        currentRtsIndex2 = iIntValue;
        Boolean boolIsDefinite2 = asrRes.isDefinite();
        int i10 = iIntValue + currentOffSet2;
        String textResult2 = asrRes.getTextResult();
        h.f(textResult2, "getTextResult(...)");
        callRecordAsrTranslateCallback.onStereoRecognizeText(channel, new AsrTranslateData(boolIsDefinite2, i10, textResult2));
    }

    public final void resetPram() {
        currentRtsIndex = 0;
        currentSid = "";
        currentOffSet = 0;
        currentRtsIndex2 = 0;
        currentSid2 = "";
        currentOffSet2 = 0;
    }
}
