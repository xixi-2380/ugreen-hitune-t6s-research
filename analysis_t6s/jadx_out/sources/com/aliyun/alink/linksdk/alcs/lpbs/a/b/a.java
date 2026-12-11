package com.aliyun.alink.linksdk.alcs.lpbs.a.b;

import com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalConnect;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15157a = "[AlcsLPBS]ConnectMgr";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, IPalConnect> f15158b = new ConcurrentHashMap();

    public Map<String, IPalConnect> a() {
        return this.f15158b;
    }

    public IPalConnect b(String str) {
        ALog.d(f15157a, "getConnect id: mConnectList:" + this.f15158b);
        return this.f15158b.get(str);
    }

    public void a(String str, IPalConnect iPalConnect) {
        this.f15158b.put(str, iPalConnect);
    }

    public void a(String str) {
        this.f15158b.remove(str);
    }
}
