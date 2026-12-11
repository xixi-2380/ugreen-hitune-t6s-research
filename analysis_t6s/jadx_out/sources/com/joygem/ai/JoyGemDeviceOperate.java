package com.joygem.ai;

import D0.c;
import android.content.Context;
import android.text.TextUtils;
import androidx.media3.common.d;
import com.doubaosdk.doubaoagentsdk.callback.BtMsgCallback;
import com.doubaosdk.doubaoagentsdk.callback.IBtReceiverCallback;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.joygem.ai.callback.AsrTranslateCallback;
import com.joygem.ai.cmd.JoyGemDeviceControlOperate;
import com.joygem.ai.config.CloseRecordingState;
import com.joygem.ai.operate.OpusToPcmOperate;
import com.joygem.ai.utils.DateTimeUtils;
import com.joygem.ai.utils.DeviceRecordUtils;
import com.joygem.opus.PcmToWavConverter;
import com.joygem.opus.manager.OpusSwitchFileCallback;
import com.luck.picture.lib.config.PictureMimeType;
import com.startburst.sdk.StartBurstSdk;
import com.startburst.sdk.api.IAsrCallback;
import com.startburst.sdk.api.OnDeviceRecordStateListener;
import com.startburst.sdk.req.LanguageType;
import com.startburst.sdk.req.TTsFormat;
import com.startburst.sdk.req.TTsType;
import com.startburst.sdk.resp.AsrRes;
import java.io.File;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u0003J\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u0003J\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u0003JO\u0010&\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\b¢\u0006\u0004\b(\u0010\u0003J\u0017\u0010+\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\b¢\u0006\u0004\b-\u0010\u0003R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u0010\u000eR\u0014\u00106\u001a\u0002058\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00108\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010:\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010>\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u00109\u001a\u0004\b>\u0010;\"\u0004\b?\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010C\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lcom/joygem/ai/JoyGemDeviceOperate;", "", "<init>", "()V", "Lcom/joygem/ai/callback/AsrTranslateCallback;", "asrTranslateCallback", "", "p0", "Lkotlin/m;", "switchOpusFileToWavFile", "(Lcom/joygem/ai/callback/AsrTranslateCallback;Ljava/lang/String;)V", "Lcom/joygem/ai/ReceivedSdkDataCallBack;", "receivedSdkDataCallBack", "setReceivedDataFromSdkCallBack", "(Lcom/joygem/ai/ReceivedSdkDataCallBack;)V", "", "data", "Ljava/util/UUID;", "notifyUUID", "sendDataToSdk", "([BLjava/util/UUID;)V", "Lcom/startburst/sdk/req/LanguageType;", "fromLanguageType", "startDeviceRecord", "(Lcom/startburst/sdk/req/LanguageType;Lcom/joygem/ai/callback/AsrTranslateCallback;)V", "resumeDeviceRecord", "pauseDeviceRecord", "stopDeviceRecord", "", "isTranslate", "toLanguageType", "isTTs", "Lcom/startburst/sdk/req/TTsFormat;", "tTsFormat", "Lcom/startburst/sdk/req/TTsType;", "tTsType", "", "ttsSpeed", "startDeviceRecordAsrAndTranslatePlay", "(ZLcom/startburst/sdk/req/LanguageType;Lcom/startburst/sdk/req/LanguageType;ZLcom/startburst/sdk/req/TTsFormat;Lcom/startburst/sdk/req/TTsType;FLcom/joygem/ai/callback/AsrTranslateCallback;)V", "stopDeviceRecordAsrAndTranslatePlay", "Lcom/startburst/sdk/api/OnDeviceRecordStateListener;", "onDeviceRecordStateListener", "setOnDeviceRecordStateListener", "(Lcom/startburst/sdk/api/OnDeviceRecordStateListener;)V", "release", "Lcom/doubaosdk/doubaoagentsdk/callback/IBtReceiverCallback;", "deviceReceiverMsgCallback", "Lcom/doubaosdk/doubaoagentsdk/callback/IBtReceiverCallback;", "Lcom/joygem/ai/ReceivedSdkDataCallBack;", "getReceivedSdkDataCallBack", "()Lcom/joygem/ai/ReceivedSdkDataCallBack;", "setReceivedSdkDataCallBack", "", "RECORD_TYPE", "I", "isCorrectStopRecording", "Z", "isPauseRecording", "()Z", "setPauseRecording", "(Z)V", "isRecording", "setRecording", "Lcom/joygem/ai/CurrentDeviceRecordParam;", "currentDeviceRecordParam", "Lcom/joygem/ai/CurrentDeviceRecordParam;", "currentFromLanguageType", "Lcom/startburst/sdk/req/LanguageType;", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JoyGemDeviceOperate {
    private static final int RECORD_TYPE = 1;
    private static volatile CurrentDeviceRecordParam currentDeviceRecordParam;
    private static IBtReceiverCallback deviceReceiverMsgCallback;
    private static volatile boolean isCorrectStopRecording;
    private static volatile boolean isPauseRecording;
    private static volatile boolean isRecording;
    private static ReceivedSdkDataCallBack receivedSdkDataCallBack;
    public static final JoyGemDeviceOperate INSTANCE = new JoyGemDeviceOperate();
    private static volatile LanguageType currentFromLanguageType = LanguageType.ZH_CN;

    private JoyGemDeviceOperate() {
    }

    public static /* synthetic */ void sendDataToSdk$default(JoyGemDeviceOperate joyGemDeviceOperate, byte[] bArr, UUID uuid, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            uuid = JoyGemOperate.INSTANCE.getHsNotifyUUID();
        }
        joyGemDeviceOperate.sendDataToSdk(bArr, uuid);
    }

    public static /* synthetic */ void startDeviceRecord$default(JoyGemDeviceOperate joyGemDeviceOperate, LanguageType languageType, AsrTranslateCallback asrTranslateCallback, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            languageType = LanguageType.ZH_CN;
        }
        joyGemDeviceOperate.startDeviceRecord(languageType, asrTranslateCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void switchOpusFileToWavFile(final AsrTranslateCallback asrTranslateCallback, String p3) {
        if (!TextUtils.isEmpty(p3)) {
            h.d(p3);
            if (x.m0(p3, "opus", false)) {
                final File file = new File(p3);
                if (file.exists() && file.length() != 0) {
                    String strS0 = x.s0(p3, ".opus", ".pcm");
                    final String strS1 = x.s0(strS0, ".pcm", PictureMimeType.WAV);
                    OpusToPcmOperate.INSTANCE.switchOpusToPcmFile(p3, strS0, 1, new OpusSwitchFileCallback() { // from class: com.joygem.ai.JoyGemDeviceOperate.switchOpusFileToWavFile.1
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
                            PcmToWavConverter.convertPcmToWav(filePath, strS1);
                            new File(filePath).delete();
                            joyGemOperate.showLog("switchPcmToWavFile onComplete " + strS1);
                            AsrTranslateCallback asrTranslateCallback2 = asrTranslateCallback;
                            if (asrTranslateCallback2 != null) {
                                asrTranslateCallback2.onFileSaved(strS1);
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

    public final ReceivedSdkDataCallBack getReceivedSdkDataCallBack() {
        return receivedSdkDataCallBack;
    }

    public final boolean isPauseRecording() {
        return isPauseRecording;
    }

    public final boolean isRecording() {
        return isRecording;
    }

    public final void pauseDeviceRecord() {
        if (!isRecording) {
            JoyGemOperate.INSTANCE.showLog("JoyGemDeviceOperate pauseDeviceRecord 录音未开启不能暂停");
            return;
        }
        JoyGemOperate.INSTANCE.showLog("JoyGemDeviceOperate pauseDeviceRecord ...");
        isPauseRecording = true;
        StartBurstSdk.getInstance().getApi().stopDeviceRecord(1);
    }

    public final void release() {
        if (isPauseRecording) {
            JoyGemOperate.INSTANCE.showLog("断网/断ble 关闭设备录音");
            stopDeviceRecord();
        }
        isRecording = false;
    }

    public final void resumeDeviceRecord() {
        if (isRecording || currentDeviceRecordParam == null) {
            JoyGemOperate.INSTANCE.showLog("JoyGemDeviceOperate resumeDeviceRecord 未暂停录音，不能开启继续录音");
            return;
        }
        JoyGemOperate.INSTANCE.showLog("JoyGemDeviceOperate resumeDeviceRecord ...");
        LanguageType languageType = currentFromLanguageType;
        CurrentDeviceRecordParam currentDeviceRecordParam2 = currentDeviceRecordParam;
        h.d(currentDeviceRecordParam2);
        startDeviceRecord(languageType, currentDeviceRecordParam2.getAsrTranslateCallback());
    }

    public final void sendDataToSdk(byte[] data, UUID notifyUUID) {
        if (data == null || data.length == 0) {
            return;
        }
        if (!h.b(notifyUUID, JoyGemOperate.INSTANCE.getHsNotifyUUID())) {
            JoyGemDeviceControlOperate joyGemDeviceControlOperate = JoyGemDeviceControlOperate.INSTANCE;
            h.d(notifyUUID);
            joyGemDeviceControlOperate.parseNotifyData(data, notifyUUID);
        } else {
            IBtReceiverCallback iBtReceiverCallback = deviceReceiverMsgCallback;
            if (iBtReceiverCallback != null) {
                iBtReceiverCallback.onReceicerData(data);
            }
        }
    }

    public final void setOnDeviceRecordStateListener(final OnDeviceRecordStateListener onDeviceRecordStateListener) {
        StartBurstSdk.getInstance().getApi().setOnDeviceRecordStateListener(new OnDeviceRecordStateListener() { // from class: com.joygem.ai.JoyGemDeviceOperate.setOnDeviceRecordStateListener.1
            @Override // com.startburst.sdk.api.OnDeviceRecordStateListener
            public void onError(int p3, int p10) {
                JoyGemOperate.INSTANCE.showLog("setOnDeviceRecordStateListener onError : " + p3 + ' ' + p10);
                if (p10 == 1002 || p10 == 1003) {
                    OnDeviceRecordStateListener onDeviceRecordStateListener2 = onDeviceRecordStateListener;
                    if (onDeviceRecordStateListener2 != null) {
                        onDeviceRecordStateListener2.onError(9999, 9999);
                        return;
                    }
                    return;
                }
                OnDeviceRecordStateListener onDeviceRecordStateListener3 = onDeviceRecordStateListener;
                if (onDeviceRecordStateListener3 != null) {
                    onDeviceRecordStateListener3.onError(p3, p10);
                }
            }

            @Override // com.startburst.sdk.api.OnDeviceRecordStateListener
            public void onStateChange(int p3, int state) {
                JoyGemOperate.INSTANCE.showLog("setOnDeviceRecordStateListener onStateChange : 1 " + state);
                OnDeviceRecordStateListener onDeviceRecordStateListener2 = onDeviceRecordStateListener;
                if (onDeviceRecordStateListener2 != null) {
                    onDeviceRecordStateListener2.onStateChange(1, state);
                }
            }
        });
    }

    public final void setPauseRecording(boolean z10) {
        isPauseRecording = z10;
    }

    public final void setReceivedDataFromSdkCallBack(final ReceivedSdkDataCallBack receivedSdkDataCallBack2) {
        receivedSdkDataCallBack = receivedSdkDataCallBack2;
        StartBurstSdk.getInstance().getApi().setBtMsgCallBack(new BtMsgCallback() { // from class: com.joygem.ai.JoyGemDeviceOperate.setReceivedDataFromSdkCallBack.1
            @Override // com.doubaosdk.doubaoagentsdk.callback.BtMsgCallback
            public void setReceivedCallBack(IBtReceiverCallback p3) {
                JoyGemDeviceOperate.deviceReceiverMsgCallback = p3;
                JoyGemOperate.INSTANCE.showLog("setReceivedDataFromSdkCallBack setReceivedCallBack : " + p3);
            }

            @Override // com.doubaosdk.doubaoagentsdk.callback.BtMsgCallback
            public void toSend(byte[] p3) {
                ReceivedSdkDataCallBack receivedSdkDataCallBack3 = receivedSdkDataCallBack2;
                if (receivedSdkDataCallBack3 != null) {
                    ReceivedSdkDataCallBack.DefaultImpls.onReceivedData$default(receivedSdkDataCallBack3, p3, null, null, 6, null);
                }
            }
        });
    }

    public final void setReceivedSdkDataCallBack(ReceivedSdkDataCallBack receivedSdkDataCallBack2) {
        receivedSdkDataCallBack = receivedSdkDataCallBack2;
    }

    public final void setRecording(boolean z10) {
        isRecording = z10;
    }

    public final void startDeviceRecord(LanguageType fromLanguageType, final AsrTranslateCallback asrTranslateCallback) {
        String saveFilePath;
        h.g(asrTranslateCallback, "asrTranslateCallback");
        if (isRecording) {
            JoyGemOperate.INSTANCE.showLog("JoyGemDeviceOperate startDeviceRecord isRecording = " + isRecording + " 不能重复开启录音，请先关闭录音再重试。");
            return;
        }
        currentFromLanguageType = fromLanguageType;
        StringBuilder sb2 = new StringBuilder();
        JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
        Context context = joyGemOperate.getContext();
        sb2.append(context != null ? context.getExternalFilesDir(null) : null);
        sb2.append("/startburstsdk_log/cache");
        String string = sb2.toString();
        File file = new File(string);
        if (!file.exists()) {
            file.mkdirs();
        }
        String str = string + '/' + DateTimeUtils.INSTANCE.getCurrentDateTime() + ".opus";
        if (isPauseRecording) {
            joyGemOperate.showLog("JoyGemDeviceOperate startResumeDeviceRecord ...");
            CurrentDeviceRecordParam currentDeviceRecordParam2 = currentDeviceRecordParam;
            saveFilePath = currentDeviceRecordParam2 != null ? currentDeviceRecordParam2.getSaveFilePath() : null;
        } else {
            currentDeviceRecordParam = new CurrentDeviceRecordParam(1, asrTranslateCallback, str);
            DeviceRecordUtils.INSTANCE.resetPram();
            joyGemOperate.showLog("JoyGemDeviceOperate startDeviceRecord ...");
            saveFilePath = str;
        }
        isPauseRecording = false;
        isCorrectStopRecording = false;
        isRecording = true;
        StartBurstSdk.getInstance().getApi().setDeviceAsrCallback(new IAsrCallback() { // from class: com.joygem.ai.JoyGemDeviceOperate.startDeviceRecord.1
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
                JoyGemOperate joyGemOperate2 = JoyGemOperate.INSTANCE;
                joyGemOperate2.showLog("startDeviceRecord onFileSaved : " + p3);
                JoyGemDeviceOperate joyGemDeviceOperate = JoyGemDeviceOperate.INSTANCE;
                joyGemDeviceOperate.setRecording(false);
                if (!joyGemDeviceOperate.isPauseRecording()) {
                    joyGemDeviceOperate.switchOpusFileToWavFile(asrTranslateCallback, p3);
                } else {
                    joyGemOperate2.showLog("startDeviceRecord onFileSaved isPauseRecording......");
                    asrTranslateCallback.onPaused();
                }
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onIntensityData(int p3, float[][] p10) {
                JoyGemOperate joyGemOperate2 = JoyGemOperate.INSTANCE;
                StringBuilder sb3 = new StringBuilder("onIntensityData : ");
                sb3.append(p3);
                sb3.append(' ');
                AbstractC1141j.C(sb3, p10 != null ? Integer.valueOf(p10.length) : null, joyGemOperate2);
                asrTranslateCallback.onIntensityData(p3, p10);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onLastPackage() {
                asrTranslateCallback.onCompleted();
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
                JoyGemOperate joyGemOperate2 = JoyGemOperate.INSTANCE;
                StringBuilder sbN = d.n("startDeviceRecord onRecognizeText index = ", iIntValue, " sid = ", requestId, " : ");
                sbN.append(p3.getTextResult());
                joyGemOperate2.showLog(sbN.toString());
                DeviceRecordUtils.INSTANCE.onRecognizeText(p3, asrTranslateCallback);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onRecordError(int p3, String p10) {
                JoyGemOperate joyGemOperate2 = JoyGemOperate.INSTANCE;
                joyGemOperate2.showLog("startDeviceRecord onRecordError : " + p3 + ' ' + p10);
                JoyGemDeviceOperate joyGemDeviceOperate = JoyGemDeviceOperate.INSTANCE;
                joyGemDeviceOperate.setRecording(false);
                if (p3 == 1) {
                    joyGemOperate2.showLog("startDeviceRecord onRecordError ======= 耳机开启录音失败 ========");
                    asrTranslateCallback.onRecordError(1003, p10);
                    return;
                }
                if (p3 != 1099) {
                    if (p3 == 1002 || p3 == 1003) {
                        asrTranslateCallback.onRecordError(9999, p10);
                        return;
                    } else if (p3 != 30004) {
                        if (p3 != 30005) {
                            return;
                        }
                        joyGemDeviceOperate.setRecording(true);
                        return;
                    }
                }
                joyGemOperate2.showLog("startDeviceRecord onRecordError ======= stopDeviceRecord ========");
                StartBurstSdk.getInstance().getApi().stopDeviceRecord(1);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onSpeakerResult(AsrRes p3) {
                JoyGemOperate.INSTANCE.showLog("onSpeakerResult: " + this.gson.toJson(p3));
                asrTranslateCallback.onSpeakerResult(p3);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStereoRecognizeText(int channel, AsrRes asrRes) {
                if (asrRes == null) {
                    return;
                }
                String requestId = asrRes.getRequestId();
                JoyGemOperate joyGemOperate2 = JoyGemOperate.INSTANCE;
                StringBuilder sbN = d.n("onStereoRecognizeText channel = ", channel, " sid = ", requestId, " currentIndex = ");
                sbN.append(asrRes.getDefiniteIndex());
                sbN.append("  ");
                sbN.append(asrRes.getTextResult());
                joyGemOperate2.showLog(sbN.toString());
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStop(String p3) {
                JoyGemOperate joyGemOperate2 = JoyGemOperate.INSTANCE;
                joyGemOperate2.showLog("startDeviceRecord onStop : isStopRecording = " + JoyGemDeviceOperate.isCorrectStopRecording + ' ' + p3);
                if (JoyGemDeviceOperate.INSTANCE.isPauseRecording()) {
                    joyGemOperate2.showLog("startDeviceRecord onStop isPauseRecording......");
                } else if (JoyGemDeviceOperate.isCorrectStopRecording) {
                    AsrTranslateCallback.DefaultImpls.onStop$default(asrTranslateCallback, null, p3, 1, null);
                } else {
                    asrTranslateCallback.onStop(CloseRecordingState.PASSIVELY_CLOSE_RECORDING, p3);
                }
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onVoiceRecord(byte[] p3) {
                AbstractC1141j.C(new StringBuilder("startDeviceRecord setReceivedCallBack : "), p3 != null ? Integer.valueOf(p3.length) : null, JoyGemOperate.INSTANCE);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onTranslateText(AsrRes p3) {
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStereoSpeakerResult(int p3, AsrRes p10) {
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
        StartBurstSdk.getInstance().getApi().startDeviceRecord(1, false, currentFromLanguageType, LanguageType.AUTO, false, TTsFormat.PCM, TTsType.STREAM, 1.0f, saveFilePath);
    }

    public final void startDeviceRecordAsrAndTranslatePlay(boolean isTranslate, LanguageType fromLanguageType, LanguageType toLanguageType, boolean isTTs, TTsFormat tTsFormat, TTsType tTsType, float ttsSpeed, final AsrTranslateCallback asrTranslateCallback) {
        h.g(fromLanguageType, "fromLanguageType");
        h.g(toLanguageType, "toLanguageType");
        h.g(tTsFormat, "tTsFormat");
        h.g(tTsType, "tTsType");
        h.g(asrTranslateCallback, "asrTranslateCallback");
        if (isRecording) {
            JoyGemOperate.INSTANCE.showLog("JoyGemDeviceOperate startDeviceRecordAsrAndTranslatePlay isRecording = " + isRecording + " 不能重复开启录音，请先关闭录音再重试。");
            return;
        }
        isCorrectStopRecording = false;
        isRecording = true;
        DeviceRecordUtils.INSTANCE.resetPram();
        JoyGemOperate.INSTANCE.showLog("startDevicesRecordAsrAndTranslatePlay 1 " + isTranslate + ' ' + fromLanguageType + ' ' + toLanguageType + ' ' + isTTs + ' ' + tTsFormat + ' ' + tTsType);
        StartBurstSdk.getInstance().getApi().setDeviceAsrCallback(new IAsrCallback() { // from class: com.joygem.ai.JoyGemDeviceOperate.startDeviceRecordAsrAndTranslatePlay.1
            private final Gson gson = new Gson();

            public final Gson getGson() {
                return this.gson;
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onClose() {
                JoyGemOperate.INSTANCE.showLog("startDevicesRecordAsrAndTranslatePlay onClose");
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onFileSaved(String p3) {
                JoyGemDeviceOperate joyGemDeviceOperate = JoyGemDeviceOperate.INSTANCE;
                joyGemDeviceOperate.switchOpusFileToWavFile(asrTranslateCallback, p3);
                joyGemDeviceOperate.setRecording(false);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onIntensityData(int p3, float[][] p10) {
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                StringBuilder sb2 = new StringBuilder("onIntensityData : ");
                sb2.append(p3);
                sb2.append(' ');
                AbstractC1141j.C(sb2, p10 != null ? Integer.valueOf(p10.length) : null, joyGemOperate);
                asrTranslateCallback.onIntensityData(p3, p10);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onLastPackage() {
                asrTranslateCallback.onCompleted();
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
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                StringBuilder sbN = d.n("startDevicesRecordAsrAndTranslatePlay onRecognizeText index = ", iIntValue, " sid = ", requestId, " : ");
                sbN.append(p3.getTextResult());
                joyGemOperate.showLog(sbN.toString());
                DeviceRecordUtils.INSTANCE.onRecognizeText(p3, asrTranslateCallback);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onRecordError(int p3, String p10) {
                JoyGemDeviceOperate joyGemDeviceOperate = JoyGemDeviceOperate.INSTANCE;
                joyGemDeviceOperate.setRecording(false);
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                joyGemOperate.showLog("startDevicesRecordAsrAndTranslatePlay onRecordError : " + p3 + ' ' + p10);
                if (p3 == 1) {
                    joyGemOperate.showLog("startDeviceRecord onRecordError ======= 耳机开启录音失败 ========");
                    asrTranslateCallback.onRecordError(1003, p10);
                    return;
                }
                if (p3 == 1099 || p3 == 30004) {
                    joyGemOperate.showLog("startDevicesRecordAsrAndTranslatePlay onRecordError ======= stopDeviceRecord ========");
                    StartBurstSdk.getInstance().getApi().stopDeviceRecord(1);
                    return;
                }
                if (p3 == 30005) {
                    joyGemDeviceOperate.setRecording(true);
                    return;
                }
                switch (p3) {
                    case 1001:
                        asrTranslateCallback.onRecordError(p3, p10);
                        joyGemOperate.setRecording(false);
                        onStop(null);
                        onFileSaved(null);
                        break;
                    case 1002:
                    case 1003:
                        asrTranslateCallback.onRecordError(9999, p10);
                        break;
                }
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onSpeakerResult(AsrRes p3) {
                JoyGemOperate.INSTANCE.showLog("onSpeakerResult: " + this.gson.toJson(p3));
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStop(String p3) {
                JoyGemOperate.INSTANCE.showLog("startDevicesRecordAsrAndTranslatePlay onStop : isStopRecording = " + JoyGemDeviceOperate.isCorrectStopRecording + ' ' + p3);
                if (JoyGemDeviceOperate.isCorrectStopRecording) {
                    AsrTranslateCallback.DefaultImpls.onStop$default(asrTranslateCallback, null, p3, 1, null);
                } else {
                    asrTranslateCallback.onStop(CloseRecordingState.PASSIVELY_CLOSE_RECORDING, p3);
                }
                JoyGemDeviceOperate.INSTANCE.setRecording(false);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onTranslateText(AsrRes p3) {
                if (p3 == null || p3.getTranslateResult() == null) {
                    return;
                }
                AsrRes.TranslateResultDTO translateResult = p3.getTranslateResult();
                Integer definiteIndex = translateResult != null ? translateResult.getDefiniteIndex() : null;
                h.d(definiteIndex);
                int iIntValue = definiteIndex.intValue();
                String requestId = p3.getRequestId();
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                StringBuilder sbO = d.o("startDevicesRecordAsrAndTranslatePlay onTranslateText sid = ", requestId, " sid = ", requestId, " index = ");
                sbO.append(iIntValue);
                sbO.append(" : isDefinite = ");
                AsrRes.TranslateResultDTO translateResult2 = p3.getTranslateResult();
                sbO.append(translateResult2 != null ? translateResult2.isDefinite() : null);
                sbO.append(" : ");
                sbO.append(p3.getTranslateResult().getText());
                joyGemOperate.showLog(sbO.toString());
                DeviceRecordUtils.INSTANCE.onTranslateText(p3, asrTranslateCallback);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onTtsResult(int translateIndex, byte[] p3) {
                AbstractC1141j.C(c.p(translateIndex, "startDevicesRecordAsrAndTranslatePlay translateIndex： ", " SampleRate = 16000 onTtsResult : "), p3 != null ? Integer.valueOf(p3.length) : null, JoyGemOperate.INSTANCE);
                asrTranslateCallback.onTtsResult(translateIndex, 16000, p3);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onVoiceRecord(byte[] p3) {
                AbstractC1141j.C(new StringBuilder("startDevicesRecordAsrAndTranslatePlay setReceivedCallBack : "), p3 != null ? Integer.valueOf(p3.length) : null, JoyGemOperate.INSTANCE);
            }

            @Override // com.startburst.sdk.api.IAsrCallback
            public void onStereoRecognizeText(int p3, AsrRes p10) {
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
        StartBurstSdk.getInstance().getApi().startDeviceRecord(1, isTranslate, fromLanguageType, toLanguageType, isTTs, tTsFormat, tTsType, ttsSpeed, null);
    }

    public final void stopDeviceRecord() {
        if (!isPauseRecording || currentDeviceRecordParam == null) {
            isCorrectStopRecording = true;
            JoyGemOperate.INSTANCE.showLog("JoyGemDeviceOperate stopDeviceRecord ...");
            StartBurstSdk.getInstance().getApi().stopDeviceRecord(1);
            return;
        }
        JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
        joyGemOperate.showLog("JoyGemDeviceOperate stopDeviceRecord isPauseRecording onStop()");
        CurrentDeviceRecordParam currentDeviceRecordParam2 = currentDeviceRecordParam;
        h.d(currentDeviceRecordParam2);
        AsrTranslateCallback asrTranslateCallback = currentDeviceRecordParam2.getAsrTranslateCallback();
        CloseRecordingState closeRecordingState = CloseRecordingState.ACTIVELY_CLOSE_RECORDING;
        CurrentDeviceRecordParam currentDeviceRecordParam3 = currentDeviceRecordParam;
        h.d(currentDeviceRecordParam3);
        asrTranslateCallback.onStop(closeRecordingState, currentDeviceRecordParam3.getSaveFilePath());
        StringBuilder sb2 = new StringBuilder("JoyGemDeviceOperate stopDeviceRecord isPauseRecording onFileSaved() saveFilePath:");
        CurrentDeviceRecordParam currentDeviceRecordParam4 = currentDeviceRecordParam;
        h.d(currentDeviceRecordParam4);
        sb2.append(currentDeviceRecordParam4.getSaveFilePath());
        joyGemOperate.showLog(sb2.toString());
        CurrentDeviceRecordParam currentDeviceRecordParam5 = currentDeviceRecordParam;
        h.d(currentDeviceRecordParam5);
        AsrTranslateCallback asrTranslateCallback2 = currentDeviceRecordParam5.getAsrTranslateCallback();
        CurrentDeviceRecordParam currentDeviceRecordParam6 = currentDeviceRecordParam;
        h.d(currentDeviceRecordParam6);
        switchOpusFileToWavFile(asrTranslateCallback2, currentDeviceRecordParam6.getSaveFilePath());
        isPauseRecording = false;
    }

    public final void stopDeviceRecordAsrAndTranslatePlay() {
        JoyGemOperate.INSTANCE.showLog("JoyGemDeviceOperate stopDeviceRecordAsrAndTranslatePlay ...");
        isCorrectStopRecording = true;
        StartBurstSdk.getInstance().getApi().stopDeviceRecord(1);
    }
}
