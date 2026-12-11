package com.aliyun.alink.apiclient.biz;

import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ApiClientBiz implements IApiClientBiz {
    private static final String TAG = "ApiClientBiz";
    private IApiClientBiz mApiClientBizImpl;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final ApiClientBiz f14779a = new ApiClientBiz();
    }

    public static ApiClientBiz getInstance() {
        return a.f14779a;
    }

    public void setApiClientBiz(IApiClientBiz iApiClientBiz) {
        if (iApiClientBiz == null) {
            throw new IllegalArgumentException("clientBiz cannot be null.");
        }
        this.mApiClientBizImpl = iApiClientBiz;
    }

    @Override // com.aliyun.alink.apiclient.biz.IApiClientBiz
    public void usageTrack(String str, String str2, String str3, Map map, IApiClientBizCallback iApiClientBizCallback) {
        StringBuilder sbO = d.o("usageTrack() called with: type = [", str, "], sdkName = [", str2, "], event = [");
        sbO.append(str3);
        sbO.append("], extraParams = [");
        sbO.append(map);
        sbO.append("], clientBizCallback = [");
        sbO.append(iApiClientBizCallback);
        sbO.append("]");
        ALog.d(TAG, sbO.toString());
        IApiClientBiz iApiClientBiz = this.mApiClientBizImpl;
        if (iApiClientBiz != null) {
            iApiClientBiz.usageTrack(str, str2, str3, map, iApiClientBizCallback);
        }
    }

    private ApiClientBiz() {
        this.mApiClientBizImpl = null;
        this.mApiClientBizImpl = new com.aliyun.alink.apiclient.biz.a.a();
    }
}
