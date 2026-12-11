package com.aliyun.alink.linksdk.alcs.lpbs.data;

import com.aliyun.alink.linksdk.alcs.lpbs.api.AlcsPalConst;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PalConnectParams<ExtraConnectparams> {
    public Object authInfo;
    public int connectKeepStrategy = AlcsPalConst.CONNECT_KEEP_TYPE_DYNAMIC;
    public String dataFormat;
    public PalDeviceInfo deviceInfo;
    public ExtraConnectparams extraConnectParams;
    public String pluginId;

    public String getDevId() {
        PalDeviceInfo palDeviceInfo = this.deviceInfo;
        return palDeviceInfo == null ? TmpConstant.GROUP_ROLE_UNKNOWN : palDeviceInfo.getDevId();
    }
}
