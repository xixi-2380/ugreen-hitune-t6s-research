package com.realsil.sdk.bbpro.c;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends AppReq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25279b;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f25280a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25281b = 1;

        public b a(byte b10) {
            this.f25280a = b10;
            return this;
        }

        public f a() {
            return new f(this.f25280a, this.f25281b);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        byte[] bArr = new byte[8];
        bArr[0] = this.f25278a;
        bArr[1] = (byte) (this.f25279b & 255);
        return AbstractC1141j.h(3).packet(getCommandId(), bArr).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 33842;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 33842;
    }

    public String toString() {
        return String.format("StartAuthenticationReq(0x%04X) {", Integer.valueOf(getCommandId())) + String.format("\n\tdeviceKeyStatus=0x%04X, version=0x%04X", Byte.valueOf(this.f25278a), Integer.valueOf(this.f25279b)) + "\n}";
    }

    public f(byte b10, int i3) {
        this.f25278a = b10;
        this.f25279b = i3;
    }
}
