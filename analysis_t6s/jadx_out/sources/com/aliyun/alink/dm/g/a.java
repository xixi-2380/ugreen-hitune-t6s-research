package com.aliyun.alink.dm.g;

import android.text.TextUtils;
import androidx.media3.common.d;
import com.aliyun.alink.dm.b.b;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.cmp.core.base.AMessage;
import com.aliyun.alink.linksdk.cmp.core.base.ConnectState;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a extends com.aliyun.alink.dm.coap.a.a<IConnectNotifyListener> implements IConnectNotifyListener {

    /* JADX INFO: renamed from: com.aliyun.alink.dm.g.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class C0054a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f14861a = new a();
    }

    public static a c() {
        return C0054a.f14861a;
    }

    public void a(IConnectNotifyListener iConnectNotifyListener) {
        if (iConnectNotifyListener == null) {
            return;
        }
        a(iConnectNotifyListener);
    }

    public void b(IConnectNotifyListener iConnectNotifyListener) {
        if (iConnectNotifyListener == null) {
            return;
        }
        b(iConnectNotifyListener);
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
    public void onConnectStateChange(String str, ConnectState connectState) {
        if (!ConnectSDK.getInstance().getPersistentConnectId().equals(str)) {
            com.aliyun.alink.dm.k.a.c("DMNotifyDispatcher", "connectId=" + str + " not support.");
            return;
        }
        if (this.f14823a == null || a() < 1) {
            return;
        }
        for (int i3 = 0; i3 < a(); i3++) {
            IConnectNotifyListener iConnectNotifyListenerA = a(i3);
            if (iConnectNotifyListenerA != null) {
                iConnectNotifyListenerA.onConnectStateChange(str, connectState);
            }
        }
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
    public void onNotify(String str, String str2, AMessage aMessage) {
        StringBuilder sbO = d.o("onNotify() called with: connectId = [", str, "], topic = [", str2, "], aMessage = [");
        sbO.append(aMessage);
        sbO.append("]");
        com.aliyun.alink.dm.k.a.a("DMNotifyDispatcher", sbO.toString());
        if (TextUtils.isEmpty(str2) || this.f14823a == null || a() < 1) {
            return;
        }
        for (int i3 = 0; i3 < a(); i3++) {
            IConnectNotifyListener iConnectNotifyListenerA = a(i3);
            if (iConnectNotifyListenerA != null && iConnectNotifyListenerA.shouldHandle(str, str2)) {
                iConnectNotifyListenerA.onNotify(str, str2, aMessage);
            }
        }
        if (b.b(str2, aMessage)) {
            com.aliyun.alink.dm.k.a.a("DMNotifyDispatcher", "isServiceInvokeTopic = true, topic = [" + str2 + "]");
            b.a(str2, aMessage);
        }
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
    public boolean shouldHandle(String str, String str2) {
        return true;
    }

    private a() {
    }
}
