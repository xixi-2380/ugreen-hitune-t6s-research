package com.realsil.sdk.bbpro.equalizer;

import com.aliyun.alink.dm.api.DMErrorCode;
import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends AppReq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25509a;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25510a;

        public b a(int i3) {
            this.f25510a = i3;
            return this;
        }

        public f a() {
            return new f(this.f25510a);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        int i3 = this.f25509a & 255;
        return AbstractC1141j.h(2).packet(getCommandId(), i3 != 255 ? new byte[]{(byte) i3} : null).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return DMErrorCode.ERROR_API_CLIENT_SEND_FAIL;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 520;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GetEqBasicInfo {");
        int i3 = this.f25509a;
        if ((i3 & 255) != 255) {
            sb2.append(String.format(Locale.US, "\n\tmode=0x%02X", Integer.valueOf(i3)));
        }
        sb2.append("\n}");
        return sb2.toString();
    }

    public f(int i3) {
        this.f25509a = i3;
    }
}
