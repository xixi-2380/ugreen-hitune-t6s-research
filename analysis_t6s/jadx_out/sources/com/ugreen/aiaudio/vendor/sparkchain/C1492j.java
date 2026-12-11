package com.ugreen.aiaudio.vendor.sparkchain;

import android.content.Context;
import com.iflytek.sparkchain.core.SparkChain;
import com.iflytek.sparkchain.core.SparkChainConfig;
import com.iflytek.sparkchain.core.tts.OnlineTTS;
import com.ugreen.aiaudio.contract.D0;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;

/* JADX INFO: renamed from: com.ugreen.aiaudio.vendor.sparkchain.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1492j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicInteger f27420d = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f27422b = new AtomicBoolean(false);
    public final AtomicBoolean c = new AtomicBoolean(false);

    public C1492j(Context context) {
        this.f27421a = context.getApplicationContext();
    }

    public final com.ugreen.aiaudio.contract.G a(D0 d10) {
        Object objM708constructorimpl;
        if (this.c.get()) {
            return new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("SparkChain SDK is released"));
        }
        AtomicBoolean atomicBoolean = this.f27422b;
        boolean z10 = atomicBoolean.get();
        kotlin.m mVar = kotlin.m.f33901a;
        if (z10) {
            return new com.ugreen.aiaudio.contract.F(mVar);
        }
        Context context = this.f27421a;
        File file = new File(context.getFilesDir(), "u_log/aiService.log");
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        try {
            objM708constructorimpl = Result.m708constructorimpl(Integer.valueOf(SparkChain.getInst().init(context, SparkChainConfig.builder().appID(d10.f26973a).apiKey(d10.f26974b).apiSecret(d10.c).uid(d10.f26975d).logPath(file.getAbsolutePath()).logLevel(666))));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            String message = thM711exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "SparkChain init threw";
            }
            return kotlin.reflect.full.a.e(null, message);
        }
        int iIntValue = ((Number) objM708constructorimpl).intValue();
        if (iIntValue != 0) {
            return kotlin.reflect.full.a.e(Integer.valueOf(iIntValue), "SparkChain init failed");
        }
        atomicBoolean.set(true);
        return new com.ugreen.aiaudio.contract.F(mVar);
    }

    public final com.ugreen.aiaudio.contract.G b() {
        Object objM708constructorimpl;
        boolean zCompareAndSet = this.c.compareAndSet(false, true);
        kotlin.m mVar = kotlin.m.f33901a;
        if (!zCompareAndSet) {
            return new com.ugreen.aiaudio.contract.F(mVar);
        }
        try {
            objM708constructorimpl = Result.m708constructorimpl(Integer.valueOf(SparkChain.getInst().unInit()));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            int iIntValue = ((Number) objM708constructorimpl).intValue();
            this.f27422b.set(false);
            return iIntValue == 0 ? new com.ugreen.aiaudio.contract.F(mVar) : kotlin.reflect.full.a.e(Integer.valueOf(iIntValue), "SparkChain unInit failed");
        }
        String message = thM711exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = "SparkChain unInit threw";
        }
        return kotlin.reflect.full.a.e(null, message);
    }

    public final com.ugreen.aiaudio.contract.G c(String text, String voice, com.bumptech.glide.load.resource.bitmap.y yVar) {
        Object objM708constructorimpl;
        kotlin.jvm.internal.h.g(text, "text");
        kotlin.jvm.internal.h.g(voice, "voice");
        if (!this.f27422b.get()) {
            return new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("SparkChain SDK is not authenticated"));
        }
        try {
            OnlineTTS onlineTTS = new OnlineTTS(voice);
            AtomicBoolean atomicBoolean = new AtomicBoolean(true);
            onlineTTS.aue("raw");
            onlineTTS.speed(50);
            onlineTTS.pitch(50);
            onlineTTS.volume(50);
            onlineTTS.bgs(0);
            onlineTTS.registerCallbacks(new C1490h(atomicBoolean, yVar));
            int iARun = onlineTTS.aRun(text);
            if (iARun == 0) {
                objM708constructorimpl = Result.m708constructorimpl(new C1485c(atomicBoolean, onlineTTS));
                Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                return thM711exceptionOrNullimpl == null ? new com.ugreen.aiaudio.contract.F((p) objM708constructorimpl) : kotlin.reflect.full.a.e(kotlin.reflect.full.a.d(thM711exceptionOrNullimpl.getMessage()), "SparkChain TTS start failed");
            }
            throw new IllegalStateException(("SparkChain TTS start failed: " + iARun).toString());
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
    }
}
