package com.startburst.sdk.core.auth.callback;

import com.startburst.sdk.core.auth.model.GetTokenResponseBean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface TokenReceivedCallback {
    void onTokenReceived(GetTokenResponseBean getTokenResponseBean);

    void onTokenReceivedFailed(int i3, String str);
}
