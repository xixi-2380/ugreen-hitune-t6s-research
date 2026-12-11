package com.jieli.jl_rcsp.model.device;

import D0.c;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DynamicLimiterParam {
    public static final int MASK = 2;
    private int value;

    public DynamicLimiterParam() {
    }

    public static DynamicLimiterParam parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return null;
        }
        return new DynamicLimiterParam(CHexConver.bytesToInt(bArr, 0, 2));
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int i3) {
        this.value = i3;
    }

    public byte[] toData() {
        return CHexConver.int2byte2(this.value);
    }

    public String toString() {
        return c.m(new StringBuilder("DynamicLimiterParam{value="), this.value, '}');
    }

    public DynamicLimiterParam(int i3) {
        setValue(i3);
    }
}
