package com.aliyun.alink.linksdk.alcs.lpbs.a.e;

import com.aliyun.alink.linksdk.alcs.lpbs.api.PluginMgr;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IThingCloudChannel;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalRspMessage;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class m implements PalMsgListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15209a = "[AlcsLPBS]UpToCloud";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PalMsgListener f15210b;
    private String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IThingCloudChannel f15211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PalDeviceInfo f15212e;

    public m(PalDeviceInfo palDeviceInfo, IThingCloudChannel iThingCloudChannel, String str, PalMsgListener palMsgListener) {
        ALog.d(f15209a, "UpToCloud cloudChannel:" + iThingCloudChannel + " topic:" + iThingCloudChannel + " listener:" + palMsgListener);
        this.f15210b = palMsgListener;
        this.c = str;
        this.f15211d = iThingCloudChannel;
        this.f15212e = palDeviceInfo;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener
    public void onLoad(PalRspMessage palRspMessage) {
        ALog.d(f15209a, "onLoad mCloudChannel:" + this.f15211d + " mListener:" + this.f15210b + " topic:" + this.c + " response:" + palRspMessage);
        if (this.f15211d != null && PluginMgr.getInstance().isDataToCloud(this.f15212e)) {
            this.f15211d.reportData(this.c, palRspMessage.payload);
        }
        PalMsgListener palMsgListener = this.f15210b;
        if (palMsgListener != null) {
            palMsgListener.onLoad(palRspMessage);
        }
    }
}
