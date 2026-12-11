package com.realsil.sdk.bbpro.profile;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class GetCfgSettingsReq extends AppReq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25782a;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f25783a;

        public Builder(byte b10) {
            this.f25783a = b10;
        }

        public GetCfgSettingsReq build() {
            return new GetCfgSettingsReq(this.f25783a);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return AbstractC1141j.h(2).packet(getCommandId(), new byte[]{this.f25782a}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 23;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 24;
    }

    public String toString() {
        return String.format("GetCfgSettingsReq(0x%04X) {", Integer.valueOf(getCommandId())) + String.format("\n\ttype=0x%02X", Byte.valueOf(this.f25782a)) + "\n}";
    }

    public GetCfgSettingsReq(byte b10) {
        this.f25782a = b10;
    }
}
