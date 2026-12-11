package com.jieli.jl_rcsp.model.device.health;

import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class OxygenSaturation extends HealthData {
    private static final int DATA_INTERVAL = 1;
    private int maxValue;
    private int minValue;
    private int percent;
    private int singleTestValue;

    public OxygenSaturation(int i3, byte b10, byte[] bArr) {
        super(5, b10, bArr, i3);
        parseOxygenSaturationData(i3, b10, bArr);
    }

    private int getValueFromData(int i3, byte[] bArr) {
        if (bArr == null || i3 + 1 > bArr.length) {
            return 0;
        }
        return CHexConver.byteToInt(bArr[i3]);
    }

    private void parseOxygenSaturationData(int i3, byte b10, byte[] bArr) {
        if (i3 != 0) {
            JL_Log.e("OxygenSaturation", "parseOxygenSaturationData", "no support version : " + i3);
            return;
        }
        byte[] booleanArrayBig = CHexConver.getBooleanArrayBig(b10);
        int i10 = 0;
        for (int i11 = 0; i11 < booleanArrayBig.length; i11++) {
            if (booleanArrayBig[i11] == 1) {
                if (i11 == 0) {
                    this.percent = getValueFromData(i10, bArr);
                } else if (i11 == 1) {
                    this.maxValue = getValueFromData(i10, bArr);
                } else if (i11 == 2) {
                    this.minValue = getValueFromData(i10, bArr);
                } else if (i11 == 3) {
                    this.singleTestValue = getValueFromData(i10, bArr);
                }
                i10++;
            }
        }
    }

    public int getMaxValue() {
        return this.maxValue;
    }

    public int getMinValue() {
        return this.minValue;
    }

    public int getPercent() {
        return this.percent;
    }

    public int getSingleTestValue() {
        return this.singleTestValue;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.HealthData
    public String toString() {
        return "OxygenSaturation{percent=" + this.percent + ", maxValue=" + this.maxValue + ", minValue=" + this.minValue + ", singleTestValue=" + this.singleTestValue + "} " + super.toString();
    }
}
