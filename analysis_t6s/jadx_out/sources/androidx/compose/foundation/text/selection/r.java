package androidx.compose.foundation.text.selection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements InterfaceC0517j, kotlin.jvm.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p051dc.a f9471a;

    public r(p051dc.a aVar) {
        this.f9471a = aVar;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC0517j
    public final /* synthetic */ long a() {
        return ((F.c) this.f9471a.invoke()).f1553a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC0517j) || !(obj instanceof kotlin.jvm.internal.e)) {
            return false;
        }
        return kotlin.jvm.internal.h.b(this.f9471a, ((kotlin.jvm.internal.e) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.e
    public final kotlin.a getFunctionDelegate() {
        return this.f9471a;
    }

    public final int hashCode() {
        return this.f9471a.hashCode();
    }
}
