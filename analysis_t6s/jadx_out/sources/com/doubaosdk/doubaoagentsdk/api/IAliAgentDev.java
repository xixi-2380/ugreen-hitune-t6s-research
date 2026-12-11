package com.doubaosdk.doubaoagentsdk.api;

import com.doubaosdk.doubaoagentsdk.callback.ID2Callback;
import com.doubaosdk.doubaoagentsdk.callback.IRegisterCallback;
import com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback;
import com.doubaosdk.doubaoagentsdk.callback.ISend2LpCallback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IAliAgentDev extends IAliAgent {
    void testId2DataSend(String str, long j, ID2Callback iD2Callback);

    void testRegister(String str, String str2, String str3, IRegisterCallback iRegisterCallback);

    void testRegister(String str, String str2, String str3, String str4, String str5, IRegisterCallback iRegisterCallback);

    void testSendData2Bt(String str, String str2, ISend2BtCallback iSend2BtCallback);

    void testSendData2Bt(byte[] bArr, ISend2BtCallback iSend2BtCallback);

    void testSendTransCodeToLp(String str, String str2, ISend2LpCallback iSend2LpCallback);
}
