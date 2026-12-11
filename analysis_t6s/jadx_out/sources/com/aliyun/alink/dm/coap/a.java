package com.aliyun.alink.dm.coap;

import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAP;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPContext;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPResponse;
import com.aliyun.alink.linksdk.alcs.coap.resources.AlcsCoAPResource;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AlcsCoAP f14822b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f14821a = -1;
    private AlcsCoAPServiceStatus c = AlcsCoAPServiceStatus.IDLE;

    public a() {
        this.f14822b = null;
        this.f14822b = new AlcsCoAP();
        this.f14822b.setLogLevel((ALog.getLevel() & 65535) + 2);
    }

    public AlcsCoAPServiceStatus a() {
        return this.c;
    }

    public void b() {
        try {
            this.f14822b.alcsStart(this.f14821a);
            this.c = AlcsCoAPServiceStatus.STARTED;
        } catch (Exception e10) {
            com.aliyun.alink.dm.k.a.c("AlcsCoAPService", "startCoAPService alcsStart exception." + e10);
        }
    }

    public void a(AlcsCoAPContext alcsCoAPContext, AlcsCoAPResource alcsCoAPResource) {
        try {
            this.f14821a = this.f14822b.createCoAPContext(alcsCoAPContext, alcsCoAPResource);
            this.c = AlcsCoAPServiceStatus.INITED;
            com.aliyun.alink.dm.k.a.a("AlcsCoAPService", "initCoAPService contexId=" + this.f14821a);
        } catch (Exception e10) {
            com.aliyun.alink.dm.k.a.c("AlcsCoAPService", "initCoAPService createCoAPContext exception." + e10);
        }
    }

    public boolean a(AlcsCoAPResponse alcsCoAPResponse) {
        try {
            return this.f14822b.sendResponse(this.f14821a, alcsCoAPResponse);
        } catch (Exception e10) {
            com.aliyun.alink.dm.k.a.c("AlcsCoAPService", "sendResponse sendAlcsResponse exception." + e10);
            return false;
        }
    }
}
