package com.aliyun.alink.linksdk.alcs.lpbs.a.a;

import D0.c;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IDataDownListener;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IThingCloudChannel;
import com.aliyun.alink.linksdk.alcs.lpbs.utils.TextHelper;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b implements IDataDownListener, IThingCloudChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15155a = "[AlcsLPBS]CloudChannelProxy";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IThingCloudChannel f15156b;

    public b(IThingCloudChannel iThingCloudChannel, IDataDownListener iDataDownListener) {
        this.f15156b = iThingCloudChannel;
        if (iThingCloudChannel != null) {
            iThingCloudChannel.addDownDataListener(iDataDownListener);
        }
    }

    public IThingCloudChannel a() {
        return this.f15156b;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IThingCloudChannel
    public void addDownDataListener(IDataDownListener iDataDownListener) {
        ALog.d(f15155a, "addDownDataListener listener:" + iDataDownListener + " mChannel:" + this.f15156b);
        IThingCloudChannel iThingCloudChannel = this.f15156b;
        if (iThingCloudChannel != null) {
            iThingCloudChannel.addDownDataListener(iDataDownListener);
        }
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IDataDownListener
    public void onDataDown(String str, byte[] bArr) {
        StringBuilder sbS = c.s("onDataDown topic:", str, " payload hex:");
        sbS.append(TextHelper.byte2hex(bArr));
        sbS.append(" mChannel:");
        sbS.append(this.f15156b);
        ALog.d(f15155a, sbS.toString());
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IThingCloudChannel
    public void removeDownDataListener(IDataDownListener iDataDownListener) {
        ALog.d(f15155a, "removeDownDataListener listener:" + iDataDownListener + " mChannel:" + this.f15156b);
        IThingCloudChannel iThingCloudChannel = this.f15156b;
        if (iThingCloudChannel != null) {
            iThingCloudChannel.removeDownDataListener(iDataDownListener);
        }
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IThingCloudChannel
    public void reportData(String str, byte[] bArr) {
        if (this.f15156b == null && bArr == null) {
            ALog.e(f15155a, "reportData topic:" + str + " payload:" + bArr + " mChannel :" + this.f15156b);
            return;
        }
        StringBuilder sbS = c.s("reportData topic:", str, " payload hex:");
        sbS.append(TextHelper.byte2hex(bArr));
        sbS.append(" payload str:");
        sbS.append(new String(bArr));
        sbS.append(" mChannel:");
        sbS.append(this.f15156b);
        ALog.d(f15155a, sbS.toString());
        this.f15156b.reportData(str, bArr);
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IThingCloudChannel
    public void reportData(String str, Object obj, IThingCloudChannel.IChannelActionListener iChannelActionListener) {
        if (this.f15156b == null && obj == null) {
            ALog.e(f15155a, "reportData topic:" + str + " payload:" + obj + " mChannel :" + this.f15156b + " listener:" + iChannelActionListener);
            return;
        }
        ALog.d(f15155a, "reportData topic:" + str + " payload " + obj + " mChannel:" + this.f15156b + " listener:" + iChannelActionListener);
        this.f15156b.reportData(str, obj, iChannelActionListener);
    }
}
