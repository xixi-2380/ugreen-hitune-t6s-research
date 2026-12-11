package com.aliyun.alink.linksdk.tmp.device.a.f;

import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.connect.CommonRequestBuilder;
import com.aliyun.alink.linksdk.tmp.connect.e;
import com.aliyun.alink.linksdk.tmp.device.a.d;
import com.aliyun.alink.linksdk.tmp.device.deviceshadow.TDeviceShadow;
import com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper;
import com.aliyun.alink.linksdk.tmp.device.payload.property.GetPropertyRequestPayload;
import com.aliyun.alink.linksdk.tmp.device.payload.property.GetPropertyResponsePayload;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.listener.IPublishResourceListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.LogCat;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ALog;
import com.google.gson.reflect.TypeToken;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b extends d<b> implements com.aliyun.alink.linksdk.tmp.connect.c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static final String f15638n = "AllPropertyTask";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected List<String> f15639o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected WeakReference<TDeviceShadow> f15640p;

    public b(TDeviceShadow tDeviceShadow, com.aliyun.alink.linksdk.tmp.device.a aVar, DeviceBasicData deviceBasicData, IDevListener iDevListener) {
        super(aVar, iDevListener);
        this.f15640p = new WeakReference<>(tDeviceShadow);
        a(deviceBasicData);
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        if (eVar != null && eVar.b()) {
            LogCat.i(f15638n, "onLoad response success");
            GetPropertyResponsePayload getPropertyResponsePayload = (GetPropertyResponsePayload) GsonUtils.fromJson(eVar.e(), new TypeToken<GetPropertyResponsePayload>() { // from class: com.aliyun.alink.linksdk.tmp.device.a.f.b.1
            }.getType());
            if (getPropertyResponsePayload != null && getPropertyResponsePayload.getCode() == 200) {
                LogCat.i(f15638n, "onLoad response payload success");
                Map<String, ValueWrapper> property = getPropertyResponsePayload.getProperty();
                TDeviceShadow tDeviceShadow = this.f15640p.get();
                if (property != null && !property.isEmpty() && tDeviceShadow != null) {
                    for (Map.Entry<String, ValueWrapper> entry : property.entrySet()) {
                        tDeviceShadow.setPropertyValue(entry.getKey(), entry.getValue(), false, (IPublishResourceListener) null);
                    }
                }
                LogCat.i(f15638n, "onLoad taskSuccess");
                a(dVar, eVar);
                return;
            }
        }
        LogCat.i(f15638n, "onLoad taskError");
        b(dVar, new ErrorInfo(300, "response error"));
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, ErrorInfo errorInfo) {
        b(dVar, errorInfo);
    }

    public b a(List<String> list) {
        this.f15639o = list;
        return this;
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        String str;
        super.a();
        DeviceBasicData deviceBasicData = this.j;
        if (deviceBasicData != null && this.k != null && this.f15589i != null) {
            GetPropertyRequestPayload getPropertyRequestPayload = new GetPropertyRequestPayload(deviceBasicData.getProductKey(), this.j.getDeviceName());
            getPropertyRequestPayload.setProperty(this.f15639o);
            getPropertyRequestPayload.setMethod(this.k.getServiceMethod(TmpConstant.PROPERTY_IDENTIFIER_GET));
            this.f15589i.a(com.aliyun.alink.linksdk.tmp.connect.a.d.d().k(this.j.getProductKey()).l(this.j.getDeviceName()).a(this.j.getAddr()).a(this.j.getPort()).m(getPropertyRequestPayload.getMethod()).c(CommonRequestBuilder.a(this.j.getProductKey(), this.j.getDeviceName(), getPropertyRequestPayload.getMethod(), TmpConstant.URI_SYS_PATH_PRE)).a(this.f15585e).a(true).b(getPropertyRequestPayload).c(), this);
            if (("properties :" + this.f15639o) == null) {
                str = "empty";
            } else {
                str = this.f15639o.toString() + " mIsSecure:" + this.f15590l;
            }
            LogCat.d(f15638n, str);
            return true;
        }
        ALog.e(f15638n, "mDeviceBasicData or mDeviceModel or mConnect null");
        b((Object) null, new ErrorInfo(300, "param is invalid"));
        return false;
    }
}
