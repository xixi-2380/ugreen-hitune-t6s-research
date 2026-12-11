package com.aliyun.alink.linksdk.alcs.lpbs.component.cloud;

import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface ICloudChannelFactory {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface FactoryListener {
        void onCreate(PalDeviceInfo palDeviceInfo, IThingCloudChannel iThingCloudChannel);
    }

    void createCloudChannel(PalDeviceInfo palDeviceInfo, Map<String, Object> map, FactoryListener factoryListener);

    void releaseCloudChannel(PalDeviceInfo palDeviceInfo);
}
