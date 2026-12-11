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
public final class k extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34400b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ProtoBuf$Expression.ConstantValue f34402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ProtoBuf$Type f34403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f34405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f34406i;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$Expression protoBuf$Expression = null;
        try {
            try {
                d((ProtoBuf$Expression) ProtoBuf$Expression.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$Expression protoBuf$Expression2 = (ProtoBuf$Expression) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$Expression = protoBuf$Expression2;
                    if (protoBuf$Expression != null) {
                        d(protoBuf$Expression);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$Expression != null) {
                d(protoBuf$Expression);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((ProtoBuf$Expression) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.y build() {
        ProtoBuf$Expression protoBuf$ExpressionC = c();
        if (protoBuf$ExpressionC.isInitialized()) {
            return protoBuf$ExpressionC;
        }
        throw new UninitializedMessageException(protoBuf$ExpressionC);
    }

    public final ProtoBuf$Expression c() {
        ProtoBuf$Expression protoBuf$Expression = new ProtoBuf$Expression(this);
        int i3 = this.f34400b;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        protoBuf$Expression.flags_ = this.c;
        if ((i3 & 2) == 2) {
            i10 |= 2;
        }
        protoBuf$Expression.valueParameterReference_ = this.f34401d;
        if ((i3 & 4) == 4) {
            i10 |= 4;
        }
        protoBuf$Expression.constantValue_ = this.f34402e;
        if ((i3 & 8) == 8) {
            i10 |= 8;
        }
        protoBuf$Expression.isInstanceType_ = this.f34403f;
        if ((i3 & 16) == 16) {
            i10 |= 16;
        }
        protoBuf$Expression.isInstanceTypeId_ = this.f34404g;
        if ((this.f34400b & 32) == 32) {
            this.f34405h = Collections.unmodifiableList(this.f34405h);
            this.f34400b &= -33;
        }
        protoBuf$Expression.andArgument_ = this.f34405h;
        if ((this.f34400b & 64) == 64) {
            this.f34406i = Collections.unmodifiableList(this.f34406i);
            this.f34400b &= -65;
        }
        protoBuf$Expression.orArgument_ = this.f34406i;
        protoBuf$Expression.bitField0_ = i10;
        return protoBuf$Expression;
    }

    public final Object clone() {
        k kVar = new k();
        kVar.f34402e = ProtoBuf$Expression.ConstantValue.TRUE;
        kVar.f34403f = ProtoBuf$Type.getDefaultInstance();
        List list = Collections.EMPTY_LIST;
        kVar.f34405h = list;
        kVar.f34406i = list;
        kVar.d(c());
        return kVar;
    }

    public final void d(ProtoBuf$Expression protoBuf$Expression) {
        if (protoBuf$Expression == ProtoBuf$Expression.getDefaultInstance()) {
            return;
        }
        if (protoBuf$Expression.hasFlags()) {
            int flags = protoBuf$Expression.getFlags();
            this.f34400b |= 1;
            this.c = flags;
        }
        if (protoBuf$Expression.hasValueParameterReference()) {
            int valueParameterReference = protoBuf$Expression.getValueParameterReference();
            this.f34400b |= 2;
            this.f34401d = valueParameterReference;
        }
        if (protoBuf$Expression.hasConstantValue()) {
            ProtoBuf$Expression.ConstantValue constantValue = protoBuf$Expression.getConstantValue();
            constantValue.getClass();
            this.f34400b |= 4;
            this.f34402e = constantValue;
        }
        if (protoBuf$Expression.hasIsInstanceType()) {
            ProtoBuf$Type isInstanceType = protoBuf$Expression.getIsInstanceType();
            if ((this.f34400b & 8) != 8 || this.f34403f == ProtoBuf$Type.getDefaultInstance()) {
                this.f34403f = isInstanceType;
            } else {
                t tVarNewBuilder = ProtoBuf$Type.newBuilder(this.f34403f);
                tVarNewBuilder.e(isInstanceType);
                this.f34403f = tVarNewBuilder.d();
            }
            this.f34400b |= 8;
        }
        if (protoBuf$Expression.hasIsInstanceTypeId()) {
            int isInstanceTypeId = protoBuf$Expression.getIsInstanceTypeId();
            this.f34400b |= 16;
            this.f34404g = isInstanceTypeId;
        }
        if (!protoBuf$Expression.andArgument_.isEmpty()) {
            if (this.f34405h.isEmpty()) {
                this.f34405h = protoBuf$Expression.andArgument_;
                this.f34400b &= -33;
            } else {
                if ((this.f34400b & 32) != 32) {
                    this.f34405h = new ArrayList(this.f34405h);
                    this.f34400b |= 32;
                }
                this.f34405h.addAll(protoBuf$Expression.andArgument_);
            }
        }
        if (!protoBuf$Expression.orArgument_.isEmpty()) {
            if (this.f34406i.isEmpty()) {
                this.f34406i = protoBuf$Expression.orArgument_;
                this.f34400b &= -65;
            } else {
                if ((this.f34400b & 64) != 64) {
                    this.f34406i = new ArrayList(this.f34406i);
                    this.f34400b |= 64;
                }
                this.f34406i.addAll(protoBuf$Expression.orArgument_);
            }
        }
        this.f34532a = this.f34532a.b(protoBuf$Expression.unknownFields);
    }
}
