package androidx.compose.runtime;

/* JADX INFO: renamed from: androidx.compose.runtime.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0694o0 implements InterfaceC0692n0, InterfaceC0662b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.h f10820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0662b0 f10821b;

    public C0694o0(InterfaceC0662b0 interfaceC0662b0, kotlin.coroutines.h hVar) {
        this.f10820a = hVar;
        this.f10821b = interfaceC0662b0;
    }

    @Override // kotlinx.coroutines.B
    public final kotlin.coroutines.h J() {
        return this.f10820a;
    }

    @Override // androidx.compose.runtime.Q0
    public final Object getValue() {
        return this.f10821b.getValue();
    }

    @Override // androidx.compose.runtime.InterfaceC0662b0
    public final void setValue(Object obj) {
        this.f10821b.setValue(obj);
    }
}
