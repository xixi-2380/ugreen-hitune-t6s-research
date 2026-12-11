package androidx.compose.material.ripple;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.C0373a;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.T;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.C2128q;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F.c f9747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9748b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f9749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Float f9750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F.c f9751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0373a f9752g = AbstractC0374b.a(CropImageView.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0373a f9753h = AbstractC0374b.a(CropImageView.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0373a f9754i = AbstractC0374b.a(CropImageView.DEFAULT_ASPECT_RATIO);
    public final C2128q j;
    public final C0682i0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0682i0 f9755l;

    public g(F.c cVar, float f10, boolean z10) {
        this.f9747a = cVar;
        this.f9748b = f10;
        this.c = z10;
        C2128q c2128q = new C2128q(true);
        c2128q.U(null);
        this.j = c2128q;
        Boolean bool = Boolean.FALSE;
        T t3 = T.f10671f;
        this.k = C0663c.J(bool, t3);
        this.f9755l = C0663c.J(bool, t3);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    /* JADX WARN: Code duplicated, block: B:35:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        RippleAnimation$animate$1 rippleAnimation$animate$1;
        g gVar;
        Object objL;
        if (continuationImpl instanceof RippleAnimation$animate$1) {
            rippleAnimation$animate$1 = (RippleAnimation$animate$1) continuationImpl;
            int i3 = rippleAnimation$animate$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rippleAnimation$animate$1.label = i3 - Integer.MIN_VALUE;
            } else {
                rippleAnimation$animate$1 = new RippleAnimation$animate$1(this, continuationImpl);
            }
        } else {
            rippleAnimation$animate$1 = new RippleAnimation$animate$1(this, continuationImpl);
        }
        Object obj = rippleAnimation$animate$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = rippleAnimation$animate$1.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i10 == 0) {
            kotlin.f.b(obj);
            rippleAnimation$animate$1.L$0 = this;
            rippleAnimation$animate$1.label = 1;
            Object objL2 = D.l(new RippleAnimation$fadeIn$2(this, null), rippleAnimation$animate$1);
            if (objL2 != coroutineSingletons) {
                objL2 = mVar;
            }
            if (objL2 != coroutineSingletons) {
                gVar = this;
            }
            return coroutineSingletons;
        }
        if (i10 == 1) {
            gVar = (g) rippleAnimation$animate$1.L$0;
            kotlin.f.b(obj);
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                return mVar;
            }
            gVar = (g) rippleAnimation$animate$1.L$0;
            kotlin.f.b(obj);
        }
        rippleAnimation$animate$1.L$0 = null;
        rippleAnimation$animate$1.label = 3;
        gVar.getClass();
        objL = D.l(new RippleAnimation$fadeOut$2(gVar, null), rippleAnimation$animate$1);
        if (objL != coroutineSingletons) {
            objL = mVar;
        }
        if (objL != coroutineSingletons) {
            return coroutineSingletons;
        }
        return mVar;
        gVar.k.setValue(Boolean.TRUE);
        C2128q c2128q = gVar.j;
        rippleAnimation$animate$1.L$0 = gVar;
        rippleAnimation$animate$1.label = 2;
        if (c2128q.A(rippleAnimation$animate$1) != coroutineSingletons) {
            rippleAnimation$animate$1.L$0 = null;
            rippleAnimation$animate$1.label = 3;
            gVar.getClass();
            objL = D.l(new RippleAnimation$fadeOut$2(gVar, null), rippleAnimation$animate$1);
            if (objL != coroutineSingletons) {
                objL = mVar;
            }
            if (objL != coroutineSingletons) {
                return mVar;
            }
        }
        return coroutineSingletons;
    }
}
