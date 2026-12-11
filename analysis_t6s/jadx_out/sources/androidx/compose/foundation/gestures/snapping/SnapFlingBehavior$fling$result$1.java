package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.C0380h;
import androidx.compose.animation.core.O;
import androidx.compose.animation.core.r;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.Q;
import androidx.compose.foundation.pager.o;
import androidx.compose.runtime.C0676f0;
import com.alibaba.fastjson.asm.Opcodes;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/B;", "Landroidx/compose/foundation/gestures/snapping/a;", "", "Landroidx/compose/animation/core/i;", "<anonymous>", "(Lkotlinx/coroutines/B;)Landroidx/compose/foundation/gestures/snapping/a;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1", f = "SnapFlingBehavior.kt", l = {174, Opcodes.NEW}, m = "invokeSuspend")
final class SnapFlingBehavior$fling$result$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ float $initialVelocity;
    final /* synthetic */ Function1 $onRemainingScrollOffsetUpdate;
    final /* synthetic */ Q $this_fling;
    Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapFlingBehavior$fling$result$1(c cVar, float f10, Function1 function1, Q q3, Continuation<? super SnapFlingBehavior$fling$result$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$initialVelocity = f10;
        this.$onRemainingScrollOffsetUpdate = function1;
        this.$this_fling = q3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new SnapFlingBehavior$fling$result$1(this.this$0, this.$initialVelocity, this.$onRemainingScrollOffsetUpdate, this.$this_fling, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final Ref$FloatRef ref$FloatRef;
        Object objB;
        float f10;
        char c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        float f11 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (i3 == 0) {
            f.b(obj);
            X1.b bVar = this.this$0.f8553a;
            float f12 = this.$initialVelocity;
            o oVar = (o) bVar.f5600b;
            int iM = oVar.m() + oVar.k();
            float fL = AbstractC0374b.l((r) bVar.c, f12);
            int i10 = f12 < CropImageView.DEFAULT_ASPECT_RATIO ? oVar.f9130f + 1 : oVar.f9130f;
            int iP = p000a.a.p(((int) (fL / iM)) + i10, 0, oVar.j());
            oVar.k();
            oVar.m();
            int iAbs = Math.abs((p000a.a.p(p000a.a.p(iP, i10 - 1, i10 + 1), 0, oVar.j()) - i10) * iM) - iM;
            if (iAbs < 0) {
                iAbs = 0;
            }
            float fSignum = Math.signum(this.$initialVelocity) * Math.abs(iAbs == 0 ? iAbs : iAbs * Math.signum(f12));
            ref$FloatRef = new Ref$FloatRef();
            ref$FloatRef.element = fSignum;
            this.$onRemainingScrollOffsetUpdate.invoke(new Float(fSignum));
            c cVar = this.this$0;
            Q q3 = this.$this_fling;
            float f13 = ref$FloatRef.element;
            float f14 = this.$initialVelocity;
            final Function1 function1 = this.$onRemainingScrollOffsetUpdate;
            Function1 function2 = new Function1() { // from class: androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1$animationState$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke(((Number) obj2).floatValue());
                    return m.f33901a;
                }

                public final void invoke(float f15) {
                    Ref$FloatRef ref$FloatRef2 = ref$FloatRef;
                    float f16 = ref$FloatRef2.element - f15;
                    ref$FloatRef2.element = f16;
                    function1.invoke(Float.valueOf(f16));
                }
            };
            this.L$0 = ref$FloatRef;
            this.label = 1;
            objB = c.b(cVar, q3, f13, f14, function2, this);
            if (objB != coroutineSingletons) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return obj;
        }
        Ref$FloatRef ref$FloatRef2 = (Ref$FloatRef) this.L$0;
        f.b(obj);
        ref$FloatRef = ref$FloatRef2;
        objB = obj;
        C0380h c0380h = (C0380h) objB;
        X1.b bVar2 = this.this$0.f8553a;
        float fFloatValue = ((Number) c0380h.b()).floatValue();
        o oVar2 = (o) bVar2.f5600b;
        int iK = oVar2.k();
        Oe.b bVar3 = oVar2.f9129e;
        int iM2 = oVar2.m() + iK;
        int iK2 = ((C0676f0) bVar3.c).k();
        int iB = androidx.compose.foundation.pager.b.b(oVar2, iM2);
        int size = oVar2.i().f9110a.size() / 2;
        int i11 = iK2;
        int i12 = iB;
        float f15 = Float.POSITIVE_INFINITY;
        float f16 = Float.NEGATIVE_INFINITY;
        while (true) {
            int i13 = iK2 - size;
            f10 = f11;
            if (i11 < (i13 < 0 ? 0 : i13)) {
                break;
            }
            androidx.compose.foundation.pager.b.d(oVar2.i());
            int i14 = oVar2.i().f9114f;
            int i15 = oVar2.i().f9112d;
            int i16 = oVar2.i().f9111b;
            float fE = com.bumptech.glide.c.e(i12, androidx.compose.foundation.pager.r.f9150d);
            if (fE <= f10 && fE > f16) {
                f16 = fE;
            }
            if (fE >= f10 && fE < f15) {
                f15 = fE;
            }
            i12 -= iM2;
            i11--;
            f11 = f10;
        }
        int i17 = iK2 + 1;
        int i18 = iB + iM2;
        while (true) {
            int i19 = iK2 + size;
            int iJ = oVar2.j() - 1;
            if (i19 > iJ) {
                i19 = iJ;
            }
            if (i17 > i19) {
                break;
            }
            androidx.compose.foundation.pager.b.d(oVar2.i());
            int i20 = oVar2.i().f9114f;
            int i21 = oVar2.i().f9112d;
            int i22 = oVar2.i().f9111b;
            float fE2 = com.bumptech.glide.c.e(i18, androidx.compose.foundation.pager.r.f9150d);
            if (fE2 >= f10 && fE2 < f15) {
                f15 = fE2;
            }
            if (fE2 <= f10 && fE2 > f16) {
                f16 = fE2;
            }
            i18 += iM2;
            i17++;
        }
        if (f16 == Float.NEGATIVE_INFINITY) {
            f16 = f15;
        }
        if (f15 == Float.POSITIVE_INFINITY) {
            f15 = f16;
        }
        Pair pair = new Pair(Float.valueOf(f16), Float.valueOf(f15));
        float fFloatValue2 = ((Number) pair.component1()).floatValue();
        float fFloatValue3 = ((Number) pair.component2()).floatValue();
        Orientation orientation = oVar2.i().f9113e;
        Orientation orientation2 = Orientation.Horizontal;
        boolean z10 = (orientation == orientation2 ? F.c.d(oVar2.n()) : F.c.e(oVar2.n())) < f10;
        float fD = (oVar2.i().f9113e == orientation2 ? F.c.d(oVar2.n()) : F.c.e(oVar2.n())) / oVar2.i().f9111b;
        float f17 = fD - ((int) fD);
        if (Math.abs(fFloatValue) < oVar2.f9139q.k0(d.f8557a)) {
            c = 0;
        } else {
            c = fFloatValue > f10 ? (char) 1 : (char) 2;
        }
        if (c == 0) {
            fFloatValue2 = Math.abs(f17) > 0.5f ? fFloatValue3 : fFloatValue3;
        } else if (c != 1) {
            if (c != 2) {
                fFloatValue2 = f10;
            }
        }
        float f18 = (fFloatValue2 == Float.POSITIVE_INFINITY || fFloatValue2 == Float.NEGATIVE_INFINITY) ? f10 : fFloatValue2;
        ref$FloatRef.element = f18;
        Q q6 = this.$this_fling;
        C0380h c0380hN = AbstractC0374b.n(c0380h, f10, f10, 30);
        O o3 = this.this$0.f8555d;
        final Function1 function3 = this.$onRemainingScrollOffsetUpdate;
        Function1 function4 = new Function1() { // from class: androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke(((Number) obj2).floatValue());
                return m.f33901a;
            }

            public final void invoke(float f19) {
                Ref$FloatRef ref$FloatRef3 = ref$FloatRef;
                float f20 = ref$FloatRef3.element - f19;
                ref$FloatRef3.element = f20;
                function3.invoke(Float.valueOf(f20));
            }
        };
        this.L$0 = null;
        this.label = 2;
        Object objB2 = d.b(q6, f18, f18, c0380hN, o3, function4, this);
        return objB2 == coroutineSingletons ? coroutineSingletons : objB2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super a> continuation) {
        return ((SnapFlingBehavior$fling$result$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
