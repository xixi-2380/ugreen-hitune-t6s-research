package com.facebook.react.runtime;

import com.facebook.react.bridge.NativeArray;
import com.ugreen.common.aiutils.PunctuationProcessor;
import com.ugreen.db.room.base.dao.datamanager.AbstractC1503a;
import com.ugreen.iot.ui.permission.BleBlockReason;
import com.ugreen.uikit.dialog.C1713l;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20368a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20369b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f20370d;

    public /* synthetic */ q(com.ugreen.db.room.base.dao.datamanager.r rVar, String str, String str2) {
        this.f20370d = rVar;
        this.f20369b = str;
        this.c = str2;
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [dc.a, kotlin.jvm.internal.FunctionReferenceImpl] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f20368a) {
            case 0:
                return ReactHostImpl.callFunctionOnModule$lambda$19((String) this.f20369b, (String) this.c, (NativeArray) this.f20370d, (ReactInstance) obj);
            case 1:
                com.ugreen.db.room.base.dao.datamanager.r rVar = (com.ugreen.db.room.base.dao.datamanager.r) this.f20370d;
                rVar.getClass();
                return AbstractC1503a.m(rVar, (String) this.f20369b, (String) this.c, (Continuation) obj);
            case 2:
                final com.ugreen.iot.ui.permission.f fVar = (com.ugreen.iot.ui.permission.f) this.f20369b;
                final BleBlockReason bleBlockReason = (BleBlockReason) this.c;
                final ?? r3 = (FunctionReferenceImpl) this.f20370d;
                C1713l show = (C1713l) obj;
                kotlin.jvm.internal.h.g(show, "$this$show");
                show.f29763a = new p051dc.a(bleBlockReason, r3) { // from class: com.ugreen.iot.ui.permission.d

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ BleBlockReason f28824b;
                    public final /* synthetic */ FunctionReferenceImpl c;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.c = (FunctionReferenceImpl) r3;
                    }

                    /* JADX WARN: Type inference failed for: r0v3, types: [dc.a, kotlin.jvm.internal.FunctionReferenceImpl] */
                    @Override // p051dc.a
                    public final Object invoke() {
                        f fVar2 = this.f28823a;
                        fVar2.f28837o = null;
                        BleBlockReason bleBlockReasonB = fVar2.f28833i.b();
                        BleBlockReason bleBlockReason2 = this.f28824b;
                        if (bleBlockReasonB == bleBlockReason2 && fVar2.f28836n != bleBlockReason2) {
                            fVar2.f28836n = bleBlockReason2;
                            fVar2.c.invoke(bleBlockReason2);
                        }
                        this.c.invoke();
                        return m.f33901a;
                    }
                };
                show.c = new Y5.f(9, fVar, bleBlockReason);
                show.f29765d = new com.ugreen.iot.ui.permission.b(fVar, 2);
                return kotlin.m.f33901a;
            default:
                return PunctuationProcessor.processType2$lambda$1$lambda$0((p051dc.o) this.c, (PunctuationProcessor) this.f20370d, (String) this.f20369b, ((Boolean) obj).booleanValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q(com.ugreen.iot.ui.permission.f fVar, BleBlockReason bleBlockReason, p051dc.a aVar) {
        this.f20369b = fVar;
        this.c = bleBlockReason;
        this.f20370d = (FunctionReferenceImpl) aVar;
    }

    public /* synthetic */ q(p051dc.o oVar, PunctuationProcessor punctuationProcessor, String str) {
        this.c = oVar;
        this.f20370d = punctuationProcessor;
        this.f20369b = str;
    }

    public /* synthetic */ q(String str, String str2, NativeArray nativeArray) {
        this.f20369b = str;
        this.c = str2;
        this.f20370d = nativeArray;
    }
}
