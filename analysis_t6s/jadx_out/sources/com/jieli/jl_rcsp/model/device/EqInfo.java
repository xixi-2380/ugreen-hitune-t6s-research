package com.jieli.jl_rcsp.model.device;

import com.jieli.jl_rcsp.constant.RcspConstant;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class EqInfo {
    private int count;
    private boolean dynamic;
    private int[] freqs;
    private int mode;
    private byte[] value;

    public EqInfo() {
        this.value = new byte[10];
        this.freqs = RcspConstant.DEFAULT_EQ_FREQS;
        this.count = 10;
    }

    public EqInfo copy() {
        EqInfo eqInfo = new EqInfo(this.mode, this.value, getFreqs());
        eqInfo.count = this.count;
        eqInfo.setDynamic(this.dynamic);
        return eqInfo;
    }

    public int getCount() {
        return this.count;
    }

    public int[] getFreqs() {
        return this.freqs;
    }

    public int getMode() {
        return this.mode;
    }

    public byte[] getValue() {
        return this.value;
    }

    public boolean isDynamic() {
        return this.dynamic;
    }

    public void setDynamic(boolean z10) {
        this.dynamic = z10;
    }

    public void setFreqs(int[] iArr) {
        this.freqs = iArr;
        this.count = iArr.length;
    }

    public void setMode(int i3) {
        this.mode = i3;
    }

    public void setValue(byte[] bArr) {
        this.value = bArr;
    }

    public String toString() {
        return "EqInfo{mode=" + this.mode + ", isNew=" + this.dynamic + ", value=" + Arrays.toString(this.value) + ", freqs=" + Arrays.toString(this.freqs) + '}';
    }

    public EqInfo(int i3, byte[] bArr) {
        this.value = new byte[10];
        this.freqs = RcspConstant.DEFAULT_EQ_FREQS;
        this.count = 10;
        setMode(i3);
        setValue(bArr);
    }

    public EqInfo(int i3, byte[] bArr, int[] iArr) {
        this.value = new byte[10];
        this.freqs = RcspConstant.DEFAULT_EQ_FREQS;
        this.count = 10;
        setMode(i3);
        setValue(bArr);
        setFreqs(iArr);
    }
}
