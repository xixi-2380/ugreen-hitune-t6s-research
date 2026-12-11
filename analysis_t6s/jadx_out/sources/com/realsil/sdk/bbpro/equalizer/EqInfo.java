package com.realsil.sdk.bbpro.equalizer;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class EqInfo {
    public static final boolean DEFAULT_EQ_STATE = true;
    public static final int DEFAULT_SUPPORTED_SAMPLE_RATE = 8;
    public static final int INVALID_INDEX = 255;
    public byte activeSampleRate;
    public int gamingModeActiveIndex;
    public int gamingModeEntryNumber;
    public int micAptEqActiveIndex;
    public int micAptEqEntryNumber;
    public int micAptIndexMap;
    public int micEqSaveNum;
    public int normalModeActiveIndex;
    public int normalModeEntryNumber;
    public int spkAncEqActiveIndex;
    public int spkAncEqEntryNumber;
    public int spkAncIndexMap;
    public int spkEqSaveNum;
    public int spkGamingIndexMap;
    public int spkNormalIndexMap;
    public int supportedSampleRate;
    public boolean enabled = true;
    public int spkActiveMode = 0;
    public boolean normalModeEqEnabled = true;
    public boolean gamingModeEnabled = true;
    public boolean gamingModeEqEnabled = true;
    public int spkVoiceEqEntryNumber = 1;
    public int spkVoiceIndexMap = 1;
    public int spkVoiceActiveIndex = 0;
    public int micActiveMode = 0;

    public byte getActiveSampleRate() {
        return this.activeSampleRate;
    }

    public int getGamingModeActiveIndex() {
        return this.gamingModeActiveIndex;
    }

    public int getGamingModeEntryNumber() {
        return this.gamingModeEntryNumber;
    }

    public int getMicActiveMode() {
        return this.micActiveMode;
    }

    public int getMicAptEqActiveIndex() {
        return this.micAptEqActiveIndex;
    }

    public int getMicAptEqEntryNumber() {
        return this.micAptEqEntryNumber;
    }

    public int getMicAptIndexMap() {
        return this.micAptIndexMap;
    }

    public int getMicEqSaveNum() {
        return this.micEqSaveNum;
    }

    public int getNormalModeActiveIndex() {
        return this.normalModeActiveIndex;
    }

    public int getNormalModeEntryNumber() {
        return this.normalModeEntryNumber;
    }

    public int getSpkActiveMode() {
        return this.spkActiveMode;
    }

    public int getSpkAncEqActiveIndex() {
        return this.spkAncEqActiveIndex;
    }

    public int getSpkAncEqEntryNumber() {
        return this.spkAncEqEntryNumber;
    }

    public int getSpkAncIndexMap() {
        return this.spkAncIndexMap;
    }

    public int getSpkEqSaveNum() {
        return this.spkEqSaveNum;
    }

    public int getSpkGamingIndexMap() {
        return this.spkGamingIndexMap;
    }

    public int getSpkNormalIndexMap() {
        return this.spkNormalIndexMap;
    }

    public int getSupportedSampleRate() {
        return this.supportedSampleRate;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isGamingModeEnabled() {
        return this.gamingModeEnabled;
    }

    public boolean isGamingModeEqEnabled() {
        return this.gamingModeEqEnabled;
    }

    public boolean isNormalModeEqEnabled() {
        return this.normalModeEqEnabled;
    }

    public boolean parseEqConfigure(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            byte b10 = bArr[0];
            if (b10 == 0) {
                if (bArr.length >= 2) {
                    setEqEnabled(bArr[1] == 1);
                }
                return true;
            }
            if (b10 == 1) {
                updateEqConfigure1(bArr);
                return true;
            }
            F6.b.i(String.format(Locale.US, "Unknown query type: 0x%02X", Byte.valueOf(b10)));
        }
        return false;
    }

    public void setEqActiveIndex(int i3, int i10, int i11) {
        if (i3 != 0) {
            this.micAptEqActiveIndex = i11;
            return;
        }
        if (i10 == 0) {
            this.normalModeActiveIndex = i11;
        } else if (i10 == 1) {
            this.gamingModeActiveIndex = i11;
        } else if (i10 == 2) {
            this.spkAncEqActiveIndex = i11;
        }
    }

    public void setEqBasicInfo(int i3, c cVar) {
        if (i3 < 512) {
            int i10 = cVar.f25486g;
            if (i10 == 0) {
                this.normalModeEqEnabled = cVar.c;
                this.normalModeEntryNumber = cVar.f25481a;
                this.normalModeActiveIndex = cVar.f25482b;
                return;
            } else if (i10 == 1) {
                this.gamingModeEqEnabled = cVar.c;
                this.gamingModeEntryNumber = cVar.f25481a;
                this.gamingModeActiveIndex = cVar.f25482b;
                return;
            } else {
                if (i10 == 2) {
                    this.spkAncEqEntryNumber = cVar.f25481a;
                    this.spkAncEqActiveIndex = cVar.f25482b;
                    return;
                }
                return;
            }
        }
        boolean z10 = cVar.c;
        this.enabled = z10;
        this.activeSampleRate = cVar.f25483d;
        this.supportedSampleRate = cVar.f25484e;
        this.spkEqSaveNum = cVar.f25485f;
        this.spkActiveMode = cVar.f25486g;
        this.normalModeEqEnabled = z10;
        this.normalModeEntryNumber = cVar.f25487h;
        this.spkNormalIndexMap = cVar.f25488i;
        this.normalModeActiveIndex = cVar.j;
        this.gamingModeEnabled = z10;
        this.gamingModeEntryNumber = cVar.k;
        this.spkGamingIndexMap = cVar.f25489l;
        this.gamingModeActiveIndex = cVar.f25490m;
        this.spkAncEqEntryNumber = cVar.f25491n;
        this.spkAncIndexMap = cVar.f25492o;
        this.spkAncEqActiveIndex = cVar.f25493p;
        this.spkVoiceEqEntryNumber = cVar.f25494q;
        this.spkVoiceIndexMap = cVar.f25495r;
        this.spkVoiceActiveIndex = cVar.f25496s;
        this.micEqSaveNum = cVar.f25497t;
        this.micActiveMode = cVar.f25498u;
        this.micAptEqEntryNumber = cVar.f25499v;
        this.micAptIndexMap = cVar.w;
        this.micAptEqActiveIndex = cVar.x;
    }

    public void setEqEnabled(boolean z10) {
        this.gamingModeEqEnabled = z10;
        this.normalModeEqEnabled = z10;
    }

    public void setGamingModeEnabled(boolean z10) {
        this.gamingModeEnabled = z10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("EqInfo {");
        Locale locale = Locale.US;
        sb2.append("\nenabled=" + this.enabled + ", supportedSampleRate=" + this.supportedSampleRate + ", activeSampleRate=" + ((int) this.activeSampleRate));
        sb2.append("\n\tSpk:");
        sb2.append("\n\t\teqSaveNum=" + this.spkEqSaveNum + ", activeMode=" + this.spkActiveMode);
        sb2.append("\n\t\tnormal: eq=" + this.normalModeEqEnabled + ", entryNumber=" + this.normalModeEntryNumber + ", indexMap=" + this.spkNormalIndexMap + ", activeIndex=" + this.normalModeActiveIndex);
        boolean z10 = this.gamingModeEnabled;
        boolean z11 = this.gamingModeEqEnabled;
        int i3 = this.gamingModeEntryNumber;
        int i10 = this.spkGamingIndexMap;
        int i11 = this.gamingModeActiveIndex;
        StringBuilder sbQ = androidx.media3.common.d.q("\n\t\tgaming: state=", ", eq=", ", entryNumber=", z10, z11);
        androidx.media3.common.d.B(sbQ, i3, ", indexMap=", i10, ", activeIndex=");
        sbQ.append(i11);
        sb2.append(sbQ.toString());
        int i12 = this.spkAncEqEntryNumber;
        int i13 = this.spkAncIndexMap;
        int i14 = this.spkAncEqActiveIndex;
        StringBuilder sbL = androidx.media3.common.d.l(i12, i13, "\n\t\tanc: entryNumber=", ", indexMap=", ", activeIndex=");
        sbL.append(i14);
        sb2.append(sbL.toString());
        int i15 = this.spkVoiceEqEntryNumber;
        int i16 = this.spkVoiceIndexMap;
        int i17 = this.spkVoiceActiveIndex;
        StringBuilder sbL2 = androidx.media3.common.d.l(i15, i16, "\n\t\tvoice: entryNumber=", ", indexMap=", ", activeIndex=");
        sbL2.append(i17);
        sb2.append(sbL2.toString());
        sb2.append("\n\tMic:");
        sb2.append("\n\t\teqSaveNum=" + this.micEqSaveNum + ", activeMode=" + this.micActiveMode);
        int i18 = this.micAptEqEntryNumber;
        int i19 = this.micAptIndexMap;
        int i20 = this.micAptEqActiveIndex;
        StringBuilder sbL3 = androidx.media3.common.d.l(i18, i19, "\n\t\tapt:entryNumber=", ", indexMap=", ", activeIndex=");
        sbL3.append(i20);
        sb2.append(sbL3.toString());
        sb2.append("\n}");
        return sb2.toString();
    }

    public void updateEqConfigure1(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        if (bArr.length >= 2) {
            this.normalModeEntryNumber = bArr[1];
        }
        if (bArr.length >= 3) {
            this.gamingModeEntryNumber = bArr[2];
        }
        if (bArr.length >= 4) {
            this.micAptEqEntryNumber = bArr[3];
        }
        if (bArr.length >= 5) {
            this.spkAncEqEntryNumber = bArr[4];
        }
    }
}
