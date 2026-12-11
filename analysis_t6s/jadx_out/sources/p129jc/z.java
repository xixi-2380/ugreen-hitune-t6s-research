package p129jc;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class z implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f33616a = new z();

    @Override // p129jc.f
    public final List a() {
        return EmptyList.INSTANCE;
    }

    @Override // p129jc.f
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // p129jc.f
    public final Object call(Object[] args) {
        h.g(args, "args");
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }

    @Override // p129jc.f
    public final Type getReturnType() {
        Class TYPE = Void.TYPE;
        h.f(TYPE, "TYPE");
        return TYPE;
    }
}
