package com.jieli.jl_bt_ota.model;

import androidx.appcompat.widget.d1;
import com.jieli.jl_bt_ota.model.response.TargetInfoResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DeviceStatus {
    private boolean isAuthDevice;
    private boolean isEnterLowPowerMode;
    private boolean isMandatoryUpgrade;
    private String mDevMD5;
    private TargetInfoResponse mTargetInfo;
    private int status;

    public String getDevMD5() {
        return this.mDevMD5;
    }

    public int getStatus() {
        return this.status;
    }

    public TargetInfoResponse getTargetInfo() {
        return this.mTargetInfo;
    }

    public boolean isAuthDevice() {
        return this.isAuthDevice;
    }

    public boolean isEnterLowPowerMode() {
        return this.isEnterLowPowerMode;
    }

    public boolean isMandatoryUpgrade() {
        return this.isMandatoryUpgrade;
    }

    public DeviceStatus setAuthDevice(boolean z10) {
        this.isAuthDevice = z10;
        return this;
    }

    public DeviceStatus setDevMD5(String str) {
        this.mDevMD5 = str;
        return this;
    }

    public DeviceStatus setEnterLowPowerMode(boolean z10) {
        this.isEnterLowPowerMode = z10;
        return this;
    }

    public DeviceStatus setMandatoryUpgrade(boolean z10) {
        this.isMandatoryUpgrade = z10;
        return this;
    }

    public DeviceStatus setStatus(int i3) {
        this.status = i3;
        return this;
    }

    public DeviceStatus setTargetInfo(TargetInfoResponse targetInfoResponse) {
        this.mTargetInfo = targetInfoResponse;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceStatus{status=");
        sb2.append(this.status);
        sb2.append(", isAuthDevice=");
        sb2.append(this.isAuthDevice);
        sb2.append(", isEnterLowPowerMode=");
        sb2.append(this.isEnterLowPowerMode);
        sb2.append(", isMandatoryUpgrade=");
        sb2.append(this.isMandatoryUpgrade);
        sb2.append(", mTargetInfo=");
        sb2.append(this.mTargetInfo);
        sb2.append(", mDevMD5='");
        return d1.p(this.mDevMD5, "'}", sb2);
    }
}
