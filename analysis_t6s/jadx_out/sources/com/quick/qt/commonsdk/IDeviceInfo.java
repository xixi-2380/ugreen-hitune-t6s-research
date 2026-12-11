package com.quick.qt.commonsdk;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface IDeviceInfo {
    String getAndroidID(Context context);

    String getCPU();

    String getDeviceBrand();

    String getDeviceManufacturer();

    String getDeviceModel();

    String getDeviceType(Context context);

    String getGaid(Context context);

    String getImei(Context context);

    String getImsi(Context context);

    String getMCCMNC(Context context);

    String getOSVersion();

    String getOaid(Context context);

    int[] getResolution(Context context);

    String getSerial();

    String getWifiMac(Context context);
}
