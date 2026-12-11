package com.aliyun.linksdk.alcs;

import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPResponse;
import com.aliyun.alink.linksdk.alcs.coap.resources.AlcsCoAPResource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IAlcsServer {
    void addSvrAccessKey(String str, String str2);

    boolean publishResoucre(String str, Object obj);

    boolean registerAllResource(boolean z10, AlcsCoAPResource alcsCoAPResource);

    void removeSvrKey(String str);

    boolean sendResponse(boolean z10, AlcsCoAPResponse alcsCoAPResponse);

    void setServerMessageDeliver(IServerMessageDeliver iServerMessageDeliver);

    void startServer();

    void stopServer();

    void unRegisterResource(String str);

    void updateBlackList(String str);

    void updateSvrPrefix(String str);
}
