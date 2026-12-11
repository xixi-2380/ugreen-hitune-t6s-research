package com.realsil.sdk.bbpro.equalizer;

import com.th3rdwave.safeareacontext.g;
import java.util.Locale;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class EqIndex {
    public static final int INVALID_INDEX = 255;
    public static final boolean VDBG = false;

    @Deprecated
    public AudioEq audioEq;
    public AudioEq compensationAudioEq;
    public byte[] compensationEqInfo;
    public int eqBud;
    public byte[] eqData;

    @Deprecated
    public byte[] eqInfo;
    public int eqType;
    public int index;
    public int mode;
    public boolean modified;
    public String nickName;
    public byte sampleRate;
    public AudioEq uiAudioEq;
    public byte[] uiEqInfo;

    public EqIndex(int i3, String str, boolean z10, byte b10, byte[] bArr) {
        this.eqBud = 2;
        this.eqType = 0;
        this.index = i3;
        this.nickName = str;
        this.modified = z10;
        this.sampleRate = b10;
        this.eqData = bArr;
    }

    public static EqIndex a(byte[] bArr) {
        int i3;
        if (bArr == null || bArr.length < 3) {
            F6.b.i("invalid packet");
            return null;
        }
        byte b10 = bArr[0];
        int i10 = bArr[1] & 255;
        byte b11 = bArr[2];
        if (bArr.length >= i10 + 2 && (i3 = i10 - 1) > 0) {
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArr, 3, bArr2, 0, i3);
            Locale locale = Locale.US;
            return new EqIndex(b10, B.b(b10, "EQ "), true, b11, bArr2);
        }
        Locale locale2 = Locale.US;
        F6.b.d("invalid eqData, packet.length=" + bArr.length + ", eqDataLen=" + i10);
        return null;
    }

    public static EqIndex b(byte[] bArr) {
        int i3;
        if (bArr == null || bArr.length < 6) {
            F6.b.i("invalid packet");
            return null;
        }
        byte b10 = bArr[0];
        byte b11 = bArr[1];
        byte b12 = bArr[2];
        int i10 = ((bArr[4] << 8) | (bArr[3] & 255)) & 65535;
        byte b13 = bArr[5];
        if (bArr.length < i10 + 5 || (i3 = i10 - 1) <= 0) {
            F6.b.d(String.format(Locale.US, "invalid eqData, packet.length=%d, eqDataLen=0X%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i10)));
            return null;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, 6, bArr2, 0, i3);
        Locale locale = Locale.US;
        return new EqIndex(b10, B.b(b10, "EQ "), true, b13, bArr2);
    }

    public static EqIndex c(byte[] bArr) {
        int i3;
        if (bArr == null || bArr.length < 7) {
            F6.b.i("invalid packet");
            return null;
        }
        byte b10 = bArr[0];
        byte b11 = bArr[1];
        byte b12 = bArr[2];
        byte b13 = bArr[3];
        String strA = a(0, b11, b10);
        int i10 = ((bArr[5] << 8) | (bArr[4] & 255)) & 65535;
        byte b14 = bArr[6];
        if (bArr.length < i10 + 6 || (i3 = i10 - 1) <= 0) {
            F6.b.d(String.format(Locale.US, "invalid eqData, packet.length=%d, eqDataLen=0X%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i10)));
            return null;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, 7, bArr2, 0, i3);
        return new EqIndex(b11, b10, strA, true, b14, bArr2);
    }

    public static EqIndex d(byte[] bArr) {
        int i3;
        AudioEq audioEq;
        if (bArr == null || bArr.length < 7) {
            F6.b.i("invalid packet");
            return null;
        }
        byte b10 = bArr[0];
        byte b11 = bArr[1];
        byte b12 = bArr[2];
        byte b13 = bArr[3];
        String strA = a(0, b11, b10);
        int i10 = ((bArr[5] << 8) | (bArr[4] & 255)) & 65535;
        byte b14 = bArr[6];
        if (bArr.length < i10 + 6 || (i3 = i10 - 1) <= 0) {
            F6.b.d(String.format(Locale.US, "invalid eqData, packet.length=%d, eqDataLen=0X%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i10)));
            return null;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, 7, bArr2, 0, i3);
        EqParameterInfo eqParameterInfo = EqParameterInfo.parse(bArr2);
        if (eqParameterInfo != null) {
            F6.b.i(eqParameterInfo.toString());
            audioEq = new AudioEq(eqParameterInfo.stageNum, eqParameterInfo.globalGain, eqParameterInfo.samplingFreqIndex, eqParameterInfo.accuracy, eqParameterInfo.freq, eqParameterInfo.f25440q, eqParameterInfo.gains, eqParameterInfo.biquadType, null);
        } else {
            F6.b.d(String.format(Locale.US, "invalid EqParameterInfo, packet.length=%d, eqDataLen=0X%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i10)));
            audioEq = new AudioEq();
        }
        return new EqIndex(0, b11, b10, strA, true, b14, null, bArr2, audioEq);
    }

    public static EqIndex e(byte[] bArr) {
        int i3;
        AudioEq audioEq;
        if (bArr == null || bArr.length < 8) {
            F6.b.i("invalid packet");
            return null;
        }
        byte b10 = bArr[0];
        byte b11 = bArr[1];
        byte b12 = bArr[2];
        byte b13 = bArr[3];
        String strA = a(0, b11, b10);
        int i10 = ((bArr[5] << 8) | (bArr[4] & 255)) & 65535;
        byte b14 = bArr[6];
        if (bArr.length < i10 + 6 || (i3 = i10 - 1) <= 0) {
            F6.b.d(String.format(Locale.US, "invalid eqData, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i10)));
            return null;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, 7, bArr2, 0, i3);
        EqParameterInfo v11 = EqParameterInfo.parseV11(bArr2);
        if (v11 != null) {
            audioEq = new AudioEq(v11.stageNum, v11.globalGain, v11.samplingFreqIndex, v11.accuracy, v11.freq, v11.f25440q, v11.gains, v11.biquadType, null);
        } else {
            F6.b.d("invalid EqParameterInfo");
            audioEq = new AudioEq();
        }
        return new EqIndex(0, b11, b10, strA, true, b14, null, bArr2, audioEq);
    }

    public static EqIndex f(byte[] bArr) {
        int i3;
        AudioEq audioEq;
        if (bArr == null || bArr.length < 8) {
            F6.b.i("invalid packet");
            return null;
        }
        byte b10 = bArr[0];
        byte b11 = bArr[1];
        byte b12 = bArr[2];
        byte b13 = bArr[3];
        byte b14 = bArr[4];
        String strA = a(b11, b12, b10);
        int i10 = ((bArr[6] << 8) | (bArr[5] & 255)) & 65535;
        byte b15 = bArr[7];
        if (bArr.length < i10 + 6 || (i3 = i10 - 1) <= 0) {
            F6.b.d(String.format(Locale.US, "invalid eqData, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i10)));
            return null;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, 8, bArr2, 0, i3);
        EqParameterInfo v11 = EqParameterInfo.parseV11(bArr2);
        if (v11 != null) {
            audioEq = new AudioEq(v11.stageNum, v11.globalGain, v11.samplingFreqIndex, v11.accuracy, v11.freq, v11.f25440q, v11.gains, v11.biquadType, null);
        } else {
            F6.b.i("invalid EqParameterInfo");
            audioEq = new AudioEq();
        }
        return new EqIndex(b11, b12, b10, strA, true, b15, null, bArr2, audioEq);
    }

    public static EqIndex g(byte[] bArr) {
        int i3;
        AudioEq audioEq;
        if (bArr == null || bArr.length < 8) {
            F6.b.i("invalid packet");
            return null;
        }
        byte b10 = bArr[0];
        byte b11 = bArr[1];
        byte b12 = bArr[2];
        byte b13 = bArr[3];
        byte b14 = bArr[4];
        byte b15 = bArr[5];
        String strA = a(b12, b13, b10);
        int i10 = ((bArr[7] << 8) | (bArr[6] & 255)) & 65535;
        byte b16 = bArr[8];
        if (bArr.length < i10 + 6 || (i3 = i10 - 1) <= 0) {
            F6.b.d(String.format(Locale.US, "invalid eqData, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i10)));
            return null;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, 9, bArr2, 0, i3);
        EqParameterInfo v11 = EqParameterInfo.parseV11(bArr2);
        if (v11 != null) {
            audioEq = new AudioEq(v11.stageNum, v11.globalGain, v11.samplingFreqIndex, v11.accuracy, v11.freq, v11.f25440q, v11.gains, v11.biquadType, null);
        } else {
            F6.b.d(String.format(Locale.US, "invalid EqParameterInfo, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i10)));
            audioEq = new AudioEq();
        }
        return new EqIndex(b11, b12, b13, b10, strA, true, b16, null, bArr2, audioEq);
    }

    public static EqIndex h(byte[] bArr) {
        AudioEq audioEq;
        if (bArr == null || bArr.length < 8) {
            F6.b.i("invalid packet");
            return null;
        }
        byte b10 = bArr[0];
        byte b11 = bArr[1];
        byte b12 = bArr[2];
        byte b13 = bArr[3];
        byte b14 = bArr[4];
        byte b15 = bArr[5];
        String strA = a(b12, b13, b10);
        int i3 = ((bArr[7] << 8) | (bArr[6] & 255)) & 65535;
        if (bArr.length < i3 + 6 || i3 <= 0) {
            F6.b.d(String.format(Locale.US, "invalid eqData, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i3)));
            return null;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, 8, bArr2, 0, i3);
        EqParameterInfo v30 = EqParameterInfo.parseV30(bArr2);
        if (v30 != null) {
            audioEq = new AudioEq(v30.stageNum, v30.globalGain, v30.samplingFreqIndex, v30.accuracy, v30.freq, v30.f25440q, v30.gains, v30.biquadType, null);
        } else {
            F6.b.d(String.format(Locale.US, "invalid EqParameterInfo, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i3)));
            audioEq = new AudioEq();
        }
        return new EqIndex(b11, b12, b13, b10, strA, true, (byte) 3, null, bArr2, audioEq);
    }

    public static EqIndex i(byte[] bArr) {
        AudioEq audioEq;
        int i3;
        int i10;
        AudioEq audioEq2;
        AudioEq audioEq3;
        AudioEq audioEq4;
        if (bArr != 0) {
            int i11 = 8;
            if (bArr.length >= 8) {
                int i12 = bArr[0];
                int i13 = bArr[1];
                int i14 = bArr[2];
                int i15 = bArr[3];
                char c = bArr[4];
                char c10 = bArr[5];
                String strA = a(i14, i15, i12);
                int i16 = ((bArr[7] << 8) | (bArr[6] & 255)) & 65535;
                if (bArr.length < i16 + 6 || i16 <= 0) {
                    F6.b.d(String.format(Locale.US, "invalid eqData, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i16), Integer.valueOf(i16)));
                    return null;
                }
                byte[] bArr2 = new byte[0];
                byte[] bArr3 = new byte[0];
                if (i16 >= 2) {
                    char c11 = bArr[8];
                    int i17 = bArr[9];
                    byte[] bArr4 = new byte[i17];
                    i10 = i16 - (i17 + 2);
                    audioEq = null;
                    if (c11 == 1) {
                        System.arraycopy(bArr, 10, bArr4, 0, i17);
                        EqParameterInfo v30 = EqParameterInfo.parseV30(bArr4);
                        if (v30 != null) {
                            audioEq4 = new AudioEq(v30.stageNum, v30.globalGain, v30.samplingFreqIndex, v30.accuracy, v30.freq, v30.f25440q, v30.gains, v30.biquadType, null);
                        } else {
                            F6.b.i(String.format(Locale.US, "invalid ui EqParameterInfo, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i16), Integer.valueOf(i16)));
                            audioEq4 = new AudioEq();
                        }
                    } else {
                        audioEq4 = null;
                    }
                    i11 = 10 + i17;
                    bArr2 = bArr4;
                    audioEq2 = audioEq4;
                    i3 = 2;
                } else {
                    audioEq = null;
                    i3 = 2;
                    i10 = i16;
                    audioEq2 = null;
                }
                if (i10 >= i3) {
                    int i18 = i11 + 1;
                    int i19 = bArr[i11];
                    int i20 = i11 + i3;
                    int i21 = bArr[i18];
                    bArr3 = new byte[i21];
                    if (i19 == i3) {
                        System.arraycopy(bArr, i20, bArr3, 0, i21);
                        EqParameterInfo v31 = EqParameterInfo.parseV30(bArr3);
                        if (v31 != null) {
                            audioEq3 = new AudioEq(v31.stageNum, v31.globalGain, v31.samplingFreqIndex, v31.accuracy, v31.freq, v31.f25440q, v31.gains, v31.biquadType, null);
                        } else {
                            F6.b.i(String.format(Locale.US, "invalid compensation EqParameterInfo, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i16), Integer.valueOf(i16)));
                            audioEq3 = new AudioEq();
                        }
                    } else {
                        audioEq3 = audioEq;
                    }
                    audioEq = audioEq3;
                }
                return new EqIndex(i13, i14, i15, i12, strA, true, (byte) 3, null, bArr2, audioEq2, bArr3, audioEq);
            }
        }
        F6.b.i("invalid packet");
        return null;
    }

    public static EqIndex parse(int i3, byte[] bArr) {
        if (i3 == 2 || i3 == 3) {
            return b(bArr);
        }
        if (i3 == 4 || i3 == 5) {
            return c(bArr);
        }
        if (i3 == 256) {
            return d(bArr);
        }
        if (i3 == 257) {
            return e(bArr);
        }
        if (i3 == 258) {
            return f(bArr);
        }
        if (i3 == 512 || i3 == 513) {
            return g(bArr);
        }
        if (i3 == 768) {
            return h(bArr);
        }
        return i3 >= 769 ? i(bArr) : a(bArr);
    }

    public boolean equals(Object obj) {
        if (obj instanceof EqIndex) {
            EqIndex eqIndex = (EqIndex) obj;
            if (this.eqType == eqIndex.eqType && this.mode == eqIndex.mode && this.index == eqIndex.index) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("EqIndex {");
        sb2.append(String.format(Locale.US, "\nbud=%d,type=%d, mode=%d, index=%d, nickname=%s, sampleRate=0x%02X", Integer.valueOf(this.eqBud), Integer.valueOf(this.eqType), Integer.valueOf(this.mode), Integer.valueOf(this.index), this.nickName, Byte.valueOf(this.sampleRate)));
        byte[] bArr = this.eqData;
        if (bArr != null) {
            sb2.append("\neqData=(" + bArr.length + ")" + g.d(this.eqData));
        }
        byte[] bArr2 = this.uiEqInfo;
        if (bArr2 != null) {
            sb2.append("\nuiEqInfo=(" + bArr2.length + ")" + g.d(this.uiEqInfo));
            if (this.uiAudioEq != null) {
                sb2.append("\n\t" + this.uiAudioEq.toString());
            }
        }
        byte[] bArr3 = this.compensationEqInfo;
        if (bArr3 != null) {
            sb2.append("\ncompensationEqInfo=(" + bArr3.length + ")" + g.d(this.compensationEqInfo));
            if (this.compensationAudioEq != null) {
                sb2.append("\n\t" + this.compensationAudioEq.toString());
            }
        }
        sb2.append("\n}");
        return sb2.toString();
    }

    public EqIndex(int i3, int i10, String str, boolean z10, byte b10, byte[] bArr) {
        this.eqBud = 2;
        this.eqType = 0;
        this.mode = i3;
        this.index = i10;
        this.nickName = str;
        this.modified = z10;
        this.sampleRate = b10;
        this.eqData = bArr;
    }

    public EqIndex(int i3, int i10, int i11, String str, boolean z10, byte b10, byte[] bArr, byte[] bArr2, AudioEq audioEq) {
        this(2, i3, i10, i11, str, z10, b10, bArr, bArr2, audioEq);
    }

    public static String a(int i3, int i10, int i11) {
        if (i3 != 0) {
            Locale locale = Locale.US;
            return B.b(i11, "APT EQ ");
        }
        if (i10 == 1) {
            Locale locale2 = Locale.US;
            return B.b(i11, "Gaming EQ ");
        }
        if (i10 == 2) {
            Locale locale3 = Locale.US;
            return B.b(i11, "ANC EQ ");
        }
        if (i10 == 4) {
            Locale locale4 = Locale.US;
            return B.b(i11, "Voice EQ ");
        }
        Locale locale5 = Locale.US;
        return B.b(i11, "Normal EQ ");
    }

    public EqIndex(int i3, int i10, int i11, int i12, String str, boolean z10, byte b10, byte[] bArr, byte[] bArr2, AudioEq audioEq) {
        this.eqBud = i3;
        this.eqType = i10;
        this.mode = i11;
        this.index = i12;
        this.nickName = str;
        this.modified = z10;
        this.sampleRate = b10;
        this.eqData = bArr;
        this.eqInfo = bArr2;
        this.audioEq = audioEq;
        this.uiEqInfo = bArr2;
        this.uiAudioEq = audioEq;
    }

    public EqIndex(int i3, int i10, int i11, int i12, String str, boolean z10, byte b10, byte[] bArr, byte[] bArr2, AudioEq audioEq, byte[] bArr3, AudioEq audioEq2) {
        this.eqBud = i3;
        this.eqType = i10;
        this.mode = i11;
        this.index = i12;
        this.nickName = str;
        this.modified = z10;
        this.sampleRate = b10;
        this.eqData = bArr;
        this.eqInfo = bArr2;
        this.audioEq = audioEq;
        this.uiEqInfo = bArr2;
        this.uiAudioEq = audioEq;
        this.compensationEqInfo = bArr3;
        this.compensationAudioEq = audioEq2;
    }
}
