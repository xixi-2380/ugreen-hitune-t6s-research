package com.aliyun.alink.linksdk.alcs.data.ica;

import com.aliyun.alink.linksdk.alcs.api.ICAConnectListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ICAUTConnectListener implements ICAConnectListener {
    private ICAConnectListener mICAConnectListener;
    private ICAUTPointEx mICAUTPointEx;

    public ICAUTConnectListener(ICAConnectListener iCAConnectListener, ICAUTPointEx iCAUTPointEx) {
        this.mICAConnectListener = iCAConnectListener;
        this.mICAUTPointEx = iCAUTPointEx;
        if (iCAUTPointEx != null) {
            iCAUTPointEx.trackStart();
        }
    }

    @Override // com.aliyun.alink.linksdk.alcs.api.ICAConnectListener
    public void onLoad(int i3, String str, ICADeviceInfo iCADeviceInfo) {
        ICAUTPointEx iCAUTPointEx = this.mICAUTPointEx;
        if (iCAUTPointEx != null) {
            if (i3 == 200) {
                iCAUTPointEx.trackEnd(0);
            } else {
                iCAUTPointEx.trackEnd(i3);
            }
        }
        ICAConnectListener iCAConnectListener = this.mICAConnectListener;
        if (iCAConnectListener != null) {
            iCAConnectListener.onLoad(i3, str, iCADeviceInfo);
        }
    }
}
