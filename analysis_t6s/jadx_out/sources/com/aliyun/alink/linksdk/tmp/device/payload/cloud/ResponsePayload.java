package com.aliyun.alink.linksdk.tmp.device.payload.cloud;

import com.aliyun.alink.linksdk.cmp.core.base.AResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ResponsePayload extends AResponse {
    public int code;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public int f15698id;

    public ResponsePayload(int i3, int i10) {
        this.f15698id = i3;
        this.code = i10;
    }
}
