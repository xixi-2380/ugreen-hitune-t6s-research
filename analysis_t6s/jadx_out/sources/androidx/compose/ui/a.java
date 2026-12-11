package androidx.compose.ui;

import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f11015a = new f(-1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f11016b = new f(1.0f);

    public static final boolean a(Object obj, Object obj2) {
        return obj.getClass() == obj2.getClass();
    }

    public static final p b(p pVar, Function1 function1, p051dc.o oVar) {
        return pVar.f0(new k(function1, oVar));
    }

    public static final p c(InterfaceC0683j interfaceC0683j, p pVar) {
        if (pVar.m(new Function1() { // from class: androidx.compose.ui.ComposedModifierKt$materialize$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(n nVar) {
                return Boolean.valueOf(!(nVar instanceof k));
            }
        })) {
            return pVar;
        }
        final C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(1219399079);
        p pVar2 = (p) pVar.j(m.f11532a, new Function2() { // from class: androidx.compose.ui.ComposedModifierKt$materialize$result$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final p invoke(p pVar3, n nVar) {
                boolean z10 = nVar instanceof k;
                p pVarC = nVar;
                if (z10) {
                    p051dc.o oVar = ((k) nVar).c;
                    kotlin.jvm.internal.h.e(oVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
                    kotlin.jvm.internal.n.e(3, oVar);
                    pVarC = a.c(c0691n, (p) oVar.invoke(m.f11532a, c0691n, 0));
                }
                return pVar3.f0(pVarC);
            }
        });
        c0691n.q(false);
        return pVar2;
    }

    public static final Object d(AtomicReference atomicReference, Function1 function1, Function2 function2, ContinuationImpl continuationImpl) {
        return D.l(new SessionMutex$withSessionCancellingPrevious$2(function1, atomicReference, function2, null), continuationImpl);
    }
}
