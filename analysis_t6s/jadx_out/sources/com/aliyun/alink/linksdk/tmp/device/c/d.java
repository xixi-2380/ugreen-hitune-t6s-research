package com.aliyun.alink.linksdk.tmp.device.c;

import com.aliyun.alink.linksdk.tmp.listener.IProvisionResponser;
import com.aliyun.alink.linksdk.tmp.listener.ITResResponseCallback;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d implements IProvisionResponser {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f15681g = "[Tmp]ProvisionResponser";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ITResResponseCallback f15682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f15683b;
    protected AtomicInteger c = new AtomicInteger(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f15684d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected ErrorInfo f15685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Object f15686f;

    public d(ITResResponseCallback iTResResponseCallback, int i3) {
        this.f15682a = iTResResponseCallback;
        this.f15683b = i3;
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.IProvisionResponser
    public void onComplete(String str, ErrorInfo errorInfo, Object obj) {
        boolean z10;
        int iIncrementAndGet = this.c.incrementAndGet();
        StringBuilder sbS = D0.c.s("onComplete identifer :", str, " Ret:");
        sbS.append(this.f15684d);
        sbS.append(" finishedCount:");
        sbS.append(iIncrementAndGet);
        sbS.append(" mListenerCount:");
        sbS.append(this.f15683b);
        sbS.append(" errorInfo:");
        sbS.append(errorInfo);
        sbS.append(" data:");
        sbS.append(obj);
        ALog.d(f15681g, sbS.toString());
        if (errorInfo == null || errorInfo.getErrorCode() == 200) {
            z10 = true;
        } else {
            this.f15685e = errorInfo;
            this.f15686f = obj;
            z10 = false;
        }
        boolean z11 = z10 | this.f15684d;
        this.f15684d = z11;
        if (iIncrementAndGet >= this.f15683b) {
            if (z11) {
                this.f15686f = obj;
            }
            this.f15682a.onComplete(str, this.f15685e, this.f15686f);
        }
    }
}
