package com.aliyun.alink.linksdk.tmp.resource;

import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.listener.ITRawDataRequestHandler;
import com.aliyun.alink.linksdk.tmp.listener.ITResResponseCallback;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f15712b = "[Tmp]TRawResRequestWrapperHandler";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ITRawDataRequestHandler f15713a;

    public c(ITRawDataRequestHandler iTRawDataRequestHandler) {
        this.f15713a = iTRawDataRequestHandler;
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
    public void onFail(Object obj, ErrorInfo errorInfo) {
        ALog.d(f15712b, "onFail errorInfo:" + errorInfo + " returnValue: mHandler:" + this.f15713a);
        ITRawDataRequestHandler iTRawDataRequestHandler = this.f15713a;
        if (iTRawDataRequestHandler != null) {
            iTRawDataRequestHandler.onSuccess(obj, errorInfo);
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.resource.b
    public void onProcess(String str, String str2, Object obj, ITResResponseCallback iTResResponseCallback) {
        StringBuilder sbO = androidx.media3.common.d.o("onProcess identifier:", str2, " topic:", str2, " payload:");
        sbO.append(obj);
        sbO.append(" mHandler:");
        sbO.append(this.f15713a);
        ALog.d(f15712b, sbO.toString());
        ITRawDataRequestHandler iTRawDataRequestHandler = this.f15713a;
        if (iTRawDataRequestHandler != null) {
            iTRawDataRequestHandler.onProcess(str, obj, iTResResponseCallback);
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
    public void onSuccess(Object obj, OutputParams outputParams) {
        ALog.d(f15712b, "onSuccess identifier:" + outputParams + " returnValue: mHandler:" + this.f15713a);
        ITRawDataRequestHandler iTRawDataRequestHandler = this.f15713a;
        if (iTRawDataRequestHandler != null) {
            iTRawDataRequestHandler.onSuccess(obj, outputParams);
        }
    }
}
