package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends L5.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ProtoBuf$Class f34792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w f34793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.b f34794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ProtoBuf$Class.Kind f34795h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f34796i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ProtoBuf$Class classProto, Dc.f nameResolver, G1.d dVar, M m2, w wVar) {
        super(nameResolver, dVar, m2);
        kotlin.jvm.internal.h.g(classProto, "classProto");
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        this.f34792e = classProto;
        this.f34793f = wVar;
        this.f34794g = p095h3.d.u(nameResolver, classProto.getFqName());
        ProtoBuf$Class.Kind kind = (ProtoBuf$Class.Kind) Dc.e.f1077f.g(classProto.getFlags());
        this.f34795h = kind == null ? ProtoBuf$Class.Kind.CLASS : kind;
        this.f34796i = Dc.e.f1078g.g(classProto.getFlags()).booleanValue();
        Dc.b bVar = Dc.e.f1079h;
        classProto.getFlags();
        bVar.getClass();
    }

    @Override // L5.a
    public final kotlin.reflect.jvm.internal.impl.name.c a() {
        return this.f34794g.a();
    }
}
