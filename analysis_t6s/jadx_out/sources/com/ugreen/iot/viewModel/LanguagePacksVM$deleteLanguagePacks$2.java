package com.ugreen.iot.viewModel;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.LanguagePacksVM$deleteLanguagePacks$2", f = "LanguagePackVM.kt", l = {60, 67}, m = "invokeSuspend")
final class LanguagePacksVM$deleteLanguagePacks$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<p048d9.a> $items;
    final /* synthetic */ String $parentDir;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ V this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguagePacksVM$deleteLanguagePacks$2(List<p048d9.a> list, V v3, Context context, String str, Continuation<? super LanguagePacksVM$deleteLanguagePacks$2> continuation) {
        super(2, continuation);
        this.$items = list;
        this.this$0 = v3;
        this.$context = context;
        this.$parentDir = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LanguagePacksVM$deleteLanguagePacks$2(this.$items, this.this$0, this.$context, this.$parentDir, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x006d, code lost:
    
        if (r8.m(r7) == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L28
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.f.b(r8)
            goto L70
        L10:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L18:
            java.lang.Object r1 = r7.L$2
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r4 = r7.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r7.L$0
            com.ugreen.iot.viewModel.V r5 = (com.ugreen.iot.viewModel.V) r5
            kotlin.f.b(r8)
            goto L37
        L28:
            kotlin.f.b(r8)
            java.util.List<d9.a> r8 = r7.$items
            com.ugreen.iot.viewModel.V r1 = r7.this$0
            java.lang.String r4 = r7.$parentDir
            java.util.Iterator r8 = r8.iterator()
            r5 = r1
            r1 = r8
        L37:
            boolean r8 = r1.hasNext()
            if (r8 == 0) goto L5e
            java.lang.Object r8 = r1.next()
            d9.a r8 = (p048d9.a) r8
            kotlin.Lazy r6 = r5.f29184f
            java.lang.Object r6 = r6.getValue()
            com.ugreen.care.domain.repo.g r6 = (com.ugreen.care.domain.repo.g) r6
            java.lang.String r8 = r8.getSoftwarePackageSerialNo()
            r7.L$0 = r5
            r7.L$1 = r4
            r7.L$2 = r1
            r7.label = r3
            java.lang.Object r8 = r6.b(r8, r4, r7)
            if (r8 != r0) goto L37
            goto L6f
        L5e:
            com.ugreen.iot.viewModel.V r8 = r7.this$0
            r1 = 0
            r7.L$0 = r1
            r7.L$1 = r1
            r7.L$2 = r1
            r7.label = r2
            java.lang.Object r8 = r8.m(r7)
            if (r8 != r0) goto L70
        L6f:
            return r0
        L70:
            kotlin.m r8 = kotlin.m.f33901a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.viewModel.LanguagePacksVM$deleteLanguagePacks$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((LanguagePacksVM$deleteLanguagePacks$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
