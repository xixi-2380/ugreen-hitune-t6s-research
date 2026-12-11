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
public final class h extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34388b;
    public ProtoBuf$Effect.EffectType c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f34389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ProtoBuf$Expression f34390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ProtoBuf$Effect.InvocationKind f34391f;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$Effect protoBuf$Effect = null;
        try {
            try {
                d((ProtoBuf$Effect) ProtoBuf$Effect.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$Effect protoBuf$Effect2 = (ProtoBuf$Effect) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$Effect = protoBuf$Effect2;
                    if (protoBuf$Effect != null) {
                        d(protoBuf$Effect);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$Effect != null) {
                d(protoBuf$Effect);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((ProtoBuf$Effect) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.y build() {
        ProtoBuf$Effect protoBuf$EffectC = c();
        if (protoBuf$EffectC.isInitialized()) {
            return protoBuf$EffectC;
        }
        throw new UninitializedMessageException(protoBuf$EffectC);
    }

    public final ProtoBuf$Effect c() {
        ProtoBuf$Effect protoBuf$Effect = new ProtoBuf$Effect(this);
        int i3 = this.f34388b;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        protoBuf$Effect.effectType_ = this.c;
        if ((this.f34388b & 2) == 2) {
            this.f34389d = Collections.unmodifiableList(this.f34389d);
            this.f34388b &= -3;
        }
        protoBuf$Effect.effectConstructorArgument_ = this.f34389d;
        if ((i3 & 4) == 4) {
            i10 |= 2;
        }
        protoBuf$Effect.conclusionOfConditionalEffect_ = this.f34390e;
        if ((i3 & 8) == 8) {
            i10 |= 4;
        }
        protoBuf$Effect.kind_ = this.f34391f;
        protoBuf$Effect.bitField0_ = i10;
        return protoBuf$Effect;
    }

    public final Object clone() {
        h hVar = new h();
        hVar.c = ProtoBuf$Effect.EffectType.RETURNS_CONSTANT;
        hVar.f34389d = Collections.EMPTY_LIST;
        hVar.f34390e = ProtoBuf$Expression.getDefaultInstance();
        hVar.f34391f = ProtoBuf$Effect.InvocationKind.AT_MOST_ONCE;
        hVar.d(c());
        return hVar;
    }

    public final void d(ProtoBuf$Effect protoBuf$Effect) {
        if (protoBuf$Effect == ProtoBuf$Effect.getDefaultInstance()) {
            return;
        }
        if (protoBuf$Effect.hasEffectType()) {
            ProtoBuf$Effect.EffectType effectType = protoBuf$Effect.getEffectType();
            effectType.getClass();
            this.f34388b |= 1;
            this.c = effectType;
        }
        if (!protoBuf$Effect.effectConstructorArgument_.isEmpty()) {
            if (this.f34389d.isEmpty()) {
                this.f34389d = protoBuf$Effect.effectConstructorArgument_;
                this.f34388b &= -3;
            } else {
                if ((this.f34388b & 2) != 2) {
                    this.f34389d = new ArrayList(this.f34389d);
                    this.f34388b |= 2;
                }
                this.f34389d.addAll(protoBuf$Effect.effectConstructorArgument_);
            }
        }
        if (protoBuf$Effect.hasConclusionOfConditionalEffect()) {
            ProtoBuf$Expression conclusionOfConditionalEffect = protoBuf$Effect.getConclusionOfConditionalEffect();
            if ((this.f34388b & 4) != 4 || this.f34390e == ProtoBuf$Expression.getDefaultInstance()) {
                this.f34390e = conclusionOfConditionalEffect;
            } else {
                k kVarNewBuilder = ProtoBuf$Expression.newBuilder(this.f34390e);
                kVarNewBuilder.d(conclusionOfConditionalEffect);
                this.f34390e = kVarNewBuilder.c();
            }
            this.f34388b |= 4;
        }
        if (protoBuf$Effect.hasKind()) {
            ProtoBuf$Effect.InvocationKind kind = protoBuf$Effect.getKind();
            kind.getClass();
            this.f34388b |= 8;
            this.f34391f = kind;
        }
        this.f34532a = this.f34532a.b(protoBuf$Effect.unknownFields);
    }
}
