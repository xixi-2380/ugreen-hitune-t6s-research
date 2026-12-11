package com.aliyun.alink.linksdk.alcs.lpbs.component.auth;

import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IAuthProvider {
    public static final String AUTH_PATH_PRODUCT_IDTOKEY = "productIdToProductKey";

    void queryAuthInfo(PalDeviceInfo palDeviceInfo, String str, Object obj, IAuthProviderListener iAuthProviderListener);
}
