package kotlin.reflect.jvm.internal.impl.storage;

import C4.C0171f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34803d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(k kVar, p051dc.a aVar, Object obj) {
        super(kVar, aVar);
        this.f34803d = obj;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.h
    public final C0171f d(boolean z10) {
        return new C0171f(this.f34803d, false, 13);
    }
}
