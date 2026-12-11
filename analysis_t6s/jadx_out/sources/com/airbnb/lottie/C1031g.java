package com.airbnb.lottie;

/* JADX INFO: renamed from: com.airbnb.lottie.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1031g extends A3.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f14594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f14595f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1031g(Object obj, int i3) {
        super(16);
        this.f14594e = i3;
        this.f14595f = obj;
    }

    @Override // A3.a
    public final Object H0(J1.b bVar) {
        switch (this.f14594e) {
            case 0:
                return ((J1.d) this.f14595f).getValue();
            default:
                Float f10 = (Float) ((A3.a) this.f14595f).H0(bVar);
                if (f10 == null) {
                    return null;
                }
                return Float.valueOf(f10.floatValue() * 2.55f);
        }
    }
}
