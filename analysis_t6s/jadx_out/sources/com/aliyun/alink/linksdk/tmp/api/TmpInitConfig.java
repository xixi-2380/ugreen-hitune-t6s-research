package com.aliyun.alink.linksdk.tmp.api;

import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.plugin.IPlugin;
import com.aliyun.alink.linksdk.tmp.component.cloud.ICloudProxy;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class TmpInitConfig {
    public static final int DAILY = 0;
    public static final int ONLINE = 2;
    public static final int PRE = 1;
    private static final String TAG = "[Tmp]TmpInitConfig";
    public ICloudProxy mCloudProxy;
    public int mEnv;
    public PalDeviceInfo mIcaPalDeviceInfo;
    public boolean mIsCheckChannelRootCrt;
    public List<IPlugin> mLpbsPluginList;
    public String mMqttChannelHost;

    public TmpInitConfig() {
        this(null, true);
    }

    public TmpInitConfig(String str, boolean z10) {
        this.mMqttChannelHost = str;
        this.mIsCheckChannelRootCrt = z10;
        ALog.d(TAG, "TmpInitConfig mMqttChannelHost:" + this.mMqttChannelHost);
        ALog.d(TAG, "TmpInitConfig mIsCheckChannelRootCrt:" + this.mIsCheckChannelRootCrt);
    }

    public TmpInitConfig(int i3) {
        this.mEnv = i3;
        if (i3 == 0) {
            this.mMqttChannelHost = "ssl://10.125.0.27:1883";
            this.mIsCheckChannelRootCrt = false;
        } else if (i3 == 1) {
            this.mMqttChannelHost = "ssl://100.67.80.75:80";
            this.mIsCheckChannelRootCrt = true;
        } else if (i3 == 2) {
            this.mMqttChannelHost = null;
            this.mIsCheckChannelRootCrt = true;
        }
        ALog.d(TAG, "TmpInitConfig mMqttChannelHost:" + this.mMqttChannelHost);
        ALog.d(TAG, "TmpInitConfig mIsCheckChannelRootCrt:" + this.mIsCheckChannelRootCrt);
    }
}
