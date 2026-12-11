package Bc;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import kotlin.reflect.jvm.internal.impl.metadata.t;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2007m;
import kotlin.reflect.jvm.internal.impl.protobuf.C1999e;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.x;
import kotlin.reflect.jvm.internal.impl.protobuf.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends AbstractC2007m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ProtoBuf$Type f486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ProtoBuf$Type f488i;
    public int j;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$ValueParameter protoBuf$ValueParameter = null;
        try {
            try {
                e((ProtoBuf$ValueParameter) ProtoBuf$ValueParameter.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$ValueParameter protoBuf$ValueParameter2 = (ProtoBuf$ValueParameter) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$ValueParameter = protoBuf$ValueParameter2;
                    if (protoBuf$ValueParameter != null) {
                        e(protoBuf$ValueParameter);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$ValueParameter != null) {
                e(protoBuf$ValueParameter);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        e((ProtoBuf$ValueParameter) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        ProtoBuf$ValueParameter protoBuf$ValueParameterD = d();
        if (protoBuf$ValueParameterD.isInitialized()) {
            return protoBuf$ValueParameterD;
        }
        throw new UninitializedMessageException(protoBuf$ValueParameterD);
    }

    public final Object clone() {
        n nVar = new n();
        nVar.f486g = ProtoBuf$Type.getDefaultInstance();
        nVar.f488i = ProtoBuf$Type.getDefaultInstance();
        nVar.e(d());
        return nVar;
    }

    public final ProtoBuf$ValueParameter d() {
        ProtoBuf$ValueParameter protoBuf$ValueParameter = new ProtoBuf$ValueParameter(this);
        int i3 = this.f483d;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        protoBuf$ValueParameter.flags_ = this.f484e;
        if ((i3 & 2) == 2) {
            i10 |= 2;
        }
        protoBuf$ValueParameter.name_ = this.f485f;
        if ((i3 & 4) == 4) {
            i10 |= 4;
        }
        protoBuf$ValueParameter.type_ = this.f486g;
        if ((i3 & 8) == 8) {
            i10 |= 8;
        }
        protoBuf$ValueParameter.typeId_ = this.f487h;
        if ((i3 & 16) == 16) {
            i10 |= 16;
        }
        protoBuf$ValueParameter.varargElementType_ = this.f488i;
        if ((i3 & 32) == 32) {
            i10 |= 32;
        }
        protoBuf$ValueParameter.varargElementTypeId_ = this.j;
        protoBuf$ValueParameter.bitField0_ = i10;
        return protoBuf$ValueParameter;
    }

    public final void e(ProtoBuf$ValueParameter protoBuf$ValueParameter) {
        if (protoBuf$ValueParameter == ProtoBuf$ValueParameter.getDefaultInstance()) {
            return;
        }
        if (protoBuf$ValueParameter.hasFlags()) {
            int flags = protoBuf$ValueParameter.getFlags();
            this.f483d |= 1;
            this.f484e = flags;
        }
        if (protoBuf$ValueParameter.hasName()) {
            int name = protoBuf$ValueParameter.getName();
            this.f483d |= 2;
            this.f485f = name;
        }
        if (protoBuf$ValueParameter.hasType()) {
            ProtoBuf$Type type = protoBuf$ValueParameter.getType();
            if ((this.f483d & 4) != 4 || this.f486g == ProtoBuf$Type.getDefaultInstance()) {
                this.f486g = type;
            } else {
                t tVarNewBuilder = ProtoBuf$Type.newBuilder(this.f486g);
                tVarNewBuilder.e(type);
                this.f486g = tVarNewBuilder.d();
            }
            this.f483d |= 4;
        }
        if (protoBuf$ValueParameter.hasTypeId()) {
            int typeId = protoBuf$ValueParameter.getTypeId();
            this.f483d |= 8;
            this.f487h = typeId;
        }
        if (protoBuf$ValueParameter.hasVarargElementType()) {
            ProtoBuf$Type varargElementType = protoBuf$ValueParameter.getVarargElementType();
            if ((this.f483d & 16) != 16 || this.f488i == ProtoBuf$Type.getDefaultInstance()) {
                this.f488i = varargElementType;
            } else {
                t tVarNewBuilder2 = ProtoBuf$Type.newBuilder(this.f488i);
                tVarNewBuilder2.e(varargElementType);
                this.f488i = tVarNewBuilder2.d();
            }
            this.f483d |= 16;
        }
        if (protoBuf$ValueParameter.hasVarargElementTypeId()) {
            int varargElementTypeId = protoBuf$ValueParameter.getVarargElementTypeId();
            this.f483d |= 32;
            this.j = varargElementTypeId;
        }
        c(protoBuf$ValueParameter);
        this.f34532a = this.f34532a.b(protoBuf$ValueParameter.unknownFields);
    }
}
