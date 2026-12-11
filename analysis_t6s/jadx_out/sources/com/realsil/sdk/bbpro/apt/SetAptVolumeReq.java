package com.realsil.sdk.bbpro.apt;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SetAptVolumeReq extends AppReq {

    @Deprecated
    public static final byte VOLUME_PARAMETER_TYPE_MAIN = 0;

    @Deprecated
    public static final byte VOLUME_PARAMETER_TYPE_SUB = 1;
    public static final byte VOLUME_TYPE_LEVEL = 0;
    public static final byte VOLUME_TYPE_STEPS = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25249b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f25251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25252f;

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        byte[] bArr;
        int i3 = this.f25248a;
        if (i3 == 1) {
            return new Command.Builder().writeType(2).packet(521, new byte[]{(byte) (this.c & 255)}).build();
        }
        if (i3 == 2) {
            if (this.f25251e) {
                bArr = new byte[2];
                bArr[0] = (byte) (this.c & 255);
                if (this.f25252f) {
                    bArr[1] = 1;
                }
            } else {
                bArr = new byte[]{(byte) (this.c & 255)};
            }
            return new Command.Builder().writeType(2).packet(526, bArr).build();
        }
        if (i3 == 3) {
            byte b10 = this.f25249b;
            int i10 = this.c;
            int i11 = this.f25250d;
            return new Command.Builder().writeType(2).packet(3119, new byte[]{b10, (byte) (i10 & 255), (byte) ((i10 >> 8) & 255), (byte) (i11 & 255), (byte) ((i11 >> 8) & 255)}).eventId(3119).build();
        }
        byte b11 = this.f25249b;
        int i12 = this.c;
        int i13 = this.f25250d;
        return new Command.Builder().writeType(2).packet(3119, new byte[]{b11, (byte) (i12 & 255), (byte) ((i12 >> 8) & 255), (byte) (i13 & 255), (byte) ((i13 >> 8) & 255)}).eventId(3119).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3119;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3119;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("SetAptVolumeReq(0x%04X) {", Integer.valueOf(getCommandId())));
        return AbstractC1141j.r(Locale.US, "\n\tvolumeSpecVersion==0x%02X,volumeType=0x%02X, volumeLevel:(%d,%d)", new Object[]{Integer.valueOf(this.f25248a), Byte.valueOf(this.f25249b), Integer.valueOf(this.c), Integer.valueOf(this.f25250d)}, sb2, "\n}");
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte f25254b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f25255d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f25256e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f25257f;

        public Builder(int i3, byte b10) {
            this.f25253a = i3;
            this.f25254b = b10;
        }

        public SetAptVolumeReq build() {
            return new SetAptVolumeReq(this.f25253a, this.f25254b, this.c, this.f25255d, this.f25256e, this.f25257f);
        }

        public Builder save2Flash(boolean z10) {
            this.f25257f = z10;
            this.f25256e = true;
            return this;
        }

        public Builder volumeLevel(int i3) {
            this.c = i3;
            this.f25255d = i3;
            return this;
        }

        public Builder volumeLevel(int i3, int i10) {
            this.c = i3;
            this.f25255d = i10;
            return this;
        }

        @Deprecated
        public Builder(byte b10) {
            this.f25254b = b10;
            this.f25253a = 3;
        }
    }

    public SetAptVolumeReq(int i3, byte b10, int i10, int i11, boolean z10, boolean z11) {
        this.f25248a = i3;
        this.f25249b = b10;
        this.c = i10;
        this.f25250d = i11;
        this.f25251e = z10;
        this.f25252f = z11;
    }
}
