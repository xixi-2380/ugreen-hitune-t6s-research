package com.aliyun.alink.linksdk.tmp.device.e;

import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.config.DeviceConfig;
import com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper;
import com.aliyun.alink.linksdk.tmp.listener.IDevRawDataListener;
import com.aliyun.alink.linksdk.tmp.listener.IPublishResourceListener;
import com.aliyun.alink.linksdk.tmp.listener.ITRawDataRequestHandler;
import com.aliyun.alink.linksdk.tmp.listener.ITResRequestHandler;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c extends b {
    public c(DeviceConfig deviceConfig) {
        super(deviceConfig);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.e.b, com.aliyun.alink.linksdk.tmp.api.IDevice
    public boolean regRawRes(boolean z10, ITRawDataRequestHandler iTRawDataRequestHandler) {
        return this.mDeviceImpl.a(z10, iTRawDataRequestHandler);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.e.b, com.aliyun.alink.linksdk.tmp.api.IDevice
    public String regRes(String str, boolean z10, ITResRequestHandler iTResRequestHandler) {
        return this.mDeviceImpl.a(str, z10, iTResRequestHandler);
    }

    @Override // com.aliyun.alink.linksdk.tmp.api.IDevice
    public String regServiceRes(String str, boolean z10, ITResRequestHandler iTResRequestHandler) {
        return this.mDeviceImpl.b(str, z10, iTResRequestHandler);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.e.b, com.aliyun.alink.linksdk.tmp.api.IDevice
    public boolean sendRawData(byte[] bArr, IDevRawDataListener iDevRawDataListener) {
        return this.mDeviceImpl.b(bArr, iDevRawDataListener);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.e.b, com.aliyun.alink.linksdk.tmp.api.IDevice
    public boolean setPropertyValue(Map<String, ValueWrapper> map, boolean z10, IPublishResourceListener iPublishResourceListener) {
        return this.mDeviceImpl.a(map, z10, iPublishResourceListener);
    }

    @Override // com.aliyun.alink.linksdk.tmp.api.IDevice
    public boolean triggerEventRes(String str, OutputParams outputParams, IPublishResourceListener iPublishResourceListener) {
        return this.mDeviceImpl.b(str, outputParams, iPublishResourceListener);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.e.b, com.aliyun.alink.linksdk.tmp.api.IDevice
    public boolean triggerRes(String str, OutputParams outputParams, IPublishResourceListener iPublishResourceListener) {
        return this.mDeviceImpl.a(str, outputParams, iPublishResourceListener);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.e.b, com.aliyun.alink.linksdk.tmp.api.IDevice
    public boolean unRegRes(String str, ITResRequestHandler iTResRequestHandler) {
        return this.mDeviceImpl.a(str, iTResRequestHandler);
    }

    @Override // com.aliyun.alink.linksdk.tmp.api.IDevice
    public boolean unRegServiceRes(String str, ITResRequestHandler iTResRequestHandler) {
        return this.mDeviceImpl.b(str, iTResRequestHandler);
    }

    public c() {
    }
}
