package androidx.compose.runtime.saveable;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.L0;
import androidx.compose.runtime.T;
import com.google.common.reflect.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.n;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final String a(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final X1.b b(Function1 function1, final Function2 function2) {
        Function2 function3 = new Function2() { // from class: androidx.compose.runtime.saveable.ListSaverKt$listSaver$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(l lVar, Object obj) {
                g gVar;
                List list = (List) function2.invoke(lVar, obj);
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Object obj2 = list.get(i3);
                    if (obj2 != null && (gVar = ((b) lVar).f10880b) != null && !gVar.c(obj2)) {
                        throw new IllegalArgumentException("item can't be saved");
                    }
                }
                if (list.isEmpty()) {
                    return null;
                }
                return new ArrayList(list);
            }
        };
        kotlin.jvm.internal.h.e(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, Original of androidx.compose.runtime.saveable.ListSaverKt.listSaver?>");
        n.e(1, function1);
        X1.b bVar = k.f10893a;
        return new X1.b(15, function3, function1);
    }

    public static final InterfaceC0662b0 c(Object[] objArr, final j jVar, p051dc.a aVar, InterfaceC0683j interfaceC0683j) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        kotlin.jvm.internal.h.e(jVar, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver, kotlin.Any>");
        Function2 function2 = new Function2() { // from class: androidx.compose.runtime.saveable.RememberSaveableKt$mutableStateSaver$1$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final InterfaceC0662b0 invoke(l lVar, InterfaceC0662b0 interfaceC0662b0) {
                if (!(interfaceC0662b0 instanceof androidx.compose.runtime.snapshots.n)) {
                    throw new IllegalArgumentException("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
                }
                Object objE = jVar.e(lVar, interfaceC0662b0.getValue());
                if (objE == null) {
                    return null;
                }
                L0 l0C = ((androidx.compose.runtime.snapshots.n) interfaceC0662b0).c();
                kotlin.jvm.internal.h.e(l0C, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>");
                return C0663c.J(objE, l0C);
            }
        };
        Function1 function1 = new Function1() { // from class: androidx.compose.runtime.saveable.RememberSaveableKt$mutableStateSaver$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final InterfaceC0662b0 invoke(InterfaceC0662b0 interfaceC0662b0) {
                Object objI;
                if (!(interfaceC0662b0 instanceof androidx.compose.runtime.snapshots.n)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (interfaceC0662b0.getValue() != null) {
                    j jVar2 = jVar;
                    Object value = interfaceC0662b0.getValue();
                    kotlin.jvm.internal.h.d(value);
                    objI = jVar2.i(value);
                } else {
                    objI = null;
                }
                L0 l0C = ((androidx.compose.runtime.snapshots.n) interfaceC0662b0).c();
                kotlin.jvm.internal.h.e(l0C, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver$lambda$3?>");
                return C0663c.J(objI, l0C);
            }
        };
        X1.b bVar = k.f10893a;
        return (InterfaceC0662b0) d(objArrCopyOf, new X1.b(15, function2, function1), aVar, interfaceC0683j, 0, 0);
    }

    public static final Object d(Object[] objArr, j jVar, p051dc.a aVar, InterfaceC0683j interfaceC0683j, int i3, int i10) {
        Object[] objArr2;
        final Object obj;
        Object objD;
        if ((i10 & 2) != 0) {
            jVar = k.f10893a;
            kotlin.jvm.internal.h.e(jVar, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.SaverKt.autoSaver, kotlin.Any>");
        }
        final j jVar2 = jVar;
        C0691n c0691n = (C0691n) interfaceC0683j;
        int i11 = c0691n.f10798P;
        F0.a.l(36);
        final String string = Integer.toString(i11, 36);
        kotlin.jvm.internal.h.f(string, "toString(this, checkRadix(radix))");
        kotlin.jvm.internal.h.e(jVar2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        final g gVar = (g) c0691n.k(i.f10892a);
        Object objJ = c0691n.J();
        T t3 = C0681i.f10754a;
        if (objJ == t3) {
            Object objI = (gVar == null || (objD = gVar.d(string)) == null) ? null : jVar2.i(objD);
            if (objI == null) {
                objI = aVar.invoke();
            }
            objArr2 = objArr;
            b bVar = new b(jVar2, gVar, string, objI, objArr2);
            c0691n.d0(bVar);
            objJ = bVar;
        } else {
            objArr2 = objArr;
        }
        final b bVar2 = (b) objJ;
        Object objInvoke = Arrays.equals(objArr2, bVar2.f10882e) ? bVar2.f10881d : null;
        if (objInvoke == null) {
            objInvoke = aVar.invoke();
        }
        boolean zH = c0691n.h(bVar2) | (((i3 & 112) ^ 48) > 32 && c0691n.h(jVar2)) | c0691n.h(gVar) | c0691n.f(string) | c0691n.h(objInvoke) | c0691n.h(objArr2);
        Object objJ2 = c0691n.J();
        if (zH || objJ2 == t3) {
            final Object[] objArr3 = objArr2;
            obj = objInvoke;
            p051dc.a aVar2 = new p051dc.a() { // from class: androidx.compose.runtime.saveable.RememberSaveableKt$rememberSaveable$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m285invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m285invoke() {
                    boolean z10;
                    b bVar3 = bVar2;
                    j jVar3 = jVar2;
                    g gVar2 = gVar;
                    String str = string;
                    Object obj2 = obj;
                    Object[] objArr4 = objArr3;
                    boolean z11 = true;
                    if (bVar3.f10880b != gVar2) {
                        bVar3.f10880b = gVar2;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (kotlin.jvm.internal.h.b(bVar3.c, str)) {
                        z11 = z10;
                    } else {
                        bVar3.c = str;
                    }
                    bVar3.f10879a = jVar3;
                    bVar3.f10881d = obj2;
                    bVar3.f10882e = objArr4;
                    f fVar = bVar3.f10883f;
                    if (fVar == null || !z11) {
                        return;
                    }
                    ((x) fVar).I();
                    bVar3.f10883f = null;
                    bVar3.a();
                }
            };
            c0691n.d0(aVar2);
            objJ2 = aVar2;
        } else {
            obj = objInvoke;
        }
        C0663c.g((p051dc.a) objJ2, c0691n);
        return obj;
    }

    public static final e e(InterfaceC0683j interfaceC0683j) throws Throwable {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.T(-796080049);
        e eVar = (e) d(new Object[0], e.f10887d, new p051dc.a() { // from class: androidx.compose.runtime.saveable.SaveableStateHolderKt$rememberSaveableStateHolder$1
            @Override // p051dc.a
            public final e invoke() {
                return new e(new LinkedHashMap());
            }
        }, c0691n, 3072, 4);
        eVar.c = (g) c0691n.k(i.f10892a);
        c0691n.q(false);
        return eVar;
    }
}
