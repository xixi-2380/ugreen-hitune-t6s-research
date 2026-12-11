package com.realsil.sdk.bbpro.b;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends AppReq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25263a;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f25264a;

        public b(int i3) {
            this.f25264a = (byte) (i3 & 255);
        }

        public c a() {
            return new c(this.f25264a);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return AbstractC1141j.h(2).packet(getCommandId(), new byte[]{this.f25263a}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3134;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3134;
    }

    public String toString() {
        return String.format("AssignAptTypeReq(0x%04X) {", Integer.valueOf(getCommandId())) + String.format("\n\taptType=0x%02X", Byte.valueOf(this.f25263a)) + "\n}";
    }

    public c(byte b10) {
        this.f25263a = b10;
    }
}
