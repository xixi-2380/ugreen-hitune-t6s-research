package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements n, p, o {
    public static final m c = new m(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f34766d = new m(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f34767e = new m(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f34768f = new m(3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f34769g = new m(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34770b;

    public /* synthetic */ m(int i3) {
        this.f34770b = i3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.o
    public void b(InterfaceC1962c interfaceC1962c) {
        if (interfaceC1962c == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1", "reportCannotInferVisibility"));
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.p
    public AbstractC2037w c(ProtoBuf$Type proto, String flexibleId, kotlin.reflect.jvm.internal.impl.types.A lowerBound, kotlin.reflect.jvm.internal.impl.types.A upperBound) {
        kotlin.jvm.internal.h.g(proto, "proto");
        kotlin.jvm.internal.h.g(flexibleId, "flexibleId");
        kotlin.jvm.internal.h.g(lowerBound, "lowerBound");
        kotlin.jvm.internal.h.g(upperBound, "upperBound");
        throw new IllegalArgumentException("This method should not be used.");
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.n
    public Boolean d() {
        switch (this.f34770b) {
            case 1:
                return null;
            default:
                return Boolean.TRUE;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.o
    public void a(InterfaceC1964e interfaceC1964e, ArrayList arrayList) {
    }
}
