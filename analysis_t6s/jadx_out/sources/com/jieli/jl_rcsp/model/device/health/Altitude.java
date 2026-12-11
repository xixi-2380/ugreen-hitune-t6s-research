package com.jieli.jl_rcsp.model.device.health;

import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Altitude extends HealthData {
    private static final int DATA_INTERVAL = 4;
    private int maxValue;
    private int minValue;
    private int realTimeValue;

    public Altitude(int i3, byte b10, byte[] bArr) {
        super(2, b10, bArr, i3);
        parseAltitudeData(i3, b10, bArr);
    }

    private int getValueFromData(int i3, byte[] bArr) {
        if (bArr == null || i3 + 4 > bArr.length) {
            return 0;
        }
        return CHexConver.bytesToInt(bArr, i3, 4);
    }

    private void parseAltitudeData(int i3, byte b10, byte[] bArr) {
        if (i3 != 0) {
            JL_Log.e("Altitude", "parseAltitudeData", "no support version : " + i3);
            return;
        }
        byte[] booleanArrayBig = CHexConver.getBooleanArrayBig(b10);
        int i10 = 0;
        for (int i11 = 0; i11 < booleanArrayBig.length; i11++) {
            if (booleanArrayBig[i11] == 1) {
                if (i11 == 0) {
                    this.realTimeValue = getValueFromData(i10, bArr);
                } else if (i11 == 1) {
                    this.minValue = getValueFromData(i10, bArr);
                } else if (i11 == 2) {
                    this.maxValue = getValueFromData(i10, bArr);
                }
                i10 += 4;
            }
        }
    }

    public int getMaxValue() {
        return this.maxValue;
    }

    public int getMinValue() {
        return this.minValue;
    }

    public int getRealTimeValue() {
        return this.realTimeValue;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.HealthData
    public String toString() {
        return "Altitude{realTimeValue=" + this.realTimeValue + ", minValue=" + this.minValue + ", maxValue=" + this.maxValue + "} " + super.toString();
    }
}
