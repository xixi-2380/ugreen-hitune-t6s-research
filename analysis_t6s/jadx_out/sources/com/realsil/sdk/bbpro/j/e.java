package com.realsil.sdk.bbpro.j;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends AppReq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25563b;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25565b;

        public b a(int i3) {
            this.f25564a = i3;
            return this;
        }

        public b b(int i3) {
            this.f25565b = i3;
            return this;
        }

        public e a() {
            return new e(this.f25564a, this.f25565b);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        int i3 = this.f25562a;
        int i10 = this.f25563b;
        return AbstractC1141j.h(2).packet(getCommandId(), new byte[]{0, (byte) ((i3 >> 8) & 255), (byte) (i3 & 255), (byte) ((i10 >> 8) & 255), (byte) (i10 & 255)}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 12;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 17;
    }

    public String toString() {
        return String.format("SyncCmdSetVersionReq(0x%04X) {", Integer.valueOf(getCommandId())) + String.format("\n\tcmdSetVersion=0x%04X, eqSpecVersion=0x%04X", Integer.valueOf(this.f25562a), Integer.valueOf(this.f25563b)) + "\n}";
    }

    public e(int i3, int i10) {
        this.f25562a = i3;
        this.f25563b = i10;
    }
}
