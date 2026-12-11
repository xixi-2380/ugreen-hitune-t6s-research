package com.realsil.sdk.bbpro.apt;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SetAptPowerOnDelayTimeReq extends AppReq {
    public int time;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25247a;

        public Builder(int i3) {
            this.f25247a = i3;
        }

        public SetAptPowerOnDelayTimeReq build() {
            return new SetAptPowerOnDelayTimeReq(this.f25247a);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return AbstractC1141j.h(2).packet(getCommandId(), new byte[]{(byte) this.time}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3130;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3129;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("SetAptPowerOnDelayTimeReq(0x%04X) {", Integer.valueOf(getCommandId())));
        return AbstractC1141j.r(Locale.US, "\n\ttime=0x%02X(%d)", new Object[]{Integer.valueOf(this.time), Integer.valueOf(this.time)}, sb2, "\n}");
    }

    public SetAptPowerOnDelayTimeReq(int i3) {
        this.time = i3;
    }
}
