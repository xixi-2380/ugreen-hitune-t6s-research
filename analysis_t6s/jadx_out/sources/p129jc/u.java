package p129jc;

import java.lang.reflect.Method;
import kotlin.collections.p;
import kotlin.jvm.internal.h;
import p000a.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class u extends p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f33609g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(Method method, boolean z10, int i3, int i10) {
        super(method, z10, i3);
        this.f33609g = i10;
    }

    @Override // p129jc.p, p129jc.f
    public final Object call(Object[] args) {
        switch (this.f33609g) {
            case 0:
                h.g(args, "args");
                b.q(this, args);
                return e(args[0], args.length <= 1 ? new Object[0] : p.n0(args, 1, args.length));
            case 1:
                h.g(args, "args");
                b.q(this, args);
                d(p.v0(args));
                return e(null, args.length <= 1 ? new Object[0] : p.n0(args, 1, args.length));
            default:
                h.g(args, "args");
                b.q(this, args);
                return e(null, args);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Method method) {
        super(method, false, 6);
        this.f33609g = 0;
        h.g(method, "method");
    }
}
