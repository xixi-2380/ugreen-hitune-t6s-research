package com.aliyun.alink.linksdk.tmp.device.a.b;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.connect.d;
import com.aliyun.alink.linksdk.tmp.connect.e;
import com.aliyun.alink.linksdk.tmp.devicemodel.DeviceModel;
import com.aliyun.alink.linksdk.tmp.event.INotifyHandler;
import com.aliyun.alink.linksdk.tmp.listener.IEventListener;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c extends b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected static final String f15566q = "SubscribEventTask";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected IEventListener f15567r;

    public c(com.aliyun.alink.linksdk.tmp.device.a aVar, DeviceBasicData deviceBasicData, DeviceModel deviceModel, IEventListener iEventListener, Object obj) {
        super(aVar, deviceBasicData, iEventListener);
        a(deviceModel);
        a(obj);
        this.f15567r = iEventListener;
        a(deviceBasicData);
        a(aVar);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.b.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c a(INotifyHandler iNotifyHandler) {
        this.f15563o = iNotifyHandler;
        return this;
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.b.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c a(String str) {
        this.f15564p = str;
        return this;
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(d dVar, e eVar) {
        b();
        super.a(dVar, eVar);
    }

    public boolean b() {
        com.aliyun.alink.linksdk.tmp.device.a aVar = this.f15588h;
        if (aVar != null && !TextUtils.isEmpty(this.f15564p) && this.f15567r != null) {
            aVar.a(this.f15564p, aVar.j(), this.f15567r);
            return true;
        }
        ALog.e(f15566q, "addEventList deviceImpl empty or mEventName empty deviceImpl:" + aVar + " mEventName:" + this.f15564p + " mEventListener:" + this.f15567r);
        return false;
    }
}
