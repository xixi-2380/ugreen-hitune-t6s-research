package com.ugreen.rnmodule.ear.controller;

import android.content.Context;
import com.alibaba.fastjson.asm.Opcodes;
import com.ugreen.rnmodule.ear.model.LanguagePackDetailParams;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)I"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGRNAiController$startDownload$2", f = "UGRNAiController.kt", l = {147, Opcodes.IFNE}, m = "invokeSuspend")
final class UGRNAiController$startDownload$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $deviceUniqueCode;
    final /* synthetic */ LanguagePackDetailParams $packageData;
    final /* synthetic */ kotlinx.coroutines.B $scope;
    final /* synthetic */ String $userId;
    int label;
    final /* synthetic */ x this$0;

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.controller.UGRNAiController$startDownload$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGRNAiController$startDownload$2$1", f = "UGRNAiController.kt", l = {Opcodes.INVOKESTATIC}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $deviceUniqueCode;
        final /* synthetic */ p048d9.a $languagePackage;
        final /* synthetic */ LanguagePackDetailParams $packageData;
        final /* synthetic */ String $parentDir;
        final /* synthetic */ String $userId;
        final /* synthetic */ String $zipTempDir;
        int label;
        final /* synthetic */ x this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(x xVar, p048d9.a aVar, String str, String str2, Context context, String str3, String str4, LanguagePackDetailParams languagePackDetailParams, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = xVar;
            this.$languagePackage = aVar;
            this.$parentDir = str;
            this.$zipTempDir = str2;
            this.$context = context;
            this.$userId = str3;
            this.$deviceUniqueCode = str4;
            this.$packageData = languagePackDetailParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$languagePackage, this.$parentDir, this.$zipTempDir, this.$context, this.$userId, this.$deviceUniqueCode, this.$packageData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            kotlin.m mVar = kotlin.m.f33901a;
            if (i3 == 0) {
                kotlin.f.b(obj);
                x xVar = this.this$0;
                com.ugreen.care.repo.languagepack.f fVar = xVar.f29579a;
                p048d9.a aVar = this.$languagePackage;
                String str = this.$parentDir;
                String str2 = this.$zipTempDir;
                Context context = this.$context;
                w wVar = new w(xVar, this.$packageData, this.$userId, this.$deviceUniqueCode, context);
                this.label = 1;
                fVar.j(aVar, str, str2, wVar);
                if (mVar == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNAiController$startDownload$2(x xVar, LanguagePackDetailParams languagePackDetailParams, Context context, String str, String str2, kotlinx.coroutines.B b10, Continuation<? super UGRNAiController$startDownload$2> continuation) {
        super(2, continuation);
        this.this$0 = xVar;
        this.$packageData = languagePackDetailParams;
        this.$context = context;
        this.$userId = str;
        this.$deviceUniqueCode = str2;
        this.$scope = b10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UGRNAiController$startDownload$2(this.this$0, this.$packageData, this.$context, this.$userId, this.$deviceUniqueCode, this.$scope, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0083, code lost:
    
        if (r2 == r3) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.rnmodule.ear.controller.UGRNAiController$startDownload$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super Integer> continuation) {
        return ((UGRNAiController$startDownload$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
