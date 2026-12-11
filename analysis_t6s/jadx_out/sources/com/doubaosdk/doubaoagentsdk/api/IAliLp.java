package com.doubaosdk.doubaoagentsdk.api;

import com.doubaosdk.doubaoagentsdk.callback.IAuthInfoUpdateCallback;
import com.doubaosdk.doubaoagentsdk.callback.IConnectCallback;
import com.doubaosdk.doubaoagentsdk.callback.IID2DispatchCallback;
import com.doubaosdk.doubaoagentsdk.callback.IRegisterCallback;
import com.doubaosdk.doubaoagentsdk.callback.ITransCodeDispatchCallback;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IAliLp {
    void addId2DispatchCallback(IID2DispatchCallback iID2DispatchCallback);

    void addLpConnectStateCallback(IConnectCallback iConnectCallback);

    void addTransDispatchCallback(ITransCodeDispatchCallback iTransCodeDispatchCallback);

    void disconnect();

    void doConnect(String str, String str2, String str3);

    void doRegister(String str, String str2, String str3, String str4, String str5, IRegisterCallback iRegisterCallback);

    String getBusinessSign();

    boolean isIotConnected();

    void onSignUpdated(String str);

    void removeLpConnectStateCallback(IConnectCallback iConnectCallback);

    void updateToken(IAuthInfoUpdateCallback iAuthInfoUpdateCallback);

    void uploadFile(File file);
}
