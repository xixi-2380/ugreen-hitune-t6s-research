package p129jc;

import java.lang.reflect.Method;
import kotlin.jvm.internal.h;
import p000a.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends p implements e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f33606g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Method method, Object obj) {
        super(method, false, 4);
        h.g(method, "method");
        this.f33606g = obj;
    }

    @Override // p129jc.p, p129jc.f
    public final Object call(Object[] args) {
        h.g(args, "args");
        b.q(this, args);
        return e(this.f33606g, args);
    }
}
