package androidx.compose.animation;

import androidx.compose.animation.core.W;
import androidx.compose.runtime.C0694o0;
import androidx.compose.runtime.InterfaceC0692n0;
import androidx.compose.runtime.Q0;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: renamed from: androidx.compose.animation.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0407m implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0692n0 f8288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W f8289b;
    public final /* synthetic */ Q0 c;

    public C0407m(InterfaceC0692n0 interfaceC0692n0, W w, Q0 q3) {
        this.f8288a = interfaceC0692n0;
        this.f8289b = w;
        this.c = q3;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        boolean zBooleanValue;
        if (((Boolean) obj).booleanValue()) {
            Function2 function2 = (Function2) this.c.getValue();
            W w = this.f8289b;
            zBooleanValue = ((Boolean) function2.invoke(w.b(), w.c.getValue())).booleanValue();
        } else {
            zBooleanValue = false;
        }
        ((C0694o0) this.f8288a).setValue(Boolean.valueOf(zBooleanValue));
        return kotlin.m.f33901a;
    }
}
