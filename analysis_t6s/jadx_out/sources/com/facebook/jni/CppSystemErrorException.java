package com.facebook.jni;

import com.facebook.jni.annotations.DoNotStrip;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@DoNotStrip
public class CppSystemErrorException extends CppException {
    int errorCode;

    @DoNotStrip
    public CppSystemErrorException(String str, int i3) {
        super(str);
        this.errorCode = i3;
    }

    public int getErrorCode() {
        return this.errorCode;
    }
}
