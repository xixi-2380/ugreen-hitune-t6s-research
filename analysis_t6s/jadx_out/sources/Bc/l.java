package Bc;

import com.jieli.lib.gif.GifError;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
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
public final class l extends AbstractC2007m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ProtoBuf$Type f477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f478i;
    public ProtoBuf$Type j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f479l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f480m;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$TypeAlias protoBuf$TypeAlias = null;
        try {
            try {
                e((ProtoBuf$TypeAlias) ProtoBuf$TypeAlias.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$TypeAlias protoBuf$TypeAlias2 = (ProtoBuf$TypeAlias) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$TypeAlias = protoBuf$TypeAlias2;
                    if (protoBuf$TypeAlias != null) {
                        e(protoBuf$TypeAlias);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$TypeAlias != null) {
                e(protoBuf$TypeAlias);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        e((ProtoBuf$TypeAlias) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        ProtoBuf$TypeAlias protoBuf$TypeAliasD = d();
        if (protoBuf$TypeAliasD.isInitialized()) {
            return protoBuf$TypeAliasD;
        }
        throw new UninitializedMessageException(protoBuf$TypeAliasD);
    }

    public final Object clone() {
        l lVar = new l();
        lVar.f474e = 6;
        List list = Collections.EMPTY_LIST;
        lVar.f476g = list;
        lVar.f477h = ProtoBuf$Type.getDefaultInstance();
        lVar.j = ProtoBuf$Type.getDefaultInstance();
        lVar.f479l = list;
        lVar.f480m = list;
        lVar.e(d());
        return lVar;
    }

    public final ProtoBuf$TypeAlias d() {
        ProtoBuf$TypeAlias protoBuf$TypeAlias = new ProtoBuf$TypeAlias(this);
        int i3 = this.f473d;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        protoBuf$TypeAlias.flags_ = this.f474e;
        if ((i3 & 2) == 2) {
            i10 |= 2;
        }
        protoBuf$TypeAlias.name_ = this.f475f;
        if ((this.f473d & 4) == 4) {
            this.f476g = Collections.unmodifiableList(this.f476g);
            this.f473d &= -5;
        }
        protoBuf$TypeAlias.typeParameter_ = this.f476g;
        if ((i3 & 8) == 8) {
            i10 |= 4;
        }
        protoBuf$TypeAlias.underlyingType_ = this.f477h;
        if ((i3 & 16) == 16) {
            i10 |= 8;
        }
        protoBuf$TypeAlias.underlyingTypeId_ = this.f478i;
        if ((i3 & 32) == 32) {
            i10 |= 16;
        }
        protoBuf$TypeAlias.expandedType_ = this.j;
        if ((i3 & 64) == 64) {
            i10 |= 32;
        }
        protoBuf$TypeAlias.expandedTypeId_ = this.k;
        if ((this.f473d & 128) == 128) {
            this.f479l = Collections.unmodifiableList(this.f479l);
            this.f473d &= GifError.ERR_UNKNOWN_CHIP;
        }
        protoBuf$TypeAlias.annotation_ = this.f479l;
        if ((this.f473d & 256) == 256) {
            this.f480m = Collections.unmodifiableList(this.f480m);
            this.f473d &= -257;
        }
        protoBuf$TypeAlias.versionRequirement_ = this.f480m;
        protoBuf$TypeAlias.bitField0_ = i10;
        return protoBuf$TypeAlias;
    }

    public final void e(ProtoBuf$TypeAlias protoBuf$TypeAlias) {
        if (protoBuf$TypeAlias == ProtoBuf$TypeAlias.getDefaultInstance()) {
            return;
        }
        if (protoBuf$TypeAlias.hasFlags()) {
            int flags = protoBuf$TypeAlias.getFlags();
            this.f473d |= 1;
            this.f474e = flags;
        }
        if (protoBuf$TypeAlias.hasName()) {
            int name = protoBuf$TypeAlias.getName();
            this.f473d |= 2;
            this.f475f = name;
        }
        if (!protoBuf$TypeAlias.typeParameter_.isEmpty()) {
            if (this.f476g.isEmpty()) {
                this.f476g = protoBuf$TypeAlias.typeParameter_;
                this.f473d &= -5;
            } else {
                if ((this.f473d & 4) != 4) {
                    this.f476g = new ArrayList(this.f476g);
                    this.f473d |= 4;
                }
                this.f476g.addAll(protoBuf$TypeAlias.typeParameter_);
            }
        }
        if (protoBuf$TypeAlias.hasUnderlyingType()) {
            ProtoBuf$Type underlyingType = protoBuf$TypeAlias.getUnderlyingType();
            if ((this.f473d & 8) != 8 || this.f477h == ProtoBuf$Type.getDefaultInstance()) {
                this.f477h = underlyingType;
            } else {
                t tVarNewBuilder = ProtoBuf$Type.newBuilder(this.f477h);
                tVarNewBuilder.e(underlyingType);
                this.f477h = tVarNewBuilder.d();
            }
            this.f473d |= 8;
        }
        if (protoBuf$TypeAlias.hasUnderlyingTypeId()) {
            int underlyingTypeId = protoBuf$TypeAlias.getUnderlyingTypeId();
            this.f473d |= 16;
            this.f478i = underlyingTypeId;
        }
        if (protoBuf$TypeAlias.hasExpandedType()) {
            ProtoBuf$Type expandedType = protoBuf$TypeAlias.getExpandedType();
            if ((this.f473d & 32) != 32 || this.j == ProtoBuf$Type.getDefaultInstance()) {
                this.j = expandedType;
            } else {
                t tVarNewBuilder2 = ProtoBuf$Type.newBuilder(this.j);
                tVarNewBuilder2.e(expandedType);
                this.j = tVarNewBuilder2.d();
            }
            this.f473d |= 32;
        }
        if (protoBuf$TypeAlias.hasExpandedTypeId()) {
            int expandedTypeId = protoBuf$TypeAlias.getExpandedTypeId();
            this.f473d |= 64;
            this.k = expandedTypeId;
        }
        if (!protoBuf$TypeAlias.annotation_.isEmpty()) {
            if (this.f479l.isEmpty()) {
                this.f479l = protoBuf$TypeAlias.annotation_;
                this.f473d &= GifError.ERR_UNKNOWN_CHIP;
            } else {
                if ((this.f473d & 128) != 128) {
                    this.f479l = new ArrayList(this.f479l);
                    this.f473d |= 128;
                }
                this.f479l.addAll(protoBuf$TypeAlias.annotation_);
            }
        }
        if (!protoBuf$TypeAlias.versionRequirement_.isEmpty()) {
            if (this.f480m.isEmpty()) {
                this.f480m = protoBuf$TypeAlias.versionRequirement_;
                this.f473d &= -257;
            } else {
                if ((this.f473d & 256) != 256) {
                    this.f480m = new ArrayList(this.f480m);
                    this.f473d |= 256;
                }
                this.f480m.addAll(protoBuf$TypeAlias.versionRequirement_);
            }
        }
        c(protoBuf$TypeAlias);
        this.f34532a = this.f34532a.b(protoBuf$TypeAlias.unknownFields);
    }
}
