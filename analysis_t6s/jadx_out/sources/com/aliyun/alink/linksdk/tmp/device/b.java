package com.aliyun.alink.linksdk.tmp.device;

import com.aliyun.alink.linksdk.tmp.config.GroupConfig;
import com.aliyun.alink.linksdk.tmp.data.ut.ExtraData;
import com.aliyun.alink.linksdk.tmp.device.a.c;
import com.aliyun.alink.linksdk.tmp.device.payload.KeyValuePair;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15663a = "[Tmp]GroupImpl";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GroupConfig f15664b;
    private com.aliyun.alink.linksdk.tmp.connect.c.b c;

    public b(GroupConfig groupConfig) {
        this.f15664b = groupConfig;
    }

    public GroupConfig a() {
        return this.f15664b;
    }

    public com.aliyun.alink.linksdk.tmp.connect.c.b b() {
        return this.c;
    }

    public void a(GroupConfig groupConfig) {
        this.f15664b = this.f15664b;
    }

    public void a(com.aliyun.alink.linksdk.tmp.connect.c.b bVar) {
        this.c = bVar;
    }

    public boolean a(String str, List<KeyValuePair> list, ExtraData extraData, IDevListener iDevListener) {
        ALog.d(f15663a, "invokeService serviceId:" + str + " args:" + list + " handler:" + iDevListener);
        com.aliyun.alink.linksdk.tmp.device.a.c.a aVar = new com.aliyun.alink.linksdk.tmp.device.a.c.a(this, iDevListener);
        return new c().b(aVar).b(new com.aliyun.alink.linksdk.tmp.device.a.c.b(this, iDevListener)).b(new com.aliyun.alink.linksdk.tmp.device.a.c.c(this, iDevListener).a(str).a(list).a(extraData)).a();
    }

    public boolean a(IDevListener iDevListener) {
        ALog.d(f15663a, "GetLocalGroupInfo handler:" + iDevListener);
        return new c().b(new com.aliyun.alink.linksdk.tmp.device.a.c.b(this, iDevListener)).a();
    }
}
