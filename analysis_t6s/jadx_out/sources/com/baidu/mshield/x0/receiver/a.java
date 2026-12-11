package com.baidu.mshield.x0.receiver;

import android.content.Context;
import android.content.Intent;
import com.baidu.mshield.x0.b.a.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f18516a;
    public final /* synthetic */ Intent c;

    public a(ReceiverWork receiverWork, Context context, Intent intent) {
        this.f18516a = context;
        this.c = intent;
    }

    @Override // com.baidu.mshield.x0.b.a.b
    public void a() {
        ReceiverWork.a(this.f18516a, this.c);
        ReceiverWork.b(this.f18516a, this.c);
    }
}
