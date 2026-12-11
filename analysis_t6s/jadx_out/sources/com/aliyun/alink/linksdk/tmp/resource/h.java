package com.aliyun.alink.linksdk.tmp.resource;

import com.aliyun.alink.linksdk.tmp.api.InputParams;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.device.payload.CommonRequestPayload;
import com.aliyun.alink.linksdk.tmp.listener.ITResRequestHandler;
import com.aliyun.alink.linksdk.tmp.listener.ITResResponseCallback;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tools.ALog;
import com.google.gson.reflect.TypeToken;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class h implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f15723b = "[Tmp]TResRequestWrapperHandler";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ITResRequestHandler f15724a;

    public h(ITResRequestHandler iTResRequestHandler) {
        this.f15724a = iTResRequestHandler;
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
    public void onFail(Object obj, ErrorInfo errorInfo) {
        ALog.d(f15723b, "onFail errorInfo:" + errorInfo + " returnValue: mHandler:" + this.f15724a);
        ITResRequestHandler iTResRequestHandler = this.f15724a;
        if (iTResRequestHandler != null) {
            iTResRequestHandler.onFail(obj, errorInfo);
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.resource.b
    public void onProcess(String str, String str2, Object obj, ITResResponseCallback iTResResponseCallback) {
        StringBuilder sbO = androidx.media3.common.d.o("onProcess identifier:", str2, " topic:", str2, " payload:");
        sbO.append(obj);
        sbO.append(" mHandler:");
        sbO.append(this.f15724a);
        ALog.d(f15723b, sbO.toString());
        if (this.f15724a != null) {
            CommonRequestPayload commonRequestPayload = (CommonRequestPayload) GsonUtils.fromJson(String.valueOf(obj), new TypeToken<CommonRequestPayload>() { // from class: com.aliyun.alink.linksdk.tmp.resource.h.1
            }.getType());
            this.f15724a.onProcess(str, (obj == null || commonRequestPayload == null) ? null : new InputParams(commonRequestPayload.getParams()), iTResResponseCallback);
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
    public void onSuccess(Object obj, OutputParams outputParams) {
        ALog.d(f15723b, "onSuccess identifier:" + outputParams + " returnValue: mHandler:" + this.f15724a);
        ITResRequestHandler iTResRequestHandler = this.f15724a;
        if (iTResRequestHandler != null) {
            iTResRequestHandler.onSuccess(obj, outputParams);
        }
    }
}
