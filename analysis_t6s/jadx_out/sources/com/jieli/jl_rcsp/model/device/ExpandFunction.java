package com.jieli.jl_rcsp.model.device;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ExpandFunction {
    public static final int MASK_DYNAMIC_LIMITER = 2;
    public static final int MASK_REVERBERATION = 1;
    private final Map<Integer, byte[]> dataMap = new HashMap();
    private int mask;

    public byte[] getData(int i3) {
        return this.dataMap.get(Integer.valueOf(i3));
    }

    public int getMask() {
        return this.mask;
    }

    public void putData(int i3, byte[] bArr) {
        this.dataMap.put(Integer.valueOf(i3), bArr);
    }

    public void setMask(int i3) {
        this.mask = i3;
    }
}
