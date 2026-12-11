package com.aliyun.alink.linksdk.cmp.connect.apigw;

import com.aliyun.alink.linksdk.cmp.core.base.AConnectConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ApiGatewayConnectConfig extends AConnectConfig {
    public String appkey;
    public String host = "api.link.aliyun.com";
    public String securityGuardAuthcode;

    @Override // com.aliyun.alink.linksdk.cmp.core.base.AConnectConfig
    public boolean checkVaild() {
        return true;
    }
}
