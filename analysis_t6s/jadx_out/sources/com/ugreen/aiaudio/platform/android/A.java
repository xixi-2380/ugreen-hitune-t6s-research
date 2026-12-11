package com.ugreen.aiaudio.platform.android;

import com.ugreen.aiaudio.contract.C1456m;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.V;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P1.c f27204a;

    public A(P1.c cVar) {
        this.f27204a = cVar;
    }

    public final G a() {
        Object objM708constructorimpl;
        G e10;
        P1.c cVar = this.f27204a;
        synchronized (cVar) {
            if (((AtomicBoolean) cVar.f3995d).get()) {
                return new E(new com.ugreen.aiaudio.contract.r("WAV writer was cancelled"));
            }
            if (!((AtomicBoolean) cVar.c).compareAndSet(false, true)) {
                return new F(cVar.b());
            }
            try {
                ((RandomAccessFile) cVar.f3996e).seek(0L);
                ((RandomAccessFile) cVar.f3996e).write(p078fc.b.D(cVar.f3994b));
                ((RandomAccessFile) cVar.f3996e).getFD().sync();
                ((RandomAccessFile) cVar.f3996e).close();
                objM708constructorimpl = Result.m708constructorimpl(cVar.b());
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl == null) {
                e10 = new F((V) objM708constructorimpl);
            } else {
                String message = thM711exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "Unable to finish WAV";
                }
                e10 = new E(new C1456m(message));
            }
            return e10;
        }
    }
}
