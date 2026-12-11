package com.quick.qt.commonsdk;

import android.content.Context;
import com.quick.qt.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class DefaultDeviceInfo implements IDeviceInfo {
    @Override // com.quick.qt.commonsdk.IDeviceInfo
    public String getAndroidID(Context context) {
        return DeviceConfig.getAndroidIdInternal(context);
    }

    @Override // com.quick.qt.commonsdk.IDeviceInfo
    public String getCPU() {
        return DeviceConfig.getCPUInternal();
    }

    @Override // com.quick.qt.commonsdk.IDeviceInfo
    public String getDeviceBrand() {
        return DeviceConfig.getDeviceBrandInternal();
    }

    @Override // com.quick.qt.commonsdk.IDeviceInfo
    public String getDeviceManufacturer() {
        return DeviceConfig.getDeviceManufacturerInternal();
    }

    @Override // com.quick.qt.commonsdk.IDeviceInfo
    public String getDeviceModel() {
        return DeviceConfig.getDeviceModelInternal();
    }

    @Override // com.quick.qt.commonsdk.IDeviceInfo
    public String getDeviceType(Context context) {
        return DeviceConfig.getDeviceTypeInternal(context);
    }

    @Override // com.quick.qt.commonsdk.IDeviceInfo
    public String getGaid(Context context) {
        return DeviceConfig.getIdfaInternal(context);
    }

    @Override // com.quick.qt.commonsdk.IDeviceInfo
    public String getImei(Context context) {
        return DeviceConfig.getImeiNewInternal(context);
    }

    @Override // com.quick.qt.commonsdk.IDeviceInfo
    public String getImsi(Context context) {
        return DeviceConfig.getImsiInternal(context);
    }

    @Override // com.quick.qt.commonsdk.IDeviceInfo
    public String getMCCMNC(Context context) {
        return DeviceConfig.getMCCMNCInternal(context);
    }

    @Override // com.quick.qt.commonsdk.IDeviceInfo
    public String getOSVersion() {
        return DeviceConfig.getOSVersionInternal();
    }

    @Override // com.quick.qt.commonsdk.IDeviceInfo
    public String getOaid(Context context) {
        return DeviceConfig.getOaidInternal(context);
    }

    @Override // com.quick.qt.commonsdk.IDeviceInfo
    public int[] getResolution(Context context) {
        return DeviceConfig.getResolutionArrayInternal(context);
    }

    @Override // com.quick.qt.commonsdk.IDeviceInfo
    public String getSerial() {
        return DeviceConfig.getSerialInternal();
    }

    @Override // com.quick.qt.commonsdk.IDeviceInfo
    public String getWifiMac(Context context) {
        return DeviceConfig.getMacInternal(context);
    }
}
