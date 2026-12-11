package com.baidu.mapsdkplatform.comjni.base.location;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class JNILocation {
    public native boolean CoordinateEncryptEx(int i3, float f10, float f11, Bundle bundle, String str);

    public native int Create();

    public native int QueryInterface(int i3);

    public native int Release(int i3);
}
