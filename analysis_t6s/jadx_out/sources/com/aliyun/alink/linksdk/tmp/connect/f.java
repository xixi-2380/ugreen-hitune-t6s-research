package com.aliyun.alink.linksdk.tmp.connect;

import android.os.Looper;
import android.os.Message;
import com.aliyun.alink.linksdk.tmp.event.INotifyHandler;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.LogCat;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class f implements com.aliyun.alink.linksdk.tmp.connect.c, INotifyHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final String f15487a = "[Tmp]TmpSyncRequestHandler";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static com.aliyun.alink.linksdk.tmp.device.a.f f15488e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected com.aliyun.alink.linksdk.tmp.connect.c f15489b;
    protected INotifyHandler c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected com.aliyun.alink.linksdk.tmp.connect.d f15490d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected b f15491f;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.aliyun.alink.linksdk.tmp.connect.c f15492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.aliyun.alink.linksdk.tmp.connect.d f15493b;
        public ErrorInfo c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b f15494d;

        public a(com.aliyun.alink.linksdk.tmp.connect.c cVar, b bVar, com.aliyun.alink.linksdk.tmp.connect.d dVar, ErrorInfo errorInfo) {
            this.f15492a = cVar;
            this.f15493b = dVar;
            this.c = errorInfo;
            this.f15494d = bVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static abstract class b implements com.aliyun.alink.linksdk.tmp.connect.c {
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.aliyun.alink.linksdk.tmp.connect.c f15495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.aliyun.alink.linksdk.tmp.connect.d f15496b;
        public e c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b f15497d;

        public c(com.aliyun.alink.linksdk.tmp.connect.c cVar, b bVar, com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
            this.f15495a = cVar;
            this.f15496b = dVar;
            this.c = eVar;
            this.f15497d = bVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public INotifyHandler f15498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.aliyun.alink.linksdk.tmp.connect.d f15499b;
        public e c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b f15500d;

        public d(INotifyHandler iNotifyHandler, b bVar, com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
            this.f15498a = iNotifyHandler;
            this.f15499b = dVar;
            this.c = eVar;
            this.f15500d = bVar;
        }
    }

    public f(com.aliyun.alink.linksdk.tmp.connect.c cVar, b bVar, com.aliyun.alink.linksdk.tmp.connect.d dVar) {
        this.f15489b = cVar;
        this.f15490d = dVar;
        this.f15491f = bVar;
        if (b()) {
            LogCat.d(f15487a, "TmpSyncRequestHandler multhead callback");
        } else {
            a();
        }
    }

    public static synchronized void a() {
        if (f15488e == null) {
            f15488e = new com.aliyun.alink.linksdk.tmp.device.a.f(Looper.getMainLooper());
        }
    }

    public boolean b() {
        com.aliyun.alink.linksdk.tmp.connect.d dVar = this.f15490d;
        return dVar != null && dVar.a();
    }

    @Override // com.aliyun.alink.linksdk.tmp.event.INotifyHandler
    public void onMessage(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        ALog.d(f15487a, "onMessage ");
        if (this.c == null) {
            LogCat.e(f15487a, "onMessage handler empty");
            return;
        }
        if (b()) {
            LogCat.d(f15487a, "onMessage mulcallback");
            this.c.onMessage(this.f15490d, eVar);
            return;
        }
        LogCat.d(f15487a, "onMessage mainthreadcallback");
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        messageObtain.obj = new d(this.c, this.f15491f, this.f15490d, eVar);
        f15488e.sendMessage(messageObtain);
    }

    public f a(com.aliyun.alink.linksdk.tmp.connect.d dVar) {
        this.f15490d = dVar;
        if (b()) {
            LogCat.d(f15487a, "TmpSyncRequestHandler multhead callback");
            return this;
        }
        a();
        return this;
    }

    public f(com.aliyun.alink.linksdk.tmp.connect.c cVar, com.aliyun.alink.linksdk.tmp.connect.d dVar) {
        this(cVar, null, dVar);
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        ALog.d(f15487a, "onLoad response :" + eVar);
        if (this.f15489b == null) {
            ALog.e(f15487a, "onLoad handler empty");
            return;
        }
        if (b()) {
            ALog.d(f15487a, "onLoad mulcallback");
            this.f15489b.a(this.f15490d, eVar);
            return;
        }
        ALog.d(f15487a, "onLoad mainthreadcallback");
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = new c(this.f15489b, this.f15491f, this.f15490d, eVar);
        f15488e.sendMessage(messageObtain);
    }

    public f(INotifyHandler iNotifyHandler, com.aliyun.alink.linksdk.tmp.connect.d dVar) {
        this.c = iNotifyHandler;
        this.f15490d = dVar;
        if (b()) {
            LogCat.d(f15487a, "TmpSyncRequestHandler multhead callback");
        } else {
            a();
        }
    }

    public f(INotifyHandler iNotifyHandler) {
        this(iNotifyHandler, (com.aliyun.alink.linksdk.tmp.connect.d) null);
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, ErrorInfo errorInfo) {
        if (this.f15489b == null) {
            LogCat.e(f15487a, "onError handler empty");
            return;
        }
        if (b()) {
            LogCat.d(f15487a, "onError mulcallback");
            this.f15489b.a(this.f15490d, errorInfo);
            return;
        }
        LogCat.d(f15487a, "onError mainthreadcallback");
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = new a(this.f15489b, this.f15491f, this.f15490d, errorInfo);
        f15488e.sendMessage(messageObtain);
    }
}
