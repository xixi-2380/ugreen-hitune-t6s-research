package com.realsil.sdk.bbpro.llapt;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SetLlAptBrightnessReq extends AppReq {
    public static final byte PARAMETER_TYPE_MAIN = 0;
    public static final byte PARAMETER_TYPE_SUB = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25606b;
    public int c;
    public boolean rwsSyncEnabled;
    public boolean rwsSyncSupported;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f25607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25608b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f25609d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f25610e = false;

        public Builder(byte b10) {
            this.f25607a = b10;
        }

        public SetLlAptBrightnessReq build() {
            return new SetLlAptBrightnessReq(this.f25607a, this.f25608b, this.c, this.f25609d, this.f25610e);
        }

        public Builder level(int i3, int i10) {
            this.f25608b = i3;
            this.c = i10;
            return this;
        }

        public Builder rwsSyncEnabled(boolean z10) {
            this.f25609d = true;
            this.f25610e = z10;
            return this;
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        byte[] bArr;
        if (this.rwsSyncSupported) {
            byte b10 = this.f25605a;
            int i3 = this.f25606b;
            int i10 = this.c;
            bArr = new byte[]{b10, (byte) (i3 & 255), (byte) ((i3 >> 8) & 255), (byte) (i10 & 255), (byte) ((i10 >> 8) & 255), this.rwsSyncEnabled};
        } else {
            int i11 = this.f25606b;
            int i12 = this.c;
            bArr = new byte[]{this.f25605a, (byte) (i11 & 255), (byte) ((i11 >> 8) & 255), (byte) (i12 & 255), (byte) ((i12 >> 8) & 255)};
        }
        return AbstractC1141j.h(2).packet(getCommandId(), bArr).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3122;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3122;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("SetLlAptBrightnessReq(0x%04X) {", Integer.valueOf(getCommandId())));
        if (this.rwsSyncSupported) {
            sb2.append("\n\trwsSyncEnabled=" + this.rwsSyncEnabled);
        } else {
            sb2.append("\n\trwsSyncSupported=" + Boolean.FALSE);
        }
        return AbstractC1141j.r(Locale.US, "\n\tType=0x%02x, Level:(%d,%d)", new Object[]{Byte.valueOf(this.f25605a), Integer.valueOf(this.f25606b), Integer.valueOf(this.c)}, sb2, "\n}");
    }

    public SetLlAptBrightnessReq(byte b10, int i3, int i10, boolean z10, boolean z11) {
        this.f25605a = b10;
        this.f25606b = i3;
        this.c = i10;
        this.rwsSyncSupported = z10;
        this.rwsSyncEnabled = z11;
    }
}
