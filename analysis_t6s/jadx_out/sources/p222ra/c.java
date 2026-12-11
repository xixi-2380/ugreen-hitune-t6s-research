package p222ra;

import Gc.o;
import Oc.g;
import Pc.b;
import android.animation.ValueAnimator;
import android.util.Log;
import android.view.animation.DecelerateInterpolator;
import android.widget.OverScroller;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.ugreen.common.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.C1985a;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.G;
import kotlin.reflect.jvm.internal.impl.load.java.s;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlin.reflect.jvm.internal.impl.name.e;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2032q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.U;
import p177nc.a;
import p307zc.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements OnWatchOpCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f37527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f37528b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f37529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f37530e;

    public c(a aVar, boolean z10, U2.a containerContext, AnnotationQualifierApplicabilityType containerApplicabilityType, boolean z11) {
        h.g(containerContext, "containerContext");
        h.g(containerApplicabilityType, "containerApplicabilityType");
        this.c = aVar;
        this.f37527a = z10;
        this.f37529d = containerContext;
        this.f37530e = containerApplicabilityType;
        this.f37528b = z11;
    }

    public static void b(Object obj, ArrayList arrayList, o oVar) {
        arrayList.add(obj);
        Iterable iterable = (Iterable) oVar.invoke(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                b(it.next(), arrayList, oVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    /* JADX WARN: Code duplicated, block: B:64:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[LOOP:3: B:26:0x005c->B:65:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x007c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Iterable, java.util.Collection] */
    public static f c(Q q3) {
        ?? arrayList;
        AbstractC2037w abstractC2037wF;
        NullabilityQualifier nullabilityQualifier;
        h.g(q3, "<this>");
        if (!(q3 instanceof G)) {
            return null;
        }
        List<b> upperBounds = q3.getUpperBounds();
        h.f(upperBounds, "getUpperBounds(...)");
        if (upperBounds.isEmpty()) {
            return null;
        }
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            if (!kotlin.reflect.jvm.internal.impl.types.checker.h.B((b) it.next())) {
                if (upperBounds.isEmpty()) {
                    if (upperBounds.isEmpty()) {
                        return null;
                    }
                    for (b bVar : upperBounds) {
                        h.g(bVar, "<this>");
                        if (AbstractC2018c.f((AbstractC2037w) bVar) != null) {
                            arrayList = new ArrayList();
                            for (b bVar2 : upperBounds) {
                                h.g(bVar2, "<this>");
                                abstractC2037wF = AbstractC2018c.f((AbstractC2037w) bVar2);
                                if (abstractC2037wF != null) {
                                    arrayList.add(abstractC2037wF);
                                }
                            }
                        }
                    }
                    return null;
                }
                Iterator it2 = upperBounds.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        if (upperBounds.isEmpty()) {
                            return null;
                        }
                        while (r1.hasNext()) {
                            h.g(bVar, "<this>");
                            if (AbstractC2018c.f((AbstractC2037w) bVar) != null) {
                                arrayList = new ArrayList();
                                while (r2.hasNext()) {
                                    h.g(bVar2, "<this>");
                                    abstractC2037wF = AbstractC2018c.f((AbstractC2037w) bVar2);
                                    if (abstractC2037wF != null) {
                                        arrayList.add(abstractC2037wF);
                                    }
                                }
                            }
                        }
                        return null;
                    }
                    if (e((b) it2.next()) != null) {
                        arrayList = upperBounds;
                    }
                }
                if (arrayList.isEmpty()) {
                    nullabilityQualifier = NullabilityQualifier.NULLABLE;
                    break;
                }
                Iterator it3 = arrayList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        nullabilityQualifier = NullabilityQualifier.NULLABLE;
                        break;
                    }
                    if (!kotlin.reflect.jvm.internal.impl.types.checker.h.H((b) it3.next())) {
                        nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                        break;
                    }
                }
                return new f(nullabilityQualifier, arrayList != upperBounds);
            }
        }
        return null;
    }

    public static e d(A a2) {
        g gVar = U.f34845a;
        InterfaceC1966g interfaceC1966gA = a2.s().a();
        InterfaceC1964e interfaceC1964e = interfaceC1966gA instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gA : null;
        if (interfaceC1964e != null) {
            return Gc.e.g(interfaceC1964e);
        }
        return null;
    }

    public static NullabilityQualifier e(b bVar) {
        A aH;
        A aH2;
        h.g(bVar, "<this>");
        AbstractC2032q abstractC2032qG = kotlin.reflect.jvm.internal.impl.types.checker.h.g(bVar);
        if (abstractC2032qG == null || (aH = kotlin.reflect.jvm.internal.impl.types.checker.h.N(abstractC2032qG)) == null) {
            aH = kotlin.reflect.jvm.internal.impl.types.checker.h.h(bVar);
            h.d(aH);
        }
        if (kotlin.reflect.jvm.internal.impl.types.checker.h.F(aH)) {
            return NullabilityQualifier.NULLABLE;
        }
        AbstractC2032q abstractC2032qG2 = kotlin.reflect.jvm.internal.impl.types.checker.h.g(bVar);
        if (abstractC2032qG2 == null || (aH2 = kotlin.reflect.jvm.internal.impl.types.checker.h.Y(abstractC2032qG2)) == null) {
            aH2 = kotlin.reflect.jvm.internal.impl.types.checker.h.h(bVar);
            h.d(aH2);
        }
        if (kotlin.reflect.jvm.internal.impl.types.checker.h.F(aH2)) {
            return null;
        }
        return NullabilityQualifier.NOT_NULL;
    }

    public void a() {
        z zVar;
        h("checkInitValue : isInitOTAOK = " + this.f37527a + ", isInitWatchOK = " + this.f37528b);
        if ((this.f37527a || this.f37528b) && (zVar = (z) this.f37529d) != null) {
            ((p185oa.b) zVar.f34331b).getClass();
            p185oa.b.b("JLSDKPlugin init() OK 。。。。。。 ");
            ((com.ugreen.unisdk.h6magic.utlis.a) zVar.c).e();
        }
    }

    public void f() {
        ((com.github.barteksc.pdfviewer.f) this.c).getScrollHandle();
    }

    public void g(boolean z10) {
        h("setInitWatchOK : isInitWatchOK = " + this.f37528b + ", " + z10);
        if (this.f37528b != z10) {
            this.f37528b = z10;
            a();
        }
    }

    public void h(String log) {
        h.g(log, "log");
        String str = (String) this.c;
        if (str != null) {
            str.length();
        }
        Log.e(str, log);
        boolean z10 = l.f27667a;
        com.tencent.mars.xlog.Log.e(str, log);
    }

    public void i(float f10, float f11) {
        l();
        this.f37529d = ValueAnimator.ofFloat(f10, f11);
        com.github.barteksc.pdfviewer.a aVar = new com.github.barteksc.pdfviewer.a(this, 0);
        ((ValueAnimator) this.f37529d).setInterpolator(new DecelerateInterpolator());
        ((ValueAnimator) this.f37529d).addUpdateListener(aVar);
        ((ValueAnimator) this.f37529d).addListener(aVar);
        ((ValueAnimator) this.f37529d).setDuration(400L);
        ((ValueAnimator) this.f37529d).start();
    }

    public void j(float f10, float f11) {
        l();
        this.f37529d = ValueAnimator.ofFloat(f10, f11);
        com.github.barteksc.pdfviewer.a aVar = new com.github.barteksc.pdfviewer.a(this, 1);
        ((ValueAnimator) this.f37529d).setInterpolator(new DecelerateInterpolator());
        ((ValueAnimator) this.f37529d).addUpdateListener(aVar);
        ((ValueAnimator) this.f37529d).addListener(aVar);
        ((ValueAnimator) this.f37529d).setDuration(400L);
        ((ValueAnimator) this.f37529d).start();
    }

    public void k(float f10, float f11, float f12, float f13) {
        l();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f12, f13);
        this.f37529d = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        com.github.barteksc.pdfviewer.b bVar = new com.github.barteksc.pdfviewer.b(this, f10, f11);
        ((ValueAnimator) this.f37529d).addUpdateListener(bVar);
        ((ValueAnimator) this.f37529d).addListener(bVar);
        ((ValueAnimator) this.f37529d).setDuration(400L);
        ((ValueAnimator) this.f37529d).start();
    }

    public void l() {
        ValueAnimator valueAnimator = (ValueAnimator) this.f37529d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f37529d = null;
        }
        this.f37527a = false;
        ((OverScroller) this.f37530e).forceFinished(true);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.Lazy] */
    public ArrayList m(b bVar) {
        U2.a aVar = (U2.a) this.f37529d;
        s sVar = (s) aVar.f5077e.getValue();
        C1985a c1985a = ((p266vc.a) aVar.f5075b).f37981q;
        h.g(bVar, "<this>");
        p307zc.a aVar2 = new p307zc.a(bVar, c1985a.b(sVar, ((AbstractC2037w) bVar).getAnnotations()), null);
        o oVar = new o(this, 24);
        ArrayList arrayList = new ArrayList(1);
        b(aVar2, arrayList, oVar);
        return arrayList;
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
    public void onFailed(BaseError baseError) {
        h("拉取表盘文件失败: " + (baseError != null ? baseError.getMessage() : null));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
    public void onSuccess(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        if (arrayList == null || arrayList.isEmpty()) {
            h("无表盘文件");
        }
    }
}
