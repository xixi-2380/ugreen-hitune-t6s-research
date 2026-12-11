package com.baidu.platform.comapi.longlink;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class BNLongLink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static BNLongLinkInitCallBack f18622a;

    public static void initLongLink() {
        BNLongLinkInitCallBack bNLongLinkInitCallBack = f18622a;
        if (bNLongLinkInitCallBack != null) {
            bNLongLinkInitCallBack.onLongLinkInit();
        }
    }

    public static void registerLongLinkInitCallBack(BNLongLinkInitCallBack bNLongLinkInitCallBack) {
        f18622a = bNLongLinkInitCallBack;
    }

    public static void unRegisterLongLinkInitCallBack(BNLongLinkInitCallBack bNLongLinkInitCallBack) {
        f18622a = bNLongLinkInitCallBack;
    }
}
