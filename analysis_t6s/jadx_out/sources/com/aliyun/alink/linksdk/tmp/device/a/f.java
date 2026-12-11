package com.aliyun.alink.linksdk.tmp.device.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.aliyun.alink.linksdk.tmp.event.INotifyHandler;
import com.aliyun.alink.linksdk.tmp.utils.LogCat;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class f extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final String f15635a = "[Tmp]MessageHandler";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f15636b = 1;
    public static final int c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f15637d = 3;

    public f(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        INotifyHandler iNotifyHandler;
        int i3 = message.what;
        if (i3 == 1) {
            LogCat.d(f15635a, "handleMessage ONLOAD_MSG");
            com.aliyun.alink.linksdk.tmp.connect.f.c cVar = (com.aliyun.alink.linksdk.tmp.connect.f.c) message.obj;
            if (cVar != null) {
                com.aliyun.alink.linksdk.tmp.connect.f.b bVar = cVar.f15497d;
                if (bVar != null) {
                    bVar.a(cVar.f15496b, cVar.c);
                }
                com.aliyun.alink.linksdk.tmp.connect.c cVar2 = cVar.f15495a;
                if (cVar2 != null) {
                    cVar2.a(cVar.f15496b, cVar.c);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                LogCat.e(f15635a, "handleMessage other");
                super.handleMessage(message);
                return;
            }
            LogCat.d(f15635a, "handleMessage ONNOTIFY_MSG");
            com.aliyun.alink.linksdk.tmp.connect.f.d dVar = (com.aliyun.alink.linksdk.tmp.connect.f.d) message.obj;
            if (dVar == null || (iNotifyHandler = dVar.f15498a) == null) {
                return;
            }
            iNotifyHandler.onMessage(dVar.f15499b, dVar.c);
            return;
        }
        LogCat.d(f15635a, "handleMessage ONERROR_MSG");
        com.aliyun.alink.linksdk.tmp.connect.f.a aVar = (com.aliyun.alink.linksdk.tmp.connect.f.a) message.obj;
        if (aVar != null) {
            com.aliyun.alink.linksdk.tmp.connect.f.b bVar2 = aVar.f15494d;
            if (bVar2 != null) {
                bVar2.a(aVar.f15493b, aVar.c);
            }
            com.aliyun.alink.linksdk.tmp.connect.c cVar3 = aVar.f15492a;
            if (cVar3 != null) {
                cVar3.a(aVar.f15493b, aVar.c);
            }
        }
    }
}
