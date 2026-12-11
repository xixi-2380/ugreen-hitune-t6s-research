package com.realsil.sdk.bbpro.equalizer;

import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.core.transportlayer.CommandFactory;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class GetEqEntryIndexReq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25442b;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25444b;

        public Builder(int i3, int i10) {
            this.f25443a = i3;
            this.f25444b = i10;
        }

        public GetEqEntryIndexReq build() {
            return new GetEqEntryIndexReq(this.f25443a, this.f25444b);
        }
    }

    public Command encode(int i3) {
        int i10 = this.f25441a;
        if (i10 == 0) {
            if (i3 >= 4) {
                return CommandFactory.fromCommandIdWithParameters(518, new byte[]{(byte) this.f25442b});
            }
            return this.f25442b == 1 ? CommandFactory.fromCommandId(3587) : CommandFactory.fromCommandId(518);
        }
        if (i10 == 1) {
            return CommandFactory.fromCommandId(524);
        }
        return null;
    }

    public int getEqMode() {
        return this.f25442b;
    }

    public int getEqType() {
        return this.f25441a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GetEqEntryIndexReq {");
        Locale locale = Locale.US;
        sb2.append("\neqType=" + this.f25441a + ",eqMode=" + this.f25442b);
        sb2.append("\n}");
        return sb2.toString();
    }

    public GetEqEntryIndexReq(int i3, int i10) {
        this.f25441a = i3;
        this.f25442b = i10;
    }
}
