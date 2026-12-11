package p082g1;

import C4.AbstractC0166a;
import C4.G;
import Nb.A;
import Oc.i;
import Q3.g;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.KeyEvent;
import bleshadow.dagger.internal.b;
import com.bumptech.glide.d;
import com.quick.qt.commonsdk.statistics.AnalyticsConstants;
import com.startburst.sdk.common.utils.SignUtils;
import com.startburst.sdk.core.auth.callback.TokenReceivedCallback;
import com.startburst.sdk.core.auth.model.GetTokenResponseBean;
import com.swmansion.rnscreens.ChoreographerFrameCallbackC1383b;
import com.swmansion.rnscreens.Y;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.B;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.p;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.n;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.z;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeFlexibility;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.U;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.W;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.y;
import kotlin.sequences.f;
import p146l4.C2144h;
import p146l4.C2146j;
import p146l4.C2148l;
import p146l4.q;
import p146l4.u;
import p152lc.m;
import p152lc.o;
import p182o4.e;
import p268w0.t;
import p273wc.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements TokenReceivedCallback, b, A, u, g, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f30464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f30465b;
    public Object c;

    public /* synthetic */ c(Object obj, Serializable serializable, Object obj2) {
        this.c = obj;
        this.f30464a = serializable;
        this.f30465b = obj2;
    }

    public static boolean b(Editable editable, KeyEvent keyEvent, boolean z10) {
        p268w0.u[] uVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (uVarArr = (p268w0.u[]) editable.getSpans(selectionStart, selectionEnd, p268w0.u.class)) != null && uVarArr.length > 0) {
                for (p268w0.u uVar : uVarArr) {
                    int spanStart = editable.getSpanStart(uVar);
                    int spanEnd = editable.getSpanEnd(uVar);
                    if ((z10 && spanStart == selectionStart) || ((!z10 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0152  */
    /* JADX WARN: Code duplicated, block: B:99:0x0211  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v18, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r4v5, types: [kotlin.reflect.jvm.internal.impl.types.K] */
    public kotlin.reflect.jvm.internal.impl.types.A a(l lVar, a aVar, kotlin.reflect.jvm.internal.impl.types.A a2) {
        H hB;
        U2.a aVar2;
        H h10;
        kotlin.reflect.jvm.internal.impl.types.A a10;
        K kX;
        K k;
        Iterator it;
        List list;
        U2.a aVar3;
        boolean z10;
        Object f10;
        Object next;
        List listE1;
        c cVar;
        K k2;
        l lVar2;
        N nA;
        InterfaceC1964e interfaceC1964eC;
        Variance varianceF;
        c cVar2 = this;
        l lVar3 = lVar;
        a aVar4 = aVar;
        TypeUsage typeUsage = aVar4.f38254b;
        JavaTypeFlexibility javaTypeFlexibility = aVar4.c;
        boolean z11 = aVar4.f38256e;
        U2.a aVar5 = (U2.a) cVar2.f30464a;
        p266vc.a aVar6 = (p266vc.a) aVar5.f5075b;
        if (a2 == null || (hB = a2.r()) == null) {
            hB = AbstractC2018c.B(new p266vc.c(aVar5, lVar3, false));
        }
        n nVar = lVar3.f34113b;
        if (nVar == null) {
            lVar3.getClass();
            throw new UnsupportedOperationException("Type not found: " + lVar3.f34112a);
        }
        boolean z12 = false;
        if (nVar instanceof j) {
            j jVar = (j) nVar;
            a10 = null;
            kotlin.reflect.jvm.internal.impl.name.c cVarD = jVar.d();
            if (cVarD == null) {
                throw new AssertionError("Class type should have a FQ name: " + nVar);
            }
            if (z11 && cVarD.equals(p273wc.c.f38263a)) {
                m mVar = aVar6.f37980p;
                p152lc.l lVar4 = mVar.c;
                y property = m.f35696e[0];
                lVar4.getClass();
                h10 = hB;
                h.g(property, "property");
                kotlin.reflect.jvm.internal.impl.name.h hVarE = kotlin.reflect.jvm.internal.impl.name.h.e(d.k(property.getName()));
                aVar2 = aVar5;
                InterfaceC1966g interfaceC1966gD = ((Lc.n) mVar.f35698b.getValue()).d(hVarE, NoLookupLocation.FROM_REFLECTION);
                InterfaceC1964e interfaceC1964e = interfaceC1966gD instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gD : null;
                interfaceC1964eC = interfaceC1964e == null ? mVar.f35697a.C(new kotlin.reflect.jvm.internal.impl.name.b(o.f35756i, hVarE), kotlin.reflect.full.a.H(1)) : interfaceC1964e;
            } else {
                aVar2 = aVar5;
                h10 = hB;
                interfaceC1964eC = kotlin.reflect.jvm.internal.impl.builtins.jvm.e.c(cVarD, aVar6.f37979o.f());
                if (interfaceC1964eC == null) {
                    interfaceC1964eC = null;
                } else {
                    String str = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f33999a;
                    kotlin.reflect.jvm.internal.impl.name.e eVarG = Gc.e.g(interfaceC1964eC);
                    HashMap map = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.k;
                    if (map.containsKey(eVarG)) {
                        if (javaTypeFlexibility == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || typeUsage == TypeUsage.SUPERTYPE) {
                            interfaceC1964eC = kotlin.reflect.jvm.internal.impl.builtins.jvm.e.b(interfaceC1964eC);
                        } else {
                            yc.d dVar = (yc.d) s.M0(lVar3.c());
                            z zVar = dVar instanceof z ? (z) dVar : null;
                            if (zVar != null && zVar.c() != null) {
                                Type[] upperBounds = zVar.f34127a.getUpperBounds();
                                h.f(upperBounds, "getUpperBounds(...)");
                                if (h.b(p.v0(upperBounds), Object.class)) {
                                    kotlin.reflect.jvm.internal.impl.name.e eVarG2 = Gc.e.g(interfaceC1964eC);
                                    String str2 = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f33999a;
                                    kotlin.reflect.jvm.internal.impl.name.c cVar3 = (kotlin.reflect.jvm.internal.impl.name.c) map.get(eVarG2);
                                    if (cVar3 == null) {
                                        throw new IllegalArgumentException("Given class " + interfaceC1964eC + " is not a read-only collection");
                                    }
                                    InterfaceC1964e interfaceC1964eI = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.e(interfaceC1964eC).i(cVar3);
                                    h.f(interfaceC1964eI, "getBuiltInClassByFqName(...)");
                                    List parameters = interfaceC1964eI.x().getParameters();
                                    h.f(parameters, "getParameters(...)");
                                    Q q3 = (Q) s.M0(parameters);
                                    if (q3 != null && (varianceF = q3.F()) != null && varianceF != Variance.OUT_VARIANCE) {
                                        interfaceC1964eC = kotlin.reflect.jvm.internal.impl.builtins.jvm.e.b(interfaceC1964eC);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (interfaceC1964eC == null) {
                Y y6 = aVar6.k;
                y6.getClass();
                p056e1.h hVar = (p056e1.h) y6.f26121b;
                if (hVar == null) {
                    h.n("resolver");
                    throw null;
                }
                interfaceC1964eC = hVar.w(jVar);
            }
            if (interfaceC1964eC == null || (kX = interfaceC1964eC.x()) == null) {
                lVar3.getClass();
                throw new UnsupportedOperationException("Type not found: " + lVar3.f34112a);
            }
        } else {
            aVar2 = aVar5;
            h10 = hB;
            a10 = null;
            if (!(nVar instanceof x)) {
                throw new IllegalStateException("Unknown classifier kind: " + nVar);
            }
            Q qA = ((p266vc.e) cVar2.f30465b).a((x) nVar);
            kX = qA != null ? qA.x() : null;
        }
        if (kX == null) {
            return a10;
        }
        boolean z13 = (javaTypeFlexibility == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || z11 || typeUsage == TypeUsage.SUPERTYPE) ? false : true;
        if (h.b(a2 != null ? a2.s() : a10, kX) && !lVar3.d() && z13) {
            return a2.y(true);
        }
        boolean z14 = true;
        if (!lVar3.d()) {
            if (lVar3.c().isEmpty()) {
                List parameters2 = kX.getParameters();
                h.f(parameters2, "getParameters(...)");
                if (parameters2.isEmpty()) {
                    z14 = false;
                }
            } else {
                z14 = false;
            }
        }
        List<Q> parameters3 = kX.getParameters();
        h.f(parameters3, "getParameters(...)");
        if (z14) {
            ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(parameters3));
            for (Q q6 : parameters3) {
                if (kotlin.reflect.full.a.D(q6, a10, aVar4.f38257f)) {
                    nA = U.k(q6, aVar4);
                    lVar2 = lVar3;
                    k2 = kX;
                    cVar = cVar2;
                } else {
                    K k10 = kX;
                    cVar = cVar2;
                    k2 = k10;
                    lVar2 = lVar3;
                    nA = p273wc.e.a(q6, a.a(aVar, null, lVar2.d(), null, null, 59), (kotlin.reflect.jvm.internal.impl.load.java.z) cVar.c, new kotlin.reflect.jvm.internal.impl.types.y(aVar6.f37968a, new p273wc.b(cVar2, q6, aVar, k10, lVar3)));
                }
                arrayList.add(nA);
                aVar4 = aVar;
                cVar2 = cVar;
                lVar3 = lVar2;
                kX = k2;
                a10 = null;
            }
            k = kX;
            listE1 = arrayList;
        } else {
            k = kX;
            if (parameters3.size() != lVar3.c().size()) {
                ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(parameters3));
                Iterator it2 = parameters3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new F(i.c(ErrorTypeKind.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER, ((Q) it2.next()).getName().b())));
                }
                listE1 = s.e1(arrayList2);
            } else {
                r rVarK1 = s.k1(lVar3.c());
                ArrayList arrayList3 = new ArrayList(kotlin.collections.u.h0(rVarK1));
                Iterator it3 = rVarK1.iterator();
                while (true) {
                    B b10 = (B) it3;
                    if (b10.f33829b.hasNext()) {
                        kotlin.collections.A a11 = (kotlin.collections.A) b10.next();
                        int i3 = a11.f33826a;
                        yc.d dVar2 = (yc.d) a11.f33827b;
                        parameters3.size();
                        Q q10 = (Q) parameters3.get(i3);
                        a aVarR = G2.a.R(TypeUsage.COMMON, z12, null, 7);
                        h.d(q10);
                        if (dVar2 instanceof z) {
                            z zVar2 = (z) dVar2;
                            w wVarC = zVar2.c();
                            Type[] upperBounds2 = zVar2.f34127a.getUpperBounds();
                            h.f(upperBounds2, "getUpperBounds(...)");
                            Variance variance = !h.b(p.v0(upperBounds2), Object.class) ? Variance.OUT_VARIANCE : Variance.IN_VARIANCE;
                            if (wVarC == null || !(q10.F() == Variance.INVARIANT || variance == q10.F())) {
                                it = it3;
                                list = parameters3;
                                aVar3 = aVar2;
                                z10 = false;
                                f10 = U.k(q10, aVarR);
                            } else {
                                if (zVar2.c() == null) {
                                    throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren't supported");
                                }
                                aVar3 = aVar2;
                                Iterator it4 = new p266vc.c(aVar3, zVar2, false).iterator();
                                while (true) {
                                    f fVar = (f) it4;
                                    if (!fVar.hasNext()) {
                                        it = it3;
                                        list = parameters3;
                                        next = null;
                                        break;
                                    }
                                    next = fVar.next();
                                    p177nc.b bVar = (p177nc.b) next;
                                    kotlin.reflect.jvm.internal.impl.name.c[] cVarArr = kotlin.reflect.jvm.internal.impl.load.java.p.f34284b;
                                    it = it3;
                                    int length = cVarArr.length;
                                    list = parameters3;
                                    int i10 = 0;
                                    while (i10 < length) {
                                        int i11 = length;
                                        int i12 = i10;
                                        if (h.b(bVar.c(), cVarArr[i10])) {
                                            break;
                                        }
                                        i10 = i12 + 1;
                                        length = i11;
                                    }
                                    it3 = it;
                                    parameters3 = list;
                                }
                                p177nc.b bVar2 = (p177nc.b) next;
                                z10 = false;
                                AbstractC2037w abstractC2037wL = cVar2.l(wVarC, G2.a.R(TypeUsage.COMMON, false, null, 7));
                                if (bVar2 != null) {
                                    ArrayList arrayListQ0 = s.Q0(bVar2, abstractC2037wL.getAnnotations());
                                    abstractC2037wL = kotlin.reflect.full.a.S(abstractC2037wL, arrayListQ0.isEmpty() ? p177nc.f.f36174a : new p177nc.h(arrayListQ0, 0));
                                }
                                f10 = kotlin.reflect.full.a.q(abstractC2037wL, variance, q10);
                            }
                        } else {
                            it = it3;
                            list = parameters3;
                            aVar3 = aVar2;
                            z10 = false;
                            f10 = new F(cVar2.l(dVar2, aVarR), Variance.INVARIANT);
                        }
                        arrayList3.add(f10);
                        it3 = it;
                        parameters3 = list;
                        aVar2 = aVar3;
                        z12 = z10;
                    } else {
                        listE1 = s.e1(arrayList3);
                    }
                }
            }
        }
        return AbstractC2018c.t(listE1, h10, k, z13);
    }

    public Object c(y property) {
        h.g(property, "property");
        Function1 function1 = (Function1) this.c;
        Object objInvoke = ((p051dc.a) this.f30464a).invoke();
        p051dc.a aVar = (p051dc.a) this.f30465b;
        if (objInvoke != null) {
            return function1.invoke(objInvoke);
        }
        throw new IllegalStateException(aVar.invoke().toString());
    }

    public boolean d(CharSequence charSequence, int i3, int i10, t tVar) {
        if ((tVar.c & 3) == 0) {
            p268w0.f fVar = (p268w0.f) this.c;
            androidx.emoji2.text.flatbuffer.a aVarB = tVar.b();
            int iA = aVarB.a(8);
            if (iA != 0) {
                ((ByteBuffer) aVarB.f12731d).getShort(iA + aVarB.f12729a);
            }
            p268w0.c cVar = (p268w0.c) fVar;
            cVar.getClass();
            ThreadLocal threadLocal = p268w0.c.f38005b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb2 = (StringBuilder) threadLocal.get();
            sb2.setLength(0);
            while (i3 < i10) {
                sb2.append(charSequence.charAt(i3));
                i3++;
            }
            TextPaint textPaint = cVar.f38006a;
            String string = sb2.toString();
            int i11 = p093h0.d.f30718a;
            boolean zHasGlyph = textPaint.hasGlyph(string);
            int i12 = tVar.c & 4;
            tVar.c = zHasGlyph ? i12 | 2 : i12 | 1;
        }
        return (tVar.c & 3) == 2;
    }

    @Override // p182o4.e
    public int e(long j) {
        long[] jArr = (long[]) this.c;
        int iB = G.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    public void f(int i3, q qVar) {
        q qVarB;
        C2148l c2148l = (C2148l) this.c;
        if (qVar != null) {
            Object obj = qVar.f35603a;
            Object obj2 = c2148l.f35595n.f35588d;
            if (obj2 != null && obj2.equals(obj)) {
                obj = C2146j.f35587e;
            }
            qVarB = qVar.b(obj);
        } else {
            qVarB = null;
        }
        Q3.f fVar = (Q3.f) this.f30464a;
        if (fVar.f4200a != i3 || !G.a(fVar.f4201b, qVarB)) {
            this.f30464a = new Q3.f(c2148l.c.c, i3, qVarB);
        }
        Q3.f fVar2 = (Q3.f) this.f30465b;
        if (fVar2.f4200a == i3 && G.a(fVar2.f4201b, qVarB)) {
            return;
        }
        this.f30465b = new Q3.f(c2148l.f35561d.c, i3, qVarB);
    }

    public p146l4.m g(p146l4.m mVar) {
        long j = mVar.c;
        long j2 = mVar.f35602d;
        return (j == j && j2 == j2) ? mVar : new p146l4.m(mVar.f35600a, mVar.f35601b, j, j2);
    }

    @Override // p123j1.a
    public Object get() {
        return new g6.n((p113i6.s) ((p123j1.a) this.f30464a).get(), (g6.c) ((p123j1.a) this.f30465b).get(), (D1.e) ((p183o6.a) this.c).get());
    }

    @Override // p182o4.e
    public List h(long j) {
        List list = (List) this.f30464a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            long[] jArr = (long[]) this.f30465b;
            int i10 = i3 * 2;
            if (jArr[i10] <= j && j < jArr[i10 + 1]) {
                p290y4.c cVar = (p290y4.c) list.get(i3);
                p182o4.b bVar = cVar.f39330a;
                if (bVar.f36252e == -3.4028235E38f) {
                    arrayList2.add(cVar);
                } else {
                    arrayList.add(bVar);
                }
            }
        }
        Collections.sort(arrayList2, new A4.f(18));
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            p182o4.a aVarA = ((p290y4.c) arrayList2.get(i11)).f39330a.a();
            aVarA.f36237e = (-1) - i11;
            aVarA.f36238f = 1;
            arrayList.add(aVarA.a());
        }
        return arrayList;
    }

    public Object i(CharSequence charSequence, int i3, int i10, int i11, boolean z10, p268w0.m mVar) {
        int i12;
        char c;
        R.b bVar = new R.b((p268w0.q) ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i) this.f30465b).c);
        int iCodePointAt = Character.codePointAt(charSequence, i3);
        int i13 = 0;
        boolean zI = true;
        int iCharCount = i3;
        loop0: while (true) {
            i12 = iCharCount;
            while (true) {
                if (iCharCount < i10 && i13 < i11 && zI) {
                    SparseArray sparseArray = ((p268w0.q) bVar.f4372f).f38031a;
                    p268w0.q qVar = sparseArray == null ? null : (p268w0.q) sparseArray.get(iCodePointAt);
                    if (bVar.f4369b == 2) {
                        if (qVar != null) {
                            bVar.f4372f = qVar;
                            bVar.f4370d++;
                        } else {
                            if (iCodePointAt == 65038) {
                                bVar.d();
                            } else if (iCodePointAt != 65039) {
                                p268w0.q qVar2 = (p268w0.q) bVar.f4372f;
                                if (qVar2.f38032b != null) {
                                    if (bVar.f4370d != 1) {
                                        bVar.f4373g = qVar2;
                                        bVar.d();
                                    } else if (bVar.e()) {
                                        bVar.f4373g = (p268w0.q) bVar.f4372f;
                                        bVar.d();
                                    } else {
                                        bVar.d();
                                    }
                                    c = 3;
                                } else {
                                    bVar.d();
                                }
                            }
                            c = 1;
                        }
                        c = 2;
                    } else if (qVar == null) {
                        bVar.d();
                        c = 1;
                    } else {
                        bVar.f4369b = 2;
                        bVar.f4372f = qVar;
                        bVar.f4370d = 1;
                        c = 2;
                    }
                    bVar.c = iCodePointAt;
                    if (c == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i12)) + i12;
                        if (iCharCount >= i10) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i10) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c == 3) {
                        if (!z10 && d(charSequence, i12, iCharCount, ((p268w0.q) bVar.f4373g).f38032b)) {
                            break;
                        }
                        zI = mVar.i(charSequence, i12, iCharCount, ((p268w0.q) bVar.f4373g).f38032b);
                        i13++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (bVar.f4369b == 2 && ((p268w0.q) bVar.f4372f).f38032b != null && ((bVar.f4370d > 1 || bVar.e()) && i13 < i11 && zI && (z10 || !d(charSequence, i12, iCharCount, ((p268w0.q) bVar.f4372f).f38032b)))) {
            mVar.i(charSequence, i12, iCharCount, ((p268w0.q) bVar.f4372f).f38032b);
        }
        return mVar.getResult();
    }

    @Override // p146l4.u
    public void j(int i3, q qVar, C2144h c2144h, p146l4.m mVar, IOException iOException, boolean z10) {
        f(i3, qVar);
        ((Q3.f) this.f30464a).e(c2144h, g(mVar), iOException, z10);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035  */
    public W k(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i arrayType, a aVar, boolean z10) {
        PrimitiveType primitiveType;
        U2.a aVar2 = (U2.a) this.f30464a;
        p266vc.a aVar3 = (p266vc.a) aVar2.f5075b;
        h.g(arrayType, "arrayType");
        boolean z11 = aVar.f38256e;
        w wVar = arrayType.f34109b;
        kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.u uVar = wVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.u ? (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.u) wVar : null;
        if (uVar != null) {
            Class cls = uVar.f34120a;
            if (h.b(cls, Void.TYPE)) {
                primitiveType = null;
            } else {
                primitiveType = JvmPrimitiveType.get(cls.getName()).getPrimitiveType();
            }
        } else {
            primitiveType = null;
        }
        p266vc.c cVar = new p266vc.c(aVar2, arrayType, true);
        if (primitiveType == null) {
            AbstractC2037w abstractC2037wL = l(wVar, G2.a.R(TypeUsage.COMMON, z11, null, 6));
            if (z11) {
                return aVar3.f37979o.f().g(z10 ? Variance.OUT_VARIANCE : Variance.INVARIANT, abstractC2037wL, cVar);
            }
            return AbstractC2018c.e(aVar3.f37979o.f().g(Variance.INVARIANT, abstractC2037wL, cVar), aVar3.f37979o.f().g(Variance.OUT_VARIANCE, abstractC2037wL, cVar).y(true));
        }
        kotlin.reflect.jvm.internal.impl.types.A aP = aVar3.f37979o.f().p(primitiveType);
        AbstractC2037w abstractC2037wS = kotlin.reflect.full.a.S(aP, new p177nc.h(p.Q0(new p177nc.g[]{aP.getAnnotations(), cVar}), 1));
        h.e(abstractC2037wS, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        kotlin.reflect.jvm.internal.impl.types.A a2 = (kotlin.reflect.jvm.internal.impl.types.A) abstractC2037wS;
        return z11 ? a2 : AbstractC2018c.e(a2, a2.y(true));
    }

    public AbstractC2037w l(yc.d dVar, a aVar) {
        p266vc.a aVar2 = (p266vc.a) ((U2.a) this.f30464a).f5075b;
        if (dVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.u) {
            Class cls = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.u) dVar).f34120a;
            PrimitiveType primitiveType = h.b(cls, Void.TYPE) ? null : JvmPrimitiveType.get(cls.getName()).getPrimitiveType();
            return primitiveType != null ? aVar2.f37979o.f().r(primitiveType) : aVar2.f37979o.f().v();
        }
        boolean z10 = false;
        if (!(dVar instanceof l)) {
            if (dVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i) {
                return k((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i) dVar, aVar, false);
            }
            if (dVar instanceof z) {
                w wVarC = ((z) dVar).c();
                return wVarC != null ? l(wVarC, aVar) : aVar2.f37979o.f().n();
            }
            if (dVar == null) {
                return aVar2.f37979o.f().n();
            }
            throw new UnsupportedOperationException("Unsupported type: " + dVar);
        }
        l lVar = (l) dVar;
        if (!aVar.f38256e && aVar.f38254b != TypeUsage.SUPERTYPE) {
            z10 = true;
        }
        Type type = lVar.f34112a;
        boolean zD = lVar.d();
        if (!zD && !z10) {
            kotlin.reflect.jvm.internal.impl.types.A a2 = a(lVar, aVar, null);
            return a2 != null ? a2 : i.c(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, type.toString());
        }
        kotlin.reflect.jvm.internal.impl.types.A a10 = a(lVar, aVar.b(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND), null);
        if (a10 == null) {
            return i.c(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, type.toString());
        }
        kotlin.reflect.jvm.internal.impl.types.A a11 = a(lVar, aVar.b(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND), a10);
        if (a11 == null) {
            return i.c(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, type.toString());
        }
        return zD ? new p273wc.h(a10, a11) : AbstractC2018c.e(a10, a11);
    }

    @Override // p182o4.e
    public long m(int i3) {
        long[] jArr = (long[]) this.c;
        AbstractC0166a.e(i3 >= 0);
        AbstractC0166a.e(i3 < jArr.length);
        return jArr[i3];
    }

    @Override // Nb.A
    public void onError(Throwable th) {
        ((SequentialDisposable) this.f30464a).replace(((Nb.x) ((io.reactivex.rxjava3.internal.operators.single.c) this.c).c).f(new Ba.m(14, this, th), 0L, TimeUnit.MILLISECONDS));
    }

    @Override // Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        ((SequentialDisposable) this.f30464a).replace(bVar);
    }

    @Override // Nb.A
    public void onSuccess(Object obj) {
        ((SequentialDisposable) this.f30464a).replace(((Nb.x) ((io.reactivex.rxjava3.internal.operators.single.c) this.c).c).f(new Ba.m(15, this, obj), 1000L, TimeUnit.MILLISECONDS));
    }

    @Override // com.startburst.sdk.core.auth.callback.TokenReceivedCallback
    public void onTokenReceived(GetTokenResponseBean getTokenResponseBean) {
        e eVar = (e) this.c;
        if (getTokenResponseBean == null || TextUtils.isEmpty(getTokenResponseBean.getToken()) || eVar.f30472e == null) {
            return;
        }
        if (TextUtils.isEmpty(getTokenResponseBean.getToken())) {
            eVar.f30472e.onIotConnectFailure("token empty", -1003);
            return;
        }
        Oe.b.f3952n = getTokenResponseBean.getAppId();
        Oe.b.k = getTokenResponseBean.getToken();
        Oe.b.f3951m = getTokenResponseBean.getExpireTime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = String.format("appId=%s&token=%s&productKey=%s&deviceName=%s&timestamp=%d", Oe.b.f3952n, Oe.b.k, (String) this.f30464a, (String) this.f30465b, Long.valueOf(jCurrentTimeMillis));
        Oe.b.f3953o = SignUtils.hmacSHA256(Oe.b.f3950l, str);
        String str2 = e.j;
        StringBuilder sbS = D0.c.s("(onTokenReceived)signContent ==> ", str, ", AliLpImpl.deviceSecret ==> ");
        sbS.append(Oe.b.f3950l);
        sbS.append(", businessSign ==> ");
        sbS.append(Oe.b.f3953o);
        p169n2.a.b(str2, sbS.toString());
        Oe.a.f3941h = String.valueOf(jCurrentTimeMillis);
        if (!Oe.b.f3948h) {
            eVar.f30472e.onAuthentication();
            eVar.f30472e.onIotConnected();
            Oe.b.f3948h = true;
        }
        Ee.n.a().b(1001, eVar.f30469a);
    }

    @Override // com.startburst.sdk.core.auth.callback.TokenReceivedCallback
    public void onTokenReceivedFailed(int i3, String str) {
        ((e) this.c).f30472e.onIotConnectFailure(str, i3);
    }

    @Override // p182o4.e
    public int p() {
        return ((long[]) this.c).length;
    }

    @Override // p146l4.u
    public void t(int i3, q qVar, C2144h c2144h, p146l4.m mVar) {
        f(i3, qVar);
        ((Q3.f) this.f30464a).d(c2144h, g(mVar));
    }

    @Override // p146l4.u
    public void u(int i3, q qVar, C2144h c2144h, p146l4.m mVar) {
        f(i3, qVar);
        ((Q3.f) this.f30464a).c(c2144h, g(mVar));
    }

    @Override // p146l4.u
    public void v(int i3, q qVar, p146l4.m mVar) {
        f(i3, qVar);
        ((Q3.f) this.f30464a).b(g(mVar));
    }

    @Override // p146l4.u
    public void y(int i3, q qVar, C2144h c2144h, p146l4.m mVar) {
        f(i3, qVar);
        ((Q3.f) this.f30464a).f(c2144h, g(mVar));
    }

    public c() {
        this.f30464a = io.mimi.sdk.core.a.f31327a;
        this.f30465b = AnalyticsConstants.SDK_TYPE;
        this.c = io.mimi.sdk.core.a.f31328b;
    }

    public c(InterfaceC1967h classifierDescriptor, List arguments, c cVar) {
        h.g(classifierDescriptor, "classifierDescriptor");
        h.g(arguments, "arguments");
        this.f30464a = classifierDescriptor;
        this.f30465b = arguments;
        this.c = cVar;
    }

    public c(List list, EmptySet modulesWhoseInternalsAreVisible, EmptyList directExpectedByDependencies, EmptySet allExpectedByDependencies) {
        h.g(modulesWhoseInternalsAreVisible, "modulesWhoseInternalsAreVisible");
        h.g(directExpectedByDependencies, "directExpectedByDependencies");
        h.g(allExpectedByDependencies, "allExpectedByDependencies");
        this.f30464a = list;
        this.f30465b = modulesWhoseInternalsAreVisible;
        this.c = directExpectedByDependencies;
    }

    public c(com.ugreen.unisdk.h6magic.utlis.g gVar) {
        this.f30464a = gVar;
        this.f30465b = Choreographer.getInstance();
        this.c = new ChoreographerFrameCallbackC1383b(this, 2);
    }
}
