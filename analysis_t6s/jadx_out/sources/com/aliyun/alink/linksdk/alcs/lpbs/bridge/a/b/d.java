package com.aliyun.alink.linksdk.alcs.lpbs.bridge.a.b;

import com.aliyun.alink.linksdk.alcs.api.ICAConnectListener;
import com.aliyun.alink.linksdk.alcs.api.ICAMsgListener;
import com.aliyun.alink.linksdk.alcs.data.ica.ICAAuthServerParams;
import com.aliyun.alink.linksdk.alcs.data.ica.ICADiscoveryDeviceInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f15234a = "ServerAuthInfo";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f15235b = "core.service.setup";
    public static final String c = "1.0";

    void a();

    void a(ICADiscoveryDeviceInfo iCADiscoveryDeviceInfo, ICAConnectListener iCAConnectListener);

    boolean a(ICAAuthServerParams iCAAuthServerParams, ICAMsgListener iCAMsgListener);
}
