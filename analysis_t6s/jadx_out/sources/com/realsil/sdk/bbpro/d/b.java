package com.realsil.sdk.bbpro.d;

import com.realsil.sdk.bbpro.core.transportlayer.EventPacket;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class b extends EventPacket {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public short f25416b;
    public short c;

    public static b a(byte[] bArr) {
        b bVar = new b();
        if (bVar.parse(bArr)) {
            return bVar;
        }
        return null;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.EventPacket
    public boolean parse(byte[] bArr) {
        if (!super.parse(bArr)) {
            return false;
        }
        int i3 = this.paramsLen;
        if (i3 > 1) {
            byte[] bArr2 = this.mEventParams;
            this.f25416b = (short) ((bArr2[0] & 255) | ((bArr2[1] << 8) & 65280));
        }
        if (i3 > 1) {
            byte[] bArr3 = this.mEventParams;
            this.c = (short) (((bArr3[3] << 8) & 65280) | (bArr3[2] & 255));
        }
        return true;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.EventPacket
    public String toString() {
        return String.format("currentIndex=0x%04X, supportedIndex=0x%04X ", Short.valueOf(this.f25416b), Short.valueOf(this.c));
    }
}
