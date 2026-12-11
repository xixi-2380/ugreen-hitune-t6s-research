package com.ugreen.iot.ui.dialog;

import com.ugreen.data.EnvData;
import com.ugreen.iot.viewModel.C1638w;
import com.ugreen.uikit.dialog.UActionSheet;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/viewModel/w;", "state", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/viewModel/w;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.dialog.EnvDialogController$show$1$1", f = "EnvDialogController.kt", l = {}, m = "invokeSuspend")
final class EnvDialogController$show$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ UActionSheet $actionSheet;
    final /* synthetic */ Ref$ObjectRef<Map<String, EnvData>> $envByItemId;
    final /* synthetic */ String $language;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ u this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnvDialogController$show$1$1(Ref$ObjectRef<Map<String, EnvData>> ref$ObjectRef, UActionSheet uActionSheet, u uVar, String str, Continuation<? super EnvDialogController$show$1$1> continuation) {
        super(2, continuation);
        this.$envByItemId = ref$ObjectRef;
        this.$actionSheet = uActionSheet;
        this.this$0 = uVar;
        this.$language = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        EnvDialogController$show$1$1 envDialogController$show$1$1 = new EnvDialogController$show$1$1(this.$envByItemId, this.$actionSheet, this.this$0, this.$language, continuation);
        envDialogController$show$1$1.L$0 = obj;
        return envDialogController$show$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1638w c1638w, Continuation<? super kotlin.m> continuation) {
        return ((EnvDialogController$show$1$1) create(c1638w, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.util.LinkedHashMap, java.util.Map] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        C1638w c1638w = (C1638w) this.L$0;
        Ref$ObjectRef<Map<String, EnvData>> ref$ObjectRef = this.$envByItemId;
        List list = c1638w.f29271a;
        int iM = kotlin.collections.E.M(kotlin.collections.u.h0(list));
        if (iM < 16) {
            iM = 16;
        }
        ?? linkedHashMap = new LinkedHashMap(iM);
        for (Object obj2 : list) {
            linkedHashMap.put(((EnvData) obj2).getCountry(), obj2);
        }
        ref$ObjectRef.element = linkedHashMap;
        UActionSheet uActionSheet = this.$actionSheet;
        u uVar = this.this$0;
        List list2 = c1638w.f29271a;
        String str = this.$language;
        EnvData envData = c1638w.f29272b;
        uVar.getClass();
        ArrayList arrayListC = u.c(envData, str, list2);
        LinkedHashSet linkedHashSet = uActionSheet.f29694n;
        uActionSheet.f29696p = arrayListC;
        uActionSheet.L(arrayListC);
        if (uActionSheet.f29701u != null) {
            uActionSheet.K(true);
        }
        return kotlin.m.f33901a;
    }
}
