package com.jieli.jl_bt_ota.model.base;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class BaseError {
    private final int code;
    private final String message;
    private int opCode;
    private final int subCode;

    public BaseError(int i3, String str) {
        this(i3, i3, str);
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public int getOpCode() {
        return this.opCode;
    }

    public int getSubCode() {
        return this.subCode;
    }

    public BaseError setOpCode(int i3) {
        this.opCode = i3;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("BaseError{code=");
        sb2.append(this.code);
        sb2.append(", subCode=");
        sb2.append(this.subCode);
        sb2.append(", opCode=");
        sb2.append(this.opCode);
        sb2.append(", message='");
        return d1.p(this.message, "'}", sb2);
    }

    public BaseError(int i3, int i10, String str) {
        this.code = i3;
        this.subCode = i10;
        this.message = str;
    }
}
