package com.aliyun.alink.linksdk.alcs.lpbs.api;

import android.content.Context;
import com.aliyun.alink.linksdk.alcs.lpbs.component.auth.IAuthProvider;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.ICloudChannelFactory;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IDevInfoTrans;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IJsProvider;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.ILpbsCloudProxy;
import com.aliyun.alink.linksdk.alcs.lpbs.component.jsengine.IJSEngine;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalInitData;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PluginMgrConfig {
    public IAuthProvider authProvider;
    public ICloudChannelFactory cloudChannelFactory;
    public Context context;
    public IDevInfoTrans devInfoTrans;
    public PalInitData initData;
    public IJSEngine jsEngine;
    public IJsProvider jsProvider;
    public ILpbsCloudProxy lpbsCloudProxy;
}
