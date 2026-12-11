package com.aliyun.alink.linksdk.tmp.config;

import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class DefaultProvisionConfig extends DefaultClientConfig {
    private AuthChangeType mAuthChangeType;
    private boolean mAutoChangeAuth;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum AuthChangeType {
        LocalAuth(1),
        CloudAuth(2);

        private int value;

        AuthChangeType(int i3) {
            this.value = i3;
        }
    }

    public DefaultProvisionConfig(DeviceBasicData deviceBasicData) {
        super(deviceBasicData);
        this.mAutoChangeAuth = true;
        this.mAuthChangeType = AuthChangeType.LocalAuth;
        this.mDeviceType = DeviceConfig.DeviceType.PROVISION;
    }

    public boolean IsAutoChangeAuth() {
        return this.mAutoChangeAuth;
    }

    public AuthChangeType getAuthChangeType() {
        return this.mAuthChangeType;
    }

    public void setAuthChangeType(AuthChangeType authChangeType) {
        this.mAuthChangeType = authChangeType;
    }

    public void setAutoChangeAuth(boolean z10) {
        this.mAutoChangeAuth = z10;
    }
}
