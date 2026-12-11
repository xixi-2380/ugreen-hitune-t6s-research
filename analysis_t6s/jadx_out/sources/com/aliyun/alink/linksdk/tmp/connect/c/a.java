package com.aliyun.alink.linksdk.tmp.connect.c;

import com.aliyun.alink.linksdk.alcs.lpbs.api.PluginHelper;
import com.aliyun.alink.linksdk.alcs.lpbs.data.group.PalGroupReqMessage;
import com.aliyun.alink.linksdk.tmp.connect.c;
import com.aliyun.alink.linksdk.tmp.connect.d;
import com.aliyun.alink.linksdk.tmp.data.auth.AccessInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements b {
    private static final String c = "[Tmp]GroupConnect";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected AccessInfo f15480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f15481b;

    public a(String str, AccessInfo accessInfo) {
        this.f15480a = accessInfo;
        this.f15481b = str;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c.b
    public boolean a(d dVar, c cVar) {
        return PluginHelper.asyncGroupSendRequest((PalGroupReqMessage) dVar.c(), new com.aliyun.alink.linksdk.tmp.connect.b.b.c(cVar, dVar));
    }
}
