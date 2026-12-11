package androidx.compose.foundation.text;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: renamed from: androidx.compose.foundation.text.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0501h implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f9239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.input.x f9240b;
    public final /* synthetic */ androidx.compose.foundation.text.selection.N c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.input.l f9241d;

    public C0501h(I i3, androidx.compose.ui.text.input.x xVar, androidx.compose.foundation.text.selection.N n6, androidx.compose.ui.text.input.l lVar) {
        this.f9239a = i3;
        this.f9240b = xVar;
        this.c = n6;
        this.f9241d = lVar;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.compose.ui.text.input.D] */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        I i3 = this.f9239a;
        if (zBooleanValue && i3.b()) {
            androidx.compose.foundation.text.selection.N n6 = this.c;
            androidx.compose.ui.text.input.w wVarJ = n6.j();
            androidx.compose.ui.text.input.q qVar = n6.f9412b;
            androidx.compose.ui.text.input.i iVar = i3.f9200d;
            Function1 function1 = i3.f9214t;
            Function1 function2 = i3.f9215u;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ?? C9 = this.f9240b.c(wVarJ, this.f9241d, new TextFieldDelegate$Companion$restartInput$1(iVar, function1, ref$ObjectRef), function2);
            ref$ObjectRef.element = C9;
            i3.f9201e = C9;
            AbstractC0498e.t(i3, wVarJ, qVar);
        } else {
            AbstractC0498e.j(i3);
        }
        return kotlin.m.f33901a;
    }
}
