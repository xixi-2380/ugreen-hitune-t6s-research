package com.joygem.ai.cmd.callback;

import com.joygem.ai.cmd.down.DownstreamCommand;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/joygem/ai/cmd/callback/GetNoiseModeCallback;", "", "Lcom/joygem/ai/cmd/down/DownstreamCommand$NoiseMode;", RtspHeaders.Values.MODE, "Lkotlin/m;", "onNoiseMode", "(Lcom/joygem/ai/cmd/down/DownstreamCommand$NoiseMode;)V", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface GetNoiseModeCallback {
    void onNoiseMode(DownstreamCommand.NoiseMode mode);
}
