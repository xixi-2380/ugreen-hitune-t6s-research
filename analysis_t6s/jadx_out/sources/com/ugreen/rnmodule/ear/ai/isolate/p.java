package com.ugreen.rnmodule.ear.ai.isolate;

import com.tencent.mars.xlog.Log;
import com.ugreen.aiaudio.contract.C1454l;
import com.ugreen.aiaudio.contract.O;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f29492a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f29493b = new p();

    public void a(C1454l c1454l) {
        String str = c1454l.c;
        String str2 = str == null ? false : str.equals(O.f27016d) ? "TuyaAiRuntime" : "FacadeBackedAiProvider";
        StringBuilder sb2 = new StringBuilder("code=");
        sb2.append(c1454l.f27075a);
        if (str != null) {
            sb2.append(", aiType=");
            sb2.append(str);
        }
        String str3 = c1454l.f27077d;
        if (str3 != null) {
            sb2.append(", capability=");
            sb2.append(str3);
        }
        String str4 = c1454l.f27078e;
        if (str4 != null) {
            sb2.append(", operationId=");
            sb2.append(str4);
        }
        String str5 = c1454l.f27079f;
        if (str5 != null) {
            sb2.append(", errorType=");
            sb2.append(str5);
        }
        String str6 = c1454l.f27080g;
        if (str6 != null) {
            sb2.append(", vendorCode=");
            sb2.append(str6);
        }
        String str7 = c1454l.f27081h;
        if (str7 != null) {
            sb2.append(", detail=");
            sb2.append(str7);
        }
        String string = sb2.toString();
        int i3 = q.f29494a[c1454l.f27076b.ordinal()];
        if (i3 == 1) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.i(str2, string);
            return;
        }
        if (i3 == 2) {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.w(str2, string);
        } else if (i3 == 3) {
            boolean z12 = com.ugreen.common.l.f27667a;
            Log.e(str2, string);
        } else {
            if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            boolean z13 = com.ugreen.common.l.f27667a;
            Log.d(str2, string);
        }
    }
}
