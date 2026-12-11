package com.joygem.ai;

import D0.c;
import android.content.Context;
import android.text.TextUtils;
import androidx.media3.common.d;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.joygem.ai.callback.AsrTranslateData;
import com.joygem.ai.callback.CallRecordAsrTranslateCallback;
import com.joygem.ai.cmd.JoyGemDeviceControlOperate;
import com.joygem.ai.cmd.down.DownstreamCommand;
import com.joygem.ai.config.CloseRecordingState;
import com.joygem.ai.operate.AITranslationOpusOperate;
import com.joygem.ai.operate.OpusToPcmOperate;
import com.joygem.ai.utils.CallRecordStereoAsrTranslateUtils;
import com.joygem.ai.utils.CallRecordStereoUtils;
import com.joygem.ai.utils.DateTimeUtils;
import com.joygem.opus.PcmToWavConverter;
import com.joygem.opus.manager.OpusSwitchFileCallback;
import com.luck.picture.lib.config.PictureMimeType;
import com.startburst.sdk.StartBurstSdk;
import com.startburst.sdk.api.IAsrCallback;
import com.startburst.sdk.req.LanguageType;
import com.startburst.sdk.req.TTsFormat;
import com.startburst.sdk.req.TTsType;
import com.startburst.sdk.resp.AsrRes;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J#\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0010\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0003R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010!R\u0016\u0010#\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0017\u0010&\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/joygem/ai/JoyGemCallRecordAsrTranslateOperate;", "", "<init>", "()V", "Lkotlin/m;", "startRecordError", "Lcom/joygem/ai/callback/CallRecordAsrTranslateCallback;", "asrTranslateCallback", "", "p0", "switchOpusFileToWavFile", "(Lcom/joygem/ai/callback/CallRecordAsrTranslateCallback;Ljava/lang/String;)V", "Lcom/startburst/sdk/req/LanguageType;", "fromLanguageType", "toLanguageType", "callRecordAsrTranslateCallback", "startDeviceRecord", "(Lcom/startburst/sdk/req/LanguageType;Lcom/startburst/sdk/req/LanguageType;Lcom/joygem/ai/callback/CallRecordAsrTranslateCallback;)V", "stopDeviceRecord", "release", "", "isCorrectStopRecording", "Z", "isRecording", "currentFromLanguageType", "Lcom/startburst/sdk/req/LanguageType;", "Lcom/joygem/ai/callback/CallRecordAsrTranslateCallback;", "getCallRecordAsrTranslateCallback", "()Lcom/joygem/ai/callback/CallRecordAsrTranslateCallback;", "setCallRecordAsrTranslateCallback", "(Lcom/joygem/ai/callback/CallRecordAsrTranslateCallback;)V", "", "currentRtsIndex", "I", "currentOffSet", "currentSid", "Ljava/lang/String;", "Lcom/joygem/ai/operate/AITranslationOpusOperate;", "aiTranslationOpusOperate", "Lcom/joygem/ai/operate/AITranslationOpusOperate;", "getAiTranslationOpusOperate", "()Lcom/joygem/ai/operate/AITranslationOpusOperate;", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JoyGemCallRecordAsrTranslateOperate {
    private static CallRecordAsrTranslateCallback callRecordAsrTranslateCallback;
    private static volatile int currentOffSet;
    private static volatile int currentRtsIndex;
    private static volatile boolean isCorrectStopRecording;
    private static volatile boolean isRecording;
    public static final JoyGemCallRecordAsrTranslateOperate INSTANCE = new JoyGemCallRecordAsrTranslateOperate();
    private static volatile LanguageType currentFromLanguageType = LanguageType.ZH_CN;
    private static volatile String currentSid = "";
    private static final AITranslationOpusOperate aiTranslationOpusOperate = new AITranslationOpusOperate();

    private JoyGemCallRecordAsrTranslateOperate() {
    }

    public static /* synthetic */ void startDeviceRecord$default(JoyGemCallRecordAsrTranslateOperate joyGemCallRecordAsrTranslateOperate, LanguageType languageType, LanguageType languageType2, CallRecordAsrTranslateCallback callRecordAsrTranslateCallback2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            languageType = LanguageType.ZH_CN;
        }
        if ((i3 & 2) != 0) {
            languageType2 = LanguageType.EN_US;
        }
        joyGemCallRecordAsrTranslateOperate.startDeviceRecord(languageType, languageType2, callRecordAsrTranslateCallback2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startRecordError() {
        AITranslationOpusOperate.stopTask$default(aiTranslationOpusOperate, false, 1, null);
        JoyGemDeviceControlOperate.INSTANCE.sendDataToDevice(DownstreamCommand.INSTANCE.controlAITranslation(DownstreamCommand.AITranslationControl.STOP));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void switchOpusFileToWavFile(final CallRecordAsrTranslateCallback asrTranslateCallback, String p3) {
        if (!TextUtils.isEmpty(p3)) {
            h.d(p3);
            if (x.m0(p3, "opus", false)) {
                final File file = new File(p3);
                if (file.exists() && file.length() != 0) {
                    String strS0 = x.s0(p3, ".opus", ".pcm");
                    final String strS1 = x.s0(strS0, ".pcm", PictureMimeType.WAV);
                    OpusToPcmOperate.INSTANCE.switchOpusToPcmFile(p3, strS0, JoyGemOperate.INSTANCE.getCallRecordChannel(), new OpusSwitchFileCallback() { // from class: com.joygem.ai.JoyGemCallRecordAsrTranslateOperate.switchOpusFileToWavFile.1
                        @Override // com.joygem.opus.manager.OpusSwitchFileCallback
                        public void onFailed(int code, String message) {
                            h.g(message, "message");
                            JoyGemOperate.INSTANCE.showLog("switchOpusToPcmFile onFailed " + code + ' ' + message);
                        }

                        @Override // com.joygem.opus.manager.OpusSwitchFileCallback
                        public void onSuccess(String filePath) {
                            h.g(filePath, "filePath");
                            JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                            joyGemOperate.showLog("switchOpusToPcmFile onSuccess ".concat(filePath));
                            file.delete();
                            PcmToWavConverter.convertPcmToWav(filePath, strS1, joyGemOperate.getCallRecordChannel());
                            new File(filePath).delete();
                            joyGemOperate.showLog("switchPcmToWavFile onComplete " + strS1);
                            CallRecordAsrTranslateCallback callRecordAsrTranslateCallback2 = asrTranslateCallback;
                            if (callRecordAsrTranslateCallback2 != null) {
                                callRecordAsrTranslateCallback2.onFileSaved(strS1);
                            }
                        }

                        @Override // com.joygem.opus.manager.OpusSwitchFileCallback
                        public void onProgress(float progress) {
                        }
                    });
                    return;
                }
                JoyGemOperate.INSTANCE.showLog("setBtAsrCallback onFileSaved : " + p3 + " is empty !!!");
                if (asrTranslateCallback != null) {
                    asrTranslateCallback.onFileSaved(null);
                    return;
                }
                return;
            }
        }
        JoyGemOperate.INSTANCE.showLog("setBtAsrCallback onFileSaved : no file !!!");
        if (asrTranslateCallback != null) {
            asrTranslateCallback.onFileSaved(null);
        }
    }

    public final AITranslationOpusOperate getAiTranslationOpusOperate() {
        return aiTranslationOpusOperate;
    }

    public final CallRecordAsrTranslateCallback getCallRecordAsrTranslateCallback() {
        return callRecordAsrTranslateCallback;
    }

    public final void release() {
        isRecording = false;
    }

    public final void setCallRecordAsrTranslateCallback(CallRecordAsrTranslateCallback callRecordAsrTranslateCallback2) {
        callRecordAsrTranslateCallback = callRecordAsrTranslateCallback2;
    }

    public final void startDeviceRecord(LanguageType fromLanguageType, LanguageType toLanguageType, final CallRecordAsrTranslateCallback callRecordAsrTranslateCallback2) {
        h.g(callRecordAsrTranslateCallback2, "callRecordAsrTranslateCallback");
        if (isRecording) {
            JoyGemOperate.INSTANCE.showLog("JoyGemCallRecordAsrTranslateOperate JoyGemCallRecordAsrTranslateOperate isRecording = " + isRecording + " 不能重复开启录音，请先关闭录音再重试。");
            return;
        }
        callRecordAsrTranslateCallback = callRecordAsrTranslateCallback2;
        currentFromLanguageType = fromLanguageType;
        StringBuilder sb2 = new StringBuilder();
        Context context = JoyGemOperate.INSTANCE.getContext();
        sb2.append(context != null ? context.getExternalFilesDir(null) : null);
        sb2.append("/startburstsdk_log/cache");
        String string = sb2.toString();
        File file = new File(string);
        if (!file.exists()) {
            file.mkdirs();
        }
        JoyGemDeviceControlOperate.INSTANCE.sendDataToDevice(DownstreamCommand.INSTANCE.controlAITranslation(DownstreamCommand.AITranslationControl.START));
        String str = string + '/' + DateTimeUtils.INSTANCE.getCurrentDateTime() + ".opus";
        isCorrectStopRecording = false;
        isRecording = true;
        currentRtsIndex = 0;
        currentSid = "";
        currentOffSet = 0;
        CallRecordStereoUtils.INSTANCE.resetPram();
        CallRecordStereoAsrTranslateUtils.INSTANCE.resetPram();
        aiTranslationOpusOperate.startTask();
        StartBurstSdk.getInstance().getApi().setDeviceAsrCallback(new IAsrCallback() { // from class: com.joygem.ai.JoyGemCallRecordAsrTranslateOperate.startDeviceRecord.1
            private final Gson gson = new Gson();

            public final Gson getGson() {
                return this.gson;
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onClose() {
                JoyGemOperate.INSTANCE.showLog("JoyGemCallRecordAsrTranslateOperate onClose");
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onFileSaved(String p3) {
                JoyGemOperate.INSTANCE.showLog("JoyGemCallRecordAsrTranslateOperate onFileSaved : " + p3);
                JoyGemCallRecordAsrTranslateOperate.isRecording = false;
                JoyGemCallRecordAsrTranslateOperate.INSTANCE.switchOpusFileToWavFile(callRecordAsrTranslateCallback2, p3);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onIntensityData(int p3, float[][] p10) {
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                StringBuilder sb3 = new StringBuilder("onIntensityData : ");
                sb3.append(p3);
                sb3.append(' ');
                AbstractC1141j.C(sb3, p10 != null ? Integer.valueOf(p10.length) : null, joyGemOperate);
                callRecordAsrTranslateCallback2.onIntensityData(p3, p10);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onLastPackage() {
                callRecordAsrTranslateCallback2.onCompleted();
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onRecognizeText(AsrRes p3) {
                if (p3 == null) {
                    return;
                }
                Integer definiteIndex = p3.getDefiniteIndex();
                h.d(definiteIndex);
                int iIntValue = definiteIndex.intValue();
                String requestId = p3.getRequestId();
                if (!h.b(JoyGemCallRecordAsrTranslateOperate.currentSid, requestId) && JoyGemCallRecordAsrTranslateOperate.currentSid.length() > 0) {
                    JoyGemCallRecordAsrTranslateOperate.currentOffSet = JoyGemCallRecordAsrTranslateOperate.currentRtsIndex + 1 + JoyGemCallRecordAsrTranslateOperate.currentOffSet;
                }
                h.d(requestId);
                JoyGemCallRecordAsrTranslateOperate.currentSid = requestId;
                JoyGemCallRecordAsrTranslateOperate.currentRtsIndex = iIntValue;
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                StringBuilder sbN = d.n("JoyGemCallRecordAsrTranslateOperate onRecognizeText index = ", iIntValue, " sid = ", requestId, " : ");
                sbN.append(p3.getTextResult());
                joyGemOperate.showLog(sbN.toString());
                CallRecordAsrTranslateCallback callRecordAsrTranslateCallback3 = callRecordAsrTranslateCallback2;
                Boolean boolIsDefinite = p3.isDefinite();
                int i3 = JoyGemCallRecordAsrTranslateOperate.currentOffSet + iIntValue;
                String textResult = p3.getTextResult();
                h.d(textResult);
                callRecordAsrTranslateCallback3.onRecognizeText(new AsrTranslateData(boolIsDefinite, i3, textResult));
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onRecordError(int p3, String p10) {
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                joyGemOperate.showLog("JoyGemCallRecordAsrTranslateOperate onRecordError : " + p3 + ' ' + p10);
                JoyGemCallRecordAsrTranslateOperate.isRecording = false;
                if (p3 == 1) {
                    joyGemOperate.showLog("JoyGemCallRecordAsrTranslateOperate onRecordError ======= 耳机开启录音失败 ========");
                    JoyGemCallRecordAsrTranslateOperate.INSTANCE.startRecordError();
                    callRecordAsrTranslateCallback2.onRecordError(1003, p10);
                    return;
                }
                if (p3 != 1099) {
                    if (p3 == 1002 || p3 == 1003) {
                        JoyGemCallRecordAsrTranslateOperate.INSTANCE.startRecordError();
                        callRecordAsrTranslateCallback2.onRecordError(9999, p10);
                        return;
                    } else if (p3 != 30004) {
                        if (p3 != 30005) {
                            return;
                        }
                        JoyGemCallRecordAsrTranslateOperate.isRecording = true;
                        return;
                    }
                }
                joyGemOperate.showLog("JoyGemCallRecordAsrTranslateOperate onRecordError ======= 关闭录音 ========");
                StartBurstSdk.getInstance().getApi().stopDeviceRecord(2);
                JoyGemCallRecordAsrTranslateOperate.INSTANCE.startRecordError();
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onSpeakerResult(AsrRes p3) {
                JoyGemOperate.INSTANCE.showLog("onSpeakerResult: " + this.gson.toJson(p3));
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStereoRecognizeText(int channel, AsrRes asrRes) {
                if (asrRes == null) {
                    return;
                }
                String requestId = asrRes.getRequestId();
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                StringBuilder sbN = d.n("startDevicesRecordAsrAndTranslatePlay onStereoRecognizeText channel = ", channel, " sid = ", requestId, " currentIndex = ");
                sbN.append(asrRes.getDefiniteIndex());
                sbN.append("  ");
                sbN.append(asrRes.getTextResult());
                joyGemOperate.showLog(sbN.toString());
                CallRecordStereoUtils.INSTANCE.onStereoRecognizeText(channel, asrRes, callRecordAsrTranslateCallback2);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStereoSpeakerResult(int p3, AsrRes p10) {
                JoyGemOperate.INSTANCE.showLog("onStereoSpeakerResult: channel = " + p3 + ' ' + this.gson.toJson(p10));
                callRecordAsrTranslateCallback2.onStereoSpeakerResult(p3, p10);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStereoTranslateText(int channel, AsrRes asrRes) {
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                StringBuilder sbP = c.p(channel, "JoyGemCallRecordAsrTranslateOperate onStereoTranslateText channel = ", " : ");
                sbP.append(this.gson.toJson(asrRes));
                joyGemOperate.showLog(sbP.toString());
                if (asrRes == null) {
                    return;
                }
                CallRecordStereoAsrTranslateUtils.INSTANCE.onStereoTranslateText(channel, asrRes, callRecordAsrTranslateCallback2);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStereoTtsResult(int channel, int translateIndex, byte[] data) {
                AbstractC1141j.C(d.l(channel, translateIndex, "JoyGemCallRecordAsrTranslateOperate onStereoTtsResult channel = ", " translateIndex = ", " SampleRate = 16000 "), data != null ? Integer.valueOf(data.length) : null, JoyGemOperate.INSTANCE);
                if (data == null) {
                    return;
                }
                if (channel == 1) {
                    JoyGemCallRecordAsrTranslateOperate.INSTANCE.getAiTranslationOpusOperate().sendAITranslationOpusData(data);
                } else {
                    CallRecordAsrTranslateCallback.DefaultImpls.onStereoTTSResult$default(callRecordAsrTranslateCallback2, channel, 0, data, 2, null);
                }
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStop(String p3) {
                JoyGemOperate.INSTANCE.showLog("JoyGemCallRecordAsrTranslateOperate onStop : isStopRecording = " + JoyGemCallRecordAsrTranslateOperate.isCorrectStopRecording + ' ' + p3);
                if (JoyGemCallRecordAsrTranslateOperate.isCorrectStopRecording) {
                    CallRecordAsrTranslateCallback.DefaultImpls.onStop$default(callRecordAsrTranslateCallback2, null, p3, 1, null);
                } else {
                    callRecordAsrTranslateCallback2.onStop(CloseRecordingState.PASSIVELY_CLOSE_RECORDING, p3);
                }
                JoyGemCallRecordAsrTranslateOperate.isRecording = false;
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onTranslateText(AsrRes data) {
                JoyGemOperate.INSTANCE.showLog("JoyGemCallRecordAsrTranslateOperate onTranslateText : " + this.gson.toJson(data));
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onTtsResult(int translateIndex, byte[] data) {
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                StringBuilder sb3 = new StringBuilder("JoyGemCallRecordAsrTranslateOperate onTtsResult : ");
                sb3.append(translateIndex);
                sb3.append(' ');
                AbstractC1141j.C(sb3, data != null ? Integer.valueOf(data.length) : null, joyGemOperate);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onVoiceRecord(byte[] p3) {
                AbstractC1141j.C(new StringBuilder("JoyGemCallRecordAsrTranslateOperate setReceivedCallBack : "), p3 != null ? Integer.valueOf(p3.length) : null, JoyGemOperate.INSTANCE);
            }
        });
        StartBurstSdk.getInstance().getApi().startDeviceRecord(2, true, currentFromLanguageType, toLanguageType, true, TTsFormat.PCM, TTsType.STREAM, 1.0f, str);
    }

    public final void stopDeviceRecord() {
        isCorrectStopRecording = true;
        startRecordError();
        JoyGemOperate.INSTANCE.showLog("JoyGemCallRecordAsrTranslateOperate stopDeviceRecord ...");
        StartBurstSdk.getInstance().getApi().stopDeviceRecord(2);
    }
}
