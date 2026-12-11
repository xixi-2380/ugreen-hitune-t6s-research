package com.aliyun.alink.linksdk.tmp.connect.b.a;

import com.aliyun.alink.linksdk.cmp.connect.channel.MqttRrpcRequest;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcHandle;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener;
import com.aliyun.alink.linksdk.tmp.device.payload.cloud.ResponsePayload;
import com.aliyun.alink.linksdk.tmp.device.payload.cloud.UpdateBlackListRequestPayload;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import com.google.gson.reflect.TypeToken;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class m implements IConnectRrpcListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final String f15474a = "[Tmp]UpdateBlackListHandler";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected WeakReference<com.aliyun.alink.linksdk.tmp.device.a> f15475b;

    public m(com.aliyun.alink.linksdk.tmp.device.a aVar) {
        this.f15475b = new WeakReference<>(aVar);
    }

    public void a() {
        ALog.d(f15474a, "unSubTopic");
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener
    public void onReceived(ARequest aRequest, IConnectRrpcHandle iConnectRrpcHandle) {
        ALog.d(f15474a, "onReceive aRequest:" + aRequest + " iConnectRrpcHandle:" + iConnectRrpcHandle);
        if (aRequest == null || !(aRequest instanceof MqttRrpcRequest)) {
            ALog.e(f15474a, "onNotify aMessage  error");
            return;
        }
        UpdateBlackListRequestPayload updateBlackListRequestPayload = (UpdateBlackListRequestPayload) GsonUtils.fromJson(String.valueOf(((MqttRrpcRequest) aRequest).payloadObj), new TypeToken<UpdateBlackListRequestPayload>() { // from class: com.aliyun.alink.linksdk.tmp.connect.b.a.m.1
        }.getType());
        if (updateBlackListRequestPayload == null || updateBlackListRequestPayload.params == null) {
            iConnectRrpcHandle.onRrpcResponse(null, new ResponsePayload(updateBlackListRequestPayload.f15699id, 300));
            return;
        }
        com.aliyun.alink.linksdk.tmp.device.a aVar = this.f15475b.get();
        if (aVar != null) {
            aVar.e(updateBlackListRequestPayload.params.blacklist);
        }
        iConnectRrpcHandle.onRrpcResponse(null, new ResponsePayload(updateBlackListRequestPayload.f15699id, 200));
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener
    public void onResponseSuccess(ARequest aRequest) {
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener
    public void onSubscribeSuccess(ARequest aRequest) {
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener
    public void onResponseFailed(ARequest aRequest, AError aError) {
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener
    public void onSubscribeFailed(ARequest aRequest, AError aError) {
    }
}
