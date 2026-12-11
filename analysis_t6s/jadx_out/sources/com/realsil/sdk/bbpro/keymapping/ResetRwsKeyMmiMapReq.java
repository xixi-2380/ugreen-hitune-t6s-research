package com.realsil.sdk.bbpro.keymapping;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ResetRwsKeyMmiMapReq extends AppReq {
    public static final byte BUD_TYPE_ALL = 3;
    public static final byte BUD_TYPE_LCH = 1;
    public static final byte BUD_TYPE_RCH = 2;
    public static final byte BUD_TYPE_RESERVE = -1;
    public static final byte BUD_TYPE_STEREO = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25584a;

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        byte b10 = this.f25584a;
        return AbstractC1141j.h(2).packet(getCommandId(), b10 != -1 ? new byte[]{b10} : null).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 1802;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 1800;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("ResetRwsKeyMmiMapReq(0x%04X) {", Integer.valueOf(getCommandId())));
        byte b10 = this.f25584a;
        if (b10 != -1) {
            sb2.append(String.format("\n\tbudType=0x%02X", Byte.valueOf(b10)));
        }
        sb2.append("\n}");
        return sb2.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f25585a;

        public Builder() {
            this.f25585a = (byte) -1;
        }

        public ResetRwsKeyMmiMapReq build() {
            return new ResetRwsKeyMmiMapReq(this.f25585a);
        }

        public Builder(byte b10) {
            this.f25585a = b10;
        }
    }

    public ResetRwsKeyMmiMapReq(byte b10) {
        this.f25584a = b10;
    }
}
