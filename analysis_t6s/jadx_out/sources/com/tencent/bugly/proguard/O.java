package com.tencent.bugly.proguard;

import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class O implements ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f26355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f26356b;
    public final /* synthetic */ boolean c;

    public O(long j, List list, boolean z10) {
        this.f26355a = j;
        this.f26356b = list;
        this.c = z10;
    }

    @Override // com.tencent.bugly.proguard.ah
    public final void a(boolean z10, String str) {
        as.a(this.f26356b, z10, System.currentTimeMillis() - this.f26355a, this.c ? "realtime" : "cache", str);
        as.a(z10, (List<CrashDetailBean>) this.f26356b);
    }
}
