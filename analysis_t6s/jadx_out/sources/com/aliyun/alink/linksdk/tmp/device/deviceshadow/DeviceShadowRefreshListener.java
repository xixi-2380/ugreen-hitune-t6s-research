package com.aliyun.alink.linksdk.tmp.device.deviceshadow;

import com.aliyun.alink.linksdk.tmp.listener.IProcessListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class DeviceShadowRefreshListener implements IProcessListener {
    protected IProcessListener mListener;
    protected int mType;

    public DeviceShadowRefreshListener(IProcessListener iProcessListener, int i3) {
        this.mListener = iProcessListener;
        this.mType = i3;
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.IProcessListener
    public void onFail(ErrorInfo errorInfo) {
        IProcessListener iProcessListener = this.mListener;
        if (iProcessListener != null) {
            iProcessListener.onFail(errorInfo);
            this.mListener = null;
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.IProcessListener
    public void onSuccess(Object obj) {
        IProcessListener iProcessListener = this.mListener;
        if (iProcessListener != null) {
            iProcessListener.onSuccess(obj);
            this.mListener = null;
        }
    }
}
