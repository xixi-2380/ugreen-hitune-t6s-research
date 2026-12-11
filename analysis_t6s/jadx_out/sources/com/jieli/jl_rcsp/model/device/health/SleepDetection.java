package com.jieli.jl_rcsp.model.device.health;

import D0.c;
import com.jieli.jl_rcsp.model.device.AttrBean;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SleepDetection implements IHealthSettingToAttr {
    public static final byte STATUS_ALL_DAY = 1;
    public static final byte STATUS_CLOSE = 0;
    public static final byte STATUS_CUSTOM_TIME = 2;
    byte endHour;
    byte endMin;
    byte startHour;
    byte startMin;
    private byte status;

    public SleepDetection(byte[] bArr) {
        parseData(bArr);
    }

    private void parseData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        this.status = bArr[0];
        int i3 = 3;
        if (bArr.length >= 3) {
            this.startHour = (byte) Math.max(Math.min((int) bArr[1], 23), 0);
            this.startMin = (byte) Math.max(Math.min((int) bArr[2], 59), 0);
        } else {
            i3 = 1;
        }
        if (bArr.length >= i3 + 2) {
            this.endHour = (byte) Math.max(Math.min((int) bArr[i3], 23), 0);
            this.endMin = (byte) Math.max(Math.min((int) bArr[i3 + 1], 59), 0);
        }
    }

    private byte[] toData() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
        byteBufferAllocate.put(this.status).put(this.startHour).put(this.startMin).put(this.endHour).put(this.endMin);
        return byteBufferAllocate.array();
    }

    public byte getEndHour() {
        return this.endHour;
    }

    public byte getEndMin() {
        return this.endMin;
    }

    public byte getStartHour() {
        return this.startHour;
    }

    public byte getStartMin() {
        return this.startMin;
    }

    public byte getStatus() {
        return this.status;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.IHealthSettingToAttr
    public int getType() {
        return 6;
    }

    public SleepDetection setEndHour(byte b10) {
        this.endHour = b10;
        return this;
    }

    public SleepDetection setEndMin(byte b10) {
        this.endMin = b10;
        return this;
    }

    public SleepDetection setStartHour(byte b10) {
        this.startHour = b10;
        return this;
    }

    public SleepDetection setStartMin(byte b10) {
        this.startMin = b10;
        return this;
    }

    public SleepDetection setStatus(byte b10) {
        this.status = b10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.IHealthSettingToAttr
    public AttrBean toAttr() {
        return new AttrBean().setType((byte) getType()).setAttrData(toData());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SleepDetection{status=");
        sb2.append((int) this.status);
        sb2.append(", startHour=");
        sb2.append((int) this.startHour);
        sb2.append(", startMin=");
        sb2.append((int) this.startMin);
        sb2.append(", endHour=");
        sb2.append((int) this.endHour);
        sb2.append(", endMin=");
        return c.m(sb2, this.endMin, '}');
    }
}
