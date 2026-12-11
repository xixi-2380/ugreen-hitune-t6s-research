package com.realsil.sdk.bbpro.vendor;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class GetFwVersionReq extends AppReq {
    public static final byte TYPE_OTA_PRIMARY_FW_VERSION = 2;
    public static final byte TYPE_OTA_SECONDARY_FW_VERSION = 3;
    public static final byte TYPE_PRIMARY_FW_VERSION = 0;
    public static final byte TYPE_PRIMARY_UI_OTA_VERSION = 4;
    public static final byte TYPE_SECONDARY_FW_VERSION = 1;
    public static final byte TYPE_SECONDARY_UI_OTA_VERSION = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25794a;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f25795a;

        public Builder(byte b10) {
            this.f25795a = b10;
        }

        public GetFwVersionReq build() {
            return new GetFwVersionReq(this.f25795a);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return AbstractC1141j.h(2).packet(getCommandId(), new byte[]{this.f25794a}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 776;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 2313;
    }

    public String toString() {
        return String.format("GetFwVersionReq(0x%04X) {", Integer.valueOf(getCommandId())) + String.format("\n\ttype=0x%02X", Byte.valueOf(this.f25794a)) + "\n}";
    }

    public GetFwVersionReq(byte b10) {
        this.f25794a = b10;
    }
}
