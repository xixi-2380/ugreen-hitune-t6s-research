package com.aliyun.alink.linksdk.tmp.device.payload;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class CommonResponsePayload<T> {
    protected int code;
    protected T data;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    protected String f15696id;
    protected String msg;

    public int getCode() {
        return this.code;
    }

    public T getData() {
        return this.data;
    }

    public String getId() {
        return this.f15696id;
    }

    public String getMsg() {
        return this.msg;
    }

    public boolean payloadSuccess() {
        int i3 = this.code;
        return i3 >= 200 && i3 < 300;
    }

    public void setCode(int i3) {
        this.code = i3;
    }

    public void setData(T t3) {
        this.data = t3;
    }

    public void setId(String str) {
        this.f15696id = str;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
