package com.startburst.sdk.common.okhttp.callback;

import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class StringCallback extends Callback<String> {
    @Override // com.startburst.sdk.common.okhttp.callback.Callback
    public String parseNetworkResponse(Response response, int i3) {
        return response.body().string();
    }
}
