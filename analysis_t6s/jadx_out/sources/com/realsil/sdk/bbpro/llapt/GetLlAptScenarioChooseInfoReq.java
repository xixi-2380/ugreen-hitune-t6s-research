package com.realsil.sdk.bbpro.llapt;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class GetLlAptScenarioChooseInfoReq extends AppReq {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {
        public GetLlAptScenarioChooseInfoReq build() {
            return new GetLlAptScenarioChooseInfoReq();
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return AbstractC1141j.h(2).packet(getCommandId(), null).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3126;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3126;
    }

    public String toString() {
        return String.format("GetLlAptBrightnessInfoReq(0x%04X) {", Integer.valueOf(getCommandId())).concat("\n}");
    }

    public GetLlAptScenarioChooseInfoReq() {
    }
}
