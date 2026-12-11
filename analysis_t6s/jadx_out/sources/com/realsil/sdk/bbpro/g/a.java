package com.realsil.sdk.bbpro.g;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends AppReq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25511a;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f25512a;

        public b(byte b10) {
            this.f25512a = b10;
        }

        public a a() {
            return new a(this.f25512a);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return AbstractC1141j.h(2).packet(getCommandId(), new byte[]{this.f25511a}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3106;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3106;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("GetLlAptInfoReq(0x%04X) {", Integer.valueOf(getCommandId())));
        return AbstractC1141j.r(Locale.US, "\n\tType=0x%02x", new Object[]{Byte.valueOf(this.f25511a)}, sb2, "\n}");
    }

    public a(byte b10) {
        this.f25511a = b10;
    }
}
