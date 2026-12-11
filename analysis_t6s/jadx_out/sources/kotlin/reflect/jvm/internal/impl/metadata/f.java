package kotlin.reflect.jvm.internal.impl.metadata;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l;
import kotlin.reflect.jvm.internal.impl.protobuf.C1999e;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34386b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f34387d;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$Annotation protoBuf$Annotation = null;
        try {
            try {
                d((ProtoBuf$Annotation) ProtoBuf$Annotation.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$Annotation protoBuf$Annotation2 = (ProtoBuf$Annotation) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$Annotation = protoBuf$Annotation2;
                    if (protoBuf$Annotation != null) {
                        d(protoBuf$Annotation);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$Annotation != null) {
                d(protoBuf$Annotation);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((ProtoBuf$Annotation) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.y build() {
        ProtoBuf$Annotation protoBuf$AnnotationC = c();
        if (protoBuf$AnnotationC.isInitialized()) {
            return protoBuf$AnnotationC;
        }
        throw new UninitializedMessageException(protoBuf$AnnotationC);
    }

    public final ProtoBuf$Annotation c() {
        ProtoBuf$Annotation protoBuf$Annotation = new ProtoBuf$Annotation(this);
        int i3 = (this.f34386b & 1) != 1 ? 0 : 1;
        protoBuf$Annotation.id_ = this.c;
        if ((this.f34386b & 2) == 2) {
            this.f34387d = Collections.unmodifiableList(this.f34387d);
            this.f34386b &= -3;
        }
        protoBuf$Annotation.argument_ = this.f34387d;
        protoBuf$Annotation.bitField0_ = i3;
        return protoBuf$Annotation;
    }

    public final Object clone() {
        f fVar = new f();
        fVar.f34387d = Collections.EMPTY_LIST;
        fVar.d(c());
        return fVar;
    }

    public final void d(ProtoBuf$Annotation protoBuf$Annotation) {
        if (protoBuf$Annotation == ProtoBuf$Annotation.getDefaultInstance()) {
            return;
        }
        if (protoBuf$Annotation.hasId()) {
            int id2 = protoBuf$Annotation.getId();
            this.f34386b |= 1;
            this.c = id2;
        }
        if (!protoBuf$Annotation.argument_.isEmpty()) {
            if (this.f34387d.isEmpty()) {
                this.f34387d = protoBuf$Annotation.argument_;
                this.f34386b &= -3;
            } else {
                if ((this.f34386b & 2) != 2) {
                    this.f34387d = new ArrayList(this.f34387d);
                    this.f34386b |= 2;
                }
                this.f34387d.addAll(protoBuf$Annotation.argument_);
            }
        }
        this.f34532a = this.f34532a.b(protoBuf$Annotation.unknownFields);
    }
}
