package com.aliyun.alink.dm.j;

import android.text.TextUtils;
import com.aliyun.alink.dm.api.BaseInfo;
import com.aliyun.alink.dm.api.DMErrorCode;
import com.aliyun.alink.dm.api.IDeviceLabel;
import com.aliyun.alink.dm.model.RequestModel;
import com.aliyun.alink.linksdk.cmp.connect.channel.MqttPublishRequest;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.AError;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements IDeviceLabel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BaseInfo f14864a;

    public a(BaseInfo baseInfo) {
        this.f14864a = baseInfo;
    }

    @Override // com.aliyun.alink.dm.api.IDeviceLabel
    public void labelDelete(RequestModel requestModel, IConnectSendListener iConnectSendListener) {
        if (requestModel == null || requestModel.params == 0 || TextUtils.isEmpty(requestModel.f14889id)) {
            if (iConnectSendListener != null) {
                AError aError = new AError();
                aError.setCode(DMErrorCode.ERROR_GATEWAY_LABEL_PARAMS_INVALID);
                aError.setMsg("labelDeleteParamsError");
                iConnectSendListener.onFailure(null, aError);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(requestModel.method)) {
            requestModel.method = "thing.deviceinfo.delete";
        }
        if (TextUtils.isEmpty(requestModel.version)) {
            requestModel.version = "1.0";
        }
        String strReplace = com.aliyun.alink.dm.d.a.f14836d.replace(TmpConstant.URI_PRODUCT_PRODUCT_REPLACE, this.f14864a.productKey).replace(TmpConstant.URI_PRODUCT_DEVICE_REPLACE, this.f14864a.deviceName);
        MqttPublishRequest mqttPublishRequest = new MqttPublishRequest();
        mqttPublishRequest.topic = strReplace;
        mqttPublishRequest.payloadObj = requestModel.toString();
        mqttPublishRequest.isRPC = true;
        com.aliyun.alink.dm.c.a.a().a(mqttPublishRequest, iConnectSendListener);
    }

    @Override // com.aliyun.alink.dm.api.IDeviceLabel
    public void labelUpdate(RequestModel requestModel, IConnectSendListener iConnectSendListener) {
        if (requestModel == null || requestModel.params == 0 || TextUtils.isEmpty(requestModel.f14889id)) {
            if (iConnectSendListener != null) {
                AError aError = new AError();
                aError.setCode(DMErrorCode.ERROR_GATEWAY_LABEL_PARAMS_INVALID);
                aError.setMsg("labelUpdateParamsError");
                iConnectSendListener.onFailure(null, aError);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(requestModel.method)) {
            requestModel.method = "thing.deviceinfo.update";
        }
        if (TextUtils.isEmpty(requestModel.version)) {
            requestModel.version = "1.0";
        }
        String strReplace = com.aliyun.alink.dm.d.a.c.replace(TmpConstant.URI_PRODUCT_PRODUCT_REPLACE, this.f14864a.productKey).replace(TmpConstant.URI_PRODUCT_DEVICE_REPLACE, this.f14864a.deviceName);
        MqttPublishRequest mqttPublishRequest = new MqttPublishRequest();
        mqttPublishRequest.topic = strReplace;
        mqttPublishRequest.payloadObj = requestModel.toString();
        mqttPublishRequest.isRPC = true;
        com.aliyun.alink.dm.c.a.a().a(mqttPublishRequest, iConnectSendListener);
    }
}
