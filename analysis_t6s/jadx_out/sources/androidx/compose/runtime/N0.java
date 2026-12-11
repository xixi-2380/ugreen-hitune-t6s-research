package androidx.compose.runtime;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class N0 implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0692n0 f10653b;

    public /* synthetic */ N0(InterfaceC0692n0 interfaceC0692n0, int i3) {
        this.f10652a = i3;
        this.f10653b = interfaceC0692n0;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.f10652a) {
            case 0:
                ((C0694o0) this.f10653b).setValue(obj);
                break;
            default:
                ((C0694o0) this.f10653b).setValue(obj);
                break;
        }
        return kotlin.m.f33901a;
    }
}
