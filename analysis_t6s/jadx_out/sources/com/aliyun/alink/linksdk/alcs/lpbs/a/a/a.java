package com.aliyun.alink.linksdk.alcs.lpbs.a.a;

import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.ICloudChannelFactory;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IDataDownListener;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IThingCloudChannel;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15151a = "[AlcsLPBS]CloudChannelMgr";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, b> f15152b = new ConcurrentHashMap();
    private ICloudChannelFactory c;

    public IThingCloudChannel b(PalDeviceInfo palDeviceInfo) {
        return this.f15152b.get(palDeviceInfo.getDevId());
    }

    public void a(ICloudChannelFactory iCloudChannelFactory) {
        this.c = iCloudChannelFactory;
    }

    public void a(PalDeviceInfo palDeviceInfo, Map<String, Object> map, final IDataDownListener iDataDownListener, final ICloudChannelFactory.FactoryListener factoryListener) {
        if (palDeviceInfo == null) {
            ALog.e(f15151a, "createCloudChannel deviceInfo null");
            if (factoryListener != null) {
                factoryListener.onCreate(palDeviceInfo, null);
                return;
            }
            return;
        }
        ALog.d(f15151a, "createCloudChannel deviceInfo:" + palDeviceInfo.toString() + " listener: " + iDataDownListener);
        b bVar = this.f15152b.get(palDeviceInfo.getDevId());
        if (bVar != null) {
            ALog.d(f15151a, "channel exist");
            if (factoryListener != null) {
                factoryListener.onCreate(palDeviceInfo, bVar);
                return;
            }
            return;
        }
        ICloudChannelFactory iCloudChannelFactory = this.c;
        if (iCloudChannelFactory == null) {
            ALog.e(f15151a, "mCloudChannelFactory null");
            if (factoryListener != null) {
                factoryListener.onCreate(palDeviceInfo, null);
                return;
            }
            return;
        }
        iCloudChannelFactory.createCloudChannel(palDeviceInfo, map, new ICloudChannelFactory.FactoryListener() { // from class: com.aliyun.alink.linksdk.alcs.lpbs.a.a.a.1
            @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.ICloudChannelFactory.FactoryListener
            public void onCreate(PalDeviceInfo palDeviceInfo2, IThingCloudChannel iThingCloudChannel) {
                ALog.d(a.f15151a, "createCloudChannel onCreate channel:" + iThingCloudChannel);
                if (iThingCloudChannel == null) {
                    ALog.e(a.f15151a, "createCloudChannel error channel null");
                    ICloudChannelFactory.FactoryListener factoryListener2 = factoryListener;
                    if (factoryListener2 != null) {
                        factoryListener2.onCreate(palDeviceInfo2, null);
                        return;
                    }
                    return;
                }
                IDataDownListener iDataDownListener2 = iDataDownListener;
                if (iDataDownListener2 != null) {
                    iThingCloudChannel.addDownDataListener(iDataDownListener2);
                }
                b bVar2 = new b(iThingCloudChannel, iDataDownListener);
                a.this.f15152b.put(palDeviceInfo2.getDevId(), bVar2);
                ICloudChannelFactory.FactoryListener factoryListener3 = factoryListener;
                if (factoryListener3 != null) {
                    factoryListener3.onCreate(palDeviceInfo2, bVar2);
                }
            }
        });
    }

    public void a(PalDeviceInfo palDeviceInfo) {
        if (palDeviceInfo == null) {
            ALog.e(f15151a, "removeCloudChannel deviceInfo null");
            return;
        }
        ALog.d(f15151a, "removeCloudChannel deviceInfo: " + palDeviceInfo.toString());
        b bVar = this.f15152b.get(palDeviceInfo.getDevId());
        if (bVar != null && bVar.a() != null) {
            bVar.a().removeDownDataListener(null);
        }
        ICloudChannelFactory iCloudChannelFactory = this.c;
        if (iCloudChannelFactory != null) {
            iCloudChannelFactory.releaseCloudChannel(palDeviceInfo);
        }
        this.f15152b.remove(palDeviceInfo.getDevId());
    }
}
