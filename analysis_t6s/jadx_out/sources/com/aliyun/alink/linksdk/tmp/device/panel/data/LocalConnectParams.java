package com.aliyun.alink.linksdk.tmp.device.panel.data;

import android.support.annotation.NonNull;
import com.aliyun.alink.linksdk.alcs.lpbs.api.AlcsPalConst;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LocalConnectParams {
    public int mConnectKeepType = AlcsPalConst.CONNECT_KEEP_TYPE_DYNAMIC;

    @NonNull
    public String toString() {
        return "mConnectKeepType:" + this.mConnectKeepType;
    }
}
