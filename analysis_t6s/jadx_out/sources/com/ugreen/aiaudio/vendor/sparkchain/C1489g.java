package com.ugreen.aiaudio.vendor.sparkchain;

import android.util.Log;
import com.iflytek.sparkchain.core.LLMCallbacks;
import com.iflytek.sparkchain.core.LLMError;
import com.iflytek.sparkchain.core.LLMEvent;
import com.iflytek.sparkchain.core.LLMResult;
import com.ugreen.aiaudio.contract.G0;
import com.ugreen.aiaudio.contract.H0;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.ugreen.aiaudio.vendor.sparkchain.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1489g implements LLMCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f27415b;
    public final /* synthetic */ q c;

    public C1489g(int i3, AtomicBoolean atomicBoolean, q qVar) {
        this.f27414a = i3;
        this.f27415b = atomicBoolean;
        this.c = qVar;
    }

    @Override // com.iflytek.sparkchain.core.LLMCallbacks
    public final void onLLMError(LLMError error, Object usrContext) {
        kotlin.jvm.internal.h.g(error, "error");
        kotlin.jvm.internal.h.g(usrContext, "usrContext");
        boolean zK = kotlin.reflect.full.a.K(this.f27414a, usrContext);
        AtomicBoolean atomicBoolean = this.f27415b;
        boolean z10 = atomicBoolean.get();
        int errCode = error.getErrCode();
        String errMsg = error.getErrMsg();
        boolean z11 = errMsg == null || kotlin.text.q.N0(errMsg);
        StringBuilder sbQ = androidx.media3.common.d.q("summary_error active=", ",tagMatched=", ",vendorCode=", z10, zK);
        sbQ.append(errCode);
        sbQ.append(",messagePresent=");
        sbQ.append(!z11);
        Log.w("SparkChainVendor", sbQ.toString());
        if (zK && atomicBoolean.compareAndSet(true, false)) {
            int errCode2 = error.getErrCode();
            String errMsg2 = error.getErrMsg();
            if (errMsg2 == null) {
                errMsg2 = "";
            }
            z zVar = new z(errCode2, errMsg2);
            F f10 = (F) this.c.f27434a;
            if (f10.d()) {
                kotlinx.coroutines.D.A(f10.f27390e, null, null, new SparkChainSummarySession$result$1$onError$1(f10, zVar, null), 3);
            }
        }
    }

    @Override // com.iflytek.sparkchain.core.LLMCallbacks
    public final void onLLMEvent(LLMEvent event, Object usrContext) {
        kotlin.jvm.internal.h.g(event, "event");
        kotlin.jvm.internal.h.g(usrContext, "usrContext");
        boolean z10 = this.f27415b.get();
        boolean zK = kotlin.reflect.full.a.K(this.f27414a, usrContext);
        int eventID = event.getEventID();
        String eventMsg = event.getEventMsg();
        boolean z11 = eventMsg == null || kotlin.text.q.N0(eventMsg);
        StringBuilder sbQ = androidx.media3.common.d.q("summary_event active=", ",tagMatched=", ",eventId=", z10, zK);
        sbQ.append(eventID);
        sbQ.append(",messagePresent=");
        sbQ.append(!z11);
        Log.i("SparkChainVendor", sbQ.toString());
    }

    @Override // com.iflytek.sparkchain.core.LLMCallbacks
    public final void onLLMResult(LLMResult result, Object usrContext) {
        kotlin.jvm.internal.h.g(result, "result");
        kotlin.jvm.internal.h.g(usrContext, "usrContext");
        boolean zK = kotlin.reflect.full.a.K(this.f27414a, usrContext);
        AtomicBoolean atomicBoolean = this.f27415b;
        boolean z10 = atomicBoolean.get();
        int status = result.getStatus();
        String content = result.getContent();
        if (content == null) {
            content = "";
        }
        int length = content.length();
        StringBuilder sbQ = androidx.media3.common.d.q("summary_callback active=", ",tagMatched=", ",status=", z10, zK);
        sbQ.append(status);
        sbQ.append(",contentLength=");
        sbQ.append(length);
        Log.i("SparkChainVendor", sbQ.toString());
        if (atomicBoolean.get() && zK) {
            boolean z11 = result.getStatus() == 2;
            String content2 = result.getContent();
            String str = content2 != null ? content2 : "";
            F f10 = (F) this.c.f27434a;
            boolean zD = f10.d();
            com.ugreen.aiaudio.core.u uVar = f10.f27389d;
            if (zD) {
                uVar.i(new H0(24, str, null, z11));
                if (z11) {
                    uVar.i(new G0(str));
                    kotlinx.coroutines.D.A(f10.f27390e, null, null, new SparkChainSummarySession$result$1$onResult$1(f10, null), 3);
                }
            }
            if (z11) {
                atomicBoolean.set(false);
            }
        }
    }
}
