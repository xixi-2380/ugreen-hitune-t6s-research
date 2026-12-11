package com.aliyun.alink.linksdk.tmp.devicemodel.loader;

import com.aliyun.alink.linksdk.tmp.devicemodel.DeviceModel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MulExtendSerializer extends SingleExtendSerializer {
    public MulExtendSerializer() {
        super(RootDeviceModelSerializer.MULEXTEND_DEVICEMODELSERIALIZER_ID);
    }

    @Override // com.aliyun.alink.linksdk.tmp.devicemodel.loader.SingleExtendSerializer, com.aliyun.alink.linksdk.tmp.devicemodel.loader.DeviceModelSerializer
    public boolean deserialize(String str, String str2, ILoaderHandler iLoaderHandler) {
        return super.deserialize(str, str2, iLoaderHandler);
    }

    @Override // com.aliyun.alink.linksdk.tmp.devicemodel.loader.SingleExtendSerializer, com.aliyun.alink.linksdk.tmp.devicemodel.loader.DeviceModelSerializer
    public String serialize(String str, DeviceModel deviceModel) {
        if (deviceModel.getExtend() != null && !deviceModel.getExtend().isEmpty()) {
            for (int i3 = 0; i3 < deviceModel.getExtend().size(); i3++) {
                deviceModel.getExtend().get(0);
            }
        }
        return serializeInner(deviceModel);
    }
}
