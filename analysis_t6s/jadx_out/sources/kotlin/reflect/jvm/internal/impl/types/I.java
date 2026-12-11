package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class I extends AbstractC2018c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I f34827b = new I(0);
    public static final I c = new I(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I f34828d = new I(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34829a;

    public /* synthetic */ I(int i3) {
        this.f34829a = i3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2018c
    public final Pc.c C(J state, Pc.b type) {
        switch (this.f34829a) {
            case 0:
                kotlin.jvm.internal.h.g(state, "state");
                kotlin.jvm.internal.h.g(type, "type");
                return state.c.n(type);
            case 1:
                kotlin.jvm.internal.h.g(state, "state");
                kotlin.jvm.internal.h.g(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            default:
                kotlin.jvm.internal.h.g(state, "state");
                kotlin.jvm.internal.h.g(type, "type");
                return state.c.f(type);
        }
    }
}
