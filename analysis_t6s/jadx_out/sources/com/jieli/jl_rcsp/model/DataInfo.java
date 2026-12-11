package com.jieli.jl_rcsp.model;

import android.bluetooth.BluetoothDevice;
import androidx.appcompat.widget.d1;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BasePacket;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DataInfo {
    public static final int DATA_TYPE_RECEIVE = 1;
    public static final int DATA_TYPE_SEND = 0;
    private BasePacket basePacket;
    private BluetoothDevice device;
    private boolean isSend;
    private RcspCommandCallback mRcspCmdCallback;
    private int reSendCount;
    private byte[] recvData;
    private long sendTime;
    private int timeoutMs = 2000;
    private int type;

    public BasePacket getBasePacket() {
        return this.basePacket;
    }

    public BluetoothDevice getDevice() {
        return this.device;
    }

    public RcspCommandCallback getRcspCmdCallback() {
        return this.mRcspCmdCallback;
    }

    public int getReSendCount() {
        return this.reSendCount;
    }

    public byte[] getRecvData() {
        return this.recvData;
    }

    public long getSendTime() {
        return this.sendTime;
    }

    public int getTimeoutMs() {
        return this.timeoutMs;
    }

    public int getType() {
        return this.type;
    }

    public boolean isSend() {
        return this.isSend;
    }

    public DataInfo setBasePacket(BasePacket basePacket) {
        this.basePacket = basePacket;
        return this;
    }

    public DataInfo setDevice(BluetoothDevice bluetoothDevice) {
        this.device = bluetoothDevice;
        return this;
    }

    public DataInfo setRcspCmdCallback(RcspCommandCallback rcspCommandCallback) {
        this.mRcspCmdCallback = rcspCommandCallback;
        return this;
    }

    public DataInfo setReSendCount(int i3) {
        this.reSendCount = i3;
        return this;
    }

    public DataInfo setRecvData(byte[] bArr) {
        this.recvData = bArr;
        return this;
    }

    public DataInfo setSend(boolean z10) {
        this.isSend = z10;
        return this;
    }

    public DataInfo setSendTime(long j) {
        this.sendTime = j;
        return this;
    }

    public DataInfo setTimeoutMs(int i3) {
        this.timeoutMs = Math.max(100, i3);
        return this;
    }

    public DataInfo setType(int i3) {
        this.type = i3;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DataInfo{device=");
        sb2.append(this.device);
        sb2.append(", type=");
        sb2.append(this.type);
        sb2.append(", recvData=");
        sb2.append(CHexConver.byte2HexStr(this.recvData));
        sb2.append(", basePacket=");
        sb2.append(this.basePacket);
        sb2.append(", timeoutMs=");
        sb2.append(this.timeoutMs);
        sb2.append(", mRcspCmdCallback=");
        sb2.append(this.mRcspCmdCallback);
        sb2.append(", reSendCount=");
        sb2.append(this.reSendCount);
        sb2.append(", isSend=");
        sb2.append(this.isSend);
        sb2.append(", sendTime=");
        return d1.s(sb2, this.sendTime, '}');
    }
}
