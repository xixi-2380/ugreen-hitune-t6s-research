package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends AbstractC2030o {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(A a2, int i3) {
        super(a2);
        this.c = i3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n
    public final AbstractC2029n X(A a2) {
        switch (this.c) {
            case 0:
                return new z(a2, 0);
            default:
                return new z(a2, 1);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n, kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final boolean t() {
        switch (this.c) {
            case 0:
                return false;
            default:
                return true;
        }
    }
}
