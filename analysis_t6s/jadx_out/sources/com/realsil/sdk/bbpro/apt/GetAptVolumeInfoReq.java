package com.realsil.sdk.bbpro.apt;

import com.jieli.jl_rcsp.BuildConfig;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import com.realsil.sdk.bbpro.profile.GetStatusReq;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class GetAptVolumeInfoReq extends AppReq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25243a;

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        int i3 = this.f25243a;
        if (i3 == 1) {
            return new GetStatusReq.Builder((byte) 7).build().encode();
        }
        if (i3 == 2) {
            return new Command.Builder().writeType(2).packet(BuildConfig.VERSION_CODE, null).eventId(517).build();
        }
        return i3 == 3 ? new Command.Builder().writeType(2).packet(3118, null).eventId(3118).build() : new Command.Builder().writeType(2).packet(3118, null).eventId(3118).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3118;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3118;
    }

    public String toString() {
        return String.format("GetAptVolumeInfoReq(volumeSpecVersion=0x%04X) {", Integer.valueOf(this.f25243a)).concat("\n}");
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25244a;

        public Builder() {
            this.f25244a = 3;
        }

        public GetAptVolumeInfoReq build() {
            return new GetAptVolumeInfoReq(this.f25244a);
        }

        public Builder(int i3) {
            this.f25244a = i3;
        }
    }

    public GetAptVolumeInfoReq(int i3) {
        this.f25243a = i3;
    }
}
