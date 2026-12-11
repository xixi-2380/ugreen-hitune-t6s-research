package kotlin.reflect.jvm.internal.impl.metadata;

import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l;
import kotlin.reflect.jvm.internal.impl.protobuf.C1999e;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34411b;
    public ProtoBuf$Type.Argument.Projection c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ProtoBuf$Type f34412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34413e;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$Type.Argument argument = null;
        try {
            try {
                d((ProtoBuf$Type.Argument) ProtoBuf$Type.Argument.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$Type.Argument argument2 = (ProtoBuf$Type.Argument) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    argument = argument2;
                    if (argument != null) {
                        d(argument);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (argument != null) {
                d(argument);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((ProtoBuf$Type.Argument) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.y build() {
        ProtoBuf$Type.Argument argumentC = c();
        if (argumentC.isInitialized()) {
            return argumentC;
        }
        throw new UninitializedMessageException(argumentC);
    }

    public final ProtoBuf$Type.Argument c() {
        ProtoBuf$Type.Argument argument = new ProtoBuf$Type.Argument(this);
        int i3 = this.f34411b;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        argument.projection_ = this.c;
        if ((i3 & 2) == 2) {
            i10 |= 2;
        }
        argument.type_ = this.f34412d;
        if ((i3 & 4) == 4) {
            i10 |= 4;
        }
        argument.typeId_ = this.f34413e;
        argument.bitField0_ = i10;
        return argument;
    }

    public final Object clone() {
        r rVar = new r();
        rVar.c = ProtoBuf$Type.Argument.Projection.INV;
        rVar.f34412d = ProtoBuf$Type.getDefaultInstance();
        rVar.d(c());
        return rVar;
    }

    public final void d(ProtoBuf$Type.Argument argument) {
        if (argument == ProtoBuf$Type.Argument.getDefaultInstance()) {
            return;
        }
        if (argument.hasProjection()) {
            ProtoBuf$Type.Argument.Projection projection = argument.getProjection();
            projection.getClass();
            this.f34411b |= 1;
            this.c = projection;
        }
        if (argument.hasType()) {
            ProtoBuf$Type type = argument.getType();
            if ((this.f34411b & 2) != 2 || this.f34412d == ProtoBuf$Type.getDefaultInstance()) {
                this.f34412d = type;
            } else {
                t tVarNewBuilder = ProtoBuf$Type.newBuilder(this.f34412d);
                tVarNewBuilder.e(type);
                this.f34412d = tVarNewBuilder.d();
            }
            this.f34411b |= 2;
        }
        if (argument.hasTypeId()) {
            int typeId = argument.getTypeId();
            this.f34411b |= 4;
            this.f34413e = typeId;
        }
        this.f34532a = this.f34532a.b(argument.unknownFields);
    }
}
