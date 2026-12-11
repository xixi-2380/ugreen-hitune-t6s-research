package com.jieli.jl_rcsp.model.response;

import com.jieli.jl_rcsp.model.base.CommonResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class StopSpeechResponse extends CommonResponse {
    private boolean isSyncIatText = false;
    private boolean isSyncNlpText = false;
    private boolean isPlayTTS = false;

    public boolean isPlayTTS() {
        return this.isPlayTTS;
    }

    public boolean isSyncIatText() {
        return this.isSyncIatText;
    }

    public boolean isSyncNlpText() {
        return this.isSyncNlpText;
    }

    public StopSpeechResponse setPlayTTS(boolean z10) {
        this.isPlayTTS = z10;
        return this;
    }

    public StopSpeechResponse setSyncIatText(boolean z10) {
        this.isSyncIatText = z10;
        return this;
    }

    public StopSpeechResponse setSyncNlpText(boolean z10) {
        this.isSyncNlpText = z10;
        return this;
    }
}
