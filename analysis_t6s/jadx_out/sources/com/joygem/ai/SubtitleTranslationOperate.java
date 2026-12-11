package com.joygem.ai;

import D0.c;
import com.google.android.exoplayer2.AbstractC1141j;
import com.joygem.ai.callback.SubtitleTranslationCallback;
import com.startburst.sdk.StartBurstSdk;
import com.startburst.sdk.api.IAsrCallback;
import com.startburst.sdk.api.OnDeviceRecordStateListener;
import com.startburst.sdk.req.LanguageType;
import com.startburst.sdk.resp.AsrRes;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u0003¨\u0006\u000f"}, d2 = {"Lcom/joygem/ai/SubtitleTranslationOperate;", "", "<init>", "()V", "Lcom/joygem/ai/callback/SubtitleTranslationCallback;", "subtitleTranslationCallback", "Lkotlin/m;", "addListenerOrCallback", "(Lcom/joygem/ai/callback/SubtitleTranslationCallback;)V", "Lcom/startburst/sdk/req/LanguageType;", "fromLanguageType", "toLanguageType", "startSubTitleTranslate", "(Lcom/startburst/sdk/req/LanguageType;Lcom/startburst/sdk/req/LanguageType;Lcom/joygem/ai/callback/SubtitleTranslationCallback;)V", "stopSubTitleTranslate", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SubtitleTranslationOperate {
    public static final SubtitleTranslationOperate INSTANCE = new SubtitleTranslationOperate();

    private SubtitleTranslationOperate() {
    }

    private final void addListenerOrCallback(final SubtitleTranslationCallback subtitleTranslationCallback) {
        StartBurstSdk.getInstance().getApi().setDeviceAsrCallback(new IAsrCallback() { // from class: com.joygem.ai.SubtitleTranslationOperate.addListenerOrCallback.1
            @Override // com.startburst.sdk.api.IAsrCallback
            public void onClose() {
                JoyGemOperate.INSTANCE.showLog("SubtitleTranslationOperate onClose()");
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onFileSaved(String p3) {
                JoyGemOperate.INSTANCE.showLog("SubtitleTranslationOperate onFileSaved: " + p3);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onIntensityData(int p3, float[][] p10) {
                AbstractC1141j.C(c.p(p3, "SubtitleTranslationOperate onIntensityData: ", ", "), p10 != null ? Integer.valueOf(p10.length) : null, JoyGemOperate.INSTANCE);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onLastPackage() {
                JoyGemOperate.INSTANCE.showLog("SubtitleTranslationOperate onLastPackage()");
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onRecognizeText(AsrRes p3) {
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                StringBuilder sb2 = new StringBuilder("SubtitleTranslationOperate onRecognizeText: ");
                sb2.append(p3 != null ? p3.getTextResult() : null);
                joyGemOperate.showLog(sb2.toString());
                SubtitleTranslationCallback subtitleTranslationCallback2 = subtitleTranslationCallback;
                if (subtitleTranslationCallback2 != null) {
                    subtitleTranslationCallback2.onRecognizeText(p3);
                }
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onRecordError(int p3, String p10) {
                JoyGemOperate.INSTANCE.showLog("SubtitleTranslationOperate onRecordError: " + p3 + ", " + p10);
                SubtitleTranslationCallback subtitleTranslationCallback2 = subtitleTranslationCallback;
                if (subtitleTranslationCallback2 != null) {
                    subtitleTranslationCallback2.onTranslateError(p3, p10);
                }
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onSpeakerResult(AsrRes p3) {
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                StringBuilder sb2 = new StringBuilder("SubtitleTranslationOperate onSpeakerResult: ");
                sb2.append(p3 != null ? p3.getSpeakerResult() : null);
                joyGemOperate.showLog(sb2.toString());
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStereoRecognizeText(int p3, AsrRes p10) {
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                StringBuilder sb2 = new StringBuilder("SubtitleTranslationOperate onStereoRecognizeText: ");
                sb2.append(p3);
                sb2.append(' ');
                sb2.append(p10 != null ? p10.getTextResult() : null);
                joyGemOperate.showLog(sb2.toString());
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStop(String p3) {
                JoyGemOperate.INSTANCE.showLog("SubtitleTranslationOperate onStop: " + p3);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onTranslateText(AsrRes p3) {
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                StringBuilder sb2 = new StringBuilder("SubtitleTranslationOperate onSpeakerResult: ");
                sb2.append(p3 != null ? p3.getTextResult() : null);
                joyGemOperate.showLog(sb2.toString());
                SubtitleTranslationCallback subtitleTranslationCallback2 = subtitleTranslationCallback;
                if (subtitleTranslationCallback2 != null) {
                    subtitleTranslationCallback2.onTranslateText(p3);
                }
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onTtsResult(int p3, byte[] p10) {
                AbstractC1141j.C(c.p(p3, "SubtitleTranslationOperate onTtsResult: ", ", "), p10 != null ? Integer.valueOf(p10.length) : null, JoyGemOperate.INSTANCE);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onVoiceRecord(byte[] p3) {
                AbstractC1141j.C(new StringBuilder("SubtitleTranslationOperate onVoiceRecord 录音数据长度："), p3 != null ? Integer.valueOf(p3.length) : null, JoyGemOperate.INSTANCE);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStereoSpeakerResult(int p3, AsrRes p10) {
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStereoTranslateText(int p3, AsrRes p10) {
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStereoTtsResult(int p3, int p10, byte[] p11) {
            }
        });
        StartBurstSdk.getInstance().getApi().setOnDeviceRecordStateListener(new OnDeviceRecordStateListener() { // from class: com.joygem.ai.SubtitleTranslationOperate.addListenerOrCallback.2
            @Override // com.startburst.sdk.api.OnDeviceRecordStateListener
            public void onError(int recordType, int state) {
                JoyGemOperate.INSTANCE.showLog("SubtitleTranslationOperate 录音错误：" + recordType + ", " + state);
                SubtitleTranslationCallback subtitleTranslationCallback2 = subtitleTranslationCallback;
                if (subtitleTranslationCallback2 != null) {
                    subtitleTranslationCallback2.onRecordError(recordType, state);
                }
            }

            @Override // com.startburst.sdk.api.OnDeviceRecordStateListener
            public void onStateChange(int recordType, int state) {
                if (recordType == 3) {
                    if (state == 1) {
                        JoyGemOperate.INSTANCE.showLog("SubtitleTranslationOperate 录音开始");
                        SubtitleTranslationCallback subtitleTranslationCallback2 = subtitleTranslationCallback;
                        if (subtitleTranslationCallback2 != null) {
                            subtitleTranslationCallback2.onRecordStart();
                            return;
                        }
                        return;
                    }
                    if (state != 2) {
                        return;
                    }
                    JoyGemOperate.INSTANCE.showLog("SubtitleTranslationOperate 录音已停止");
                    SubtitleTranslationCallback subtitleTranslationCallback3 = subtitleTranslationCallback;
                    if (subtitleTranslationCallback3 != null) {
                        subtitleTranslationCallback3.onRecordStop();
                    }
                }
            }
        });
    }

    public final void startSubTitleTranslate(LanguageType fromLanguageType, LanguageType toLanguageType, SubtitleTranslationCallback subtitleTranslationCallback) {
        h.g(fromLanguageType, "fromLanguageType");
        h.g(toLanguageType, "toLanguageType");
        JoyGemOperate.INSTANCE.showLog("SubtitleTranslationOperate startSubTitleTranslate 开始字幕翻译，源语言：" + fromLanguageType + "，目标语言：" + toLanguageType + " subtitleTranslationCallback: " + subtitleTranslationCallback);
        addListenerOrCallback(subtitleTranslationCallback);
        StartBurstSdk.getInstance().getApi().startA2DPTranslate(fromLanguageType, toLanguageType);
    }

    public final void stopSubTitleTranslate() {
        JoyGemOperate.INSTANCE.showLog("SubtitleTranslationOperate stopSubTitleTranslate 停止字幕翻译");
        StartBurstSdk.getInstance().getApi().stopA2DPTranslate();
    }
}
