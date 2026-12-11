package com.aliyun.alink.linksdk.tmp.device.panel.listener;

import android.support.annotation.Nullable;
import com.aliyun.alink.linksdk.tmp.utils.ResponseUtils;
import com.aliyun.alink.linksdk.tools.ALog;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SetGroupPropCallback implements IPanelCallback {
    private static final String TAG = "[Tmp]SetGroupPropCallback";
    protected volatile IPanelCallback mCallback;

    public SetGroupPropCallback(IPanelCallback iPanelCallback) {
        this.mCallback = iPanelCallback;
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback
    public void onComplete(boolean z10, @Nullable Object obj) {
        IPanelCallback iPanelCallback = null;
        if (this.mCallback != null) {
            synchronized (this) {
                try {
                    if (this.mCallback != null) {
                        IPanelCallback iPanelCallback2 = this.mCallback;
                        this.mCallback = null;
                        iPanelCallback = iPanelCallback2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (iPanelCallback != null) {
                iPanelCallback.onComplete(z10, ResponseUtils.getSuccessRspJson(new JSONObject()));
            }
        }
        ALog.d(TAG, "SetGroupPropCallback onComplete isSuccess:" + z10 + " mCallback:" + this.mCallback + " iPanelCallback:" + iPanelCallback);
    }
}
