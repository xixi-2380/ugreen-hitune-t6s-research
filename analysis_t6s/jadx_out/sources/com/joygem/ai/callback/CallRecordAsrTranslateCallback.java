package com.joygem.ai.callback;

import D0.c;
import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.google.android.exoplayer2.AbstractC1141j;
import com.joygem.ai.JoyGemOperate;
import com.joygem.ai.config.CloseRecordingState;
import com.startburst.sdk.resp.AsrRes;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\r\u0010\fJ+\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0016\u001a\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ+\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u0012J\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H&¢\u0006\u0004\b\u001f\u0010\u001eJ\u0019\u0010 \u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b \u0010!J'\u0010&\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00022\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#H\u0016¢\u0006\u0004\b&\u0010'J!\u0010+\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/joygem/ai/callback/CallRecordAsrTranslateCallback;", "", "", AUserTrack.UTKEY_ERROR_CODE, "", "errorMsg", "Lkotlin/m;", "onRecordError", "(ILjava/lang/String;)V", "Lcom/joygem/ai/callback/AsrTranslateData;", "data", "onRecognizeText", "(Lcom/joygem/ai/callback/AsrTranslateData;)V", "onTranslateText", "translateIndex", "sampleRate", "", "onTtsResult", "(II[B)V", "Lcom/joygem/ai/config/CloseRecordingState;", "closeRecordingState", "filePath", "onStop", "(Lcom/joygem/ai/config/CloseRecordingState;Ljava/lang/String;)V", "channel", "onStereoRecognizeText", "(ILcom/joygem/ai/callback/AsrTranslateData;)V", "onStereoTranslateText", "onStereoTTSResult", "onCompleted", "()V", "notOnCall", "onFileSaved", "(Ljava/lang/String;)V", "channelCount", "", "", "intensities", "onIntensityData", "(I[[F)V", "channels", "Lcom/startburst/sdk/resp/AsrRes;", "asrRes", "onStereoSpeakerResult", "(ILcom/startburst/sdk/resp/AsrRes;)V", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface CallRecordAsrTranslateCallback {
    void notOnCall();

    void onCompleted();

    void onFileSaved(String filePath);

    void onIntensityData(int channelCount, float[][] intensities);

    void onRecognizeText(AsrTranslateData data);

    void onRecordError(int errorCode, String errorMsg);

    void onStereoRecognizeText(int channel, AsrTranslateData data);

    void onStereoSpeakerResult(int channels, AsrRes asrRes);

    void onStereoTTSResult(int channel, int sampleRate, byte[] data);

    void onStereoTranslateText(int channel, AsrTranslateData data);

    void onStop(CloseRecordingState closeRecordingState, String filePath);

    void onTranslateText(AsrTranslateData data);

    void onTtsResult(int translateIndex, int sampleRate, byte[] data);

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onCompleted(CallRecordAsrTranslateCallback callRecordAsrTranslateCallback) {
            JoyGemOperate.INSTANCE.showLog("CallRecordAsrTranslateCallback onCompleted()");
        }

        public static void onIntensityData(CallRecordAsrTranslateCallback callRecordAsrTranslateCallback, int i3, float[][] fArr) {
            AbstractC1141j.C(c.p(i3, "CallRecordAsrTranslateCallback onIntensityData channelCount:", " intensities:"), fArr != null ? Integer.valueOf(fArr.length) : null, JoyGemOperate.INSTANCE);
        }

        public static void onStereoRecognizeText(CallRecordAsrTranslateCallback callRecordAsrTranslateCallback, int i3, AsrTranslateData asrTranslateData) {
            JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
            StringBuilder sbP = c.p(i3, "CallRecordAsrTranslateCallback onStereoRecognizeText channel: ", ", data: ");
            sbP.append(asrTranslateData != null ? Integer.valueOf(asrTranslateData.getIndex()) : null);
            sbP.append(' ');
            sbP.append(asrTranslateData != null ? asrTranslateData.getText() : null);
            joyGemOperate.showLog(sbP.toString());
        }

        public static /* synthetic */ void onStereoTTSResult$default(CallRecordAsrTranslateCallback callRecordAsrTranslateCallback, int i3, int i10, byte[] bArr, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onStereoTTSResult");
            }
            if ((i11 & 2) != 0) {
                i10 = 16000;
            }
            callRecordAsrTranslateCallback.onStereoTTSResult(i3, i10, bArr);
        }

        public static void onStereoTranslateText(CallRecordAsrTranslateCallback callRecordAsrTranslateCallback, int i3, AsrTranslateData asrTranslateData) {
            JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
            StringBuilder sbP = c.p(i3, "CallRecordAsrTranslateCallback onStereoTranslateText channel: ", ", data: ");
            sbP.append(asrTranslateData != null ? Integer.valueOf(asrTranslateData.getIndex()) : null);
            sbP.append(' ');
            sbP.append(asrTranslateData != null ? asrTranslateData.getText() : null);
            joyGemOperate.showLog(sbP.toString());
        }

        public static /* synthetic */ void onStop$default(CallRecordAsrTranslateCallback callRecordAsrTranslateCallback, CloseRecordingState closeRecordingState, String str, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onStop");
            }
            if ((i3 & 1) != 0) {
                closeRecordingState = CloseRecordingState.ACTIVELY_CLOSE_RECORDING;
            }
            callRecordAsrTranslateCallback.onStop(closeRecordingState, str);
        }

        public static /* synthetic */ void onTtsResult$default(CallRecordAsrTranslateCallback callRecordAsrTranslateCallback, int i3, int i10, byte[] bArr, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onTtsResult");
            }
            if ((i11 & 2) != 0) {
                i10 = 16000;
            }
            callRecordAsrTranslateCallback.onTtsResult(i3, i10, bArr);
        }

        public static void onStereoSpeakerResult(CallRecordAsrTranslateCallback callRecordAsrTranslateCallback, int i3, AsrRes asrRes) {
        }

        public static void onStereoTTSResult(CallRecordAsrTranslateCallback callRecordAsrTranslateCallback, int i3, int i10, byte[] bArr) {
        }
    }
}
