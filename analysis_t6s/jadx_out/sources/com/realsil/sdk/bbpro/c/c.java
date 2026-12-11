package com.realsil.sdk.bbpro.c;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import com.th3rdwave.safeareacontext.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends AppReq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f25272a;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f25273a = new byte[24];

        public b a(byte[] bArr) {
            this.f25273a = bArr;
            return this;
        }

        public c a() {
            return new c(this.f25273a);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        byte[] bArr = this.f25272a;
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr2 = new byte[length];
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 0, length);
        }
        return AbstractC1141j.h(3).packet(getCommandId(), bArr2).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 33844;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 33844;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("ExchangeAuthDataReq(0x%04X) {", Integer.valueOf(getCommandId())));
        sb2.append("\n\tauthData=" + g.d(this.f25272a));
        sb2.append("\n}");
        return sb2.toString();
    }

    public c(byte[] bArr) {
        this.f25272a = bArr;
    }
}
