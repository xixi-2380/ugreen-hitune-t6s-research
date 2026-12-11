package com.ugreen.unisdk.h6magic.utlis;

import android.content.Context;
import android.os.Handler;
import com.alibaba.fastjson.asm.Opcodes;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements com.ugreen.unisdk.h6magic.jl.operate.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29943b;
    public final /* synthetic */ byte c;

    public d(String str, byte b10, int i3) {
        this.f29942a = i3;
        this.f29943b = str;
        this.c = b10;
    }

    public final void a(String savedPath) {
        kotlin.jvm.internal.h.g(savedPath, "savedPath");
        String log = "生成预览图 onSuccess: ".concat(savedPath);
        kotlin.jvm.internal.h.g(log, "log");
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", log);
        Handler handler = com.ugreen.unisdk.h6magic.jl.operate.g.f29931a;
        Context context = com.bumptech.glide.e.c;
        if (context == null) {
            kotlin.jvm.internal.h.n("mApplication");
            throw null;
        }
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = com.bumptech.glide.d.j;
        kotlin.jvm.internal.h.d(cVar);
        p185oa.b bVar = com.bumptech.glide.d.f19270i;
        kotlin.jvm.internal.h.d(bVar);
        com.ugreen.unisdk.h6magic.jl.operate.g.a(context, cVar, bVar, (byte) 0, (byte) this.f29942a, savedPath, Opcodes.ARETURN, 90, new c(this.f29943b, this.c));
    }
}
