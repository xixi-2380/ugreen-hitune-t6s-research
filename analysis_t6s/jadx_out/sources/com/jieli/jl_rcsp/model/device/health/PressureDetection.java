package com.jieli.jl_rcsp.model.device.health;

import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class PressureDetection extends HealthData {
    private int detectionValue;

    public PressureDetection(int i3, byte b10, byte[] bArr) {
        super(5, b10, bArr, i3);
        parsePressureDetectionData(i3, b10, bArr);
    }

    private void parsePressureDetectionData(int i3, byte b10, byte[] bArr) {
        if (i3 != 0) {
            JL_Log.e("PressureDetection", "parsePressureDetectionData", "no support version : " + i3);
            return;
        }
        byte[] booleanArrayBig = CHexConver.getBooleanArrayBig(b10);
        int i10 = 0;
        for (int i11 = 0; i11 < booleanArrayBig.length; i11++) {
            if (booleanArrayBig[i11] == 1 && i11 == 0) {
                this.detectionValue = CHexConver.byteToInt(bArr[i10]);
                i10++;
            }
        }
    }

    public int getDetectionValue() {
        return this.detectionValue;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.HealthData
    public String toString() {
        return "PressureDetection{detectionValue=" + this.detectionValue + "} " + super.toString();
    }
}
