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
public final class t extends AbstractC2007m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f34415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f34416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ProtoBuf$Type f34418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f34419i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f34420l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f34421m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ProtoBuf$Type f34422n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f34423o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ProtoBuf$Type f34424p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f34425q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f34426r;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$Type protoBuf$Type = null;
        try {
            try {
                e((ProtoBuf$Type) ProtoBuf$Type.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$Type protoBuf$Type2 = (ProtoBuf$Type) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$Type = protoBuf$Type2;
                    if (protoBuf$Type != null) {
                        e(protoBuf$Type);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$Type != null) {
                e(protoBuf$Type);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        e((ProtoBuf$Type) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.y build() {
        ProtoBuf$Type protoBuf$TypeD = d();
        if (protoBuf$TypeD.isInitialized()) {
            return protoBuf$TypeD;
        }
        throw new UninitializedMessageException(protoBuf$TypeD);
    }

    public final Object clone() {
        t tVar = new t();
        tVar.f34415e = Collections.EMPTY_LIST;
        tVar.f34418h = ProtoBuf$Type.getDefaultInstance();
        tVar.f34422n = ProtoBuf$Type.getDefaultInstance();
        tVar.f34424p = ProtoBuf$Type.getDefaultInstance();
        tVar.e(d());
        return tVar;
    }

    public final ProtoBuf$Type d() {
        ProtoBuf$Type protoBuf$Type = new ProtoBuf$Type(this);
        int i3 = this.f34414d;
        if ((i3 & 1) == 1) {
            this.f34415e = Collections.unmodifiableList(this.f34415e);
            this.f34414d &= -2;
        }
        protoBuf$Type.argument_ = this.f34415e;
        int i10 = (i3 & 2) != 2 ? 0 : 1;
        protoBuf$Type.nullable_ = this.f34416f;
        if ((i3 & 4) == 4) {
            i10 |= 2;
        }
        protoBuf$Type.flexibleTypeCapabilitiesId_ = this.f34417g;
        if ((i3 & 8) == 8) {
            i10 |= 4;
        }
        protoBuf$Type.flexibleUpperBound_ = this.f34418h;
        if ((i3 & 16) == 16) {
            i10 |= 8;
        }
        protoBuf$Type.flexibleUpperBoundId_ = this.f34419i;
        if ((i3 & 32) == 32) {
            i10 |= 16;
        }
        protoBuf$Type.className_ = this.j;
        if ((i3 & 64) == 64) {
            i10 |= 32;
        }
        protoBuf$Type.typeParameter_ = this.k;
        if ((i3 & 128) == 128) {
            i10 |= 64;
        }
        protoBuf$Type.typeParameterName_ = this.f34420l;
        if ((i3 & 256) == 256) {
            i10 |= 128;
        }
        protoBuf$Type.typeAliasName_ = this.f34421m;
        if ((i3 & 512) == 512) {
            i10 |= 256;
        }
        protoBuf$Type.outerType_ = this.f34422n;
        if ((i3 & 1024) == 1024) {
            i10 |= 512;
        }
        protoBuf$Type.outerTypeId_ = this.f34423o;
        if ((i3 & 2048) == 2048) {
            i10 |= 1024;
        }
        protoBuf$Type.abbreviatedType_ = this.f34424p;
        if ((i3 & 4096) == 4096) {
            i10 |= 2048;
        }
        protoBuf$Type.abbreviatedTypeId_ = this.f34425q;
        if ((i3 & 8192) == 8192) {
            i10 |= 4096;
        }
        protoBuf$Type.flags_ = this.f34426r;
        protoBuf$Type.bitField0_ = i10;
        return protoBuf$Type;
    }

    public final t e(ProtoBuf$Type protoBuf$Type) {
        if (protoBuf$Type == ProtoBuf$Type.getDefaultInstance()) {
            return this;
        }
        if (!protoBuf$Type.argument_.isEmpty()) {
            if (this.f34415e.isEmpty()) {
                this.f34415e = protoBuf$Type.argument_;
                this.f34414d &= -2;
            } else {
                if ((this.f34414d & 1) != 1) {
                    this.f34415e = new ArrayList(this.f34415e);
                    this.f34414d |= 1;
                }
                this.f34415e.addAll(protoBuf$Type.argument_);
            }
        }
        if (protoBuf$Type.hasNullable()) {
            boolean nullable = protoBuf$Type.getNullable();
            this.f34414d |= 2;
            this.f34416f = nullable;
        }
        if (protoBuf$Type.hasFlexibleTypeCapabilitiesId()) {
            int flexibleTypeCapabilitiesId = protoBuf$Type.getFlexibleTypeCapabilitiesId();
            this.f34414d |= 4;
            this.f34417g = flexibleTypeCapabilitiesId;
        }
        if (protoBuf$Type.hasFlexibleUpperBound()) {
            ProtoBuf$Type flexibleUpperBound = protoBuf$Type.getFlexibleUpperBound();
            if ((this.f34414d & 8) != 8 || this.f34418h == ProtoBuf$Type.getDefaultInstance()) {
                this.f34418h = flexibleUpperBound;
            } else {
                t tVarNewBuilder = ProtoBuf$Type.newBuilder(this.f34418h);
                tVarNewBuilder.e(flexibleUpperBound);
                this.f34418h = tVarNewBuilder.d();
            }
            this.f34414d |= 8;
        }
        if (protoBuf$Type.hasFlexibleUpperBoundId()) {
            int flexibleUpperBoundId = protoBuf$Type.getFlexibleUpperBoundId();
            this.f34414d |= 16;
            this.f34419i = flexibleUpperBoundId;
        }
        if (protoBuf$Type.hasClassName()) {
            int className = protoBuf$Type.getClassName();
            this.f34414d |= 32;
            this.j = className;
        }
        if (protoBuf$Type.hasTypeParameter()) {
            int typeParameter = protoBuf$Type.getTypeParameter();
            this.f34414d |= 64;
            this.k = typeParameter;
        }
        if (protoBuf$Type.hasTypeParameterName()) {
            int typeParameterName = protoBuf$Type.getTypeParameterName();
            this.f34414d |= 128;
            this.f34420l = typeParameterName;
        }
        if (protoBuf$Type.hasTypeAliasName()) {
            int typeAliasName = protoBuf$Type.getTypeAliasName();
            this.f34414d |= 256;
            this.f34421m = typeAliasName;
        }
        if (protoBuf$Type.hasOuterType()) {
            ProtoBuf$Type outerType = protoBuf$Type.getOuterType();
            if ((this.f34414d & 512) != 512 || this.f34422n == ProtoBuf$Type.getDefaultInstance()) {
                this.f34422n = outerType;
            } else {
                t tVarNewBuilder2 = ProtoBuf$Type.newBuilder(this.f34422n);
                tVarNewBuilder2.e(outerType);
                this.f34422n = tVarNewBuilder2.d();
            }
            this.f34414d |= 512;
        }
        if (protoBuf$Type.hasOuterTypeId()) {
            int outerTypeId = protoBuf$Type.getOuterTypeId();
            this.f34414d |= 1024;
            this.f34423o = outerTypeId;
        }
        if (protoBuf$Type.hasAbbreviatedType()) {
            ProtoBuf$Type abbreviatedType = protoBuf$Type.getAbbreviatedType();
            if ((this.f34414d & 2048) != 2048 || this.f34424p == ProtoBuf$Type.getDefaultInstance()) {
                this.f34424p = abbreviatedType;
            } else {
                t tVarNewBuilder3 = ProtoBuf$Type.newBuilder(this.f34424p);
                tVarNewBuilder3.e(abbreviatedType);
                this.f34424p = tVarNewBuilder3.d();
            }
            this.f34414d |= 2048;
        }
        if (protoBuf$Type.hasAbbreviatedTypeId()) {
            int abbreviatedTypeId = protoBuf$Type.getAbbreviatedTypeId();
            this.f34414d |= 4096;
            this.f34425q = abbreviatedTypeId;
        }
        if (protoBuf$Type.hasFlags()) {
            int flags = protoBuf$Type.getFlags();
            this.f34414d |= 8192;
            this.f34426r = flags;
        }
        c(protoBuf$Type);
        this.f34532a = this.f34532a.b(protoBuf$Type.unknownFields);
        return this;
    }
}
