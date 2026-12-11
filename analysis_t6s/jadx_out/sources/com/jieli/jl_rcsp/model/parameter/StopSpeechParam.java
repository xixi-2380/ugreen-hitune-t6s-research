package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class StopSpeechParam extends BaseParameter {
    private byte reason;
    private boolean isSyncIatText = false;
    private boolean isSyncNlpText = false;
    private boolean isPlayTTS = false;

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        return new byte[]{this.reason, (byte) ((this.isSyncIatText ? 1 : 0) + ((this.isSyncNlpText ? 1 : 0) << 1) + ((this.isPlayTTS ? 1 : 0) << 2))};
    }

    public byte getReason() {
        return this.reason;
    }

    public boolean isPlayTTS() {
        return this.isPlayTTS;
    }

    public boolean isSyncIatText() {
        return this.isSyncIatText;
    }

    public boolean isSyncNlpText() {
        return this.isSyncNlpText;
    }

    public StopSpeechParam setPlayTTS(boolean z10) {
        this.isPlayTTS = z10;
        return this;
    }

    public StopSpeechParam setReason(byte b10) {
        this.reason = b10;
        return this;
    }

    public StopSpeechParam setSyncIatText(boolean z10) {
        this.isSyncIatText = z10;
        return this;
    }

    public StopSpeechParam setSyncNlpText(boolean z10) {
        this.isSyncNlpText = z10;
        return this;
    }
}
