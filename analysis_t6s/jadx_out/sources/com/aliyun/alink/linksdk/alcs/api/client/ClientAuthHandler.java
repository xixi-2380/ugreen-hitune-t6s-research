package com.aliyun.alink.linksdk.alcs.api.client;

import com.aliyun.alink.linksdk.alcs.coap.IAuthHandler;
import com.aliyun.alink.linksdk.tools.ALog;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ClientAuthHandler implements IAuthHandler {
    protected static final String TAG = "ClientAuthHandler";
    protected WeakReference<AlcsClient> mClientRef;
    protected IDeviceHandler mHandler;

    public ClientAuthHandler(AlcsClient alcsClient, IDeviceHandler iDeviceHandler) {
        this.mClientRef = new WeakReference<>(alcsClient);
        this.mHandler = iDeviceHandler;
    }

    @Override // com.aliyun.alink.linksdk.alcs.coap.IAuthHandler
    public void onAuthResult(String str, int i3, int i10) {
        AlcsClient alcsClient = this.mClientRef.get();
        if (alcsClient == null) {
            ALog.e(TAG, "onAuthResult error client null");
        } else {
            alcsClient.onAuth(i10 == 200, i10, this.mHandler);
        }
    }
}
