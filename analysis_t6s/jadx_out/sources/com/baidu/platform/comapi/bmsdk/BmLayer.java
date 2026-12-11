package com.baidu.platform.comapi.bmsdk;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class BmLayer extends BmObject {
    private boolean c;

    public BmLayer() {
        super(1, nativeCreate());
        this.c = true;
    }

    private static native long nativeCreate();

    public boolean a(int i3, int i10, int i11) {
        return false;
    }
}
