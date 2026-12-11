package Bc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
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
public final class j extends AbstractC2007m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ProtoBuf$Type f463h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f464i;
    public List j;
    public ProtoBuf$Type k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f465l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f466m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f467n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ProtoBuf$ValueParameter f468o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f469p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f470q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public List f471r;

    public static j e() {
        j jVar = new j();
        jVar.f460e = 518;
        jVar.f461f = 2054;
        jVar.f463h = ProtoBuf$Type.getDefaultInstance();
        List list = Collections.EMPTY_LIST;
        jVar.j = list;
        jVar.k = ProtoBuf$Type.getDefaultInstance();
        jVar.f466m = list;
        jVar.f467n = list;
        jVar.f468o = ProtoBuf$ValueParameter.getDefaultInstance();
        jVar.f471r = list;
        return jVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$Property protoBuf$Property = null;
        try {
            try {
                f((ProtoBuf$Property) ProtoBuf$Property.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$Property protoBuf$Property2 = (ProtoBuf$Property) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$Property = protoBuf$Property2;
                    if (protoBuf$Property != null) {
                        f(protoBuf$Property);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$Property != null) {
                f(protoBuf$Property);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        f((ProtoBuf$Property) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        ProtoBuf$Property protoBuf$PropertyD = d();
        if (protoBuf$PropertyD.isInitialized()) {
            return protoBuf$PropertyD;
        }
        throw new UninitializedMessageException(protoBuf$PropertyD);
    }

    public final Object clone() {
        j jVarE = e();
        jVarE.f(d());
        return jVarE;
    }

    public final ProtoBuf$Property d() {
        ProtoBuf$Property protoBuf$Property = new ProtoBuf$Property(this);
        int i3 = this.f459d;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        protoBuf$Property.flags_ = this.f460e;
        if ((i3 & 2) == 2) {
            i10 |= 2;
        }
        protoBuf$Property.oldFlags_ = this.f461f;
        if ((i3 & 4) == 4) {
            i10 |= 4;
        }
        protoBuf$Property.name_ = this.f462g;
        if ((i3 & 8) == 8) {
            i10 |= 8;
        }
        protoBuf$Property.returnType_ = this.f463h;
        if ((i3 & 16) == 16) {
            i10 |= 16;
        }
        protoBuf$Property.returnTypeId_ = this.f464i;
        if ((this.f459d & 32) == 32) {
            this.j = Collections.unmodifiableList(this.j);
            this.f459d &= -33;
        }
        protoBuf$Property.typeParameter_ = this.j;
        if ((i3 & 64) == 64) {
            i10 |= 32;
        }
        protoBuf$Property.receiverType_ = this.k;
        if ((i3 & 128) == 128) {
            i10 |= 64;
        }
        protoBuf$Property.receiverTypeId_ = this.f465l;
        if ((this.f459d & 256) == 256) {
            this.f466m = Collections.unmodifiableList(this.f466m);
            this.f459d &= -257;
        }
        protoBuf$Property.contextReceiverType_ = this.f466m;
        if ((this.f459d & 512) == 512) {
            this.f467n = Collections.unmodifiableList(this.f467n);
            this.f459d &= -513;
        }
        protoBuf$Property.contextReceiverTypeId_ = this.f467n;
        if ((i3 & 1024) == 1024) {
            i10 |= 128;
        }
        protoBuf$Property.setterValueParameter_ = this.f468o;
        if ((i3 & 2048) == 2048) {
            i10 |= 256;
        }
        protoBuf$Property.getterFlags_ = this.f469p;
        if ((i3 & 4096) == 4096) {
            i10 |= 512;
        }
        protoBuf$Property.setterFlags_ = this.f470q;
        if ((this.f459d & 8192) == 8192) {
            this.f471r = Collections.unmodifiableList(this.f471r);
            this.f459d &= -8193;
        }
        protoBuf$Property.versionRequirement_ = this.f471r;
        protoBuf$Property.bitField0_ = i10;
        return protoBuf$Property;
    }

    public final void f(ProtoBuf$Property protoBuf$Property) {
        if (protoBuf$Property == ProtoBuf$Property.getDefaultInstance()) {
            return;
        }
        if (protoBuf$Property.hasFlags()) {
            int flags = protoBuf$Property.getFlags();
            this.f459d |= 1;
            this.f460e = flags;
        }
        if (protoBuf$Property.hasOldFlags()) {
            int oldFlags = protoBuf$Property.getOldFlags();
            this.f459d |= 2;
            this.f461f = oldFlags;
        }
        if (protoBuf$Property.hasName()) {
            int name = protoBuf$Property.getName();
            this.f459d |= 4;
            this.f462g = name;
        }
        if (protoBuf$Property.hasReturnType()) {
            ProtoBuf$Type returnType = protoBuf$Property.getReturnType();
            if ((this.f459d & 8) != 8 || this.f463h == ProtoBuf$Type.getDefaultInstance()) {
                this.f463h = returnType;
            } else {
                t tVarNewBuilder = ProtoBuf$Type.newBuilder(this.f463h);
                tVarNewBuilder.e(returnType);
                this.f463h = tVarNewBuilder.d();
            }
            this.f459d |= 8;
        }
        if (protoBuf$Property.hasReturnTypeId()) {
            int returnTypeId = protoBuf$Property.getReturnTypeId();
            this.f459d |= 16;
            this.f464i = returnTypeId;
        }
        if (!protoBuf$Property.typeParameter_.isEmpty()) {
            if (this.j.isEmpty()) {
                this.j = protoBuf$Property.typeParameter_;
                this.f459d &= -33;
            } else {
                if ((this.f459d & 32) != 32) {
                    this.j = new ArrayList(this.j);
                    this.f459d |= 32;
                }
                this.j.addAll(protoBuf$Property.typeParameter_);
            }
        }
        if (protoBuf$Property.hasReceiverType()) {
            ProtoBuf$Type receiverType = protoBuf$Property.getReceiverType();
            if ((this.f459d & 64) != 64 || this.k == ProtoBuf$Type.getDefaultInstance()) {
                this.k = receiverType;
            } else {
                t tVarNewBuilder2 = ProtoBuf$Type.newBuilder(this.k);
                tVarNewBuilder2.e(receiverType);
                this.k = tVarNewBuilder2.d();
            }
            this.f459d |= 64;
        }
        if (protoBuf$Property.hasReceiverTypeId()) {
            int receiverTypeId = protoBuf$Property.getReceiverTypeId();
            this.f459d |= 128;
            this.f465l = receiverTypeId;
        }
        if (!protoBuf$Property.contextReceiverType_.isEmpty()) {
            if (this.f466m.isEmpty()) {
                this.f466m = protoBuf$Property.contextReceiverType_;
                this.f459d &= -257;
            } else {
                if ((this.f459d & 256) != 256) {
                    this.f466m = new ArrayList(this.f466m);
                    this.f459d |= 256;
                }
                this.f466m.addAll(protoBuf$Property.contextReceiverType_);
            }
        }
        if (!protoBuf$Property.contextReceiverTypeId_.isEmpty()) {
            if (this.f467n.isEmpty()) {
                this.f467n = protoBuf$Property.contextReceiverTypeId_;
                this.f459d &= -513;
            } else {
                if ((this.f459d & 512) != 512) {
                    this.f467n = new ArrayList(this.f467n);
                    this.f459d |= 512;
                }
                this.f467n.addAll(protoBuf$Property.contextReceiverTypeId_);
            }
        }
        if (protoBuf$Property.hasSetterValueParameter()) {
            ProtoBuf$ValueParameter setterValueParameter = protoBuf$Property.getSetterValueParameter();
            if ((this.f459d & 1024) != 1024 || this.f468o == ProtoBuf$ValueParameter.getDefaultInstance()) {
                this.f468o = setterValueParameter;
            } else {
                n nVarNewBuilder = ProtoBuf$ValueParameter.newBuilder(this.f468o);
                nVarNewBuilder.e(setterValueParameter);
                this.f468o = nVarNewBuilder.d();
            }
            this.f459d |= 1024;
        }
        if (protoBuf$Property.hasGetterFlags()) {
            int getterFlags = protoBuf$Property.getGetterFlags();
            this.f459d |= 2048;
            this.f469p = getterFlags;
        }
        if (protoBuf$Property.hasSetterFlags()) {
            int setterFlags = protoBuf$Property.getSetterFlags();
            this.f459d |= 4096;
            this.f470q = setterFlags;
        }
        if (!protoBuf$Property.versionRequirement_.isEmpty()) {
            if (this.f471r.isEmpty()) {
                this.f471r = protoBuf$Property.versionRequirement_;
                this.f459d &= -8193;
            } else {
                if ((this.f459d & 8192) != 8192) {
                    this.f471r = new ArrayList(this.f471r);
                    this.f459d |= 8192;
                }
                this.f471r.addAll(protoBuf$Property.versionRequirement_);
            }
        }
        c(protoBuf$Property);
        this.f34532a = this.f34532a.b(protoBuf$Property.unknownFields);
    }
}
