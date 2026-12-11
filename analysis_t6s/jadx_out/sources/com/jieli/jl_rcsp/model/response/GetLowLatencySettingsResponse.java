package com.jieli.jl_rcsp.model.response;

import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.RcspUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class GetLowLatencySettingsResponse extends CommonResponse {
    private int delayMs;
    private int mtu;

    public GetLowLatencySettingsResponse() {
        this(20);
    }

    public int getDelayMs() {
        return this.delayMs;
    }

    public int getMtu() {
        return this.mtu;
    }

    public GetLowLatencySettingsResponse setDelayMs(int i3) {
        this.delayMs = i3;
        return this;
    }

    public GetLowLatencySettingsResponse setMtu(int i3) {
        this.mtu = RcspUtil.formatBleMtu(i3);
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return "GetLowLatencySettingsResponse{mtu=" + this.mtu + ", delayMs=" + this.delayMs + "} " + super.toString();
    }

    public GetLowLatencySettingsResponse(int i3) {
        this(i3, 50);
    }

    public GetLowLatencySettingsResponse(int i3, int i10) {
        this.mtu = 20;
        this.delayMs = 50;
        setMtu(i3);
        setDelayMs(i10);
    }
}
