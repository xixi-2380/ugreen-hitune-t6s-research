package com.joygem.ai.callback;

import D0.c;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.android.exoplayer2.AbstractC1141j;
import com.joygem.ai.JoyGemOperate;
import com.joygem.ai.cmd.event.JoyGemChatEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J9\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u001d\u0010\u0013J'\u0010\"\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00072\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/joygem/ai/callback/VoiceChatCallback;", "", "", "var1", "Lkotlin/m;", "onStateChange", "(Ljava/lang/String;)V", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "dialogId", "sampleRate", "", "data", "", "isDataFinished", "onSpeech", "(III[BZ)V", "var2", "onAsr", "(ILjava/lang/String;)V", "var3", "onRespond", "(IZLjava/lang/String;)V", "onStop", "()V", "Lcom/joygem/ai/cmd/event/JoyGemChatEvent;", "joyGemChatEvent", "onChatControlEvent", "(Lcom/joygem/ai/cmd/event/JoyGemChatEvent;)V", "onError", "channelCount", "", "", "intensities", "onIntensityData", "(I[[F)V", "onTtsSampleRate", "(II)V", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface VoiceChatCallback {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onIntensityData(VoiceChatCallback voiceChatCallback, int i3, float[][] fArr) {
            AbstractC1141j.C(c.p(i3, "VoiceChatCallback onIntensityData channelCount:", " intensities:"), fArr != null ? Integer.valueOf(fArr.length) : null, JoyGemOperate.INSTANCE);
        }
    }

    void onAsr(int var1, String var2);

    void onChatControlEvent(JoyGemChatEvent joyGemChatEvent);

    void onError(int var1, String var2);

    void onIntensityData(int channelCount, float[][] intensities);

    void onRespond(int var1, boolean var2, String var3);

    void onSpeech(int index, int dialogId, int sampleRate, byte[] data, boolean isDataFinished);

    void onStateChange(String var1);

    void onStop();

    void onTtsSampleRate(int dialogId, int sampleRate);
}
