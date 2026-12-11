package com.baidu.mshield.x0.f;

import android.content.Context;
import com.baidu.mshield.x6.EngineImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b extends com.baidu.mshield.x0.b.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18495a;
    public final /* synthetic */ long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f18496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f18497e;

    public b(a aVar, int i3, long j, Context context, int i10) {
        this.f18495a = i3;
        this.c = j;
        this.f18496d = context;
        this.f18497e = i10;
    }

    @Override // com.baidu.mshield.x0.b.a.b
    public void a() {
        try {
            if (this.f18495a != 1) {
                EngineImpl.getInstance(this.f18496d).uccs(this.f18497e, this.f18495a);
                return;
            }
            synchronized (a.class) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (a.f18494a == 0 || jCurrentTimeMillis - a.f18494a >= this.c) {
                        long unused = a.f18494a = jCurrentTimeMillis;
                        EngineImpl.getInstance(this.f18496d).uccs(this.f18497e, this.f18495a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            com.baidu.mshield.x0.b.d.a(th2);
        }
    }
}
