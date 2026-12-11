package com.aliyun.alink.linksdk.tmp.device.panel.listener;

import android.support.annotation.Nullable;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SkipGroupPropCallback extends SetGroupPropCallback {
    private static final String TAG = "[Tmp]SkipGroupPropCallback";

    public SkipGroupPropCallback(IPanelCallback iPanelCallback) {
        super(iPanelCallback);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.SetGroupPropCallback, com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelCallback
    public void onComplete(boolean z10, @Nullable Object obj) {
        ALog.d(TAG, "SetGroupPropCallback onComplete isSuccess:" + z10 + " mCallback:" + this.mCallback);
    }
}
