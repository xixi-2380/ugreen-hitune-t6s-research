package com.baidu.vi;

import android.net.NetworkInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class VNetworkInfo {
    public int state;
    public int type;
    public String typename;

    public VNetworkInfo(NetworkInfo networkInfo) {
        this.typename = networkInfo.getTypeName();
        this.type = networkInfo.getType();
        int i3 = i.f19194a[networkInfo.getState().ordinal()];
        if (i3 == 1) {
            this.state = 2;
        } else if (i3 != 2) {
            this.state = 0;
        } else {
            this.state = 1;
        }
    }
}
