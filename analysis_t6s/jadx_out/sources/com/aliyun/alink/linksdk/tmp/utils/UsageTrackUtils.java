package com.aliyun.alink.linksdk.tmp.utils;

import androidx.media3.common.d;
import com.aliyun.alink.apiclient.biz.ApiClientBiz;
import com.aliyun.alink.apiclient.biz.IApiClientBizCallback;
import com.aliyun.alink.apiclient.biz.IApiClientResponse;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class UsageTrackUtils {
    private static final AtomicBoolean mIsReported = new AtomicBoolean(false);
    private static final String TAG = "[Tmp]UsageTrackUtils";

    public static void reportUsage() {
        if (mIsReported.compareAndSet(false, true)) {
            ALog.d(TAG, "reportUsage");
            try {
                ApiClientBiz.getInstance().usageTrack("appSdkTrack", "ALCS", "Connected", null, new IApiClientBizCallback() { // from class: com.aliyun.alink.linksdk.tmp.utils.UsageTrackUtils.1
                    @Override // com.aliyun.alink.apiclient.biz.IApiClientBizCallback
                    public void onFail(Exception exc) {
                        String str = UsageTrackUtils.TAG;
                        StringBuilder sb2 = new StringBuilder("usageTrack onFail e:");
                        sb2.append(exc == null ? "empty error" : exc.toString());
                        ALog.e(str, sb2.toString());
                    }

                    @Override // com.aliyun.alink.apiclient.biz.IApiClientBizCallback
                    public void onResponse(IApiClientResponse iApiClientResponse) {
                        d.C(new StringBuilder("usageTrack onResponse:"), iApiClientResponse == null ? "empty error" : iApiClientResponse.toString(), UsageTrackUtils.TAG);
                    }
                });
            } catch (Throwable th) {
                ALog.w(TAG, "reportUsage e:" + th.toString());
            }
        }
    }
}
