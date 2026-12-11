package com.jieli.jl_rcsp.model.device;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class EqPresetInfo {
    private List<EqInfo> eqInfos;
    private int[] freqs;
    private int number;

    public List<EqInfo> getEqInfos() {
        return this.eqInfos;
    }

    public int[] getFreqs() {
        return this.freqs;
    }

    public int getNumber() {
        return this.number;
    }

    public void setEqInfos(List<EqInfo> list) {
        this.eqInfos = list;
    }

    public void setFreqs(int[] iArr) {
        this.freqs = iArr;
    }

    public void setNumber(int i3) {
        this.number = i3;
    }

    public String toString() {
        return "EqPresetInfo{number=" + this.number + ", eqInfos=" + this.eqInfos + ", freqs=" + Arrays.toString(this.freqs) + '}';
    }
}
