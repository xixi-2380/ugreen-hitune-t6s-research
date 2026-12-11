package com.jieli.jl_rcsp.model.device.health;

import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class MaxOxygenUptake extends HealthData {
    private int value;

    public MaxOxygenUptake(int i3, byte b10, byte[] bArr) {
        super(7, b10, bArr, i3);
        parseMaxOxygenUptakeData(i3, b10, bArr);
    }

    private void parseMaxOxygenUptakeData(int i3, byte b10, byte[] bArr) {
        if (i3 != 0) {
            JL_Log.e("MaxOxygenUptake", "parseMaxOxygenUptakeData", "no support version : " + i3);
            return;
        }
        byte[] booleanArrayBig = CHexConver.getBooleanArrayBig(b10);
        int i10 = 0;
        for (int i11 = 0; i11 < booleanArrayBig.length; i11++) {
            if (booleanArrayBig[i11] == 1 && i11 == 0) {
                this.value = CHexConver.byteToInt(bArr[i10]);
                i10++;
            }
        }
    }

    public int getValue() {
        return this.value;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.HealthData
    public String toString() {
        return "MaxOxygenUptake{value=" + this.value + "} " + super.toString();
    }
}
