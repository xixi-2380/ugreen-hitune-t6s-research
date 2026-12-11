package com.joygem.ai;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.common.d;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.joygem.ai.callback.AsrTranslateData;
import com.joygem.ai.callback.CallRecordAsrTranslateCallback;
import com.joygem.ai.config.CloseRecordingState;
import com.joygem.ai.operate.OpusToPcmOperate;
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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0003R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/joygem/ai/JoyGemCallRecordOperate;", "", "<init>", "()V", "Lcom/joygem/ai/callback/CallRecordAsrTranslateCallback;", "asrTranslateCallback", "", "p0", "Lkotlin/m;", "switchOpusFileToWavFile", "(Lcom/joygem/ai/callback/CallRecordAsrTranslateCallback;Ljava/lang/String;)V", "Lcom/startburst/sdk/req/LanguageType;", "fromLanguageType", "callRecordAsrTranslateCallback", "startDeviceRecord", "(Lcom/startburst/sdk/req/LanguageType;Lcom/joygem/ai/callback/CallRecordAsrTranslateCallback;)V", "stopDeviceRecord", "release", "", "isCorrectStopRecording", "Z", "isRecording", "currentFromLanguageType", "Lcom/startburst/sdk/req/LanguageType;", "Lcom/joygem/ai/callback/CallRecordAsrTranslateCallback;", "getCallRecordAsrTranslateCallback", "()Lcom/joygem/ai/callback/CallRecordAsrTranslateCallback;", "setCallRecordAsrTranslateCallback", "(Lcom/joygem/ai/callback/CallRecordAsrTranslateCallback;)V", "", "currentRtsIndex", "I", "currentOffSet", "currentSid", "Ljava/lang/String;", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JoyGemCallRecordOperate {
    private static CallRecordAsrTranslateCallback callRecordAsrTranslateCallback;
    private static volatile int currentOffSet;
    private static volatile int currentRtsIndex;
    private static volatile boolean isCorrectStopRecording;
    private static volatile boolean isRecording;
    public static final JoyGemCallRecordOperate INSTANCE = new JoyGemCallRecordOperate();
    private static volatile LanguageType currentFromLanguageType = LanguageType.ZH_CN;
    private static volatile String currentSid = "";

    private JoyGemCallRecordOperate() {
    }

    public static /* synthetic */ void startDeviceRecord$default(JoyGemCallRecordOperate joyGemCallRecordOperate, LanguageType languageType, CallRecordAsrTranslateCallback callRecordAsrTranslateCallback2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            languageType = LanguageType.ZH_CN;
        }
        joyGemCallRecordOperate.startDeviceRecord(languageType, callRecordAsrTranslateCallback2);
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
                    OpusToPcmOperate.INSTANCE.switchOpusToPcmFile(p3, strS0, JoyGemOperate.INSTANCE.getCallRecordChannel(), new OpusSwitchFileCallback() { // from class: com.joygem.ai.JoyGemCallRecordOperate.switchOpusFileToWavFile.1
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

    public final CallRecordAsrTranslateCallback getCallRecordAsrTranslateCallback() {
        return callRecordAsrTranslateCallback;
    }

    public final void release() {
        isRecording = false;
    }

    public final void setCallRecordAsrTranslateCallback(CallRecordAsrTranslateCallback callRecordAsrTranslateCallback2) {
        callRecordAsrTranslateCallback = callRecordAsrTranslateCallback2;
    }

    public final void startDeviceRecord(LanguageType fromLanguageType, final CallRecordAsrTranslateCallback callRecordAsrTranslateCallback2) {
        h.g(callRecordAsrTranslateCallback2, "callRecordAsrTranslateCallback");
        if (isRecording) {
            JoyGemOperate.INSTANCE.showLog("JoyGemCallRecordOperate startDeviceRecord isRecording = " + isRecording + " 不能重复开启录音，请先关闭录音再重试。");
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
        String str = string + '/' + DateTimeUtils.INSTANCE.getCurrentDateTime() + ".opus";
        isCorrectStopRecording = false;
        isRecording = true;
        currentRtsIndex = 0;
        currentSid = "";
        currentOffSet = 0;
        CallRecordStereoUtils.INSTANCE.resetPram();
        StartBurstSdk.getInstance().getApi().setDeviceAsrCallback(new IAsrCallback() { // from class: com.joygem.ai.JoyGemCallRecordOperate.startDeviceRecord.1
            private final Gson gson = new Gson();

            public final Gson getGson() {
                return this.gson;
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onClose() {
                JoyGemOperate.INSTANCE.showLog("startDeviceRecord onClose");
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onFileSaved(String p3) {
                JoyGemOperate.INSTANCE.showLog("startDeviceRecord onFileSaved : " + p3);
                JoyGemCallRecordOperate.isRecording = false;
                JoyGemCallRecordOperate.INSTANCE.switchOpusFileToWavFile(callRecordAsrTranslateCallback2, p3);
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
                JoyGemOperate.INSTANCE.showLog("startDeviceRecord onLastPackage");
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
                if (!h.b(JoyGemCallRecordOperate.currentSid, requestId) && JoyGemCallRecordOperate.currentSid.length() > 0) {
                    JoyGemCallRecordOperate.currentOffSet = JoyGemCallRecordOperate.currentRtsIndex + 1 + JoyGemCallRecordOperate.currentOffSet;
                }
                h.d(requestId);
                JoyGemCallRecordOperate.currentSid = requestId;
                JoyGemCallRecordOperate.currentRtsIndex = iIntValue;
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                StringBuilder sbN = d.n("startDeviceRecord onRecognizeText index = ", iIntValue, " sid = ", requestId, " : ");
                sbN.append(p3.getTextResult());
                joyGemOperate.showLog(sbN.toString());
                CallRecordAsrTranslateCallback callRecordAsrTranslateCallback3 = callRecordAsrTranslateCallback2;
                Boolean boolIsDefinite = p3.isDefinite();
                int i3 = JoyGemCallRecordOperate.currentOffSet + iIntValue;
                String textResult = p3.getTextResult();
                h.d(textResult);
                callRecordAsrTranslateCallback3.onRecognizeText(new AsrTranslateData(boolIsDefinite, i3, textResult));
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onRecordError(int p3, String p10) {
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                joyGemOperate.showLog("startDeviceRecord onRecordError : " + p3 + ' ' + p10);
                JoyGemCallRecordOperate.isRecording = false;
                if (p3 == 1) {
                    joyGemOperate.showLog("startDeviceRecord onRecordError ======= 耳机开启录音失败 ========");
                    callRecordAsrTranslateCallback2.onRecordError(1003, p10);
                    return;
                }
                if (p3 != 1099) {
                    if (p3 == 1002 || p3 == 1003) {
                        callRecordAsrTranslateCallback2.onRecordError(9999, p10);
                        return;
                    } else if (p3 != 30004) {
                        if (p3 != 30005) {
                            return;
                        }
                        JoyGemCallRecordOperate.isRecording = true;
                        return;
                    }
                }
                joyGemOperate.showLog("startDeviceRecord onRecordError ======= 关闭录音 ========");
                StartBurstSdk.getInstance().getApi().stopDeviceRecord(2);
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
            public void onStop(String p3) {
                JoyGemOperate.INSTANCE.showLog("startDeviceRecord onStop : isStopRecording = " + JoyGemCallRecordOperate.isCorrectStopRecording + ' ' + p3);
                if (JoyGemCallRecordOperate.isCorrectStopRecording) {
                    CallRecordAsrTranslateCallback.DefaultImpls.onStop$default(callRecordAsrTranslateCallback2, null, p3, 1, null);
                } else {
                    callRecordAsrTranslateCallback2.onStop(CloseRecordingState.PASSIVELY_CLOSE_RECORDING, p3);
                }
                JoyGemCallRecordOperate.isRecording = false;
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onVoiceRecord(byte[] p3) {
                AbstractC1141j.C(new StringBuilder("startDeviceRecord setReceivedCallBack : "), p3 != null ? Integer.valueOf(p3.length) : null, JoyGemOperate.INSTANCE);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onTranslateText(AsrRes p3) {
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStereoTranslateText(int p3, AsrRes p10) {
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onTtsResult(int p3, byte[] p10) {
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStereoTtsResult(int p3, int p10, byte[] p11) {
            }
        });
        StartBurstSdk.getInstance().getApi().startDeviceRecord(2, false, currentFromLanguageType, LanguageType.AUTO, false, TTsFormat.PCM, TTsType.STREAM, 1.0f, str);
    }

    public final void stopDeviceRecord() {
        isCorrectStopRecording = true;
        JoyGemOperate.INSTANCE.showLog("JoyGemCallRecordOperate stopDeviceRecord ...");
        StartBurstSdk.getInstance().getApi().stopDeviceRecord(2);
    }
}
