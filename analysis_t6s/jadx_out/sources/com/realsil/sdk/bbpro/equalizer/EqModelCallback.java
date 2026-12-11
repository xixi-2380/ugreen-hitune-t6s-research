package com.realsil.sdk.bbpro.equalizer;

import com.realsil.sdk.bbpro.internal.ModelClientCallback;
import com.realsil.sdk.bbpro.model.DspParams;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class EqModelCallback extends ModelClientCallback {
    public void onDspAudioEqReport(byte b10, byte b11, byte[] bArr) {
    }

    public void onDspAudioEqReport(byte b10, AudioEq audioEq) {
    }

    public void onClearAudioEqResponse(byte b10) {
    }

    @Deprecated
    public void onDisableAudioEqResponse(byte b10) {
    }

    public void onDspParamsChanged(DspParams dspParams) {
    }

    public void onDspStatusChanged(byte b10) {
    }

    @Deprecated
    public void onEnableAudioEqResponse(byte b10) {
    }

    public void onGamingModeStatusChanged(boolean z10) {
    }

    public void onResetAudioEqIndexResponse(byte b10) {
    }

    public void onAudioEqEntryIndexReport(byte b10, EqEntryIndex eqEntryIndex) {
    }

    public void onAudioEqIndexParamsReport(byte b10, EqIndex eqIndex) {
    }

    public void onAudioEqStateReport(byte b10, byte b11) {
    }

    public void onSetAudioEqIndexResponse(byte b10, int i3) {
    }

    public void onAudioEqBasicInfoReport(byte b10, int i3, EqInfo eqInfo) {
    }

    public void onAudioEqEntryNumberReport(byte b10, int i3, int i10) {
    }

    public void onAudioEqIndexReport(byte b10, int i3, int i10) {
    }

    public void onMicAudioEqBasicInfoReport(byte b10, int i3, EqInfo eqInfo) {
    }

    public void onSetAudioEqIndexParamsResponse(byte b10, int i3, int i10, int i11) {
    }
}
