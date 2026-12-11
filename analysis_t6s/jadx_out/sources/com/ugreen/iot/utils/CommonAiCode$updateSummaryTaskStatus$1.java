package com.ugreen.iot.utils;

import com.tencent.mars.xlog.Log;
import com.ugreen.aiaudio.contract.C1462p;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.db.room.base.db.AppDatabase;
import com.ugreen.db.room.base.model.datamanager.TranscriptionEntity;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.iot.utils.CommonAiCode", f = "CommonAiCode.kt", l = {832, 118, 125, 167}, m = "updateSummaryTaskStatus")
final class CommonAiCode$updateSummaryTaskStatus$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAiCode$updateSummaryTaskStatus$1(o oVar, Continuation<? super CommonAiCode$updateSummaryTaskStatus$1> continuation) {
        super(continuation);
        this.this$0 = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CommonAiCode$updateSummaryTaskStatus$1 commonAiCode$updateSummaryTaskStatus$1;
        Object e10;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        o oVar = this.this$0;
        oVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            commonAiCode$updateSummaryTaskStatus$1 = this;
        } else {
            commonAiCode$updateSummaryTaskStatus$1 = new CommonAiCode$updateSummaryTaskStatus$1(oVar, this);
        }
        Object obj2 = commonAiCode$updateSummaryTaskStatus$1.result;
        Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = commonAiCode$updateSummaryTaskStatus$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj2);
                kotlinx.coroutines.sync.d dVar = o.f29094f;
                commonAiCode$updateSummaryTaskStatus$1.L$0 = null;
                commonAiCode$updateSummaryTaskStatus$1.L$1 = dVar;
                commonAiCode$updateSummaryTaskStatus$1.label = 1;
                if (dVar.c(commonAiCode$updateSummaryTaskStatus$1) == obj3) {
                    return obj3;
                }
                throw null;
            }
            if (i10 == 1) {
                if (commonAiCode$updateSummaryTaskStatus$1.L$0 != null) {
                    throw new ClassCastException();
                }
                kotlin.f.b(obj2);
                throw null;
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj3 = (kotlinx.coroutines.sync.a) commonAiCode$updateSummaryTaskStatus$1.L$1;
                    if (commonAiCode$updateSummaryTaskStatus$1.L$0 != null) {
                        throw new ClassCastException();
                    }
                    kotlin.f.b(obj2);
                    boolean z10 = com.ugreen.common.l.f27667a;
                    throw null;
                }
                if (commonAiCode$updateSummaryTaskStatus$1.L$0 != null) {
                    throw new ClassCastException();
                }
                kotlin.f.b(obj2);
                throw null;
            }
            obj3 = (kotlinx.coroutines.sync.a) commonAiCode$updateSummaryTaskStatus$1.L$1;
            if (commonAiCode$updateSummaryTaskStatus$1.L$0 != null) {
                throw new ClassCastException();
            }
            kotlin.f.b(obj2);
            if (((TranscriptionEntity) obj2) != null) {
                com.ugreen.db.room.base.db.e.c(AppDatabase.Companion, null, null, 7).summaryDetailDao();
                throw null;
            }
            e10 = new E(new com.ugreen.aiaudio.contract.r("Summary transcription is unavailable"));
            return e10;
        } catch (Throwable th) {
            Object objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl != null) {
                boolean z11 = com.ugreen.common.l.f27667a;
                Log.e("CommonAiCode", "summary status persistence failed: type=".concat(thM711exceptionOrNullimpl.getClass().getSimpleName()));
                objM708constructorimpl = new E(new C1462p("Summary status persistence failed"));
            }
            e10 = (G) objM708constructorimpl;
        } finally {
            ((kotlinx.coroutines.sync.d) obj3).e(null);
        }
    }
}
