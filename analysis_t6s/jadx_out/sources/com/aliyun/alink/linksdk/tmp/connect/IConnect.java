package com.aliyun.alink.linksdk.tmp.connect;

import com.aliyun.alink.linksdk.cmp.core.base.ConnectState;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.data.discovery.DiscoveryConfig;
import com.aliyun.alink.linksdk.tmp.event.INotifyHandler;
import com.aliyun.alink.linksdk.tmp.listener.IDevStateChangeListener;
import com.aliyun.alink.linksdk.tmp.listener.IPublishResourceListener;
import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IConnect {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f15422b = 1;
    public static final int c = 2;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum TConnectState {
        UNKNOW(0),
        CONNECT(1),
        DISCONNECT(2);

        private int value;

        TConnectState(int i3) {
            this.value = i3;
        }

        public static TConnectState createConnectState(ConnectState connectState) {
            if (connectState == ConnectState.CONNECTED) {
                return CONNECT;
            }
            return connectState == ConnectState.DISCONNECTED ? DISCONNECT : UNKNOW;
        }
    }

    TmpEnum.ConnectType a();

    String a(TmpEnum.ConnectType connectType);

    boolean a(int i3, DiscoveryConfig discoveryConfig, INotifyHandler iNotifyHandler);

    boolean a(d dVar, c cVar);

    boolean a(d dVar, c cVar, INotifyHandler iNotifyHandler);

    boolean a(INotifyHandler iNotifyHandler);

    boolean a(IDevStateChangeListener iDevStateChangeListener);

    boolean a(String str, int i3, Object obj);

    boolean a(String str, String str2);

    boolean a(String str, String str2, String str3, OutputParams outputParams, IPublishResourceListener iPublishResourceListener);

    boolean a(String str, String str2, String str3, boolean z10, com.aliyun.alink.linksdk.tmp.resource.b bVar);

    boolean a(String str, String str2, byte[] bArr, IPublishResourceListener iPublishResourceListener);

    boolean b();

    boolean b(d dVar, c cVar);

    boolean b(IDevStateChangeListener iDevStateChangeListener);

    boolean c();

    boolean c(d dVar, c cVar);

    TmpEnum.DeviceState d();

    boolean e();

    boolean f();
}
