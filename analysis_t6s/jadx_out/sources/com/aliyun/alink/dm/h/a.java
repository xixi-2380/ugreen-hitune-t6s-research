package com.aliyun.alink.dm.h;

import com.aliyun.alink.linksdk.cmp.core.base.CmpError;
import com.aliyun.alink.linksdk.tools.AError;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static AError a(AError aError) {
        if (aError == null) {
            return aError;
        }
        AError aErrorB = b(aError);
        if (aErrorB.getCode() == CmpError.MQTT_CONNECT_FAIL().getCode()) {
            aErrorB.setCode(-33);
            return aErrorB;
        }
        if (aErrorB.getCode() == CmpError.MQTT_CONNECT_FAIL().getCode()) {
            aErrorB.setCode(-33);
            return aErrorB;
        }
        if (aErrorB.getCode() == CmpError.MQTT_CONNECT_FAIL().getCode()) {
            aErrorB.setCode(-33);
        }
        return aErrorB;
    }

    public static AError b(AError aError) {
        if (aError == null) {
            return aError;
        }
        AError aError2 = new AError();
        aError2.setCode(aError.getCode());
        aError2.setSubCode(aError.getSubCode());
        aError2.setDomain(aError.getDomain());
        aError2.setSubDomain(aError.getSubDomain());
        aError2.setMsg(aError.getMsg());
        aError2.setSubMsg(aError.getSubMsg());
        aError2.setOriginResponseObject(aError.getOriginResponseObject());
        return aError2;
    }
}
