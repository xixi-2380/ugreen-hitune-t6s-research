package com.aliyun.alink.linksdk.tmp.connect.mix;

import androidx.media3.common.d;
import com.aliyun.alink.linksdk.connectsdk.ApiCallBack;
import com.aliyun.alink.linksdk.connectsdk.ApiHelper;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15508a = "[Tmp]c";

    public static void a(final MTopAndApiGMixRequest mTopAndApiGMixRequest, final b<MTopAndApiGMixRequest, MTopAndApiGMixResponse> bVar) {
        ALog.d(f15508a, "send request:" + mTopAndApiGMixRequest + " callback:" + bVar);
        ApiHelper.getInstance().send(mTopAndApiGMixRequest.a(), new ApiCallBack() { // from class: com.aliyun.alink.linksdk.tmp.connect.mix.c.1
            @Override // com.aliyun.alink.linksdk.connectsdk.BaseCallBack
            public void onFail(int i3, String str) {
                String str2 = c.f15508a;
                StringBuilder sbN = d.n("send onFail code:", i3, " msg:", str, " callback:");
                sbN.append(bVar);
                ALog.e(str2, sbN.toString());
                b bVar2 = bVar;
                if (bVar2 == null) {
                    ALog.e(c.f15508a, "send onFail callback empty");
                } else {
                    bVar2.a(mTopAndApiGMixRequest, new ErrorInfo(i3, str));
                }
            }

            @Override // com.aliyun.alink.linksdk.connectsdk.BaseCallBack
            public void onSuccess(Object obj) {
                ALog.d(c.f15508a, "send onSuccess data:" + obj);
                b bVar2 = bVar;
                if (bVar2 == null) {
                    ALog.e(c.f15508a, "send onSuccess callback empty");
                } else {
                    bVar2.a(mTopAndApiGMixRequest, new MTopAndApiGMixResponse(obj));
                }
            }
        });
    }
}
