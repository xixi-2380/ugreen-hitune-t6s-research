package com.htsmart.wristband2.bean.peripherals;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public enum Peripherals {
    BLOOD_GLUCOSE_METER((byte) 1);

    private final byte type;

    Peripherals(byte b10) {
        this.type = b10;
    }

    public byte getType() {
        return this.type;
    }
}
