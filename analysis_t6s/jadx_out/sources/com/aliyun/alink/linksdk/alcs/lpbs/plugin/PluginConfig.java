package com.aliyun.alink.linksdk.alcs.lpbs.plugin;

import android.content.Context;
import com.aliyun.alink.linksdk.alcs.lpbs.component.auth.IAuthProvider;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.ILpbsCloudProxy;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalInitData;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PluginConfig {
    public IAuthProvider authProvider;
    public Context context;
    public PalInitData initData;
    public ILpbsCloudProxy lpbsCloudProxy;

    public String toString() {
        return "PluginConfig{context=" + this.context + ", initData=" + this.initData + ", lpbsCloudProxy=" + this.lpbsCloudProxy + ", authProvider=" + this.authProvider + '}';
    }
}
