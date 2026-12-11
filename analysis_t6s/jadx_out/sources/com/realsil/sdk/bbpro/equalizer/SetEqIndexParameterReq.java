package com.realsil.sdk.bbpro.equalizer;

import com.th3rdwave.safeareacontext.g;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SetEqIndexParameterReq {
    public static final byte ACTION_FLAG_APPLY_AND_SAVE = 1;
    public static final byte ACTION_FLAG_APPLY_ONLY = 0;
    public static final byte ACTION_FLAG_SAVE_ONLY = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25464b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f25466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f25467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AudioEq f25468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public EqParameterInfo f25469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EqParameterInfo f25470i;
    public EqParameterInfo j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f25471l;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class FrameHeader {
        public static byte[] assembleContinuePacket(int i3, int i10) {
            return new byte[]{2, (byte) (i3 & 255), (byte) (i10 & 255), (byte) ((i10 >> 8) & 255)};
        }

        public static byte[] assembleEndPacket(int i3, int i10) {
            return new byte[]{3, (byte) (i3 & 255), (byte) (i10 & 255), (byte) ((i10 >> 8) & 255)};
        }

        public static byte[] assembleSinglePacket(int i3) {
            return new byte[]{0, 0, (byte) (i3 & 255), (byte) ((i3 >> 8) & 255)};
        }

        public static byte[] assembleStartPacket(int i3, int i10) {
            return new byte[]{1, 0, (byte) (i3 & 255), (byte) ((i3 >> 8) & 255), (byte) (i10 & 255), (byte) ((i10 >> 8) & 255)};
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class FrameType {
        public static final int ABORT = 4;
        public static final int CONTINUE = 2;
        public static final int END = 3;
        public static final int SINGLE = 0;
        public static final int START = 1;
    }

    public final byte a(boolean z10, boolean z11) {
        if (z10) {
            return z11 ? (byte) 1 : (byte) 2;
        }
        return (byte) 0;
    }

    public List<byte[]> encode(int i3, int i10) {
        if (i10 == 1) {
            return a(this.c, this.f25466e, this.f25467f);
        }
        if (i10 == 2 || i10 == 3) {
            return a(i3, this.c, this.f25466e, this.f25467f);
        }
        if (i10 == 4 || i10 == 5) {
            return a(i3, this.f25464b, this.c, this.f25466e, this.f25467f);
        }
        if (i10 == 256 || i10 == 257) {
            return a(i3, this.f25464b, this.c, this.f25466e, this.f25467f, getUiParameterData(i10));
        }
        if (i10 == 258) {
            return a(i3, this.f25465d, this.f25463a, this.f25464b, this.c, this.f25466e, this.f25467f, getUiParameterData(i10));
        }
        if (i10 == 512) {
            return a(i3, this.f25465d, this.f25463a, this.f25464b, this.c, this.f25466e, this.f25467f, getUiParameterData(i10), this.k);
        }
        if (i10 == 513) {
            return a(i3, this.f25465d, this.f25463a, this.f25464b, this.c, this.f25466e, this.f25467f, getUiParameterData(i10), this.k, this.f25471l);
        }
        if (i10 == 768) {
            return a(i3, this.f25465d, this.f25463a, this.f25464b, this.c, getDspParameterData(i10), this.k, this.f25471l);
        }
        if (i10 >= 769) {
            return a(i3, this.f25465d, this.f25463a, this.f25464b, this.c, getDspParameterData(i10), getUiParameterData(i10), getCompensationParameterData(i10), this.k, this.f25471l);
        }
        if (EqUtils.isEditable(getEqIndex())) {
            return a(getSampleRate(), getEqData());
        }
        F6.b.d(String.format("eqIndex(0x%04X) can not be changed", Integer.valueOf(getEqIndex())));
        return null;
    }

    public byte[] getCompensationParameterData(int i3) {
        EqParameterInfo eqParameterInfo = this.j;
        if (eqParameterInfo == null) {
            return null;
        }
        return eqParameterInfo.encode(i3);
    }

    public byte[] getDspParameterData(int i3) {
        EqParameterInfo eqParameterInfo = this.f25469h;
        if (eqParameterInfo == null) {
            return null;
        }
        return eqParameterInfo.encode(i3);
    }

    public byte[] getEqData() {
        return this.f25467f;
    }

    public int getEqIndex() {
        return this.c;
    }

    public int getEqMode() {
        return this.f25464b;
    }

    public int getEqType() {
        return this.f25463a;
    }

    public byte getSampleRate() {
        return this.f25466e;
    }

    public byte[] getUiParameterData(int i3) {
        EqParameterInfo eqParameterInfo = this.f25470i;
        if (eqParameterInfo == null) {
            return null;
        }
        return eqParameterInfo.encode(i3);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SetEqIndexParameterReq {");
        sb2.append(String.format(Locale.US, "\n\tbud=%d,type=%d,mode=%d,index=%d,sampleRate=0x%02X,save=%b, apply=%b", Integer.valueOf(this.f25465d), Integer.valueOf(this.f25463a), Integer.valueOf(this.f25464b), Integer.valueOf(this.c), Byte.valueOf(this.f25466e), Boolean.valueOf(this.k), Boolean.valueOf(this.f25471l)));
        androidx.media3.common.d.A("\n\teqData=", g.d(this.f25467f), sb2);
        AudioEq audioEq = this.f25468g;
        if (audioEq != null) {
            androidx.media3.common.d.A("\n\t", audioEq.toString(), sb2);
        }
        EqParameterInfo eqParameterInfo = this.f25469h;
        if (eqParameterInfo != null) {
            androidx.media3.common.d.A("\n\tdsp: ", eqParameterInfo.toString(), sb2);
        }
        EqParameterInfo eqParameterInfo2 = this.f25470i;
        if (eqParameterInfo2 != null) {
            androidx.media3.common.d.A("\n\tui: ", eqParameterInfo2.toString(), sb2);
        }
        EqParameterInfo eqParameterInfo3 = this.j;
        if (eqParameterInfo3 != null) {
            androidx.media3.common.d.A("\n\tcom: ", eqParameterInfo3.toString(), sb2);
        }
        sb2.append("\n}");
        return sb2.toString();
    }

    public SetEqIndexParameterReq(int i3, int i10, int i11, int i12, byte b10, byte[] bArr, AudioEq audioEq, EqParameterInfo eqParameterInfo, EqParameterInfo eqParameterInfo2, EqParameterInfo eqParameterInfo3, boolean z10, boolean z11) {
        this.f25465d = i3;
        this.f25463a = i10;
        this.f25464b = i11;
        this.c = i12;
        this.f25466e = b10;
        this.f25467f = bArr;
        this.f25468g = audioEq;
        this.f25469h = eqParameterInfo;
        this.f25470i = eqParameterInfo2;
        this.j = eqParameterInfo3;
        this.k = z10;
        this.f25471l = z11;
    }

    public final List a(byte b10, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr2 = new byte[length + 4];
        bArr2[0] = 4;
        bArr2[1] = 2;
        bArr2[2] = (byte) length;
        bArr2[3] = b10;
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 4, length);
        }
        arrayList.add(bArr2);
        return arrayList;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25473b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f25474d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f25475e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte[] f25476f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public AudioEq f25477g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public EqParameterInfo f25478h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public EqParameterInfo f25479i;
        public EqParameterInfo j;
        public boolean k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f25480l;

        @Deprecated
        public Builder() {
            this.f25472a = 0;
            this.f25474d = 2;
            this.f25480l = true;
        }

        public Builder applyEq(boolean z10) {
            this.f25480l = z10;
            return this;
        }

        public Builder audioEq(AudioEq audioEq) {
            this.f25477g = audioEq;
            return this;
        }

        public Builder bud(int i3) {
            this.f25474d = i3;
            return this;
        }

        public SetEqIndexParameterReq build() {
            return new SetEqIndexParameterReq(this.f25474d, this.f25472a, this.f25473b, this.c, this.f25475e, this.f25476f, this.f25477g, this.f25478h, this.f25479i, this.j, this.k, this.f25480l);
        }

        public Builder compensationParameterInfo(EqParameterInfo eqParameterInfo) {
            this.j = eqParameterInfo;
            return this;
        }

        public Builder dspParameterInfo(EqParameterInfo eqParameterInfo) {
            this.f25478h = eqParameterInfo;
            return this;
        }

        public Builder eqData(byte[] bArr) {
            this.f25476f = bArr;
            return this;
        }

        @Deprecated
        public Builder eqIndex(int i3) {
            this.c = i3;
            return this;
        }

        public Builder mode(int i3) {
            this.f25473b = i3;
            return this;
        }

        @Deprecated
        public Builder parameterInfo(EqParameterInfo eqParameterInfo) {
            this.f25479i = eqParameterInfo;
            return this;
        }

        @Deprecated
        public Builder sampleRate(byte b10) {
            this.f25475e = b10;
            return this;
        }

        public Builder saveEq(boolean z10) {
            this.k = z10;
            return this;
        }

        public Builder uiParameterInfo(EqParameterInfo eqParameterInfo) {
            this.f25479i = eqParameterInfo;
            return this;
        }

        @Deprecated
        public Builder(int i3, int i10, byte b10) {
            this.f25474d = 2;
            this.f25480l = true;
            this.f25472a = i3;
            this.c = i10;
            this.f25475e = b10;
        }

        public Builder(int i3, int i10) {
            this.f25474d = 2;
            this.f25480l = true;
            this.f25472a = i3;
            this.c = i10;
        }
    }

    public final List a(int i3, byte b10, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr2 = new byte[length + 5];
        bArr2[0] = 3;
        bArr2[1] = 2;
        bArr2[2] = (byte) (i3 & 255);
        bArr2[3] = (byte) ((length + 1) & 255);
        bArr2[4] = b10;
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 5, length);
        }
        arrayList.add(bArr2);
        return arrayList;
    }

    public final List a(int i3, int i10, byte b10, byte[] bArr) {
        byte[] bArr2 = {3, 2, (byte) (i10 & 255)};
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr3 = new byte[length + 1];
        bArr3[0] = b10;
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr3, 1, length);
        }
        return a(i3, bArr2, bArr3);
    }

    public final List a(int i3, int i10, int i11, byte b10, byte[] bArr) {
        byte[] bArr2 = {3, 2, (byte) (i11 & 255), (byte) (i10 & 255)};
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr3 = new byte[length + 5];
        bArr3[0] = b10;
        bArr3[1] = 0;
        bArr3[2] = 0;
        bArr3[3] = 0;
        bArr3[4] = 1;
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr3, 5, length);
        }
        return a(i3, bArr2, bArr3);
    }

    public final List a(int i3, int i10, int i11, byte b10, byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = {3, 2, (byte) (i11 & 255), (byte) (i10 & 255)};
        int length = bArr != null ? bArr.length : 0;
        int length2 = bArr2 != null ? bArr2.length : 0;
        int i12 = length + 5;
        byte[] bArr4 = new byte[i12 + length2];
        bArr4[0] = b10;
        bArr4[1] = 0;
        bArr4[2] = 0;
        bArr4[3] = 0;
        bArr4[4] = 1;
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr4, 5, length);
        } else {
            i12 = 5;
        }
        if (length2 > 0) {
            System.arraycopy(bArr2, 0, bArr4, i12, length2);
        }
        return a(i3, bArr3, bArr4);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    public final List a(int i3, int i10, int i11, int i12, int i13, byte b10, byte[] bArr, byte[] bArr2) {
        int i14 = 1;
        byte[] bArr3 = {3, 2, (byte) (i13 & 255), (byte) (i10 & 255), (byte) (i11 & 255), (byte) (i12 & 255)};
        int length = bArr != null ? bArr.length : 0;
        int length2 = bArr2 != null ? bArr2.length : 0;
        byte[] bArr4 = new byte[length + 5 + length2];
        bArr4[0] = b10;
        if (i11 == 0) {
            bArr4[1] = 0;
            bArr4[2] = 0;
            bArr4[3] = 0;
            bArr4[4] = 1;
        } else {
            if (i11 == 1) {
                bArr4[1] = 0;
                bArr4[2] = 0;
                bArr4[3] = 0;
                bArr4[4] = 2;
            }
            if (length > 0) {
                System.arraycopy(bArr, 0, bArr4, i14, length);
                i14 += length;
            }
            if (length2 > 0) {
                System.arraycopy(bArr2, 0, bArr4, i14, length2);
            }
            return a(i3, bArr3, bArr4);
        }
        i14 = 5;
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr4, i14, length);
            i14 += length;
        }
        if (length2 > 0) {
            System.arraycopy(bArr2, 0, bArr4, i14, length2);
        }
        return a(i3, bArr3, bArr4);
    }

    public final List a(int i3, int i10, int i11, int i12, int i13, byte b10, byte[] bArr, byte[] bArr2, boolean z10) {
        int length = bArr != null ? bArr.length : 0;
        int length2 = bArr2 != null ? bArr2.length : 0;
        int i14 = length + 5;
        byte[] bArr3 = new byte[i14 + length2];
        bArr3[0] = b10;
        if (i11 == 0) {
            bArr3[1] = 0;
            bArr3[2] = 0;
            bArr3[3] = 0;
            bArr3[4] = 1;
        } else if (i11 == 1) {
            bArr3[1] = 0;
            bArr3[2] = 0;
            bArr3[3] = 0;
            bArr3[4] = 2;
        }
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr3, 5, length);
        }
        if (length2 > 0) {
            System.arraycopy(bArr2, 0, bArr3, i14, length2);
        }
        byte[] bArr4 = new byte[7];
        bArr4[0] = 3;
        bArr4[1] = 2;
        bArr4[2] = (byte) (i13 & 255);
        bArr4[3] = (byte) (i10 & 255);
        bArr4[4] = (byte) (i11 & 255);
        bArr4[5] = (byte) (i12 & 255);
        if (z10) {
            bArr4[6] = 1;
        } else {
            bArr4[6] = 0;
        }
        return a(i3, bArr4, bArr3);
    }

    public final List a(int i3, int i10, int i11, int i12, int i13, byte b10, byte[] bArr, byte[] bArr2, boolean z10, boolean z11) {
        int length = bArr != null ? bArr.length : 0;
        int length2 = bArr2 != null ? bArr2.length : 0;
        int i14 = length + 5;
        byte[] bArr3 = new byte[i14 + length2];
        bArr3[0] = b10;
        if (i11 == 0) {
            bArr3[1] = 0;
            bArr3[2] = 0;
            bArr3[3] = 0;
            bArr3[4] = 1;
        } else if (i11 == 1) {
            bArr3[1] = 0;
            bArr3[2] = 0;
            bArr3[3] = 0;
            bArr3[4] = 2;
        }
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr3, 5, length);
        }
        if (length2 > 0) {
            System.arraycopy(bArr2, 0, bArr3, i14, length2);
        }
        return a(i3, new byte[]{3, 2, (byte) (i13 & 255), (byte) (i10 & 255), (byte) (i11 & 255), (byte) (i12 & 255), a(z10, z11)}, bArr3);
    }

    public final List a(int i3, int i10, int i11, int i12, int i13, byte[] bArr, boolean z10, boolean z11) {
        return a(i3, new byte[]{3, 2, (byte) (i13 & 255), (byte) (i10 & 255), (byte) (i11 & 255), (byte) (i12 & 255), a(z10, z11)}, bArr);
    }

    public final List a(int i3, int i10, int i11, int i12, int i13, byte[] bArr, byte[] bArr2, byte[] bArr3, boolean z10, boolean z11) {
        int i14;
        byte[] bArr4 = {3, 2, (byte) (i13 & 255), (byte) (i10 & 255), (byte) (i11 & 255), (byte) (i12 & 255), a(z10, z11)};
        int length = bArr != null ? bArr.length : 0;
        int length2 = bArr2 != null ? bArr2.length : 0;
        int length3 = bArr3 != null ? bArr3.length : 0;
        int i15 = length > 0 ? length + 2 : 0;
        if (length2 > 0) {
            i15 = i15 + 2 + length2;
        }
        if (length3 > 0) {
            i15 = i15 + 2 + length3;
        }
        byte[] bArr5 = new byte[i15];
        if (length > 0) {
            bArr5[0] = 0;
            bArr5[1] = (byte) (length & 255);
            System.arraycopy(bArr, 0, bArr5, 2, length);
            i14 = length + 2;
        } else {
            i14 = 0;
        }
        if (length2 > 0) {
            int i16 = i14 + 1;
            bArr5[i14] = 1;
            int i17 = i14 + 2;
            bArr5[i16] = (byte) (length2 & 255);
            System.arraycopy(bArr2, 0, bArr5, i17, length2);
            i14 = i17 + length2;
        }
        if (length3 > 0) {
            bArr5[i14] = 2;
            bArr5[i14 + 1] = (byte) (length3 & 255);
            System.arraycopy(bArr3, 0, bArr5, i14 + 2, length3);
        }
        return a(i3, bArr4, bArr5);
    }

    public final byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3, int i3, int i10) {
        int length = bArr != null ? bArr.length : 0;
        int length2 = bArr2 != null ? bArr2.length : 0;
        int length3 = bArr3 != null ? bArr3.length : 0;
        Locale locale = Locale.US;
        F6.b.i("assembleEqPacketData:(" + length + ") " + g.d(bArr));
        F6.b.i("assembleEqPacketData:(" + length2 + ") " + g.d(bArr2));
        String strD = g.d(bArr3);
        StringBuilder sbL = androidx.media3.common.d.l(length3, i3, "assembleEqPacketData:(", ",", ",");
        sbL.append(i10);
        sbL.append(") ");
        sbL.append(strD);
        F6.b.i(sbL.toString());
        byte[] bArr4 = new byte[length + length2 + i10];
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr4, 0, length);
        } else {
            length = 0;
        }
        if (length2 > 0) {
            System.arraycopy(bArr2, 0, bArr4, length, length2);
            length += length2;
        }
        if (length3 > 0 && i10 > 0) {
            System.arraycopy(bArr3, i3, bArr4, length, i10);
        }
        return bArr4;
    }

    public final List a(int i3, byte[] bArr, byte[] bArr2) {
        int i10;
        int i11;
        byte[] bArrA;
        byte[] bArr3 = bArr2;
        int length = bArr3 != null ? bArr3.length : 0;
        ArrayList arrayList = new ArrayList();
        if (i3 == 0) {
            int i12 = (length - 1) / 224;
            int i13 = i12 + 1;
            F6.b.i("encodeEqPacketData:num=" + i13);
            if (i13 <= 1) {
                arrayList.add(a(bArr, FrameHeader.assembleSinglePacket(length), bArr2, 0, length));
                return arrayList;
            }
            int i14 = 0;
            int i15 = 0;
            int i16 = length;
            while (i15 < i13) {
                if (i16 >= 224) {
                    i11 = i16 - 224;
                    i10 = 224;
                } else {
                    i10 = i16;
                    i11 = 0;
                }
                if (i15 == 0) {
                    bArrA = a(bArr, FrameHeader.assembleStartPacket(length, i10), bArr3, i14, i10);
                } else if (i15 == i12) {
                    bArrA = a(bArr, FrameHeader.assembleEndPacket(i15, i10), bArr2, i14, i10);
                } else {
                    bArrA = a(bArr, FrameHeader.assembleContinuePacket(i15, i10), bArr2, i14, i10);
                }
                arrayList.add(bArrA);
                i14 += i10;
                i15++;
                bArr3 = bArr2;
                i16 = i11;
            }
            return arrayList;
        }
        int i17 = length;
        arrayList.add(a(bArr, FrameHeader.assembleSinglePacket(i17), bArr2, 0, i17));
        return arrayList;
    }
}
