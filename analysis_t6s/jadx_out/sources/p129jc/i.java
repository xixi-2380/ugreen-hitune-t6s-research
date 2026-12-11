package p129jc;

import java.lang.reflect.Field;
import kotlin.jvm.internal.h;
import p000a.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends l implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f33600e;

    public i(Field field, Object obj) {
        super(field, false);
        this.f33600e = obj;
    }

    @Override // p129jc.l, p129jc.f
    public final Object call(Object[] args) {
        h.g(args, "args");
        b.q(this, args);
        return ((Field) this.f33610a).get(this.f33600e);
    }
}
