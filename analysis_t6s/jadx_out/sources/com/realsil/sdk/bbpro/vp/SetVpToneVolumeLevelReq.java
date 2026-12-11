package com.realsil.sdk.bbpro.vp;

import com.aliyun.alink.dm.api.DMErrorCode;
import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SetVpToneVolumeLevelReq extends AppReq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25806b;
    public boolean rwsSyncEnabled;
    public boolean rwsSyncSupported;

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return AbstractC1141j.h(2).packet(getCommandId(), !this.rwsSyncSupported ? new byte[]{(byte) (this.f25805a & 255), (byte) (this.f25806b & 255)} : new byte[]{(byte) (this.f25805a & 255), (byte) (this.f25806b & 255), this.rwsSyncEnabled}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return DMErrorCode.ERROR_CMP_REGISTER_CONNECT_IS_REGISTERING;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 522;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("SetVpToneVolumeLevelReq(0x%04X) {", Integer.valueOf(getCommandId())));
        if (this.rwsSyncSupported) {
            sb2.append("\n\trwsSyncEnabled=" + this.rwsSyncEnabled);
        } else {
            sb2.append("\n\trwsSyncSupported=" + Boolean.FALSE);
        }
        Locale locale = Locale.US;
        sb2.append("\n\tL=" + this.f25805a + ",R=" + this.f25806b);
        sb2.append("\n}");
        return sb2.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25808b;
        public boolean c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f25809d = false;

        public SetVpToneVolumeLevelReq build() {
            return new SetVpToneVolumeLevelReq(this.f25807a, this.f25808b, this.c, this.f25809d);
        }

        public Builder leftChannelVolumeLevel(int i3) {
            this.f25807a = i3;
            return this;
        }

        public Builder rightChannelVolumeLevel(int i3) {
            this.f25808b = i3;
            return this;
        }

        public Builder rwsSyncEnabled(boolean z10) {
            this.c = true;
            this.f25809d = z10;
            return this;
        }

        public Builder volumeLevel(int i3) {
            this.f25807a = i3;
            this.f25808b = i3;
            return this;
        }

        public Builder volumeLevel(int i3, int i10) {
            this.f25807a = i3;
            this.f25808b = i10;
            return this;
        }
    }

    public SetVpToneVolumeLevelReq(int i3, int i10, boolean z10, boolean z11) {
        this.f25805a = i3;
        this.f25806b = i10;
        this.rwsSyncSupported = z10;
        this.rwsSyncEnabled = z11;
    }
}
