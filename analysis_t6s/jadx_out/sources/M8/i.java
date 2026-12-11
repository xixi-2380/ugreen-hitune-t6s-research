package M8;

import Z5.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements Ob.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f3433b = new i(0);
    public static final i c = new i(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3434a;

    public /* synthetic */ i(int i3) {
        this.f3434a = i3;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        switch (this.f3434a) {
            case 0:
                return Integer.valueOf(((Number) obj).intValue() - 3);
            default:
                l it = (l) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return Boolean.valueOf(it.f6621a);
        }
    }
}
