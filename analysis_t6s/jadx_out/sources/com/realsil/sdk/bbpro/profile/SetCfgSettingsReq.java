package com.realsil.sdk.bbpro.profile;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.th3rdwave.safeareacontext.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SetCfgSettingsReq extends AppReq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f25789b;
    public boolean c;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f25790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f25791b;
        public boolean c = false;

        public Builder(byte b10) {
            this.f25790a = b10;
        }

        public Builder assembleDataLength(boolean z10) {
            this.c = z10;
            return this;
        }

        public SetCfgSettingsReq build() {
            return new SetCfgSettingsReq(this.f25790a, this.f25791b, this.c);
        }

        public Builder cfgData(byte[] bArr) {
            this.f25791b = bArr;
            return this;
        }
    }

    public static byte[] combineSingleDeviceId(String str, String str2) {
        byte[] bytes = str.getBytes();
        byte[] bytes2 = str2.getBytes();
        byte[] bArr = new byte[24];
        if (bytes.length <= 12) {
            System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        }
        if (bytes2.length <= 12) {
            System.arraycopy(bytes2, 0, bArr, 12, bytes2.length);
        }
        return bArr;
    }

    public static byte[] wrapperDeviceId(String str) {
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[12];
        if (bytes.length <= 12) {
            System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        }
        return bArr;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        byte[] bArr;
        byte[] bArr2 = this.f25789b;
        int length = bArr2 != null ? bArr2.length : 0;
        if (this.c) {
            bArr = new byte[length + 2];
            bArr[0] = this.f25788a;
            bArr[1] = (byte) (length & 255);
            if (length > 0) {
                System.arraycopy(bArr2, 0, bArr, 2, length);
            }
        } else {
            bArr = new byte[length + 1];
            bArr[0] = this.f25788a;
            if (length > 0) {
                System.arraycopy(bArr2, 0, bArr, 1, length);
            }
        }
        return AbstractC1141j.h(2).packet(getCommandId(), bArr).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 18;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("SetCfgSettingsReq(0x%04X) {", Integer.valueOf(getCommandId())));
        sb2.append(String.format("\n\ttype=0x%02X", Byte.valueOf(this.f25788a)));
        sb2.append("\n\tdata=" + g.d(this.f25789b));
        sb2.append("\n}");
        return sb2.toString();
    }

    public SetCfgSettingsReq(byte b10, byte[] bArr, boolean z10) {
        this.f25788a = b10;
        this.f25789b = bArr;
        this.c = z10;
    }
}
