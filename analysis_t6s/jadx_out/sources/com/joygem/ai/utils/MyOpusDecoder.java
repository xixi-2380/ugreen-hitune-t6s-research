package com.joygem.ai.utils;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.android.exoplayer2.AbstractC1141j;
import com.joygem.ai.JoyGemOperate;
import com.joygem.opus.OpusOperate;
import com.joygem.opus.manager.OpusDecodeStreamCallback;
import com.startburst.sdk.api.BaseOpusDecoder;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J/\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/joygem/ai/utils/MyOpusDecoder;", "Lcom/startburst/sdk/api/BaseOpusDecoder;", "<init>", "()V", "Lkotlin/m;", "startDecodeTask", "Lcom/startburst/sdk/api/BaseOpusDecoder$DecoderConfig;", "config", "", "requestId", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "", "opusData", "decode", "(Lcom/startburst/sdk/api/BaseOpusDecoder$DecoderConfig;II[B)V", "decoderConfig", "Lcom/startburst/sdk/api/BaseOpusDecoder$DecoderConfig;", "Lcom/joygem/opus/manager/OpusDecodeStreamCallback;", "opusDecodeStreamCallback", "Lcom/joygem/opus/manager/OpusDecodeStreamCallback;", "getOpusDecodeStreamCallback", "()Lcom/joygem/opus/manager/OpusDecodeStreamCallback;", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MyOpusDecoder extends BaseOpusDecoder {
    private volatile BaseOpusDecoder.DecoderConfig decoderConfig;
    private final OpusDecodeStreamCallback opusDecodeStreamCallback = new OpusDecodeStreamCallback() { // from class: com.joygem.ai.utils.MyOpusDecoder$opusDecodeStreamCallback$1
        @Override // com.joygem.opus.manager.OpusDecodeStreamCallback
        public void onDecodedData(byte[] pcmData) {
            h.g(pcmData, "pcmData");
            MyOpusDecoder myOpusDecoder = this.this$0;
            BaseOpusDecoder.DecoderConfig decoderConfig = myOpusDecoder.decoderConfig;
            myOpusDecoder.onDecodedPCMData(decoderConfig != null ? decoderConfig.numChannels : 1, 0, 0, pcmData);
        }

        @Override // com.joygem.opus.manager.OpusDecodeStreamCallback
        public void onError(int code, String message) {
            h.g(message, "message");
            JoyGemOperate.INSTANCE.showLog("MyOpusDecoder opusToPcmData Error: " + code + ' ' + message);
        }
    };

    private final void startDecodeTask() {
        JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
        StringBuilder sb2 = new StringBuilder("MyOpusDecoder startDecodeTask =============== sampleRate = ");
        BaseOpusDecoder.DecoderConfig decoderConfig = this.decoderConfig;
        sb2.append(decoderConfig != null ? Integer.valueOf(decoderConfig.sampleRate) : null);
        sb2.append(" numChannels = ");
        BaseOpusDecoder.DecoderConfig decoderConfig2 = this.decoderConfig;
        AbstractC1141j.C(sb2, decoderConfig2 != null ? Integer.valueOf(decoderConfig2.numChannels) : null, joyGemOperate);
        OpusOperate opusOperate = OpusOperate.INSTANCE;
        BaseOpusDecoder.DecoderConfig decoderConfig3 = this.decoderConfig;
        int i3 = decoderConfig3 != null ? decoderConfig3.numChannels : 1;
        BaseOpusDecoder.DecoderConfig decoderConfig4 = this.decoderConfig;
        OpusOperate.startDecodeOpusToPcmDataTask$default(opusOperate, decoderConfig4 != null ? decoderConfig4.sampleRate : 16000L, i3, 0, this.opusDecodeStreamCallback, 4, null);
    }

    @Override // com.startburst.sdk.api.BaseOpusDecoder, com.startburst.sdk.api.IOpusDecoder
    public void decode(BaseOpusDecoder.DecoderConfig config, int requestId, int index, byte[] opusData) {
        BaseOpusDecoder.DecoderConfig decoderConfig;
        h.g(config, "config");
        h.g(opusData, "opusData");
        if (this.decoderConfig == null) {
            JoyGemOperate.INSTANCE.showLog("MyOpusDecoder decode 111 =============== sampleRate = " + config.sampleRate + " numChannels = " + config.numChannels);
            this.decoderConfig = config;
            startDecodeTask();
        } else {
            BaseOpusDecoder.DecoderConfig decoderConfig2 = this.decoderConfig;
            if (decoderConfig2 == null || config.sampleRate != decoderConfig2.sampleRate || (decoderConfig = this.decoderConfig) == null || config.numChannels != decoderConfig.numChannels) {
                JoyGemOperate.INSTANCE.showLog("MyOpusDecoder decode 222 =============== sampleRate = " + config.sampleRate + " numChannels = " + config.numChannels);
                this.decoderConfig = config;
                OpusOperate.INSTANCE.stopDecodeOpusToPcmDataTask();
                startDecodeTask();
            }
        }
        OpusOperate.INSTANCE.putOpusDataToDecodeTask(opusData);
    }

    public final OpusDecodeStreamCallback getOpusDecodeStreamCallback() {
        return this.opusDecodeStreamCallback;
    }
}
