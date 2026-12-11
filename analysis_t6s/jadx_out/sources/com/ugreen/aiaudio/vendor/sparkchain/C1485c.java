package com.ugreen.aiaudio.vendor.sparkchain;

import com.iflytek.sparkchain.core.LLM;
import com.iflytek.sparkchain.core.tts.OnlineTTS;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;

/* JADX INFO: renamed from: com.ugreen.aiaudio.vendor.sparkchain.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1485c implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27407a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f27408b;
    public final /* synthetic */ Object c;

    public /* synthetic */ C1485c(AtomicBoolean atomicBoolean, OnlineTTS onlineTTS) {
        this.f27408b = atomicBoolean;
        this.c = onlineTTS;
    }

    @Override // com.ugreen.aiaudio.vendor.sparkchain.p
    public final com.ugreen.aiaudio.contract.G cancel() {
        Object objM708constructorimpl;
        switch (this.f27407a) {
            case 0:
                OnlineTTS onlineTTS = (OnlineTTS) this.c;
                if (this.f27408b.compareAndSet(true, false)) {
                    onlineTTS.stop();
                }
                return new com.ugreen.aiaudio.contract.F(kotlin.m.f33901a);
            default:
                LLM llm = (LLM) this.c;
                if (this.f27408b.compareAndSet(true, false)) {
                    try {
                        objM708constructorimpl = Result.m708constructorimpl(Integer.valueOf(llm.stop()));
                    } catch (Throwable th) {
                        objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                    }
                    if (Result.m711exceptionOrNullimpl(objM708constructorimpl) != null) {
                        return kotlin.reflect.full.a.e(null, "SparkChain summary stop threw");
                    }
                    int iIntValue = ((Number) objM708constructorimpl).intValue();
                    if (iIntValue != 0) {
                        return kotlin.reflect.full.a.e(Integer.valueOf(iIntValue), "SparkChain summary stop failed");
                    }
                    break;
                }
                return new com.ugreen.aiaudio.contract.F(kotlin.m.f33901a);
        }
    }

    public /* synthetic */ C1485c(AtomicBoolean atomicBoolean, C1492j c1492j, LLM llm) {
        this.f27408b = atomicBoolean;
        this.c = llm;
    }
}
