package p129jc;

import java.util.Arrays;
import kotlin.collections.p;
import kotlin.jvm.internal.h;
import p000a.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class x extends y {
    @Override // p129jc.f
    public final Object call(Object[] args) {
        h.g(args, "args");
        b.q(this, args);
        Object obj = args[0];
        Object[] objArrN0 = args.length <= 1 ? new Object[0] : p.n0(args, 1, args.length);
        return this.f33614a.invoke(obj, Arrays.copyOf(objArrN0, objArrN0.length));
    }
}
