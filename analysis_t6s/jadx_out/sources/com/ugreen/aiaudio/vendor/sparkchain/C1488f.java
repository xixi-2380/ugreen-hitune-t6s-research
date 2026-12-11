package com.ugreen.aiaudio.vendor.sparkchain;

import com.iflytek.sparkchain.core.rtasr.RTASR;
import com.iflytek.sparkchain.core.rtasr.RTASRCallbacks;
import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.B0;
import com.ugreen.aiaudio.contract.C1474v0;
import com.ugreen.aiaudio.contract.M;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.ugreen.aiaudio.vendor.sparkchain.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1488f implements RTASRCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f27412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f27413b;

    public C1488f(AtomicBoolean atomicBoolean, q qVar) {
        this.f27412a = atomicBoolean;
        this.f27413b = qVar;
    }

    @Override // com.iflytek.sparkchain.core.rtasr.RTASRCallbacks
    public final void onError(RTASR.RtAsrError error, Object usrTag) {
        kotlin.jvm.internal.h.g(error, "error");
        kotlin.jvm.internal.h.g(usrTag, "usrTag");
        if (this.f27412a.get()) {
            int code = error.getCode();
            String errMsg = error.getErrMsg();
            if (errMsg == null) {
                errMsg = "";
            }
            z zVar = new z(code, errMsg);
            y yVar = (y) this.f27413b.f27434a;
            if (yVar.d()) {
                kotlinx.coroutines.D.A(yVar.f27454g, null, null, new SparkChainRecordingSession$createAsrListener$1$onError$1(yVar, zVar, null), 3);
            }
        }
    }

    @Override // com.iflytek.sparkchain.core.rtasr.RTASRCallbacks
    public final void onResult(RTASR.RtAsrResult result, Object usrTag) {
        kotlin.jvm.internal.h.g(result, "result");
        kotlin.jvm.internal.h.g(usrTag, "usrTag");
        if (this.f27412a.get()) {
            int status = result.getStatus();
            String data = result.getData();
            String str = data == null ? "" : data;
            RTASR.RtTransResult transResult = result.getTransResult();
            int status2 = transResult != null ? transResult.getStatus() : 0;
            RTASR.RtTransResult transResult2 = result.getTransResult();
            String dst = transResult2 != null ? transResult2.getDst() : null;
            if (dst == null) {
                dst = "";
            }
            String sid = result.getSid();
            if (sid == null) {
                sid = "";
            }
            int i3 = status2;
            n nVar = new n(status, i3, str, dst, sid);
            y yVar = (y) this.f27413b.f27434a;
            boolean zD = yVar.d();
            com.ugreen.aiaudio.core.u uVar = yVar.f27453f;
            B0 b10 = yVar.f27452e;
            C4.u uVar2 = yVar.f27460o;
            if (zD) {
                if (str.length() > 0) {
                    E e10 = yVar.f27451d;
                    AiDiagnosticLevel aiDiagnosticLevel = AiDiagnosticLevel.INFO;
                    boolean z10 = sid.length() > 0;
                    e10.e(aiDiagnosticLevel, "stage=sdk_asr,status=" + status + ",hasSid=" + z10 + "," + M.f27010a.c(str), "recording", uVar.f27164a, null);
                }
                if (status != 0) {
                    if (status == 1) {
                        uVar2.getClass();
                        for (I i10 : kotlin.reflect.full.a.H(new I(uVar2.c, (String) uVar2.k(str).getSecond()))) {
                            if (yVar.d()) {
                                uVar.i(new C1474v0(i10.f27398a, i10.f27399b, sid, false));
                            }
                        }
                        return;
                    }
                    if (status != 2) {
                        if (status != 3) {
                            return;
                        }
                        kotlinx.coroutines.D.A(yVar.f27454g, null, null, new SparkChainRecordingSession$createAsrListener$1$onResult$3(yVar, null), 3);
                        return;
                    } else {
                        for (I i11 : uVar2.j(str)) {
                            if (yVar.d()) {
                                uVar.i(new C1474v0(i11.f27398a, i11.f27399b, sid, false));
                            }
                        }
                        return;
                    }
                }
                int i12 = b10.f26965a;
                Set set = t.f27439a;
                if (i12 == 2 || i12 == 4) {
                    Object obj = o.f27433a;
                    String strC = o.c(b10.f26967d);
                    String strC2 = o.c(b10.f26968e);
                    if (strC == null || strC2 == null) {
                        yVar.l(new SparkChainRecordingSession$handleRealtimeTranslation$1(yVar, null));
                        return;
                    }
                    boolean z11 = (strC.equals("cn") || strC2.equals("cn")) ? false : true;
                    if (kotlin.text.q.N0(dst)) {
                        return;
                    }
                    if (z11) {
                        yVar.l(new SparkChainRecordingSession$handleRealtimeTranslation$2(yVar, nVar, i3 == 2, null));
                    } else {
                        yVar.k(i3, dst, sid, true);
                    }
                }
            }
        }
    }
}
