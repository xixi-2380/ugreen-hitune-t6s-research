package com.realsil.sdk.bbpro.llapt;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SetLlAptScenarioChooseTryReq extends AppReq {
    public static final byte LL_APT_OFF = 0;
    public static final byte LL_APT_ON = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25616b;
    public byte c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25617d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f25618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25619b;
        public byte c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f25620d;

        public SetLlAptScenarioChooseTryReq build() {
            return new SetLlAptScenarioChooseTryReq(this.f25618a, this.f25619b, this.c, this.f25620d);
        }

        public Builder lch(byte b10, int i3) {
            this.f25618a = b10;
            this.f25619b = i3;
            return this;
        }

        public Builder rch(byte b10, int i3) {
            this.c = b10;
            this.f25620d = i3;
            return this;
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return AbstractC1141j.h(2).packet(getCommandId(), new byte[]{this.f25615a, (byte) this.f25616b, this.c, (byte) this.f25617d}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3127;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3127;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("SetLlAptScenarioChooseTryReq(0x%04X) {", Integer.valueOf(getCommandId())));
        return AbstractC1141j.r(Locale.US, "\n\tL=0x%02x-%d,R=0x%02x-%d)", new Object[]{Byte.valueOf(this.f25615a), Integer.valueOf(this.f25616b), Byte.valueOf(this.c), Integer.valueOf(this.f25617d)}, sb2, "\n}");
    }

    public SetLlAptScenarioChooseTryReq(byte b10, int i3, byte b11, int i10) {
        this.f25615a = b10;
        this.f25616b = i3;
        this.c = b11;
        this.f25617d = i10;
    }
}
