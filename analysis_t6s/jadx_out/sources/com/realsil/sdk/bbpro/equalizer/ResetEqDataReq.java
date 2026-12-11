package com.realsil.sdk.bbpro.equalizer;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ResetEqDataReq extends AppReq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25454b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25455d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25457b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f25458d = 2;

        public Builder(int i3, int i10, int i11) {
            this.f25456a = i3;
            this.f25457b = i10;
            this.c = i11;
        }

        public ResetEqDataReq build() {
            return new ResetEqDataReq(this.f25456a, this.f25457b, this.c, this.f25458d);
        }

        public Builder eqBud(int i3) {
            this.f25458d = i3;
            return this;
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return AbstractC1141j.h(2).packet(getCommandId(), new byte[]{(byte) (this.f25453a & 255), (byte) (this.f25454b & 255), (byte) (this.c & 255), (byte) (this.f25455d & 255)}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 532;
    }

    public int getEqBud() {
        return this.f25455d;
    }

    public int getEqIndex() {
        return this.c;
    }

    public int getEqMode() {
        return this.f25454b;
    }

    public int getEqType() {
        return this.f25453a;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 513;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ResetEqDataReq {");
        Locale locale = Locale.US;
        int i3 = this.f25453a;
        int i10 = this.f25454b;
        int i11 = this.c;
        int i12 = this.f25455d;
        StringBuilder sbL = androidx.media3.common.d.l(i3, i10, "\neqType=", ",eqMode=", ",eqIndex=");
        sbL.append(i11);
        sbL.append("，eqBud=");
        sbL.append(i12);
        sb2.append(sbL.toString());
        sb2.append("\n}");
        return sb2.toString();
    }

    public ResetEqDataReq(int i3, int i10, int i11, int i12) {
        this.f25453a = i3;
        this.f25454b = i10;
        this.c = i11;
        this.f25455d = i12;
    }
}
