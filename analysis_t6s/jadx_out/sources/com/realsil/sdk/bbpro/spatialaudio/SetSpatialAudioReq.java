package com.realsil.sdk.bbpro.spatialaudio;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SetSpatialAudioReq extends AppReq {
    public static final byte SPATIAL_AUDIO_CLOSE = 0;
    public static final byte SPATIAL_AUDIO_NO_CHANGE = 2;
    public static final byte SPATIAL_AUDIO_OPEN = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25792a;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f25793a;

        public SetSpatialAudioReq build() {
            return new SetSpatialAudioReq(this.f25793a);
        }

        public Builder mode(byte b10) {
            this.f25793a = b10;
            return this;
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return AbstractC1141j.h(2).packet(getCommandId(), new byte[]{this.f25792a}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 534;
    }

    public String toString() {
        return String.format("SetSpatialAudioReq(0x%04X) {", Integer.valueOf(getCommandId())) + String.format("\n\tmode=0x%02X", Byte.valueOf(this.f25792a)) + "\n}";
    }

    public SetSpatialAudioReq(byte b10) {
        this.f25792a = b10;
    }
}
