package com.aliyun.alink.linksdk.tmp.connect.mix;

import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements b<MTopAndApiGMixRequest, MTopAndApiGMixResponse> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f15506b = "[Tmp]a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected IConnectSendListener f15507a;

    public a(IConnectSendListener iConnectSendListener) {
        this.f15507a = iConnectSendListener;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.mix.b
    public void a(MTopAndApiGMixRequest mTopAndApiGMixRequest, MTopAndApiGMixResponse mTopAndApiGMixResponse) {
        IConnectSendListener iConnectSendListener = this.f15507a;
        if (iConnectSendListener == null) {
            ALog.e(f15506b, "onSuccess mListener empty");
        } else {
            iConnectSendListener.onResponse(mTopAndApiGMixRequest.b(), mTopAndApiGMixResponse.buildAResponse());
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.mix.b
    public void a(MTopAndApiGMixRequest mTopAndApiGMixRequest, ErrorInfo errorInfo) {
        if (this.f15507a == null) {
            ALog.e(f15506b, "onFailed mListener empty");
            return;
        }
        AError aError = new AError();
        aError.setCode(errorInfo.getErrorCode());
        aError.setMsg(errorInfo.getErrorMsg());
        this.f15507a.onFailure(mTopAndApiGMixRequest.b(), aError);
    }
}
