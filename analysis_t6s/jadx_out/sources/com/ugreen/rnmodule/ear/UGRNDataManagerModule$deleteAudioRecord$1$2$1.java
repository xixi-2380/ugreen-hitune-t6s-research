package com.ugreen.rnmodule.ear;

import com.ugreen.db.room.base.dao.datamanager.FilesDao;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDataManagerModule$deleteAudioRecord$1$2$1", f = "UGRNDataManagerModule.kt", l = {323}, m = "invokeSuspend")
public final class UGRNDataManagerModule$deleteAudioRecord$1$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ z $$this$launchPromise;
    final /* synthetic */ FilesEntity $it;
    private /* synthetic */ Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ UGRNDataManagerModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNDataManagerModule$deleteAudioRecord$1$2$1(FilesEntity filesEntity, UGRNDataManagerModule uGRNDataManagerModule, z zVar, Continuation<? super UGRNDataManagerModule$deleteAudioRecord$1$2$1> continuation) {
        super(2, continuation);
        this.$it = filesEntity;
        this.this$0 = uGRNDataManagerModule;
        this.$$this$launchPromise = zVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        UGRNDataManagerModule$deleteAudioRecord$1$2$1 uGRNDataManagerModule$deleteAudioRecord$1$2$1 = new UGRNDataManagerModule$deleteAudioRecord$1$2$1(this.$it, this.this$0, this.$$this$launchPromise, continuation);
        uGRNDataManagerModule$deleteAudioRecord$1$2$1.L$0 = obj;
        return uGRNDataManagerModule$deleteAudioRecord$1$2$1;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        boolean z10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            String filePath = this.$it.getFilePath();
            if (filePath == null) {
                UGRNDataManagerModule uGRNDataManagerModule = this.this$0;
                String str = uGRNDataManagerModule.TAG;
                kotlin.jvm.internal.h.f(str, "access$getTAG$p(...)");
                uGRNDataManagerModule.showLog(str, "deleteAudioRecord filePath is null");
                zBooleanValue = false;
            } else {
                if (kotlin.text.q.N0(filePath)) {
                    filePath = null;
                }
                if (filePath != null) {
                    File file = new File(filePath);
                    if (!file.exists()) {
                        file = null;
                    }
                    Boolean boolValueOf = file != null ? Boolean.valueOf(file.delete()) : null;
                    if (boolValueOf != null) {
                        zBooleanValue = boolValueOf.booleanValue();
                    } else {
                        UGRNDataManagerModule uGRNDataManagerModule2 = this.this$0;
                        String str2 = uGRNDataManagerModule2.TAG;
                        kotlin.jvm.internal.h.f(str2, "access$getTAG$p(...)");
                        uGRNDataManagerModule2.showLog(str2, "deleteAudioRecord filePath is null");
                        zBooleanValue = false;
                    }
                } else {
                    UGRNDataManagerModule uGRNDataManagerModule3 = this.this$0;
                    String str3 = uGRNDataManagerModule3.TAG;
                    kotlin.jvm.internal.h.f(str3, "access$getTAG$p(...)");
                    uGRNDataManagerModule3.showLog(str3, "deleteAudioRecord filePath is null");
                    zBooleanValue = false;
                }
            }
            FilesDao filesDao = this.this$0.getDb().filesDao();
            FilesEntity filesEntity = this.$it;
            this.Z$0 = zBooleanValue;
            this.label = 1;
            Object objDelete = filesDao.delete(filesEntity, this);
            if (objDelete == coroutineSingletons) {
                return coroutineSingletons;
            }
            z10 = zBooleanValue;
            obj = objDelete;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = this.Z$0;
            kotlin.f.b(obj);
        }
        int iIntValue = ((Number) obj).intValue();
        UGRNDataManagerModule uGRNDataManagerModule4 = this.this$0;
        String str4 = uGRNDataManagerModule4.TAG;
        kotlin.jvm.internal.h.f(str4, "access$getTAG$p(...)");
        uGRNDataManagerModule4.showLog(str4, "deleteResult:" + z10 + " deleteRecordResult:" + iIntValue);
        this.$$this$launchPromise.a(null);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UGRNDataManagerModule$deleteAudioRecord$1$2$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
