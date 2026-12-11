package com.ugreen.aiaudio.vendor.sparkchain;

import com.iflytek.sparkchain.core.its.ITS;
import com.iflytek.sparkchain.core.its.ITSCallbacks;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlinx.coroutines.C2122k;

/* JADX INFO: renamed from: com.ugreen.aiaudio.vendor.sparkchain.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1491i implements ITSCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f27418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f27419b;

    public C1491i(AtomicBoolean atomicBoolean, q qVar) {
        this.f27418a = atomicBoolean;
        this.f27419b = qVar;
    }

    @Override // com.iflytek.sparkchain.core.its.ITSCallbacks
    public final void onError(ITS.ITSError error, Object usrTag) {
        kotlin.jvm.internal.h.g(error, "error");
        kotlin.jvm.internal.h.g(usrTag, "usrTag");
        if (this.f27418a.compareAndSet(true, false)) {
            int code = error.getCode();
            String errMsg = error.getErrMsg();
            if (errMsg == null) {
                errMsg = "";
            }
            z zVar = new z(code, errMsg);
            C2122k c2122k = (C2122k) this.f27419b.f27434a;
            if (c2122k.w()) {
                c2122k.resumeWith(Result.m708constructorimpl(p195p6.a.F(zVar, "SparkChain translation failed")));
            }
        }
    }

    @Override // com.iflytek.sparkchain.core.its.ITSCallbacks
    public final void onResult(ITS.ITSResult result, Object usrTag) {
        kotlin.jvm.internal.h.g(result, "result");
        kotlin.jvm.internal.h.g(usrTag, "usrTag");
        if (this.f27418a.compareAndSet(true, false)) {
            ITS.TransResult transResult = result.getTransResult();
            String dst = transResult != null ? transResult.getDst() : null;
            if (dst == null) {
                dst = "";
            }
            C2122k c2122k = (C2122k) this.f27419b.f27434a;
            if (c2122k.w()) {
                c2122k.resumeWith(Result.m708constructorimpl(new com.ugreen.aiaudio.contract.F(dst)));
            }
        }
    }
}
