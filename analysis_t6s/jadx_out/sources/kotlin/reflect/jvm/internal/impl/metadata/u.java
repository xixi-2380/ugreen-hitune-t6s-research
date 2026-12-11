package kotlin.reflect.jvm.internal.impl.metadata;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2007m;
import kotlin.reflect.jvm.internal.impl.protobuf.C1999e;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class u extends AbstractC2007m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ProtoBuf$TypeParameter.Variance f34431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f34432i;
    public List j;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$TypeParameter protoBuf$TypeParameter = null;
        try {
            try {
                e((ProtoBuf$TypeParameter) ProtoBuf$TypeParameter.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$TypeParameter protoBuf$TypeParameter2 = (ProtoBuf$TypeParameter) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$TypeParameter = protoBuf$TypeParameter2;
                    if (protoBuf$TypeParameter != null) {
                        e(protoBuf$TypeParameter);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$TypeParameter != null) {
                e(protoBuf$TypeParameter);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        e((ProtoBuf$TypeParameter) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.y build() {
        ProtoBuf$TypeParameter protoBuf$TypeParameterD = d();
        if (protoBuf$TypeParameterD.isInitialized()) {
            return protoBuf$TypeParameterD;
        }
        throw new UninitializedMessageException(protoBuf$TypeParameterD);
    }

    public final Object clone() {
        u uVar = new u();
        uVar.f34431h = ProtoBuf$TypeParameter.Variance.INV;
        List list = Collections.EMPTY_LIST;
        uVar.f34432i = list;
        uVar.j = list;
        uVar.e(d());
        return uVar;
    }

    public final ProtoBuf$TypeParameter d() {
        ProtoBuf$TypeParameter protoBuf$TypeParameter = new ProtoBuf$TypeParameter(this);
        int i3 = this.f34427d;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        protoBuf$TypeParameter.id_ = this.f34428e;
        if ((i3 & 2) == 2) {
            i10 |= 2;
        }
        protoBuf$TypeParameter.name_ = this.f34429f;
        if ((i3 & 4) == 4) {
            i10 |= 4;
        }
        protoBuf$TypeParameter.reified_ = this.f34430g;
        if ((i3 & 8) == 8) {
            i10 |= 8;
        }
        protoBuf$TypeParameter.variance_ = this.f34431h;
        if ((this.f34427d & 16) == 16) {
            this.f34432i = Collections.unmodifiableList(this.f34432i);
            this.f34427d &= -17;
        }
        protoBuf$TypeParameter.upperBound_ = this.f34432i;
        if ((this.f34427d & 32) == 32) {
            this.j = Collections.unmodifiableList(this.j);
            this.f34427d &= -33;
        }
        protoBuf$TypeParameter.upperBoundId_ = this.j;
        protoBuf$TypeParameter.bitField0_ = i10;
        return protoBuf$TypeParameter;
    }

    public final void e(ProtoBuf$TypeParameter protoBuf$TypeParameter) {
        if (protoBuf$TypeParameter == ProtoBuf$TypeParameter.getDefaultInstance()) {
            return;
        }
        if (protoBuf$TypeParameter.hasId()) {
            int id2 = protoBuf$TypeParameter.getId();
            this.f34427d |= 1;
            this.f34428e = id2;
        }
        if (protoBuf$TypeParameter.hasName()) {
            int name = protoBuf$TypeParameter.getName();
            this.f34427d |= 2;
            this.f34429f = name;
        }
        if (protoBuf$TypeParameter.hasReified()) {
            boolean reified = protoBuf$TypeParameter.getReified();
            this.f34427d |= 4;
            this.f34430g = reified;
        }
        if (protoBuf$TypeParameter.hasVariance()) {
            ProtoBuf$TypeParameter.Variance variance = protoBuf$TypeParameter.getVariance();
            variance.getClass();
            this.f34427d |= 8;
            this.f34431h = variance;
        }
        if (!protoBuf$TypeParameter.upperBound_.isEmpty()) {
            if (this.f34432i.isEmpty()) {
                this.f34432i = protoBuf$TypeParameter.upperBound_;
                this.f34427d &= -17;
            } else {
                if ((this.f34427d & 16) != 16) {
                    this.f34432i = new ArrayList(this.f34432i);
                    this.f34427d |= 16;
                }
                this.f34432i.addAll(protoBuf$TypeParameter.upperBound_);
            }
        }
        if (!protoBuf$TypeParameter.upperBoundId_.isEmpty()) {
            if (this.j.isEmpty()) {
                this.j = protoBuf$TypeParameter.upperBoundId_;
                this.f34427d &= -33;
            } else {
                if ((this.f34427d & 32) != 32) {
                    this.j = new ArrayList(this.j);
                    this.f34427d |= 32;
                }
                this.j.addAll(protoBuf$TypeParameter.upperBoundId_);
            }
        }
        c(protoBuf$TypeParameter);
        this.f34532a = this.f34532a.b(protoBuf$TypeParameter.unknownFields);
    }
}
