package com.realsil.sdk.bbpro.apt;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SetAptNrOnOffReq extends AppReq {
    public static final byte APT_NR_OFF = 0;
    public static final byte APT_NR_ON = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25245a;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f25246a;

        public Builder(byte b10) {
            this.f25246a = b10;
        }

        public SetAptNrOnOffReq build() {
            return new SetAptNrOnOffReq(this.f25246a);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return AbstractC1141j.h(2).packet(getCommandId(), new byte[]{this.f25245a}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3124;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3124;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("SetAptNrOnOffReq(0x%04X) {", Integer.valueOf(getCommandId())));
        return AbstractC1141j.r(Locale.US, "\n\ttype=0x%02x", new Object[]{Byte.valueOf(this.f25245a)}, sb2, "\n}");
    }

    public SetAptNrOnOffReq(byte b10) {
        this.f25245a = b10;
    }
}
