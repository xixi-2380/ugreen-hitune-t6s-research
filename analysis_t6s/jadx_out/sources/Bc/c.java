package Bc;

import com.iflytek.sparkchain.utils.DataUtil;
import com.jieli.lib.gif.GifError;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable;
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
public final class c extends AbstractC2007m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public List f407A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public ProtoBuf$VersionRequirementTable f408B;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f414i;
    public List j;
    public List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f415l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f416m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f417n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f418o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public List f419p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public List f420q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public List f421r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List f422s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f423t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ProtoBuf$Type f424u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f425v;
    public List w;
    public List x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public List f426y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ProtoBuf$TypeTable f427z;

    public static c e() {
        c cVar = new c();
        cVar.f410e = 6;
        List list = Collections.EMPTY_LIST;
        cVar.f413h = list;
        cVar.f414i = list;
        cVar.j = list;
        cVar.k = list;
        cVar.f415l = list;
        cVar.f416m = list;
        cVar.f417n = list;
        cVar.f418o = list;
        cVar.f419p = list;
        cVar.f420q = list;
        cVar.f421r = list;
        cVar.f422s = list;
        cVar.f424u = ProtoBuf$Type.getDefaultInstance();
        cVar.w = list;
        cVar.x = list;
        cVar.f426y = list;
        cVar.f427z = ProtoBuf$TypeTable.getDefaultInstance();
        cVar.f407A = list;
        cVar.f408B = ProtoBuf$VersionRequirementTable.getDefaultInstance();
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$Class protoBuf$Class = null;
        try {
            try {
                f((ProtoBuf$Class) ProtoBuf$Class.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$Class protoBuf$Class2 = (ProtoBuf$Class) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$Class = protoBuf$Class2;
                    if (protoBuf$Class != null) {
                        f(protoBuf$Class);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$Class != null) {
                f(protoBuf$Class);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        f((ProtoBuf$Class) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        ProtoBuf$Class protoBuf$ClassD = d();
        if (protoBuf$ClassD.isInitialized()) {
            return protoBuf$ClassD;
        }
        throw new UninitializedMessageException(protoBuf$ClassD);
    }

    public final Object clone() {
        c cVarE = e();
        cVarE.f(d());
        return cVarE;
    }

    public final ProtoBuf$Class d() {
        ProtoBuf$Class protoBuf$Class = new ProtoBuf$Class(this);
        int i3 = this.f409d;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        protoBuf$Class.flags_ = this.f410e;
        if ((i3 & 2) == 2) {
            i10 |= 2;
        }
        protoBuf$Class.fqName_ = this.f411f;
        if ((i3 & 4) == 4) {
            i10 |= 4;
        }
        protoBuf$Class.companionObjectName_ = this.f412g;
        if ((this.f409d & 8) == 8) {
            this.f413h = Collections.unmodifiableList(this.f413h);
            this.f409d &= -9;
        }
        protoBuf$Class.typeParameter_ = this.f413h;
        if ((this.f409d & 16) == 16) {
            this.f414i = Collections.unmodifiableList(this.f414i);
            this.f409d &= -17;
        }
        protoBuf$Class.supertype_ = this.f414i;
        if ((this.f409d & 32) == 32) {
            this.j = Collections.unmodifiableList(this.j);
            this.f409d &= -33;
        }
        protoBuf$Class.supertypeId_ = this.j;
        if ((this.f409d & 64) == 64) {
            this.k = Collections.unmodifiableList(this.k);
            this.f409d &= -65;
        }
        protoBuf$Class.nestedClassName_ = this.k;
        if ((this.f409d & 128) == 128) {
            this.f415l = Collections.unmodifiableList(this.f415l);
            this.f409d &= GifError.ERR_UNKNOWN_CHIP;
        }
        protoBuf$Class.contextReceiverType_ = this.f415l;
        if ((this.f409d & 256) == 256) {
            this.f416m = Collections.unmodifiableList(this.f416m);
            this.f409d &= -257;
        }
        protoBuf$Class.contextReceiverTypeId_ = this.f416m;
        if ((this.f409d & 512) == 512) {
            this.f417n = Collections.unmodifiableList(this.f417n);
            this.f409d &= -513;
        }
        protoBuf$Class.constructor_ = this.f417n;
        if ((this.f409d & 1024) == 1024) {
            this.f418o = Collections.unmodifiableList(this.f418o);
            this.f409d &= -1025;
        }
        protoBuf$Class.function_ = this.f418o;
        if ((this.f409d & 2048) == 2048) {
            this.f419p = Collections.unmodifiableList(this.f419p);
            this.f409d &= -2049;
        }
        protoBuf$Class.property_ = this.f419p;
        if ((this.f409d & 4096) == 4096) {
            this.f420q = Collections.unmodifiableList(this.f420q);
            this.f409d &= -4097;
        }
        protoBuf$Class.typeAlias_ = this.f420q;
        if ((this.f409d & 8192) == 8192) {
            this.f421r = Collections.unmodifiableList(this.f421r);
            this.f409d &= -8193;
        }
        protoBuf$Class.enumEntry_ = this.f421r;
        if ((this.f409d & 16384) == 16384) {
            this.f422s = Collections.unmodifiableList(this.f422s);
            this.f409d &= -16385;
        }
        protoBuf$Class.sealedSubclassFqName_ = this.f422s;
        if ((i3 & 32768) == 32768) {
            i10 |= 8;
        }
        protoBuf$Class.inlineClassUnderlyingPropertyName_ = this.f423t;
        if ((i3 & DataUtil.SIZE_64K) == 65536) {
            i10 |= 16;
        }
        protoBuf$Class.inlineClassUnderlyingType_ = this.f424u;
        if ((i3 & 131072) == 131072) {
            i10 |= 32;
        }
        protoBuf$Class.inlineClassUnderlyingTypeId_ = this.f425v;
        if ((this.f409d & 262144) == 262144) {
            this.w = Collections.unmodifiableList(this.w);
            this.f409d &= -262145;
        }
        protoBuf$Class.multiFieldValueClassUnderlyingName_ = this.w;
        if ((this.f409d & 524288) == 524288) {
            this.x = Collections.unmodifiableList(this.x);
            this.f409d &= -524289;
        }
        protoBuf$Class.multiFieldValueClassUnderlyingType_ = this.x;
        if ((this.f409d & 1048576) == 1048576) {
            this.f426y = Collections.unmodifiableList(this.f426y);
            this.f409d &= -1048577;
        }
        protoBuf$Class.multiFieldValueClassUnderlyingTypeId_ = this.f426y;
        if ((i3 & 2097152) == 2097152) {
            i10 |= 64;
        }
        protoBuf$Class.typeTable_ = this.f427z;
        if ((this.f409d & 4194304) == 4194304) {
            this.f407A = Collections.unmodifiableList(this.f407A);
            this.f409d &= -4194305;
        }
        protoBuf$Class.versionRequirement_ = this.f407A;
        if ((i3 & 8388608) == 8388608) {
            i10 |= 128;
        }
        protoBuf$Class.versionRequirementTable_ = this.f408B;
        protoBuf$Class.bitField0_ = i10;
        return protoBuf$Class;
    }

    public final c f(ProtoBuf$Class protoBuf$Class) {
        if (protoBuf$Class == ProtoBuf$Class.getDefaultInstance()) {
            return this;
        }
        if (protoBuf$Class.hasFlags()) {
            int flags = protoBuf$Class.getFlags();
            this.f409d |= 1;
            this.f410e = flags;
        }
        if (protoBuf$Class.hasFqName()) {
            int fqName = protoBuf$Class.getFqName();
            this.f409d |= 2;
            this.f411f = fqName;
        }
        if (protoBuf$Class.hasCompanionObjectName()) {
            int companionObjectName = protoBuf$Class.getCompanionObjectName();
            this.f409d |= 4;
            this.f412g = companionObjectName;
        }
        if (!protoBuf$Class.typeParameter_.isEmpty()) {
            if (this.f413h.isEmpty()) {
                this.f413h = protoBuf$Class.typeParameter_;
                this.f409d &= -9;
            } else {
                if ((this.f409d & 8) != 8) {
                    this.f413h = new ArrayList(this.f413h);
                    this.f409d |= 8;
                }
                this.f413h.addAll(protoBuf$Class.typeParameter_);
            }
        }
        if (!protoBuf$Class.supertype_.isEmpty()) {
            if (this.f414i.isEmpty()) {
                this.f414i = protoBuf$Class.supertype_;
                this.f409d &= -17;
            } else {
                if ((this.f409d & 16) != 16) {
                    this.f414i = new ArrayList(this.f414i);
                    this.f409d |= 16;
                }
                this.f414i.addAll(protoBuf$Class.supertype_);
            }
        }
        if (!protoBuf$Class.supertypeId_.isEmpty()) {
            if (this.j.isEmpty()) {
                this.j = protoBuf$Class.supertypeId_;
                this.f409d &= -33;
            } else {
                if ((this.f409d & 32) != 32) {
                    this.j = new ArrayList(this.j);
                    this.f409d |= 32;
                }
                this.j.addAll(protoBuf$Class.supertypeId_);
            }
        }
        if (!protoBuf$Class.nestedClassName_.isEmpty()) {
            if (this.k.isEmpty()) {
                this.k = protoBuf$Class.nestedClassName_;
                this.f409d &= -65;
            } else {
                if ((this.f409d & 64) != 64) {
                    this.k = new ArrayList(this.k);
                    this.f409d |= 64;
                }
                this.k.addAll(protoBuf$Class.nestedClassName_);
            }
        }
        if (!protoBuf$Class.contextReceiverType_.isEmpty()) {
            if (this.f415l.isEmpty()) {
                this.f415l = protoBuf$Class.contextReceiverType_;
                this.f409d &= GifError.ERR_UNKNOWN_CHIP;
            } else {
                if ((this.f409d & 128) != 128) {
                    this.f415l = new ArrayList(this.f415l);
                    this.f409d |= 128;
                }
                this.f415l.addAll(protoBuf$Class.contextReceiverType_);
            }
        }
        if (!protoBuf$Class.contextReceiverTypeId_.isEmpty()) {
            if (this.f416m.isEmpty()) {
                this.f416m = protoBuf$Class.contextReceiverTypeId_;
                this.f409d &= -257;
            } else {
                if ((this.f409d & 256) != 256) {
                    this.f416m = new ArrayList(this.f416m);
                    this.f409d |= 256;
                }
                this.f416m.addAll(protoBuf$Class.contextReceiverTypeId_);
            }
        }
        if (!protoBuf$Class.constructor_.isEmpty()) {
            if (this.f417n.isEmpty()) {
                this.f417n = protoBuf$Class.constructor_;
                this.f409d &= -513;
            } else {
                if ((this.f409d & 512) != 512) {
                    this.f417n = new ArrayList(this.f417n);
                    this.f409d |= 512;
                }
                this.f417n.addAll(protoBuf$Class.constructor_);
            }
        }
        if (!protoBuf$Class.function_.isEmpty()) {
            if (this.f418o.isEmpty()) {
                this.f418o = protoBuf$Class.function_;
                this.f409d &= -1025;
            } else {
                if ((this.f409d & 1024) != 1024) {
                    this.f418o = new ArrayList(this.f418o);
                    this.f409d |= 1024;
                }
                this.f418o.addAll(protoBuf$Class.function_);
            }
        }
        if (!protoBuf$Class.property_.isEmpty()) {
            if (this.f419p.isEmpty()) {
                this.f419p = protoBuf$Class.property_;
                this.f409d &= -2049;
            } else {
                if ((this.f409d & 2048) != 2048) {
                    this.f419p = new ArrayList(this.f419p);
                    this.f409d |= 2048;
                }
                this.f419p.addAll(protoBuf$Class.property_);
            }
        }
        if (!protoBuf$Class.typeAlias_.isEmpty()) {
            if (this.f420q.isEmpty()) {
                this.f420q = protoBuf$Class.typeAlias_;
                this.f409d &= -4097;
            } else {
                if ((this.f409d & 4096) != 4096) {
                    this.f420q = new ArrayList(this.f420q);
                    this.f409d |= 4096;
                }
                this.f420q.addAll(protoBuf$Class.typeAlias_);
            }
        }
        if (!protoBuf$Class.enumEntry_.isEmpty()) {
            if (this.f421r.isEmpty()) {
                this.f421r = protoBuf$Class.enumEntry_;
                this.f409d &= -8193;
            } else {
                if ((this.f409d & 8192) != 8192) {
                    this.f421r = new ArrayList(this.f421r);
                    this.f409d |= 8192;
                }
                this.f421r.addAll(protoBuf$Class.enumEntry_);
            }
        }
        if (!protoBuf$Class.sealedSubclassFqName_.isEmpty()) {
            if (this.f422s.isEmpty()) {
                this.f422s = protoBuf$Class.sealedSubclassFqName_;
                this.f409d &= -16385;
            } else {
                if ((this.f409d & 16384) != 16384) {
                    this.f422s = new ArrayList(this.f422s);
                    this.f409d |= 16384;
                }
                this.f422s.addAll(protoBuf$Class.sealedSubclassFqName_);
            }
        }
        if (protoBuf$Class.hasInlineClassUnderlyingPropertyName()) {
            int inlineClassUnderlyingPropertyName = protoBuf$Class.getInlineClassUnderlyingPropertyName();
            this.f409d |= 32768;
            this.f423t = inlineClassUnderlyingPropertyName;
        }
        if (protoBuf$Class.hasInlineClassUnderlyingType()) {
            ProtoBuf$Type inlineClassUnderlyingType = protoBuf$Class.getInlineClassUnderlyingType();
            if ((this.f409d & DataUtil.SIZE_64K) != 65536 || this.f424u == ProtoBuf$Type.getDefaultInstance()) {
                this.f424u = inlineClassUnderlyingType;
            } else {
                t tVarNewBuilder = ProtoBuf$Type.newBuilder(this.f424u);
                tVarNewBuilder.e(inlineClassUnderlyingType);
                this.f424u = tVarNewBuilder.d();
            }
            this.f409d |= DataUtil.SIZE_64K;
        }
        if (protoBuf$Class.hasInlineClassUnderlyingTypeId()) {
            int inlineClassUnderlyingTypeId = protoBuf$Class.getInlineClassUnderlyingTypeId();
            this.f409d |= 131072;
            this.f425v = inlineClassUnderlyingTypeId;
        }
        if (!protoBuf$Class.multiFieldValueClassUnderlyingName_.isEmpty()) {
            if (this.w.isEmpty()) {
                this.w = protoBuf$Class.multiFieldValueClassUnderlyingName_;
                this.f409d &= -262145;
            } else {
                if ((this.f409d & 262144) != 262144) {
                    this.w = new ArrayList(this.w);
                    this.f409d |= 262144;
                }
                this.w.addAll(protoBuf$Class.multiFieldValueClassUnderlyingName_);
            }
        }
        if (!protoBuf$Class.multiFieldValueClassUnderlyingType_.isEmpty()) {
            if (this.x.isEmpty()) {
                this.x = protoBuf$Class.multiFieldValueClassUnderlyingType_;
                this.f409d &= -524289;
            } else {
                if ((this.f409d & 524288) != 524288) {
                    this.x = new ArrayList(this.x);
                    this.f409d |= 524288;
                }
                this.x.addAll(protoBuf$Class.multiFieldValueClassUnderlyingType_);
            }
        }
        if (!protoBuf$Class.multiFieldValueClassUnderlyingTypeId_.isEmpty()) {
            if (this.f426y.isEmpty()) {
                this.f426y = protoBuf$Class.multiFieldValueClassUnderlyingTypeId_;
                this.f409d &= -1048577;
            } else {
                if ((this.f409d & 1048576) != 1048576) {
                    this.f426y = new ArrayList(this.f426y);
                    this.f409d |= 1048576;
                }
                this.f426y.addAll(protoBuf$Class.multiFieldValueClassUnderlyingTypeId_);
            }
        }
        if (protoBuf$Class.hasTypeTable()) {
            ProtoBuf$TypeTable typeTable = protoBuf$Class.getTypeTable();
            if ((this.f409d & 2097152) != 2097152 || this.f427z == ProtoBuf$TypeTable.getDefaultInstance()) {
                this.f427z = typeTable;
            } else {
                m mVarNewBuilder = ProtoBuf$TypeTable.newBuilder(this.f427z);
                mVarNewBuilder.d(typeTable);
                this.f427z = mVarNewBuilder.c();
            }
            this.f409d |= 2097152;
        }
        if (!protoBuf$Class.versionRequirement_.isEmpty()) {
            if (this.f407A.isEmpty()) {
                this.f407A = protoBuf$Class.versionRequirement_;
                this.f409d &= -4194305;
            } else {
                if ((this.f409d & 4194304) != 4194304) {
                    this.f407A = new ArrayList(this.f407A);
                    this.f409d |= 4194304;
                }
                this.f407A.addAll(protoBuf$Class.versionRequirement_);
            }
        }
        if (protoBuf$Class.hasVersionRequirementTable()) {
            ProtoBuf$VersionRequirementTable versionRequirementTable = protoBuf$Class.getVersionRequirementTable();
            if ((this.f409d & 8388608) != 8388608 || this.f408B == ProtoBuf$VersionRequirementTable.getDefaultInstance()) {
                this.f408B = versionRequirementTable;
            } else {
                o oVarNewBuilder = ProtoBuf$VersionRequirementTable.newBuilder(this.f408B);
                oVarNewBuilder.d(versionRequirementTable);
                this.f408B = oVarNewBuilder.c();
            }
            this.f409d |= 8388608;
        }
        c(protoBuf$Class);
        this.f34532a = this.f34532a.b(protoBuf$Class.unknownFields);
        return this;
    }
}
