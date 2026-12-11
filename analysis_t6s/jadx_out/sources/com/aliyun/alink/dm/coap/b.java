package com.aliyun.alink.dm.coap;

import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPContext;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPResponse;
import com.aliyun.alink.linksdk.alcs.coap.IAlcsCoAPResHandler;
import com.aliyun.alink.linksdk.alcs.coap.resources.AlcsCoAPResource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private static b c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f14826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.aliyun.alink.dm.coap.a.b f14827b = null;

    private b() {
        this.f14826a = null;
        this.f14826a = new a();
        b();
    }

    public static b a() {
        if (c == null) {
            synchronized (b.class) {
                try {
                    if (c == null) {
                        c = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public void b() {
        com.aliyun.alink.dm.k.a.a("CoAPClient", "initCoapService");
        if (this.f14826a.a() != AlcsCoAPServiceStatus.IDLE) {
            if (this.f14826a.a() == AlcsCoAPServiceStatus.INITED) {
                this.f14826a.b();
                return;
            } else {
                if (this.f14826a.a() == AlcsCoAPServiceStatus.STOPPED) {
                    this.f14826a.b();
                    return;
                }
                return;
            }
        }
        AlcsCoAPContext alcsCoAPContext = new AlcsCoAPContext();
        com.aliyun.alink.dm.coap.a.b bVar = this.f14827b;
        if (bVar == null) {
            this.f14827b = new com.aliyun.alink.dm.coap.a.b();
        } else {
            bVar.b();
        }
        AlcsCoAPResource alcsCoAPResource = new AlcsCoAPResource("TokenService", true);
        alcsCoAPResource.setPath("/sys/device/info/get");
        alcsCoAPResource.setPermission(3);
        alcsCoAPResource.setHandler(this.f14827b);
        alcsCoAPContext.setPort(5683);
        this.f14826a.a(alcsCoAPContext, alcsCoAPResource);
        this.f14826a.b();
    }

    public void a(IAlcsCoAPResHandler iAlcsCoAPResHandler) {
        this.f14827b.a(iAlcsCoAPResHandler);
        b();
    }

    public boolean a(AlcsCoAPResponse alcsCoAPResponse) {
        String str;
        if (alcsCoAPResponse == null) {
            str = "";
        } else {
            str = ",response=[token=" + alcsCoAPResponse.getTokenString() + ",payload=" + alcsCoAPResponse.getPayloadString() + "]";
        }
        com.aliyun.alink.dm.k.a.b("CoAPClient", "sendResponse " + str);
        b();
        return this.f14826a.a(alcsCoAPResponse);
    }

    public void b(IAlcsCoAPResHandler iAlcsCoAPResHandler) {
        this.f14827b.b(iAlcsCoAPResHandler);
    }
}
