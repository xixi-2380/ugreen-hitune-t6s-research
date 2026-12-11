package com.jieli.jl_rcsp.model.device.health;

import D0.c;
import com.jieli.jl_rcsp.model.device.AttrBean;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class HeartRateMeasure implements IHealthSettingToAttr {
    public static final byte MODE_BRIGHT = 0;
    public static final byte MODE_SHAKE = 1;
    private boolean enable;
    private int maxHeartRate = -1;
    private int minHeartRate = -1;
    private byte mode;

    public HeartRateMeasure(byte[] bArr) {
        parseData(bArr);
    }

    private void parseData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        int i3 = 1;
        this.enable = CHexConver.byteToInt(bArr[0]) == 1;
        if (bArr.length > 1) {
            this.mode = bArr[1];
            i3 = 2;
        }
        if (bArr.length > 2) {
            this.maxHeartRate = CHexConver.byteToInt(bArr[i3]);
            i3++;
        }
        if (bArr.length > 3) {
            this.minHeartRate = CHexConver.byteToInt(bArr[i3]);
        }
    }

    private byte[] toData() {
        byte[] bArr;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{this.enable ? (byte) 1 : (byte) 0, this.mode});
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        int i3 = this.maxHeartRate;
        if (i3 == -1 && this.minHeartRate == -1) {
            bArr = null;
        } else {
            if (i3 == -1) {
                this.maxHeartRate = 0;
            }
            if (this.minHeartRate == -1) {
                this.minHeartRate = 0;
            }
            bArr = new byte[]{CHexConver.intToByte(this.maxHeartRate), CHexConver.intToByte(this.minHeartRate)};
        }
        if (bArr != null) {
            try {
                byteArrayOutputStream.write(bArr);
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int getMaxHeartRate() {
        return this.maxHeartRate;
    }

    public int getMinHeartRate() {
        return this.minHeartRate;
    }

    public byte getMode() {
        return this.mode;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.IHealthSettingToAttr
    public int getType() {
        return 3;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public HeartRateMeasure setEnable(boolean z10) {
        this.enable = z10;
        return this;
    }

    public HeartRateMeasure setMaxHeartRate(int i3) {
        this.maxHeartRate = i3;
        return this;
    }

    public HeartRateMeasure setMinHeartRate(int i3) {
        this.minHeartRate = i3;
        return this;
    }

    public HeartRateMeasure setMode(byte b10) {
        this.mode = b10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.IHealthSettingToAttr
    public AttrBean toAttr() {
        return new AttrBean().setType((byte) getType()).setAttrData(toData());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("HeartRateMeasure{enable=");
        sb2.append(this.enable);
        sb2.append(", mode=");
        sb2.append((int) this.mode);
        sb2.append(", maxHeartRate=");
        sb2.append(this.maxHeartRate);
        sb2.append(", minHeartRate=");
        return c.m(sb2, this.minHeartRate, '}');
    }
}
