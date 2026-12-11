package com.realsil.sdk.bbpro.keymapping;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.model.KeyMmiSettings;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ResetKeyMmiMapReq extends AppReq {
    public static final byte BUD_TYPE_ALL = 3;
    public static final byte BUD_TYPE_LCH = 1;
    public static final byte BUD_TYPE_RCH = 2;
    public static final byte BUD_TYPE_RESERVE = -1;
    public static final byte BUD_TYPE_STEREO = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25582a;

    public static List<KeyMmiSettings> decodeKeyMmiSettings(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        if (bArr != null && bArr.length > 0) {
            int i3 = bArr[0] & 255;
            if (bArr.length >= (i3 * 4) + 1) {
                for (int i10 = 0; i10 < i3; i10++) {
                    KeyMmiSettings keyMmiSettings = new KeyMmiSettings();
                    int i11 = i10 * 4;
                    keyMmiSettings.setBud(bArr[i11 + 1]);
                    keyMmiSettings.setScenario(bArr[i11 + 2]);
                    keyMmiSettings.setClickType(bArr[i11 + 3]);
                    keyMmiSettings.setMmiIndex(bArr[i11 + 4]);
                    arrayList.add(keyMmiSettings);
                }
            }
        }
        return arrayList;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        byte b10 = this.f25582a;
        return AbstractC1141j.h(2).packet(getCommandId(), b10 != -1 ? new byte[]{b10} : null).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 1799;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 1795;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("ResetKeyMmiMapReq(0x%04X) {", Integer.valueOf(getCommandId())));
        byte b10 = this.f25582a;
        if (b10 != -1) {
            sb2.append(String.format("\n\tbudType=0x%02X", Byte.valueOf(b10)));
        }
        sb2.append("\n}");
        return sb2.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f25583a;

        public Builder() {
            this.f25583a = (byte) -1;
        }

        public ResetKeyMmiMapReq build() {
            return new ResetKeyMmiMapReq(this.f25583a);
        }

        public Builder(byte b10) {
            this.f25583a = b10;
        }
    }

    public ResetKeyMmiMapReq(byte b10) {
        this.f25582a = b10;
    }
}
