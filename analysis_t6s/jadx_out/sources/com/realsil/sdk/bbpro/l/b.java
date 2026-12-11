package com.realsil.sdk.bbpro.l;

import com.realsil.sdk.bbpro.core.transportlayer.EventPacket;
import com.realsil.sdk.bbpro.vp.VpLanguage;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends EventPacket {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25586b;
    public byte c;

    public byte a() {
        return this.f25586b;
    }

    public byte b() {
        return this.c;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.EventPacket
    public boolean parse(byte[] bArr) {
        if (!super.parse(bArr)) {
            return false;
        }
        int i3 = this.paramsLen;
        if (i3 > 0) {
            this.f25586b = this.mEventParams[0];
        }
        if (i3 > 1) {
            this.c = this.mEventParams[1];
        }
        return true;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.EventPacket
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("currentLanguage=" + ((int) this.f25586b));
        sb2.append(",supportedLanguage=" + ((int) this.c));
        return sb2.toString();
    }

    public static b a(byte[] bArr) {
        b bVar = new b();
        if (bVar.parse(bArr)) {
            return bVar;
        }
        return null;
    }

    public VpLanguage a(int i3) {
        VpLanguage vpLanguage = new VpLanguage();
        vpLanguage.updatePromptLanguage(i3, this);
        return vpLanguage;
    }
}
