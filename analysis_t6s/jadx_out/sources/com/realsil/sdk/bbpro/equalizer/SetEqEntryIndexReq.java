package com.realsil.sdk.bbpro.equalizer;

import com.baidu.platform.comapi.UIMsg;
import com.realsil.sdk.bbpro.core.protocol.CommandContract;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SetEqEntryIndexReq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25460b;
    public int c;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25461a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25462b;
        public int c;

        public Builder(int i3, int i10, int i11) {
            this.f25461a = i3;
            this.f25462b = i10;
            this.c = i11;
        }

        public SetEqEntryIndexReq build() {
            return new SetEqEntryIndexReq(this.f25461a, this.f25462b, this.c);
        }
    }

    public byte[] encode(int i3) {
        int i10 = this.f25459a;
        if (i10 != 0) {
            if (i10 == 1) {
                return CommandContract.buildPacket(UIMsg.MsgDefine.MSG_COMMON_ENGINE, new byte[]{(byte) (this.c & 255)});
            }
            return null;
        }
        if (i3 >= 4) {
            return CommandContract.buildPacket(517, new byte[]{(byte) (this.c & 255), (byte) this.f25460b});
        }
        if (i3 < 1) {
            int i11 = this.c;
            return CommandContract.buildPacket(520, new byte[]{(byte) (i11 & 255), (byte) ((i11 >> 8) & 255)});
        }
        if (this.f25460b != 1) {
            return CommandContract.buildPacket(517, new byte[]{(byte) (this.c & 255)});
        }
        F6.b.i("gaming mode eq entry index can not be change");
        return null;
    }

    public int getEqIndex() {
        return this.c;
    }

    public int getEqMode() {
        return this.f25460b;
    }

    public int getEqType() {
        return this.f25459a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SetEqEntryIndexReq {");
        Locale locale = Locale.US;
        int i3 = this.f25459a;
        int i10 = this.f25460b;
        int i11 = this.c;
        StringBuilder sbL = androidx.media3.common.d.l(i3, i10, "\n\teqType=", ",eqMode=", ",eqIndex=");
        sbL.append(i11);
        sb2.append(sbL.toString());
        sb2.append("\n}");
        return sb2.toString();
    }

    public SetEqEntryIndexReq(int i3, int i10, int i11) {
        this.f25459a = i3;
        this.f25460b = i10;
        this.c = i11;
    }
}
