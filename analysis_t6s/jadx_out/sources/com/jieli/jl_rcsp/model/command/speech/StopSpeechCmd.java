package com.jieli.jl_rcsp.model.command.speech;

import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.parameter.StopSpeechParam;
import com.jieli.jl_rcsp.model.response.StopSpeechResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class StopSpeechCmd extends CommandWithParamAndResponse<StopSpeechParam, StopSpeechResponse> {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ReplyParam extends StopSpeechParam {
        private boolean isPlayTTS;
        private boolean isSyncIatText;
        private boolean isSyncNlpText;

        public ReplyParam(boolean z10, boolean z11, boolean z12) {
            this.isSyncIatText = z10;
            this.isSyncNlpText = z11;
            this.isPlayTTS = z12;
        }

        @Override // com.jieli.jl_rcsp.model.parameter.StopSpeechParam, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return new byte[]{(byte) ((this.isSyncIatText ? 1 : 0) + ((this.isSyncNlpText ? 1 : 0) << 1) + ((this.isPlayTTS ? 1 : 0) << 2))};
        }
    }

    public StopSpeechCmd(StopSpeechParam stopSpeechParam) {
        super(5, "StopSpeechCmd", stopSpeechParam);
    }
}
