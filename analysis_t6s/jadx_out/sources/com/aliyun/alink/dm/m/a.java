package com.aliyun.alink.dm.m;

import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.alink.dm.api.DeviceInfo;
import com.aliyun.alink.dm.api.ITask;
import com.aliyun.alink.dm.model.RequestModel;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.cmp.connect.channel.MqttPublishRequest;
import com.aliyun.alink.linksdk.cmp.connect.channel.MqttSubscribeRequest;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSubscribeListener;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import com.aliyun.alink.linksdk.tools.log.IDGenerater;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements ITask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Boolean f14884a = Boolean.TRUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IConnectNotifyListener f14885b;

    private String a() {
        DeviceInfo deviceInfoD = com.aliyun.alink.dm.f.a.a().d();
        StringBuilder sb2 = new StringBuilder("/sys/");
        sb2.append(deviceInfoD.productKey);
        sb2.append("/");
        return d1.p(deviceInfoD.deviceName, "/thing/job/notify", sb2);
    }

    private String b() {
        DeviceInfo deviceInfoD = com.aliyun.alink.dm.f.a.a().d();
        StringBuilder sb2 = new StringBuilder("/sys/");
        sb2.append(deviceInfoD.productKey);
        sb2.append("/");
        return d1.p(deviceInfoD.deviceName, "/thing/job/get_reply", sb2);
    }

    private String c() {
        DeviceInfo deviceInfoD = com.aliyun.alink.dm.f.a.a().d();
        StringBuilder sb2 = new StringBuilder("/sys/");
        sb2.append(deviceInfoD.productKey);
        sb2.append("/");
        return d1.p(deviceInfoD.deviceName, "/thing/job/update_reply", sb2);
    }

    private String d() {
        DeviceInfo deviceInfoD = com.aliyun.alink.dm.f.a.a().d();
        StringBuilder sb2 = new StringBuilder("/sys/");
        sb2.append(deviceInfoD.productKey);
        sb2.append("/");
        return d1.p(deviceInfoD.deviceName, "/thing/job/get", sb2);
    }

    private String e() {
        DeviceInfo deviceInfoD = com.aliyun.alink.dm.f.a.a().d();
        StringBuilder sb2 = new StringBuilder("/sys/");
        sb2.append(deviceInfoD.productKey);
        sb2.append("/");
        return d1.p(deviceInfoD.deviceName, "/thing/job/update", sb2);
    }

    @Override // com.aliyun.alink.dm.api.ITask
    public Boolean TaskBootsUp() {
        a(a());
        a(b());
        a(c());
        return Boolean.TRUE;
    }

    @Override // com.aliyun.alink.dm.api.ITask
    public void TaskGetDetail(String str, IConnectSendListener iConnectSendListener) {
        a(str, iConnectSendListener);
    }

    @Override // com.aliyun.alink.dm.api.ITask
    public void TaskGetList(IConnectSendListener iConnectSendListener) {
        a("$list", iConnectSendListener);
    }

    @Override // com.aliyun.alink.dm.api.ITask
    public void TaskGetNext(IConnectSendListener iConnectSendListener) {
        a("$next", iConnectSendListener);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.alibaba.fastjson.JSONObject] */
    @Override // com.aliyun.alink.dm.api.ITask
    public void TaskUpdateProgress(ITask.TaskDesc taskDesc) {
        RequestModel requestModel = new RequestModel();
        ?? jSONObject = new JSONObject();
        if (taskDesc.getTaskId() == null) {
            return;
        }
        try {
            jSONObject.put("taskId", taskDesc.getTaskId());
            if (taskDesc.getStatus() != null) {
                jSONObject.put("status", taskDesc.getStatus());
            }
            if (taskDesc.getProgress() != null) {
                jSONObject.put(ReactProgressBarViewManager.PROP_PROGRESS, taskDesc.getProgress());
            }
            if (taskDesc.getStatusDetail() != null) {
                jSONObject.put("statusDetails", taskDesc.getStatusDetail().toJSONString());
            }
        } catch (Exception unused) {
            ALog.e("ContentValues", "form task update package failed");
        }
        requestModel.params = jSONObject;
        requestModel.f14889id = String.valueOf(IDGenerater.generateId());
        requestModel.version = "1.0";
        if (TextUtils.isEmpty(requestModel.method)) {
            requestModel.method = "thing.config.get";
        }
        String strE = e();
        MqttPublishRequest mqttPublishRequest = new MqttPublishRequest();
        mqttPublishRequest.topic = strE;
        mqttPublishRequest.payloadObj = requestModel.toString();
        mqttPublishRequest.isRPC = false;
        com.aliyun.alink.dm.c.a.a().a(mqttPublishRequest, new IConnectSendListener() { // from class: com.aliyun.alink.dm.m.a.1
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onFailure(ARequest aRequest, AError aError) {
                ALog.d("ContentValues", "onFailure() called with: aRequest = [" + aRequest + "]");
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
            public void onResponse(ARequest aRequest, AResponse aResponse) {
                ALog.d("ContentValues", "onResponse() called with: aRequest = [" + aRequest + "]");
            }
        });
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, com.alibaba.fastjson.JSONObject] */
    private void a(String str, IConnectSendListener iConnectSendListener) {
        RequestModel requestModel = new RequestModel();
        ?? jSONObject = new JSONObject();
        try {
            jSONObject.put("taskId", str);
        } catch (Exception unused) {
            ALog.e("ContentValues", "failed to form json object for task get");
        }
        d.y("task get ", str, "ContentValues");
        requestModel.params = jSONObject;
        requestModel.f14889id = String.valueOf(IDGenerater.generateId());
        requestModel.version = "1.0";
        if (TextUtils.isEmpty(requestModel.method)) {
            requestModel.method = "thing.config.get";
        }
        String strD = d();
        MqttPublishRequest mqttPublishRequest = new MqttPublishRequest();
        mqttPublishRequest.topic = strD;
        mqttPublishRequest.payloadObj = requestModel.toString();
        ALog.d("ContentValues", "task get payload " + mqttPublishRequest.payloadObj);
        mqttPublishRequest.isRPC = false;
        com.aliyun.alink.dm.c.a.a().a(mqttPublishRequest, iConnectSendListener);
    }

    public boolean a(final String str) {
        if (this.f14885b != null) {
            ALog.w("ContentValues", "has subscribed.");
            return false;
        }
        MqttSubscribeRequest mqttSubscribeRequest = new MqttSubscribeRequest();
        mqttSubscribeRequest.topic = str;
        mqttSubscribeRequest.isSubscribe = true;
        ConnectSDK.getInstance().subscribe(ConnectSDK.getInstance().getPersistentConnectId(), mqttSubscribeRequest, new IConnectSubscribeListener() { // from class: com.aliyun.alink.dm.m.a.2
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onFailure(AError aError) {
                ALog.w("ContentValues", "subscribe onFailure topic:" + str + ", error=" + com.aliyun.alink.dm.c.a.a().b(aError));
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onSuccess() {
                if (a.this.f14884a.booleanValue()) {
                    d.C(new StringBuilder("subscribe success topic:"), str, "ContentValues");
                }
            }
        });
        return true;
    }
}
