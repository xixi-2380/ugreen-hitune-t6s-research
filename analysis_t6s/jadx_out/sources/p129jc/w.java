package p129jc;

import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.h;
import p000a.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends y implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f33613d;

    public w(Method method, Object obj) {
        super(method, EmptyList.INSTANCE);
        this.f33613d = obj;
    }

    @Override // p129jc.f
    public final Object call(Object[] args) {
        h.g(args, "args");
        b.q(this, args);
        return this.f33614a.invoke(this.f33613d, Arrays.copyOf(args, args.length));
    }
}
