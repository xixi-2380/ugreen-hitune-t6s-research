package com.tencent.bugly.proguard;

import android.os.FileObserver;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 extends FileObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26363a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ay f26364b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(ay ayVar) {
        super("/data/anr/", 8);
        this.f26364b = ayVar;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i3, String str) {
        switch (this.f26363a) {
            case 0:
                if (str != null) {
                    String strConcat = "/data/anr/".concat(str);
                    al.d("watching file %s", strConcat);
                    if (!strConcat.contains("trace")) {
                        al.d("not anr file %s", strConcat);
                    } else {
                        this.f26364b.f26558d.a(new Ba.m(7, this, strConcat));
                    }
                    break;
                }
                break;
            default:
                if (str != null) {
                    ay ayVar = this.f26364b;
                    al.d("observe file, dir:%s fileName:%s", ayVar.f26559e, str);
                    if (!str.startsWith("manual_bugly_trace_") || !str.endsWith(".txt")) {
                        al.c("not manual trace file, ignore.", new Object[0]);
                    } else if (!ayVar.f26556a.get()) {
                        al.c("proc is not in anr, just ignore", new Object[0]);
                    } else if (!ayVar.c.a()) {
                        al.c("Found background anr, resend sigquit later.", new Object[0]);
                        ayVar.a(am.a(str, "manual_bugly_trace_", ".txt"), androidx.compose.foundation.text.o.u(new StringBuilder(), ayVar.f26559e, "/", str));
                        al.c("Finish handling one anr, now resend sigquit.", new Object[0]);
                        NativeCrashHandler.getInstance().resendSigquit();
                    } else {
                        al.c("Found foreground anr, resend sigquit immediately.", new Object[0]);
                        NativeCrashHandler.getInstance().resendSigquit();
                        ayVar.a(am.a(str, "manual_bugly_trace_", ".txt"), androidx.compose.foundation.text.o.u(new StringBuilder(), ayVar.f26559e, "/", str));
                        al.c("Finish handling one anr.", new Object[0]);
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(ay ayVar, String str) {
        super(str, 8);
        this.f26364b = ayVar;
    }
}
