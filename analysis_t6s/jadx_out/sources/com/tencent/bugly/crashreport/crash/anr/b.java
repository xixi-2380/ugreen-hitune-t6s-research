package com.tencent.bugly.crashreport.crash.anr;

import com.tencent.bugly.proguard.al;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements TraceFileHelper.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TraceFileHelper.a f26332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f26333b;

    public b(TraceFileHelper.a aVar, boolean z10) {
        this.f26332a = aVar;
        this.f26333b = z10;
    }

    @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.b
    public final boolean a(String str, int i3, String str2, String str3) {
        al.c("new thread %s", str);
        TraceFileHelper.a aVar = this.f26332a;
        if (aVar.f26329d == null) {
            aVar.f26329d = new HashMap();
        }
        aVar.f26329d.put(str, new String[]{str2, str3, String.valueOf(i3)});
        return true;
    }

    @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.b
    public final boolean a(long j, long j2, String str) {
        al.c("new process %s", str);
        TraceFileHelper.a aVar = this.f26332a;
        aVar.f26327a = j;
        aVar.f26328b = str;
        aVar.c = j2;
        return this.f26333b;
    }

    @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.b
    public final boolean a(long j) {
        al.c("process end %d", Long.valueOf(j));
        return false;
    }
}
