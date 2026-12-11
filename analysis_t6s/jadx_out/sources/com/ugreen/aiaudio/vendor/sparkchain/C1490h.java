package com.ugreen.aiaudio.vendor.sparkchain;

import android.util.Log;
import com.iflytek.sparkchain.core.tts.TTS;
import com.iflytek.sparkchain.core.tts.TTSCallbacks;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlinx.coroutines.C2122k;

/* JADX INFO: renamed from: com.ugreen.aiaudio.vendor.sparkchain.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1490h implements TTSCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f27416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.bumptech.glide.load.resource.bitmap.y f27417b;

    public C1490h(AtomicBoolean atomicBoolean, com.bumptech.glide.load.resource.bitmap.y yVar) {
        this.f27416a = atomicBoolean;
        this.f27417b = yVar;
    }

    @Override // com.iflytek.sparkchain.core.tts.TTSCallbacks
    public final void onError(TTS.TTSError error, Object obj) {
        kotlin.jvm.internal.h.g(error, "error");
        int code = error.getCode();
        String errMsg = error.getErrMsg();
        boolean z10 = errMsg == null || kotlin.text.q.N0(errMsg);
        StringBuilder sb2 = new StringBuilder("tts_callback success=false,vendorCode=");
        sb2.append(code);
        sb2.append(",messagePresent=");
        sb2.append(!z10);
        Log.w("SparkChainVendor", sb2.toString());
        if (this.f27416a.compareAndSet(true, false)) {
            int code2 = error.getCode();
            String errMsg2 = error.getErrMsg();
            if (errMsg2 == null) {
                errMsg2 = "";
            }
            z zVar = new z(code2, errMsg2);
            C2122k c2122k = (C2122k) this.f27417b.f19568b;
            if (c2122k.w()) {
                c2122k.resumeWith(Result.m708constructorimpl(p195p6.a.F(zVar, "SparkChain TTS failed")));
            }
        }
    }

    @Override // com.iflytek.sparkchain.core.tts.TTSCallbacks
    public final void onResult(TTS.TTSResult result, Object obj) throws IOException {
        byte[] bArrCopyOf;
        kotlin.jvm.internal.h.g(result, "result");
        AtomicBoolean atomicBoolean = this.f27416a;
        if (atomicBoolean.get()) {
            boolean z10 = result.getStatus() == 2;
            byte[] data = result.getData();
            if (data != null) {
                bArrCopyOf = Arrays.copyOf(data, data.length);
                kotlin.jvm.internal.h.f(bArrCopyOf, "copyOf(...)");
            } else {
                bArrCopyOf = new byte[0];
            }
            com.bumptech.glide.load.resource.bitmap.y yVar = this.f27417b;
            ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) yVar.c;
            C2122k c2122k = (C2122k) yVar.f19568b;
            if (c2122k.w()) {
                if (bArrCopyOf.length != 0) {
                    byteArrayOutputStream.write(bArrCopyOf);
                }
                if (z10) {
                    c2122k.resumeWith(Result.m708constructorimpl(new com.ugreen.aiaudio.contract.F(byteArrayOutputStream.toByteArray())));
                }
            }
            if (z10) {
                atomicBoolean.set(false);
            }
        }
    }
}
