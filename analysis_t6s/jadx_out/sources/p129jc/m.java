package p129jc;

import java.lang.reflect.Field;
import kotlin.collections.p;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends p implements e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f33602g;

    public m(Field field, boolean z10, Object obj) {
        super(field, z10, false);
        this.f33602g = obj;
    }

    @Override // p129jc.p, p129jc.f
    public final Object call(Object[] args) throws IllegalAccessException {
        h.g(args, "args");
        c(args);
        ((Field) this.f33610a).set(this.f33602g, p.u0(args));
        return kotlin.m.f33901a;
    }
}
