package com.startburst.sdk.common.okhttp.callback;

import okhttp3.Call;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Callback<T> {
    public static Callback CALLBACK_DEFAULT = new Callback() { // from class: com.startburst.sdk.common.okhttp.callback.Callback.1
        @Override // com.startburst.sdk.common.okhttp.callback.Callback
        public Object parseNetworkResponse(Response response, int i3) {
            return null;
        }

        @Override // com.startburst.sdk.common.okhttp.callback.Callback
        public void onResponse(Object obj, int i3) {
        }

        @Override // com.startburst.sdk.common.okhttp.callback.Callback
        public void onError(Call call, Exception exc, int i3) {
        }
    };

    public abstract void onError(Call call, Exception exc, int i3);

    public abstract void onResponse(T t3, int i3);

    public abstract T parseNetworkResponse(Response response, int i3);

    public boolean validateReponse(Response response, int i3) {
        return response.getIsSuccessful();
    }

    public void onAfter(int i3) {
    }

    public void onBefore(Request request, int i3) {
    }

    public void inProgress(float f10, long j, int i3) {
    }
}
