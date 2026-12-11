package com.ugreen.aiaudio.vendor.sparkchain;

import com.iflytek.sparkchain.core.rtasr.RTASR;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;

/* JADX INFO: renamed from: com.ugreen.aiaudio.vendor.sparkchain.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1487e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RTASR f27410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f27411b;
    public final AtomicBoolean c = new AtomicBoolean(true);

    public C1487e(RTASR rtasr, AtomicBoolean atomicBoolean) {
        this.f27410a = rtasr;
        this.f27411b = atomicBoolean;
    }

    public final com.ugreen.aiaudio.contract.G a() {
        Object objM708constructorimpl;
        this.f27411b.set(false);
        boolean zCompareAndSet = this.c.compareAndSet(true, false);
        kotlin.m mVar = kotlin.m.f33901a;
        if (!zCompareAndSet) {
            return new com.ugreen.aiaudio.contract.F(mVar);
        }
        try {
            objM708constructorimpl = Result.m708constructorimpl(Integer.valueOf(this.f27410a.stop()));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            int iIntValue = ((Number) objM708constructorimpl).intValue();
            return iIntValue == 0 ? new com.ugreen.aiaudio.contract.F(mVar) : kotlin.reflect.full.a.e(Integer.valueOf(iIntValue), "SparkChain RTASR stop failed");
        }
        String message = thM711exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = "SparkChain RTASR stop threw";
        }
        return kotlin.reflect.full.a.e(null, message);
    }
}
