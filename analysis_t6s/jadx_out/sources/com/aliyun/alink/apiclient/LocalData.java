package com.aliyun.alink.apiclient;

import com.aliyun.alink.apiclient.model.DeviceAuthInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LocalData {
    private String authToken;
    private DeviceAuthInfo deviceData;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SingletonHolder {
        private static final LocalData INSTANCE = new LocalData();

        private SingletonHolder() {
        }
    }

    public static LocalData getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public String getAuthToken() {
        return this.authToken;
    }

    public DeviceAuthInfo getDeviceData() {
        return this.deviceData;
    }

    public void setAuthToken(String str) {
        this.authToken = str;
    }

    public void setDeviceData(DeviceAuthInfo deviceAuthInfo) {
        this.deviceData = deviceAuthInfo;
    }

    private LocalData() {
        this.deviceData = null;
        this.authToken = null;
    }
}
