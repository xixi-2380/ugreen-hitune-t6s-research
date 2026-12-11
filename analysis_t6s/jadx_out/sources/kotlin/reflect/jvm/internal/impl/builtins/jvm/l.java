package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f34028b;

    public /* synthetic */ l(p pVar, int i3) {
        this.f34027a = i3;
        this.f34028b = pVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f34027a) {
            case 0:
                List listH = kotlin.reflect.full.a.H(p177nc.d.a(this.f34028b.f34033a.f37315e, "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", "", "WARNING"));
                return listH.isEmpty() ? p177nc.f.f36174a : new p177nc.h(listH, 0);
            default:
                return this.f34028b.f34033a.f37315e.e();
        }
    }
}
