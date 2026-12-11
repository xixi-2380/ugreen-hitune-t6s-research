package Bc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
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
public final class d extends AbstractC2007m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f431g;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$Constructor protoBuf$Constructor = null;
        try {
            try {
                e((ProtoBuf$Constructor) ProtoBuf$Constructor.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$Constructor protoBuf$Constructor2 = (ProtoBuf$Constructor) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$Constructor = protoBuf$Constructor2;
                    if (protoBuf$Constructor != null) {
                        e(protoBuf$Constructor);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$Constructor != null) {
                e(protoBuf$Constructor);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        e((ProtoBuf$Constructor) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        ProtoBuf$Constructor protoBuf$ConstructorD = d();
        if (protoBuf$ConstructorD.isInitialized()) {
            return protoBuf$ConstructorD;
        }
        throw new UninitializedMessageException(protoBuf$ConstructorD);
    }

    public final Object clone() {
        d dVar = new d();
        dVar.f429e = 6;
        List list = Collections.EMPTY_LIST;
        dVar.f430f = list;
        dVar.f431g = list;
        dVar.e(d());
        return dVar;
    }

    public final ProtoBuf$Constructor d() {
        ProtoBuf$Constructor protoBuf$Constructor = new ProtoBuf$Constructor(this);
        int i3 = (this.f428d & 1) != 1 ? 0 : 1;
        protoBuf$Constructor.flags_ = this.f429e;
        if ((this.f428d & 2) == 2) {
            this.f430f = Collections.unmodifiableList(this.f430f);
            this.f428d &= -3;
        }
        protoBuf$Constructor.valueParameter_ = this.f430f;
        if ((this.f428d & 4) == 4) {
            this.f431g = Collections.unmodifiableList(this.f431g);
            this.f428d &= -5;
        }
        protoBuf$Constructor.versionRequirement_ = this.f431g;
        protoBuf$Constructor.bitField0_ = i3;
        return protoBuf$Constructor;
    }

    public final void e(ProtoBuf$Constructor protoBuf$Constructor) {
        if (protoBuf$Constructor == ProtoBuf$Constructor.getDefaultInstance()) {
            return;
        }
        if (protoBuf$Constructor.hasFlags()) {
            int flags = protoBuf$Constructor.getFlags();
            this.f428d |= 1;
            this.f429e = flags;
        }
        if (!protoBuf$Constructor.valueParameter_.isEmpty()) {
            if (this.f430f.isEmpty()) {
                this.f430f = protoBuf$Constructor.valueParameter_;
                this.f428d &= -3;
            } else {
                if ((this.f428d & 2) != 2) {
                    this.f430f = new ArrayList(this.f430f);
                    this.f428d |= 2;
                }
                this.f430f.addAll(protoBuf$Constructor.valueParameter_);
            }
        }
        if (!protoBuf$Constructor.versionRequirement_.isEmpty()) {
            if (this.f431g.isEmpty()) {
                this.f431g = protoBuf$Constructor.versionRequirement_;
                this.f428d &= -5;
            } else {
                if ((this.f428d & 4) != 4) {
                    this.f431g = new ArrayList(this.f431g);
                    this.f428d |= 4;
                }
                this.f431g.addAll(protoBuf$Constructor.versionRequirement_);
            }
        }
        c(protoBuf$Constructor);
        this.f34532a = this.f34532a.b(protoBuf$Constructor.unknownFields);
    }
}
