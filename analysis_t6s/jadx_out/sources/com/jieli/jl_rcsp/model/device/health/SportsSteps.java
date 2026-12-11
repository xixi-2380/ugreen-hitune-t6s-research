package com.jieli.jl_rcsp.model.device.health;

import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SportsSteps extends HealthData {
    private int calorie;
    private int distance;
    private int stepNum;

    public SportsSteps(int i3, byte b10, byte[] bArr) {
        super(3, b10, bArr, i3);
        parseSportsStepsData(i3, b10, bArr);
    }

    private int getValueFromData(int i3, int i10, byte[] bArr) {
        if (bArr == null || i3 + i10 > bArr.length) {
            return 0;
        }
        return CHexConver.bytesToInt(bArr, i3, i10);
    }

    private void parseSportsStepsData(int i3, byte b10, byte[] bArr) {
        if (i3 != 0) {
            JL_Log.e("SportsSteps", "parseSportsStepsData", "no support version : " + i3);
            return;
        }
        byte[] booleanArrayBig = CHexConver.getBooleanArrayBig(b10);
        int i10 = 0;
        for (int i11 = 0; i11 < booleanArrayBig.length; i11++) {
            if (booleanArrayBig[i11] == 1) {
                if (i11 != 0) {
                    if (i11 == 1) {
                        this.distance = getValueFromData(i10, 2, bArr);
                    } else if (i11 == 2) {
                        this.calorie = getValueFromData(i10, 2, bArr);
                    }
                    i10 += 2;
                } else {
                    this.stepNum = getValueFromData(i10, 4, bArr);
                    i10 += 4;
                }
            }
        }
    }

    public int getCalorie() {
        return this.calorie;
    }

    public int getDistance() {
        return this.distance;
    }

    public int getStepNum() {
        return this.stepNum;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.HealthData
    public String toString() {
        return "SportsSteps{stepNum=" + this.stepNum + ", distance=" + this.distance + ", calorie=" + this.calorie + "} " + super.toString();
    }
}
