package com.realsil.sdk.bbpro.anc;

import androidx.appcompat.widget.d1;
import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SetAncScenarioChooseResultReq extends AppReq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25224b;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25226b;

        public SetAncScenarioChooseResultReq build() {
            return new SetAncScenarioChooseResultReq(this.f25225a, this.f25226b);
        }

        public Builder indicator(int i3, int i10) {
            this.f25225a = i3;
            this.f25226b = i10;
            return this;
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        int i3 = this.f25223a;
        int i10 = this.f25224b;
        return AbstractC1141j.h(2).packet(getCommandId(), new byte[]{(byte) (i3 & 255), (byte) ((i3 >> 8) & 255), (byte) ((i3 >> 16) & 255), (byte) ((i3 >> 24) & 255), (byte) (i10 & 255), (byte) ((i10 >> 8) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 24) & 255)}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3142;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3142;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("SetAncScenarioChooseResultReq(0x%04X) {", Integer.valueOf(getCommandId())));
        Locale locale = Locale.US;
        return d1.p(d1.l(this.f25223a, this.f25224b, "\n\t L(", "),R(", ")"), "\n}", sb2);
    }

    public SetAncScenarioChooseResultReq(int i3, int i10) {
        this.f25223a = i3;
        this.f25224b = i10;
    }
}
