package Oc;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ErrorTypeKind f3933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f3934b;
    public final String c;

    public h(ErrorTypeKind kind, String... formatParams) {
        kotlin.jvm.internal.h.g(kind, "kind");
        kotlin.jvm.internal.h.g(formatParams, "formatParams");
        this.f3933a = kind;
        this.f3934b = formatParams;
        String debugText = ErrorEntity.ERROR_TYPE.getDebugText();
        String debugMessage = kind.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.c = String.format(debugText, Arrays.copyOf(new Object[]{String.format(debugMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length))}, 1));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final InterfaceC1966g a() {
        i.f3935a.getClass();
        return i.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final boolean b() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final p152lc.i f() {
        return (p152lc.e) p152lc.e.f35682f.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final List getParameters() {
        return EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final Collection r() {
        return EmptyList.INSTANCE;
    }

    public final String toString() {
        return this.c;
    }
}
