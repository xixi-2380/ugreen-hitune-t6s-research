package com.realsil.sdk.bbpro.core.transportlayer;

import com.th3rdwave.safeareacontext.g;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class EventPacket {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25381a;
    public byte[] mEventParams;
    public int paramsLen = 0;

    public static EventPacket builderPacket(byte[] bArr) {
        EventPacket eventPacket = new EventPacket();
        if (eventPacket.parse(bArr)) {
            return eventPacket;
        }
        return null;
    }

    public int getEventId() {
        return this.f25381a;
    }

    public byte[] getEventParams() {
        return this.mEventParams;
    }

    public boolean parse(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return false;
        }
        this.f25381a = ((bArr[1] << 8) | (bArr[0] & 255)) & 65535;
        int length = bArr.length - 2;
        this.paramsLen = length;
        if (length > 0) {
            byte[] bArr2 = new byte[length];
            this.mEventParams = bArr2;
            System.arraycopy(bArr, 2, bArr2, 0, length);
        } else {
            this.mEventParams = null;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Event{");
        sb2.append(String.format(Locale.US, "eventId=0x%04X", Integer.valueOf(this.f25381a)));
        sb2.append("\n\tparams: " + g.d(this.mEventParams));
        sb2.append("\n}");
        return sb2.toString();
    }
}
