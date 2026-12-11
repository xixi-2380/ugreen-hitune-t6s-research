package com.joygem.ai;

import android.text.TextUtils;
import com.startburst.sdk.StartBurstSdk;
import com.startburst.sdk.api.ISplitRequestCallback;
import com.startburst.sdk.req.AsrSse;
import com.startburst.sdk.req.LanguageType;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0003J3\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/joygem/ai/JoyGemContentOperate;", "", "<init>", "()V", "Lkotlin/m;", "cancelSummaryWithSplit", "", "text", "Lcom/startburst/sdk/api/ISplitRequestCallback;", "iSplitRequestCallback", "summaryByTextWithSplit", "(Ljava/lang/String;Lcom/startburst/sdk/api/ISplitRequestCallback;)V", "cancelTranslateWithSplit", "Lcom/startburst/sdk/req/LanguageType;", "fromLanguage", "toLanguageType", "translateByTextWithSplit", "(Ljava/lang/String;Lcom/startburst/sdk/req/LanguageType;Lcom/startburst/sdk/req/LanguageType;Lcom/startburst/sdk/api/ISplitRequestCallback;)V", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JoyGemContentOperate {
    public static final JoyGemContentOperate INSTANCE = new JoyGemContentOperate();

    private JoyGemContentOperate() {
    }

    public final void cancelSummaryWithSplit() {
        JoyGemOperate.INSTANCE.showLog("cancelSummaryWithSplit ...");
        StartBurstSdk.getInstance().getApi().cancleSummaryBytext();
    }

    public final void cancelTranslateWithSplit() {
        JoyGemOperate.INSTANCE.showLog("cancelTranslateWithSplit ...");
        StartBurstSdk.getInstance().getApi().cancleTranslateSplit();
    }

    public final void summaryByTextWithSplit(String text, final ISplitRequestCallback iSplitRequestCallback) {
        h.g(text, "text");
        JoyGemOperate.INSTANCE.showLog("summaryByTextWithSplit ... ".concat(text));
        if (!TextUtils.isEmpty(text)) {
            StartBurstSdk.getInstance().getApi().summaryBytextWithSplit(text, new ISplitRequestCallback() { // from class: com.joygem.ai.JoyGemContentOperate.summaryByTextWithSplit.1
                @Override // com.startburst.sdk.api.ISplitRequestCallback
                public void onClose() {
                    JoyGemOperate.INSTANCE.showLog("summaryByTextWithSplit onClose()");
                    ISplitRequestCallback iSplitRequestCallback2 = iSplitRequestCallback;
                    if (iSplitRequestCallback2 != null) {
                        iSplitRequestCallback2.onClose();
                    }
                }

                @Override // com.startburst.sdk.api.ISplitRequestCallback
                public void onError(int p3, String p10) {
                    JoyGemOperate.INSTANCE.showLog("summaryByTextWithSplit onError " + p3 + "  " + p10);
                    if (p3 == 1002 || p3 == 1003) {
                        ISplitRequestCallback iSplitRequestCallback2 = iSplitRequestCallback;
                        if (iSplitRequestCallback2 != null) {
                            iSplitRequestCallback2.onError(9999, p10);
                            return;
                        }
                        return;
                    }
                    ISplitRequestCallback iSplitRequestCallback3 = iSplitRequestCallback;
                    if (iSplitRequestCallback3 != null) {
                        iSplitRequestCallback3.onError(p3, p10);
                    }
                }

                @Override // com.startburst.sdk.api.ISplitRequestCallback
                public void onResult(AsrSse p3) {
                    JoyGemOperate.INSTANCE.showLog("summaryByTextWithSplit onSummaryResult " + p3);
                    ISplitRequestCallback iSplitRequestCallback2 = iSplitRequestCallback;
                    if (iSplitRequestCallback2 != null) {
                        iSplitRequestCallback2.onResult(p3);
                    }
                }
            });
        } else if (iSplitRequestCallback != null) {
            iSplitRequestCallback.onError(1004, "Text can't be empty!");
        }
    }

    public final void translateByTextWithSplit(String text, LanguageType fromLanguage, LanguageType toLanguageType, final ISplitRequestCallback iSplitRequestCallback) {
        h.g(text, "text");
        JoyGemOperate.INSTANCE.showLog("translateByTextWithSplit... " + fromLanguage + ' ' + toLanguageType + ' ' + text);
        if (!TextUtils.isEmpty(text)) {
            StartBurstSdk.getInstance().getApi().translateBytextWithSplit(text, fromLanguage, toLanguageType, new ISplitRequestCallback() { // from class: com.joygem.ai.JoyGemContentOperate.translateByTextWithSplit.1
                @Override // com.startburst.sdk.api.ISplitRequestCallback
                public void onClose() {
                    JoyGemOperate.INSTANCE.showLog("translateByTextWithSplit onClose()");
                    ISplitRequestCallback iSplitRequestCallback2 = iSplitRequestCallback;
                    if (iSplitRequestCallback2 != null) {
                        iSplitRequestCallback2.onClose();
                    }
                }

                @Override // com.startburst.sdk.api.ISplitRequestCallback
                public void onError(int p3, String p10) {
                    JoyGemOperate.INSTANCE.showLog("translateByTextWithSplit onError " + p3 + "  " + p10);
                    if (p3 == 1002 || p3 == 1003) {
                        ISplitRequestCallback iSplitRequestCallback2 = iSplitRequestCallback;
                        if (iSplitRequestCallback2 != null) {
                            iSplitRequestCallback2.onError(9999, p10);
                            return;
                        }
                        return;
                    }
                    ISplitRequestCallback iSplitRequestCallback3 = iSplitRequestCallback;
                    if (iSplitRequestCallback3 != null) {
                        iSplitRequestCallback3.onError(p3, p10);
                    }
                }

                @Override // com.startburst.sdk.api.ISplitRequestCallback
                public void onResult(AsrSse p3) {
                    JoyGemOperate.INSTANCE.showLog("translateByTextWithSplit onResult : " + p3);
                    ISplitRequestCallback iSplitRequestCallback2 = iSplitRequestCallback;
                    if (iSplitRequestCallback2 != null) {
                        iSplitRequestCallback2.onResult(p3);
                    }
                }
            });
        } else if (iSplitRequestCallback != null) {
            iSplitRequestCallback.onError(1004, "Text can't be empty!");
        }
    }
}
