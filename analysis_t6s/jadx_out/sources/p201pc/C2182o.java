package p201pc;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.h;

/* JADX INFO: renamed from: pc.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2182o implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2183p f37251b;

    public /* synthetic */ C2182o(C2183p c2183p, int i3) {
        this.f37250a = i3;
        this.f37251b = c2183p;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f37250a) {
            case 0:
                h hVar = (h) obj;
                if (hVar != null) {
                    C2183p c2183p = this.f37251b;
                    return c2183p.j(hVar, c2183p.i().e(hVar, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
                }
                C2183p.h(8);
                throw null;
            default:
                h hVar2 = (h) obj;
                if (hVar2 != null) {
                    C2183p c2183p2 = this.f37251b;
                    return c2183p2.j(hVar2, c2183p2.i().c(hVar2, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
                }
                C2183p.h(4);
                throw null;
        }
    }
}
