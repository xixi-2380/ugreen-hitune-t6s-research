package com.aliyun.alink.linksdk.tmp.connect.b.a;

import android.text.TextUtils;
import android.util.Log;
import com.aliyun.alink.linksdk.cmp.core.base.AMessage;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.base.ConnectState;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener;
import com.aliyun.alink.linksdk.tmp.event.INotifyHandler;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class h extends com.aliyun.alink.linksdk.tmp.connect.f implements IConnectNotifyListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static final String f15465g = "[Tmp]CpNotifyHandler";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected String f15466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected com.aliyun.alink.linksdk.tmp.connect.d f15467i;

    public h(String str, com.aliyun.alink.linksdk.tmp.connect.d dVar, INotifyHandler iNotifyHandler) {
        super(iNotifyHandler);
        this.f15466h = str;
        this.f15467i = dVar;
        a(dVar);
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
    public void onNotify(String str, String str2, AMessage aMessage) {
        AResponse aResponse = new AResponse();
        aResponse.data = aMessage.data;
        j jVar = new j(aResponse);
        ALog.d(f15465g, "onNotify data:".concat(String.valueOf(aMessage.data)));
        super.onMessage(this.f15467i, jVar);
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
    public boolean shouldHandle(String str, String str2) {
        StringBuilder sbO = androidx.media3.common.d.o("shouldHandle connetId:", str, " topic:", str2, " mConnectedId:");
        sbO.append(this.f15466h);
        sbO.append(" requtopic:");
        sbO.append(this.f15467i.d());
        Log.d(f15465g, sbO.toString());
        return !TextUtils.isEmpty(str) && str.equalsIgnoreCase(this.f15466h) && !TextUtils.isEmpty(str2) && str2.equalsIgnoreCase(this.f15467i.d());
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
    public void onConnectStateChange(String str, ConnectState connectState) {
    }
}
