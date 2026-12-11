package com.iflytek.sparkchain.core.asr;

import com.iflytek.sparkchain.core.Const;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum RegionType implements Const {
    DEFAULT_TYPE(0),
    SG_TYPE(1),
    EU_TYPE(2),
    CN_LLM_TYPE(3);

    private final int value;

    RegionType(int i3) {
        this.value = i3;
    }

    public static RegionType valueOf(int i3) {
        if (i3 == 2) {
            return EU_TYPE;
        }
        if (i3 == 3) {
            return CN_LLM_TYPE;
        }
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.value;
    }
}
