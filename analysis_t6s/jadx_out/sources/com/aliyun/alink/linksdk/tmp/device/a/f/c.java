package com.aliyun.alink.linksdk.tmp.device.a.f;

import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.connect.CommonRequestBuilder;
import com.aliyun.alink.linksdk.tmp.connect.a.m;
import com.aliyun.alink.linksdk.tmp.connect.e;
import com.aliyun.alink.linksdk.tmp.data.ut.ExtraData;
import com.aliyun.alink.linksdk.tmp.device.a.d;
import com.aliyun.alink.linksdk.tmp.device.deviceshadow.TDeviceShadow;
import com.aliyun.alink.linksdk.tmp.device.payload.KeyValuePair;
import com.aliyun.alink.linksdk.tmp.device.payload.property.SetPropertyRequestPayload;
import com.aliyun.alink.linksdk.tmp.device.payload.property.SetPropertyResponsePayload;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.listener.IPublishResourceListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.LogCat;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ALog;
import com.google.gson.reflect.TypeToken;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c extends d<c> implements com.aliyun.alink.linksdk.tmp.connect.c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static final String f15642n = "[Tmp]SetPropertyTask";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected List<KeyValuePair> f15643o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected WeakReference<TDeviceShadow> f15644p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected ExtraData f15645q;

    public c(TDeviceShadow tDeviceShadow, com.aliyun.alink.linksdk.tmp.device.a aVar, DeviceBasicData deviceBasicData, IDevListener iDevListener) {
        super(aVar, iDevListener);
        a(deviceBasicData);
        this.f15644p = new WeakReference<>(tDeviceShadow);
    }

    public c a(List<KeyValuePair> list) {
        this.f15643o = list;
        return this;
    }

    public c a(ExtraData extraData) {
        this.f15645q = extraData;
        return this;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        SetPropertyResponsePayload setPropertyResponsePayload;
        if (eVar != null && eVar.b() && (setPropertyResponsePayload = (SetPropertyResponsePayload) GsonUtils.fromJson(eVar.e(), new TypeToken<SetPropertyResponsePayload>() { // from class: com.aliyun.alink.linksdk.tmp.device.a.f.c.1
        }.getType())) != null && setPropertyResponsePayload.getCode() == 200) {
            TDeviceShadow tDeviceShadow = this.f15644p.get();
            for (KeyValuePair keyValuePair : this.f15643o) {
                if (tDeviceShadow != null) {
                    tDeviceShadow.setPropertyValue(keyValuePair.getKey(), keyValuePair.getValueWrapper(), false, (IPublishResourceListener) null);
                }
            }
            LogCat.d(f15642n, "onLoad success");
            a(dVar, eVar);
            return;
        }
        LogCat.d(f15642n, "onLoad error response:" + eVar.toString());
        b(dVar, new ErrorInfo(300, "response error"));
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, ErrorInfo errorInfo) {
        b(dVar, errorInfo);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        super.a();
        DeviceBasicData deviceBasicData = this.j;
        if (deviceBasicData != null && this.k != null && this.f15589i != null) {
            SetPropertyRequestPayload setPropertyRequestPayload = new SetPropertyRequestPayload(deviceBasicData.getProductKey(), this.j.getDeviceName());
            HashMap map = new HashMap();
            List<KeyValuePair> list = this.f15643o;
            if (list != null && !list.isEmpty()) {
                for (KeyValuePair keyValuePair : this.f15643o) {
                    map.put(keyValuePair.getKey(), keyValuePair.getValueWrapper());
                }
                setPropertyRequestPayload.setParams(map);
                setPropertyRequestPayload.setMethod(this.k.getServiceMethod(TmpConstant.PROPERTY_IDENTIFIER_SET));
                m mVarD = m.d();
                ExtraData extraData = this.f15645q;
                m mVarB = mVarD.e(extraData == null ? "" : extraData.performanceId).a(this.j.getAddr()).a(this.j.getPort()).k(this.j.getProductKey()).l(this.j.getDeviceName()).m(setPropertyRequestPayload.getMethod()).c(CommonRequestBuilder.a(this.k.getProfile(), setPropertyRequestPayload.getMethod())).a(this.f15585e).a(true).b(setPropertyRequestPayload);
                ExtraData extraData2 = this.f15645q;
                this.f15589i.a(mVarB.a(extraData2 != null ? extraData2.option : null).n(this.j.isBleMeshDevice() ? this.j.iotId : "").o(this.j.isBleMeshDevice() ? "thing.attribute.set" : "").c(), this);
                LogCat.d(f15642n, "properties :" + this.f15643o + " mIsSecure:" + this.f15590l);
                return false;
            }
            b((Object) null, new ErrorInfo(300, "param is invalid"));
            return false;
        }
        ALog.e(f15642n, "mDeviceBasicData or mDeviceModel or mConnect null ：" + this.j + " mDeviceModel：" + this.k + " mConnect：" + this.f15589i);
        b((Object) null, new ErrorInfo(300, "param is invalid"));
        return false;
    }
}
