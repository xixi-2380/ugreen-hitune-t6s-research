package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AiHandle {
    private int code;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22538i;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private int f22539id;

    public AiHandle(int i3, int i10, int i11) {
        this.code = i3;
        this.f22539id = i10;
        this.f22538i = i11;
    }

    public int getCode() {
        return this.code;
    }

    public int getI() {
        return this.f22538i;
    }

    public int getId() {
        return this.f22539id;
    }

    public boolean isFail() {
        return !isSuccess();
    }

    public boolean isSuccess() {
        return this.code == 0;
    }
}
