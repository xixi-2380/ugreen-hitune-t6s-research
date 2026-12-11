package com.jieli.jl_bt_ota.interfaces.rcsp;

import com.jieli.jl_bt_ota.interfaces.IActionCallback;
import com.jieli.jl_bt_ota.model.FileOffset;
import com.jieli.jl_bt_ota.model.response.TargetInfoResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface IRcspOTA {
    void changeCommunicationWay(int i3, int i10, IActionCallback<Integer> iActionCallback);

    void enterUpdateMode(IActionCallback<Integer> iActionCallback);

    void exitUpdateMode(IActionCallback<Integer> iActionCallback);

    void getDeviceInfo(IActionCallback<TargetInfoResponse> iActionCallback);

    void getMD5(IActionCallback<String> iActionCallback);

    void inquiryDeviceCanOTA(byte[] bArr, IActionCallback<Integer> iActionCallback);

    void queryUpdateResult(IActionCallback<Integer> iActionCallback);

    void readUpgradeFileFlag(IActionCallback<FileOffset> iActionCallback);

    void rebootDevice(IActionCallback<Boolean> iActionCallback);

    void stopADVInfo(IActionCallback<Boolean> iActionCallback);
}
