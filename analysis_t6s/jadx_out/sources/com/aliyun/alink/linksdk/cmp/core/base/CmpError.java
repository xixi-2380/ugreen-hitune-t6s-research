package com.aliyun.alink.linksdk.cmp.core.base;

import androidx.media3.common.d;
import com.aliyun.alink.dm.api.DMErrorCode;
import com.aliyun.alink.linksdk.tools.AError;
import com.baidu.platform.comapi.UIMsg;
import com.jieli.jl_rcsp.BuildConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class CmpError extends AError {
    public CmpError() {
        setSubDomain("cmpError");
    }

    public static CmpError ALCS_INIT_ERROR() {
        return d.c(520, "alcs client init error");
    }

    public static CmpError ALCS_INIT_MULTIPORT_FAIL() {
        return d.c(518, "init alcs multiport fail");
    }

    public static CmpError ALCS_REQUEST_CLIENT_AUTH_FAIL() {
        return d.c(UIMsg.MsgDefine.MSG_MSG_CENTER, "Alcs request client auth info fail");
    }

    public static CmpError ALCS_REQUEST_SERVER_AUTH_FAIL() {
        return d.c(526, "Alcs request server auth info fail");
    }

    public static CmpError ALCS_SEND_FAIL() {
        return d.c(522, "Alcs send fail");
    }

    public static CmpError ALCS_SUBSCRIBE_FAIL() {
        return d.c(UIMsg.MsgDefine.MSG_COMMON_ENGINE, "Alcs subscribe fail");
    }

    public static CmpError ALCS_UNSUBSCRIBE_FAIL() {
        return d.c(524, "Alcs un subscribe fail");
    }

    public static CmpError APIGW_SEND_FAIL() {
        return d.c(513, "api gateway send fail");
    }

    public static CmpError CONNECT_AUTH_INFO_ERROR() {
        return d.c(519, "auth result data error");
    }

    public static CmpError CONNECT_FAIL_DISCONNECT() {
        return d.c(521, "current connect is not connected");
    }

    public static CmpError HUB_API_SEND_FAIL() {
        return d.c(DMErrorCode.ERROR_API_CLIENT_SEND_FAIL, "hub api client send fail");
    }

    public static CmpError MQTT_CONNECT_FAIL() {
        return d.c(BuildConfig.VERSION_CODE, "mqtt connect fail");
    }

    public static CmpError PARAMS_ERROR() {
        return d.c(510, "params error");
    }

    public static CmpError PUBLISH_RESOURCE_ERROR() {
        return d.c(530, "publish resource error");
    }

    public static CmpError REGISTER_CONNECT_ERROR_EXIST() {
        return d.c(514, "connect is exist");
    }

    public static CmpError REGISTER_CONNECT_IS_REGISTERING() {
        return d.c(DMErrorCode.ERROR_CMP_REGISTER_CONNECT_IS_REGISTERING, "singleton connect is Registering");
    }

    public static CmpError REGISTER_MQTT_CONNECT_ERROR_APIGW_NOT_REG() {
        return d.c(515, "Please register api gateway firstly");
    }

    public static CmpError REGISTER_MQTT_CONNECT_ERROR_AUTH_FAIL() {
        return d.c(516, "get mobile triple values error");
    }

    public static CmpError SEND_ERROR_CONNECT_NOT_FOUND() {
        return d.c(517, "connect not found , please register firstly");
    }

    public static CmpError UNKNOW() {
        return d.c(511, "unsupport");
    }

    public static CmpError UNSUPPORT() {
        return d.c(512, "unsupport");
    }

    public String toString() {
        return "CmpError:[code = " + getCode() + ",msg = " + getMsg() + "]";
    }

    public static CmpError ALCS_SEND_FAIL(int i3) {
        return d.c(i3, "Alcs send fail");
    }
}
