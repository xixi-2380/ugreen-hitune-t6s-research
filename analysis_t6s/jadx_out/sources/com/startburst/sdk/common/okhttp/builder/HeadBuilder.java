package com.startburst.sdk.common.okhttp.builder;

import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.startburst.sdk.common.okhttp.request.OtherRequest;
import com.startburst.sdk.common.okhttp.request.RequestCall;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class HeadBuilder extends GetBuilder {
    @Override // com.startburst.sdk.common.okhttp.builder.GetBuilder, com.startburst.sdk.common.okhttp.builder.OkHttpRequestBuilder
    public RequestCall build() {
        return new OtherRequest(null, null, OkHttpUtils.METHOD.HEAD, this.url, this.tag, this.params, this.headers, this.f26039id).build();
    }
}
