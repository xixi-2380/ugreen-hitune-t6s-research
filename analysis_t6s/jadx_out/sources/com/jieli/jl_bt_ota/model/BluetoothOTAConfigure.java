package com.jieli.jl_bt_ota.model;

import androidx.appcompat.widget.d1;
import com.jieli.jl_bt_ota.interfaces.rcsp.ICmdSnGenerator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class BluetoothOTAConfigure {
    public static final int PREFER_BLE = 0;
    public static final int PREFER_SPP = 1;
    private byte[] firmwareFileData;
    private String firmwareFilePath;
    private boolean isPriorityCallbackOtaFinish;
    private boolean isUseAuthDevice;

    @Deprecated
    private String scanFilterData;
    private ICmdSnGenerator snGenerator;
    private int priority = 0;
    private boolean isUseReconnect = false;
    private int bleIntervalMs = 500;
    private int timeoutMs = 3000;
    private boolean isUseJLServer = false;
    private int mtu = 20;
    private boolean isNeedChangeMtu = false;
    private int bleScanMode = 0;

    public static BluetoothOTAConfigure createDefault() {
        return new BluetoothOTAConfigure().setPriority(0).setBleIntervalMs(500).setTimeoutMs(3000).setUseAuthDevice(false).setUseReconnect(false).setMtu(20).setUseJLServer(false).setNeedChangeMtu(false);
    }

    public int getBleIntervalMs() {
        return this.bleIntervalMs;
    }

    public int getBleScanMode() {
        return this.bleScanMode;
    }

    public byte[] getFirmwareFileData() {
        return this.firmwareFileData;
    }

    public String getFirmwareFilePath() {
        return this.firmwareFilePath;
    }

    public int getMtu() {
        return this.mtu;
    }

    public int getPriority() {
        return this.priority;
    }

    @Deprecated
    public String getScanFilterData() {
        return this.scanFilterData;
    }

    public ICmdSnGenerator getSnGenerator() {
        return this.snGenerator;
    }

    public int getTimeoutMs() {
        return this.timeoutMs;
    }

    public boolean isNeedChangeMtu() {
        return this.isNeedChangeMtu;
    }

    public boolean isPriorityCallbackOtaFinish() {
        return this.isPriorityCallbackOtaFinish;
    }

    public boolean isUseAuthDevice() {
        return this.isUseAuthDevice;
    }

    public boolean isUseJLServer() {
        return this.isUseJLServer;
    }

    public boolean isUseReconnect() {
        return this.isUseReconnect;
    }

    public BluetoothOTAConfigure setBleIntervalMs(int i3) {
        this.bleIntervalMs = i3;
        return this;
    }

    public BluetoothOTAConfigure setBleScanMode(int i3) {
        this.bleScanMode = i3;
        return this;
    }

    public BluetoothOTAConfigure setFirmwareFileData(byte[] bArr) {
        this.firmwareFileData = bArr;
        return this;
    }

    public BluetoothOTAConfigure setFirmwareFilePath(String str) {
        this.firmwareFilePath = str;
        return this;
    }

    public BluetoothOTAConfigure setMtu(int i3) {
        this.mtu = i3;
        return this;
    }

    public BluetoothOTAConfigure setNeedChangeMtu(boolean z10) {
        this.isNeedChangeMtu = z10;
        return this;
    }

    public BluetoothOTAConfigure setPriority(int i3) {
        this.priority = i3;
        return this;
    }

    public BluetoothOTAConfigure setPriorityCallbackOtaFinish(boolean z10) {
        this.isPriorityCallbackOtaFinish = z10;
        return this;
    }

    @Deprecated
    public BluetoothOTAConfigure setScanFilterData(String str) {
        this.scanFilterData = str;
        return this;
    }

    public BluetoothOTAConfigure setSnGenerator(ICmdSnGenerator iCmdSnGenerator) {
        this.snGenerator = iCmdSnGenerator;
        return this;
    }

    public BluetoothOTAConfigure setTimeoutMs(int i3) {
        if (i3 < 500) {
            i3 = 500;
        }
        this.timeoutMs = i3;
        return this;
    }

    public BluetoothOTAConfigure setUseAuthDevice(boolean z10) {
        this.isUseAuthDevice = z10;
        return this;
    }

    public BluetoothOTAConfigure setUseJLServer(boolean z10) {
        this.isUseJLServer = z10;
        return this;
    }

    public BluetoothOTAConfigure setUseReconnect(boolean z10) {
        this.isUseReconnect = z10;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("BluetoothOTAConfigure{priority=");
        sb2.append(this.priority);
        sb2.append(", isUseReconnect=");
        sb2.append(this.isUseReconnect);
        sb2.append(", isUseAuthDevice=");
        sb2.append(this.isUseAuthDevice);
        sb2.append(", bleIntervalMs=");
        sb2.append(this.bleIntervalMs);
        sb2.append(", timeoutMs=");
        sb2.append(this.timeoutMs);
        sb2.append(", isUseJLServer=");
        sb2.append(this.isUseJLServer);
        sb2.append(", firmwareFilePath='");
        sb2.append(this.firmwareFilePath);
        sb2.append("', scanFilterData='");
        sb2.append(this.scanFilterData);
        sb2.append("', mtu=");
        sb2.append(this.mtu);
        sb2.append(", isNeedChangeMtu=");
        sb2.append(this.isNeedChangeMtu);
        sb2.append(", bleScanMode=");
        sb2.append(this.bleScanMode);
        sb2.append(", firmwareFileData= ");
        byte[] bArr = this.firmwareFileData;
        sb2.append(bArr == null ? 0 : bArr.length);
        sb2.append(", snGenerator=");
        sb2.append(this.snGenerator);
        sb2.append(", isPriorityCallbackOtaFinish=");
        return d1.u(sb2, this.isPriorityCallbackOtaFinish, '}');
    }
}
