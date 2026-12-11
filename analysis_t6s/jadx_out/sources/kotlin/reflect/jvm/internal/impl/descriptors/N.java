package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class N implements Mc.d, M {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final N f34063b = new N(0);
    public static final N c = new N(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34064a;

    public /* synthetic */ N(int i3) {
        this.f34064a = i3;
    }

    @Override // Mc.d
    public AbstractC2037w getType() {
        switch (this.f34064a) {
            case 2:
                throw new IllegalStateException("This method should not be called");
            case 3:
                throw new IllegalStateException("This method should not be called");
            default:
                throw new IllegalStateException("This method should not be called");
        }
    }

    public String toString() {
        switch (this.f34064a) {
            case 6:
                return "NO_SOURCE";
            default:
                return super.toString();
        }
    }
}
