package com.realsil.sdk.bbpro.equalizer;

import com.realsil.sdk.bbpro.core.transportlayer.Command;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class GetEqIndexParameterReq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25446b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25447d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25448a = 2;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25449b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f25450d;

        public Builder(int i3, int i10, int i11) {
            this.f25449b = i3;
            this.c = i10;
            this.f25450d = i11;
        }

        public GetEqIndexParameterReq build() {
            return new GetEqIndexParameterReq(this.f25448a, this.f25449b, this.c, this.f25450d);
        }

        public Builder eqBud(int i3) {
            this.f25448a = i3;
            return this;
        }
    }

    public final Command a(int i3) {
        return new Command.Builder().writeType(2).packet(516, new byte[]{(byte) (i3 & 255)}).build();
    }

    public Command encode(int i3) {
        if (i3 == 1 || i3 == 2 || i3 == 3) {
            return a(this.f25447d);
        }
        if (i3 == 4 || i3 == 5 || i3 == 256 || i3 == 257) {
            return a(this.c, this.f25447d);
        }
        if (i3 == 258) {
            return a(this.f25446b, this.c, this.f25447d);
        }
        if (i3 >= 512) {
            return a(this.f25445a, this.f25446b, this.c, this.f25447d);
        }
        F6.b.d(String.format("invalid specVersion:0x%04X", Integer.valueOf(i3)));
        return null;
    }

    public int getEqIndex() {
        return this.f25447d;
    }

    public int getEqMode() {
        return this.c;
    }

    public int getEqType() {
        return this.f25446b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GetEqIndexParameterReq {");
        Locale locale = Locale.US;
        int i3 = this.f25446b;
        int i10 = this.c;
        int i11 = this.f25447d;
        StringBuilder sbL = androidx.media3.common.d.l(i3, i10, "\neqType=", ",eqMode=", ",eqIndex=");
        sbL.append(i11);
        sb2.append(sbL.toString());
        sb2.append("\n}");
        return sb2.toString();
    }

    public GetEqIndexParameterReq(int i3, int i10, int i11, int i12) {
        this.f25445a = i3;
        this.f25446b = i10;
        this.c = i11;
        this.f25447d = i12;
    }

    public final Command a(int i3, int i10) {
        return new Command.Builder().writeType(2).packet(516, new byte[]{(byte) (i10 & 255), (byte) (i3 & 255)}).build();
    }

    public final Command a(int i3, int i10, int i11) {
        return new Command.Builder().writeType(2).packet(516, new byte[]{(byte) (i11 & 255), (byte) (i3 & 255), (byte) (i10 & 255)}).build();
    }

    public final Command a(int i3, int i10, int i11, int i12) {
        return new Command.Builder().writeType(2).packet(516, new byte[]{(byte) (i12 & 255), (byte) (i3 & 255), (byte) (i10 & 255), (byte) (i11 & 255)}).build();
    }
}
