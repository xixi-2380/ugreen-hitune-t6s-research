package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

/* JADX INFO: loaded from: classes5.dex */
public final class u implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f34785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L5.a f34786b;
    public final GeneratedMessageLite.ExtendableMessage c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnnotatedCallableKind f34787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ProtoBuf$ValueParameter f34789f;

    public u(v vVar, L5.a aVar, GeneratedMessageLite.ExtendableMessage extendableMessage, AnnotatedCallableKind annotatedCallableKind, int i3, ProtoBuf$ValueParameter protoBuf$ValueParameter) {
        this.f34785a = vVar;
        this.f34786b = aVar;
        this.c = extendableMessage;
        this.f34787d = annotatedCallableKind;
        this.f34788e = i3;
        this.f34789f = protoBuf$ValueParameter;
    }

    @Override // p051dc.a
    public final Object invoke() {
        return kotlin.collections.s.e1(((l) this.f34785a.f34790a.f28654a).f34752e.l0(this.f34786b, this.c, this.f34787d, this.f34788e, this.f34789f));
    }
}
