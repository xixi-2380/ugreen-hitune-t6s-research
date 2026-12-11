package com.realsil.sdk.bbpro.c;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import com.th3rdwave.safeareacontext.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends AppReq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f25276a;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f25277a = new byte[48];

        public b a(byte[] bArr) {
            this.f25277a = bArr;
            return this;
        }

        public e a() {
            return new e(this.f25277a);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        byte[] bArr = this.f25276a;
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr2 = new byte[length + 2];
        bArr2[0] = (byte) (length & 255);
        bArr2[1] = (byte) ((length >> 8) & 255);
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 2, length);
        }
        return AbstractC1141j.h(3).packet(getCommandId(), bArr2).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 33843;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 33843;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("ExchangeKeyReq(0x%04X) {", Integer.valueOf(getCommandId())));
        sb2.append("\n\tpublicKey=" + g.d(this.f25276a));
        sb2.append("\n}");
        return sb2.toString();
    }

    public e(byte[] bArr) {
        this.f25276a = bArr;
    }
}
