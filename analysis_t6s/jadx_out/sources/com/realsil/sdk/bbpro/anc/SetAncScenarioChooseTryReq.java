package com.realsil.sdk.bbpro.anc;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SetAncScenarioChooseTryReq extends AppReq {
    public static final byte LL_APT_OFF = 0;
    public static final byte LL_APT_ON = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25228b;
    public byte c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25229d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f25230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25231b;
        public byte c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f25232d;

        public SetAncScenarioChooseTryReq build() {
            return new SetAncScenarioChooseTryReq(this.f25230a, this.f25231b, this.c, this.f25232d);
        }

        public Builder lch(byte b10, int i3) {
            this.f25230a = b10;
            this.f25231b = i3;
            return this;
        }

        public Builder rch(byte b10, int i3) {
            this.c = b10;
            this.f25232d = i3;
            return this;
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return AbstractC1141j.h(2).packet(getCommandId(), new byte[]{this.f25227a, (byte) this.f25228b, this.c, (byte) this.f25229d}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3141;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3141;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("SetAncScenarioChooseTryReq(0x%04X) {", Integer.valueOf(getCommandId())));
        return AbstractC1141j.r(Locale.US, "\n\tL=0x%02x-%d,R=0x%02x-%d)", new Object[]{Byte.valueOf(this.f25227a), Integer.valueOf(this.f25228b), Byte.valueOf(this.c), Integer.valueOf(this.f25229d)}, sb2, "\n}");
    }

    public SetAncScenarioChooseTryReq(byte b10, int i3, byte b11, int i10) {
        this.f25227a = b10;
        this.f25228b = i3;
        this.c = b11;
        this.f25229d = i10;
    }
}
