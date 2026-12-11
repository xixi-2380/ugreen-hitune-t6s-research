package com.realsil.sdk.bbpro.llapt;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SetLlAptScenarioChooseResultReq extends AppReq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25612b;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25614b;

        public SetLlAptScenarioChooseResultReq build() {
            return new SetLlAptScenarioChooseResultReq(this.f25613a, this.f25614b);
        }

        public Builder indicator(int i3, int i10) {
            this.f25613a = i3;
            this.f25614b = i10;
            return this;
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        int i3 = this.f25611a;
        int i10 = this.f25612b;
        return AbstractC1141j.h(2).packet(getCommandId(), new byte[]{(byte) (i3 & 255), (byte) ((i3 >> 8) & 255), (byte) ((i3 >> 16) & 255), (byte) ((i3 >> 24) & 255), (byte) (i10 & 255), (byte) ((i10 >> 8) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 24) & 255)}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3128;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3128;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("SetLlAptScenarioChooseResultReq(0x%04X) {", Integer.valueOf(getCommandId())));
        return AbstractC1141j.r(Locale.US, "\n\t L(%08X),R(%08X)", new Object[]{Integer.valueOf(this.f25611a), Integer.valueOf(this.f25612b)}, sb2, "\n}");
    }

    public SetLlAptScenarioChooseResultReq(int i3, int i10) {
        this.f25611a = i3;
        this.f25612b = i10;
    }
}
