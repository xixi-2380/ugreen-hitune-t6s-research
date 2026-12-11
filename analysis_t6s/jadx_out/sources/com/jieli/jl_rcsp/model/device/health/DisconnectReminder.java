package com.jieli.jl_rcsp.model.device.health;

import D0.c;
import com.jieli.jl_rcsp.model.device.AttrBean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DisconnectReminder implements IHealthSettingToAttr {
    public static final int MODE_BRIGHT_SCREEN = 0;
    public static final int MODE_SHOCK = 1;
    private boolean enable;
    private byte mode;

    public DisconnectReminder(byte[] bArr) {
        parseData(bArr);
    }

    private void parseData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        this.enable = bArr[0] == 1;
        if (bArr.length >= 2) {
            this.mode = bArr[1];
        }
    }

    private byte[] toData() {
        return new byte[]{this.enable ? (byte) 1 : (byte) 0, this.mode};
    }

    public byte getMode() {
        return this.mode;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.IHealthSettingToAttr
    public int getType() {
        return 10;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public DisconnectReminder setEnable(boolean z10) {
        this.enable = z10;
        return this;
    }

    public DisconnectReminder setMode(byte b10) {
        this.mode = b10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.IHealthSettingToAttr
    public AttrBean toAttr() {
        return new AttrBean().setType((byte) getType()).setAttrData(toData());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DisconnectReminder{enable=");
        sb2.append(this.enable);
        sb2.append(", mode=");
        return c.m(sb2, this.mode, '}');
    }
}
