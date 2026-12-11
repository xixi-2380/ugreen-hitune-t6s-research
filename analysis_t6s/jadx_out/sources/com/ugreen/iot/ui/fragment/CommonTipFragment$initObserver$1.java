package com.ugreen.iot.ui.fragment;

import F9.D;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import coil.g;
import coil.i;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/ui/fragment/d;", "state", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/ui/fragment/d;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.CommonTipFragment$initObserver$1", f = "CommonTipFragment.kt", l = {}, m = "invokeSuspend")
final class CommonTipFragment$initObserver$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonTipFragment$initObserver$1(f fVar, Continuation<? super CommonTipFragment$initObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        CommonTipFragment$initObserver$1 commonTipFragment$initObserver$1 = new CommonTipFragment$initObserver$1(this.this$0, continuation);
        commonTipFragment$initObserver$1.L$0 = obj;
        return commonTipFragment$initObserver$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(d dVar, Continuation<? super m> continuation) {
        return ((CommonTipFragment$initObserver$1) create(dVar, continuation)).invokeSuspend(m.f33901a);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        final d dVar = (d) this.L$0;
        p015b1.a aVar = this.this$0.f28679b;
        h.d(aVar);
        D d10 = (D) aVar;
        AppCompatTextView appCompatTextView = d10.c;
        AppCompatTextView appCompatTextView2 = d10.f1784b;
        AppCompatImageView appCompatImageView = d10.f1785d;
        dVar.getClass();
        String str = dVar.f28685e;
        String str2 = dVar.f28684d;
        g gVarA = coil.a.a(appCompatImageView.getContext());
        coil.request.h hVar = new coil.request.h(appCompatImageView.getContext());
        hVar.c = null;
        hVar.b(appCompatImageView);
        ((i) gVarA).b(hVar.a());
        d10.f1788g.setText(dVar.f28682a);
        d10.f1786e.setText(dVar.f28683b);
        d10.f1787f.setText(dVar.c);
        final int i3 = 0;
        appCompatTextView2.setVisibility(str2.length() > 0 ? 0 : 8);
        appCompatTextView.setVisibility(str.length() > 0 ? 0 : 8);
        appCompatTextView2.setText(str2);
        appCompatTextView.setText(str);
        appCompatTextView2.setOnClickListener(new View.OnClickListener() { // from class: com.ugreen.iot.ui.fragment.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        dVar.getClass();
                        break;
                    default:
                        dVar.getClass();
                        break;
                }
            }
        });
        final int i10 = 1;
        appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: com.ugreen.iot.ui.fragment.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        dVar.getClass();
                        break;
                    default:
                        dVar.getClass();
                        break;
                }
            }
        });
        return m.f33901a;
    }
}
