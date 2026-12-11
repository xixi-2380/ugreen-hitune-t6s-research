package com.aliyun.alink.linksdk.tmp.device;

import android.text.TextUtils;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.config.DefaultServerConfig;
import com.aliyun.alink.linksdk.tmp.config.DeviceConfig;
import com.aliyun.alink.linksdk.tmp.connect.b.a.m;
import com.aliyun.alink.linksdk.tmp.connect.b.a.n;
import com.aliyun.alink.linksdk.tmp.data.ut.ExtraData;
import com.aliyun.alink.linksdk.tmp.device.a.c;
import com.aliyun.alink.linksdk.tmp.device.a.d.f;
import com.aliyun.alink.linksdk.tmp.device.a.d.g;
import com.aliyun.alink.linksdk.tmp.device.a.d.i;
import com.aliyun.alink.linksdk.tmp.device.a.d.j;
import com.aliyun.alink.linksdk.tmp.device.deviceshadow.TDeviceShadow;
import com.aliyun.alink.linksdk.tmp.device.payload.KeyValuePair;
import com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper;
import com.aliyun.alink.linksdk.tmp.device.payload.cloud.EncryptGroupAuthInfo;
import com.aliyun.alink.linksdk.tmp.devicemodel.DeviceModel;
import com.aliyun.alink.linksdk.tmp.devicemodel.Event;
import com.aliyun.alink.linksdk.tmp.devicemodel.Property;
import com.aliyun.alink.linksdk.tmp.devicemodel.Service;
import com.aliyun.alink.linksdk.tmp.event.EventManager;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.listener.IDevRawDataListener;
import com.aliyun.alink.linksdk.tmp.listener.IDevStateChangeListener;
import com.aliyun.alink.linksdk.tmp.listener.IEventListener;
import com.aliyun.alink.linksdk.tmp.listener.IPublishResourceListener;
import com.aliyun.alink.linksdk.tmp.listener.ITRawDataRequestHandler;
import com.aliyun.alink.linksdk.tmp.listener.ITResRequestHandler;
import com.aliyun.alink.linksdk.tmp.resource.e;
import com.aliyun.alink.linksdk.tmp.resource.h;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.LogCat;
import com.aliyun.alink.linksdk.tmp.utils.TextHelper;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import com.google.gson.reflect.TypeToken;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final String f15517a = "[Tmp]DeviceImpl";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected com.aliyun.alink.linksdk.tmp.connect.b f15518b;
    protected DeviceBasicData c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected DeviceModel f15519d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected TDeviceShadow f15521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected DeviceConfig f15522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected m f15523h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected n f15524i;
    protected boolean j = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f15520e = true;

    public a(DeviceConfig deviceConfig, DeviceBasicData deviceBasicData) {
        this.f15522g = deviceConfig;
        this.c = deviceBasicData;
        this.f15521f = new TDeviceShadow(this, deviceBasicData, deviceConfig);
    }

    public void a(com.aliyun.alink.linksdk.tmp.connect.b bVar) {
        this.f15518b = bVar;
        TDeviceShadow tDeviceShadow = this.f15521f;
        if (tDeviceShadow != null) {
            tDeviceShadow.setConnect(bVar);
        }
    }

    public TmpEnum.ConnectType b() {
        com.aliyun.alink.linksdk.tmp.connect.b bVar = this.f15518b;
        return bVar != null ? bVar.a() : TmpEnum.ConnectType.CONNECT_TYPE_UNKNOWN;
    }

    public boolean c() {
        return this.j;
    }

    public DeviceModel d() {
        return this.f15519d;
    }

    public boolean e() {
        return this.f15520e;
    }

    public void f() {
        this.f15521f.unInit();
        Set<String> devSubedEventList = EventManager.getInstance().getDevSubedEventList(hashCode(), j());
        if (devSubedEventList == null || devSubedEventList.isEmpty()) {
            ALog.d(f15517a, "subedEventlist empty");
        } else {
            Iterator<String> it = devSubedEventList.iterator();
            while (it.hasNext()) {
                c(it.next());
            }
        }
        n nVar = this.f15524i;
        if (nVar != null) {
            nVar.a();
        }
        m mVar = this.f15523h;
        if (mVar != null) {
            mVar.a();
        }
        ALog.d(f15517a, "unInit mDeviceShadow:" + this.f15521f + " subedEventlist:" + devSubedEventList + " mUpdatePrefixHandler:" + this.f15524i + " mUpdateBlackListHandler:" + this.f15523h + " mConnect:" + this.f15518b);
    }

    public void g() {
        ALog.d(f15517a, "stopConnect mConnect:" + this.f15518b);
        com.aliyun.alink.linksdk.tmp.connect.b bVar = this.f15518b;
        if (bVar != null) {
            bVar.e();
            this.f15518b = null;
        }
    }

    public String h() {
        if (this.c == null) {
            return null;
        }
        return this.c.getProductKey() + this.c.getDeviceName();
    }

    public String i() {
        DeviceBasicData deviceBasicData = this.c;
        if (deviceBasicData != null) {
            return deviceBasicData.getModelType();
        }
        return null;
    }

    public String j() {
        DeviceBasicData deviceBasicData = this.c;
        if (deviceBasicData != null) {
            return deviceBasicData.getDevId();
        }
        return null;
    }

    public TmpEnum.DeviceState k() {
        com.aliyun.alink.linksdk.tmp.connect.b bVar = this.f15518b;
        if (bVar != null) {
            return bVar.d();
        }
        ALog.d(f15517a, "getDeviceState mConnect null return DISCONNECTED");
        return TmpEnum.DeviceState.DISCONNECTED;
    }

    public List<Property> l() {
        DeviceModel deviceModel = this.f15519d;
        if (deviceModel != null) {
            return deviceModel.getProperties();
        }
        return null;
    }

    public List<Service> m() {
        DeviceModel deviceModel = this.f15519d;
        if (deviceModel != null) {
            return deviceModel.getServices();
        }
        return null;
    }

    public List<Event> n() {
        DeviceModel deviceModel = this.f15519d;
        if (deviceModel != null) {
            return deviceModel.getEvents();
        }
        return null;
    }

    public Map<String, ValueWrapper> o() {
        ALog.d(f15517a, "getAllPropertyValues");
        return this.f15521f.getAllPropertyValues();
    }

    public boolean c(List<String> list, Object obj, IDevListener iDevListener) {
        return new c().b(new com.aliyun.alink.linksdk.tmp.device.a.e.a(this, iDevListener, this.c).a(list)).a();
    }

    public void d(String str) {
        d.y("updatePrefix prefix:", str, f15517a);
        a(1, str);
        DeviceConfig deviceConfig = this.f15522g;
        if (deviceConfig == null || !(deviceConfig instanceof DefaultServerConfig)) {
            return;
        }
        DefaultServerConfig defaultServerConfig = (DefaultServerConfig) deviceConfig;
        defaultServerConfig.setPrefix(str);
        TmpStorage.getInstance().saveServerEnptInfo(j(), str, defaultServerConfig.getSecret());
    }

    public void e(String str) {
        d.y("updateBlackList blackList:", str, f15517a);
        a(2, str);
        TmpStorage.getInstance().saveBlackList(j(), str);
    }

    public com.aliyun.alink.linksdk.tmp.connect.b a() {
        return this.f15518b;
    }

    public void b(boolean z10) {
        this.f15520e = z10;
    }

    public void a(boolean z10) {
        this.j = z10;
    }

    public boolean b(IDevStateChangeListener iDevStateChangeListener) {
        com.aliyun.alink.linksdk.tmp.connect.b bVar = this.f15518b;
        if (bVar != null) {
            return bVar.b(iDevStateChangeListener);
        }
        return false;
    }

    public void a(DeviceModel deviceModel) {
        this.f15519d = deviceModel;
        this.f15521f.setDeviceModel(deviceModel);
    }

    public boolean b(List<KeyValuePair> list, Object obj, IDevListener iDevListener) {
        ALog.d(f15517a, "setPropertyValue propertyPair:" + list + " tag:" + obj + " handler:" + iDevListener);
        return this.f15521f.setPropertyValue(list, obj, iDevListener);
    }

    public void c(String str) {
        EventManager.getInstance().removeSubscribedEvent(hashCode(), j(), str);
        EventManager.getInstance().removeEventListener(hashCode(), j(), str);
    }

    public void a(String str, String str2) {
        if (this.c != null) {
            if (!TextUtils.isEmpty(str)) {
                this.c.setProductKey(str);
            }
            if (!TextUtils.isEmpty(str2)) {
                this.c.setDeviceName(str2);
            }
        }
        this.f15521f.updateProDev(str, str2);
    }

    public boolean b(String str) {
        return EventManager.getInstance().isEventSubscribed(hashCode(), j(), str);
    }

    public String b(String str, boolean z10, ITResRequestHandler iTResRequestHandler) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (TmpConstant.PROPERTY_IDENTIFIER_SET.compareToIgnoreCase(str) == 0) {
            this.f15521f.setPropSetServiceHandler(iTResRequestHandler);
            return TextHelper.getTopicStr(this.f15519d, str);
        }
        if (TmpConstant.PROPERTY_IDENTIFIER_GET.compareToIgnoreCase(str) == 0) {
            this.f15521f.setPropGetServiceHandler(iTResRequestHandler);
            return TextHelper.getTopicStr(this.f15519d, str);
        }
        return e.a().a(this.f15518b, this.f15519d, str, z10, new h(iTResRequestHandler));
    }

    public boolean a(Object obj, IDevListener iDevListener) {
        ALog.d(f15517a, "init tag:" + obj + " handler:" + iDevListener);
        if (iDevListener != null && this.c != null) {
            this.f15521f.setDeviceModel(this.f15519d);
            c cVar = new c();
            if (DeviceConfig.DeviceType.CLIENT == this.f15522g.getDeviceType()) {
                return cVar.b(new g(this, this.c, this.f15522g, iDevListener).a(obj)).b(new com.aliyun.alink.linksdk.tmp.device.a.d.a(this, this.c, this.f15522g, iDevListener).a(obj)).b(new i(this.f15521f, iDevListener).a(obj)).a();
            }
            if (DeviceConfig.DeviceType.SERVER == this.f15522g.getDeviceType()) {
                this.f15523h = new m(this);
                this.f15524i = new n(this);
                return cVar.b(new com.aliyun.alink.linksdk.tmp.device.a.d.c(this.f15522g, iDevListener).a(obj)).b(new f(this, this.c, this.f15522g, iDevListener).a(obj)).b(new j(this.c, this.f15522g, iDevListener, this.f15523h, this.f15524i).a(obj)).b(new g(this, this.c, this.f15522g, iDevListener).a(obj)).b(new com.aliyun.alink.linksdk.tmp.device.a.d.h(this, this.c, this.f15522g, iDevListener)).b(new i(this.f15521f, iDevListener).a(obj)).a();
            }
            if (DeviceConfig.DeviceType.PROVISION == this.f15522g.getDeviceType()) {
                return cVar.b(new com.aliyun.alink.linksdk.tmp.device.a.d.d(this, this.c, this.f15522g, iDevListener).a(obj)).b(new com.aliyun.alink.linksdk.tmp.device.a.i.a(this, obj, this.c, this.f15522g, iDevListener)).a();
            }
            if (DeviceConfig.DeviceType.PROVISION_RECEIVER == this.f15522g.getDeviceType()) {
                return cVar.b(new com.aliyun.alink.linksdk.tmp.device.a.d.c(this.f15522g, iDevListener).a(obj)).b(new com.aliyun.alink.linksdk.tmp.device.a.d.e(this, this.c, this.f15522g, iDevListener).a(obj)).b(new com.aliyun.alink.linksdk.tmp.device.a.d.h(this, this.c, this.f15522g, iDevListener)).a();
            }
            return false;
        }
        LogCat.d(f15517a, "init error handler:" + iDevListener);
        return false;
    }

    public boolean b(String str, ITResRequestHandler iTResRequestHandler) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (TmpConstant.PROPERTY_IDENTIFIER_SET.compareToIgnoreCase(str) == 0) {
            this.f15521f.setPropSetServiceHandler(null);
            return true;
        }
        if (TmpConstant.PROPERTY_IDENTIFIER_GET.compareToIgnoreCase(str) == 0) {
            this.f15521f.setPropGetServiceHandler(null);
            return true;
        }
        return e.a().a(this.f15518b, this.f15519d, str);
    }

    public boolean b(String str, OutputParams outputParams, IPublishResourceListener iPublishResourceListener) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return e.a().b(this.f15518b, this.f15519d, str, outputParams, iPublishResourceListener);
    }

    public boolean b(byte[] bArr, final IDevRawDataListener iDevRawDataListener) {
        ALog.d(f15517a, "publishRawData handler:" + iDevRawDataListener + " data:" + iDevRawDataListener);
        return e.a().a(this.f15518b, "post", "/sys/" + this.c.getProductKey() + "/" + this.c.getDeviceName() + "/thing/model/up_raw", bArr, new IPublishResourceListener() { // from class: com.aliyun.alink.linksdk.tmp.device.a.3
            @Override // com.aliyun.alink.linksdk.tmp.listener.IPublishResourceListener
            public void onError(String str, AError aError) {
                IDevRawDataListener iDevRawDataListener2 = iDevRawDataListener;
                if (iDevRawDataListener2 != null) {
                    iDevRawDataListener2.onFail(null, aError == null ? null : new ErrorInfo(aError.getCode(), aError.getMsg()));
                }
            }

            @Override // com.aliyun.alink.linksdk.tmp.listener.IPublishResourceListener
            public void onSuccess(String str, Object obj) {
                IDevRawDataListener iDevRawDataListener2 = iDevRawDataListener;
                if (iDevRawDataListener2 != null) {
                    iDevRawDataListener2.onSuccess(null, obj);
                }
            }
        });
    }

    public boolean a(IDevStateChangeListener iDevStateChangeListener) {
        com.aliyun.alink.linksdk.tmp.connect.b bVar = this.f15518b;
        if (bVar != null) {
            return bVar.a(iDevStateChangeListener);
        }
        return false;
    }

    public boolean a(List<String> list, Object obj, IDevListener iDevListener) {
        ALog.d(f15517a, "getPropertyValue idList:" + list + " tag:" + obj + " handler:" + iDevListener);
        return this.f15521f.getPropertyValue(list, obj, iDevListener);
    }

    public ValueWrapper a(String str) {
        d.y("getPropertyValue propId:", str, f15517a);
        return this.f15521f.getPropertyValue(str);
    }

    public boolean a(ExtraData extraData, List<KeyValuePair> list, Object obj, IDevListener iDevListener) {
        ALog.d(f15517a, "setPropertyValue extraData:" + extraData + " propertyPair:" + list + " tag:" + obj + " handler:" + iDevListener);
        return this.f15521f.setPropertyValue(extraData, list, obj, iDevListener);
    }

    public boolean a(String str, ValueWrapper valueWrapper, boolean z10, IPublishResourceListener iPublishResourceListener) {
        return this.f15521f.setPropertyValue(str, valueWrapper, z10, iPublishResourceListener);
    }

    public boolean a(Map<String, ValueWrapper> map, boolean z10, IPublishResourceListener iPublishResourceListener) {
        return this.f15521f.setPropertyValue(map, z10, iPublishResourceListener);
    }

    public boolean a(String str, List<KeyValuePair> list, ExtraData extraData, Object obj, IDevListener iDevListener) {
        ALog.d(f15517a, "invokeService serviceId:" + str + " args:" + list + " tag:" + obj + " handler:" + iDevListener);
        return new c().b(new com.aliyun.alink.linksdk.tmp.device.a.h.a(this, this.c, iDevListener).a(this.f15519d).a(str).a(obj).a(extraData).a(e()).a(list)).a();
    }

    public boolean a(final String str, Object obj, final IEventListener iEventListener) {
        ALog.d(f15517a, "subscribeEvent eventId:" + str + " tag:" + obj + " handler:" + iEventListener);
        if (EventManager.getInstance().isOtherDeviceSubscribed(j(), str)) {
            a(str, j(), iEventListener);
            if (iEventListener != null) {
                iEventListener.onSuccess(obj, null);
            }
            return true;
        }
        if ("post".equalsIgnoreCase(str)) {
            this.f15521f.subPropertyPostEvent(new IDevListener() { // from class: com.aliyun.alink.linksdk.tmp.device.a.1
                @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
                public void onFail(Object obj2, ErrorInfo errorInfo) {
                    IEventListener iEventListener2 = iEventListener;
                    if (iEventListener2 != null) {
                        iEventListener2.onFail(obj2, null);
                    }
                }

                @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
                public void onSuccess(Object obj2, OutputParams outputParams) {
                    a aVar = a.this;
                    aVar.a(str, aVar.j(), iEventListener);
                    IEventListener iEventListener2 = iEventListener;
                    if (iEventListener2 != null) {
                        iEventListener2.onSuccess(obj2, null);
                    }
                }
            });
            return true;
        }
        return new c().b(new com.aliyun.alink.linksdk.tmp.device.a.b.c(this, this.c, this.f15519d, iEventListener, obj).a(EventManager.getInstance()).a(str)).a();
    }

    public boolean a(Object obj, IEventListener iEventListener) {
        Object obj2;
        IEventListener iEventListener2;
        ALog.d(f15517a, "subAllEvent  tag:" + obj + " handler:" + iEventListener + " mDeviceModel:" + this.f15519d);
        DeviceModel deviceModel = this.f15519d;
        if (deviceModel != null && deviceModel.getEvents() != null && this.f15519d.getEvents().size() <= 1) {
            return a("post", obj, iEventListener);
        }
        c cVar = new c();
        DeviceModel deviceModel2 = this.f15519d;
        if (deviceModel2 != null) {
            for (Event event : deviceModel2.getEvents()) {
                if ("post".equalsIgnoreCase(event.getIdentifier())) {
                    a("post", obj, iEventListener);
                    obj2 = obj;
                    iEventListener2 = iEventListener;
                } else if (EventManager.getInstance().isOtherDeviceSubscribed(j(), event.getIdentifier())) {
                    a(event.getIdentifier(), j(), iEventListener);
                } else {
                    obj2 = obj;
                    iEventListener2 = iEventListener;
                    cVar.b(new com.aliyun.alink.linksdk.tmp.device.a.b.c(this, this.c, this.f15519d, iEventListener2, obj2).a(EventManager.getInstance()).a(event.getIdentifier()));
                }
                iEventListener = iEventListener2;
                obj = obj2;
            }
        }
        Object obj3 = obj;
        IEventListener iEventListener3 = iEventListener;
        boolean zA = cVar.a();
        if (!zA && iEventListener3 != null) {
            iEventListener3.onFail(obj3, null);
        }
        return zA;
    }

    public boolean a(String str, Object obj, IDevListener iDevListener) {
        ALog.d(f15517a, "unsubscribeEvent eventId:" + str + " tag:" + obj + " handler:" + iDevListener);
        c(str);
        if (!"post".equalsIgnoreCase(str)) {
            return new c().b(new com.aliyun.alink.linksdk.tmp.device.a.b.a(this, this.c, iDevListener).a(obj).a(e()).a(this.f15519d).a(str)).a();
        }
        if (iDevListener == null) {
            return true;
        }
        iDevListener.onSuccess(obj, null);
        return true;
    }

    public boolean a(String str, TmpEnum.GroupRoleType groupRoleType, Object obj, Object obj2, IDevListener iDevListener) {
        ALog.d(f15517a, "addGroupAuthInfo groupId:" + str + " roleType:" + groupRoleType + " authInfo:" + obj + " tag:" + obj2 + " handler:" + iDevListener);
        if (groupRoleType == null || obj == null) {
            return false;
        }
        return new c().b(new com.aliyun.alink.linksdk.tmp.device.a.e.b(this, this.c, iDevListener).a(obj2).b(str).a(groupRoleType.getValue(), (EncryptGroupAuthInfo) GsonUtils.fromJson(obj.toString(), new TypeToken<EncryptGroupAuthInfo>() { // from class: com.aliyun.alink.linksdk.tmp.device.a.2
        }.getType())).a(TmpConstant.GROUP_OP_ADD)).a();
    }

    public boolean a(String str, TmpEnum.GroupRoleType groupRoleType, Object obj, IDevListener iDevListener) {
        ALog.d(f15517a, "delGroupAUthInfo groupId:" + str + " roleType:" + groupRoleType + " tag:" + obj + " handler:" + iDevListener);
        if (groupRoleType == null) {
            groupRoleType = TmpEnum.GroupRoleType.UNKNOWN;
        }
        return new c().b(new com.aliyun.alink.linksdk.tmp.device.a.e.b(this, this.c, iDevListener).a(obj).b(str).a(groupRoleType.getValue(), (EncryptGroupAuthInfo) null).a(TmpConstant.GROUP_OP_DEL)).a();
    }

    public boolean a(String str, String str2, Object obj, IDevListener iDevListener) {
        return new c().b(new com.aliyun.alink.linksdk.tmp.device.a.e.c(this, iDevListener, this.c).a(str).b(str2)).a();
    }

    public boolean a(Object obj, Object obj2, IDevListener iDevListener) {
        com.aliyun.alink.linksdk.tmp.device.a.i.b bVar = new com.aliyun.alink.linksdk.tmp.device.a.i.b(obj2, this.c, this, iDevListener);
        bVar.b(obj);
        return new c().b(bVar).a();
    }

    public void a(String str, String str2, IEventListener iEventListener) {
        EventManager.getInstance().addSubscribedEvent(hashCode(), j(), str);
        EventManager.getInstance().addEventListener(hashCode(), str2, str, iEventListener);
    }

    public String a(String str, boolean z10, ITResRequestHandler iTResRequestHandler) {
        return a((String) null, str, z10, iTResRequestHandler);
    }

    public String a(String str, String str2, boolean z10, ITResRequestHandler iTResRequestHandler) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (TmpConstant.PROPERTY_IDENTIFIER_SET.compareToIgnoreCase(str2) == 0) {
            this.f15521f.setPropSetServiceHandler(iTResRequestHandler);
            return TextHelper.getTopicStr(this.f15519d, str2);
        }
        if (TmpConstant.PROPERTY_IDENTIFIER_GET.compareToIgnoreCase(str2) == 0) {
            this.f15521f.setPropGetServiceHandler(iTResRequestHandler);
            return TextHelper.getTopicStr(this.f15519d, str2);
        }
        return e.a().b(this.f15518b, str, this.f15519d, str2, z10, new h(iTResRequestHandler));
    }

    public boolean a(String str, ITResRequestHandler iTResRequestHandler) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (TmpConstant.PROPERTY_IDENTIFIER_SET.compareToIgnoreCase(str) == 0) {
            this.f15521f.setPropSetServiceHandler(null);
            return true;
        }
        if (TmpConstant.PROPERTY_IDENTIFIER_GET.compareToIgnoreCase(str) == 0) {
            this.f15521f.setPropGetServiceHandler(null);
            return true;
        }
        return e.a().b(this.f15518b, this.f15519d, str);
    }

    public boolean a(String str, OutputParams outputParams, IPublishResourceListener iPublishResourceListener) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if ("post".compareToIgnoreCase(str) == 0) {
            Map.Entry<String, ValueWrapper> next = outputParams.entrySet().iterator().next();
            this.f15521f.triggerPostEvent(next.getKey(), next.getValue(), iPublishResourceListener);
            return true;
        }
        return e.a().a(this.f15518b, this.f15519d, str, outputParams, iPublishResourceListener);
    }

    public boolean a(int i3, Object obj) {
        ALog.d(f15517a, "setConnectOption mConnect:" + this.f15518b + " optionType:" + i3 + " value:" + obj);
        com.aliyun.alink.linksdk.tmp.connect.b bVar = this.f15518b;
        if (bVar != null) {
            return bVar.a(bVar.a(TmpEnum.ConnectType.CONNECT_TYPE_COAP), i3, obj);
        }
        return false;
    }

    public boolean a(byte[] bArr, IDevRawDataListener iDevRawDataListener) {
        return new c().b(new com.aliyun.alink.linksdk.tmp.device.a.g.a(this, this.c, iDevRawDataListener).a(bArr)).a();
    }

    public boolean a(boolean z10, ITRawDataRequestHandler iTRawDataRequestHandler) {
        return e.a().a(this.f15518b, TextHelper.formatDownRawId(this.c.getProductKey(), this.c.getDeviceName()), TextHelper.formatDownRawTopic(this.c.getProductKey(), this.c.getDeviceName()), z10, new com.aliyun.alink.linksdk.tmp.resource.c(iTRawDataRequestHandler));
    }
}
