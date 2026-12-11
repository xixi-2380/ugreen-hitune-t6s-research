package Bc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Contract;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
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
public final class g extends AbstractC2007m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f438g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ProtoBuf$Type f439h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f440i;
    public List j;
    public ProtoBuf$Type k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f441l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f442m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f443n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f444o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ProtoBuf$TypeTable f445p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public List f446q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ProtoBuf$Contract f447r;

    public static g e() {
        g gVar = new g();
        gVar.f436e = 6;
        gVar.f437f = 6;
        gVar.f439h = ProtoBuf$Type.getDefaultInstance();
        List list = Collections.EMPTY_LIST;
        gVar.j = list;
        gVar.k = ProtoBuf$Type.getDefaultInstance();
        gVar.f442m = list;
        gVar.f443n = list;
        gVar.f444o = list;
        gVar.f445p = ProtoBuf$TypeTable.getDefaultInstance();
        gVar.f446q = list;
        gVar.f447r = ProtoBuf$Contract.getDefaultInstance();
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$Function protoBuf$Function = null;
        try {
            try {
                f((ProtoBuf$Function) ProtoBuf$Function.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$Function protoBuf$Function2 = (ProtoBuf$Function) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$Function = protoBuf$Function2;
                    if (protoBuf$Function != null) {
                        f(protoBuf$Function);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$Function != null) {
                f(protoBuf$Function);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        f((ProtoBuf$Function) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        ProtoBuf$Function protoBuf$FunctionD = d();
        if (protoBuf$FunctionD.isInitialized()) {
            return protoBuf$FunctionD;
        }
        throw new UninitializedMessageException(protoBuf$FunctionD);
    }

    public final Object clone() {
        g gVarE = e();
        gVarE.f(d());
        return gVarE;
    }

    public final ProtoBuf$Function d() {
        ProtoBuf$Function protoBuf$Function = new ProtoBuf$Function(this);
        int i3 = this.f435d;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        protoBuf$Function.flags_ = this.f436e;
        if ((i3 & 2) == 2) {
            i10 |= 2;
        }
        protoBuf$Function.oldFlags_ = this.f437f;
        if ((i3 & 4) == 4) {
            i10 |= 4;
        }
        protoBuf$Function.name_ = this.f438g;
        if ((i3 & 8) == 8) {
            i10 |= 8;
        }
        protoBuf$Function.returnType_ = this.f439h;
        if ((i3 & 16) == 16) {
            i10 |= 16;
        }
        protoBuf$Function.returnTypeId_ = this.f440i;
        if ((this.f435d & 32) == 32) {
            this.j = Collections.unmodifiableList(this.j);
            this.f435d &= -33;
        }
        protoBuf$Function.typeParameter_ = this.j;
        if ((i3 & 64) == 64) {
            i10 |= 32;
        }
        protoBuf$Function.receiverType_ = this.k;
        if ((i3 & 128) == 128) {
            i10 |= 64;
        }
        protoBuf$Function.receiverTypeId_ = this.f441l;
        if ((this.f435d & 256) == 256) {
            this.f442m = Collections.unmodifiableList(this.f442m);
            this.f435d &= -257;
        }
        protoBuf$Function.contextReceiverType_ = this.f442m;
        if ((this.f435d & 512) == 512) {
            this.f443n = Collections.unmodifiableList(this.f443n);
            this.f435d &= -513;
        }
        protoBuf$Function.contextReceiverTypeId_ = this.f443n;
        if ((this.f435d & 1024) == 1024) {
            this.f444o = Collections.unmodifiableList(this.f444o);
            this.f435d &= -1025;
        }
        protoBuf$Function.valueParameter_ = this.f444o;
        if ((i3 & 2048) == 2048) {
            i10 |= 128;
        }
        protoBuf$Function.typeTable_ = this.f445p;
        if ((this.f435d & 4096) == 4096) {
            this.f446q = Collections.unmodifiableList(this.f446q);
            this.f435d &= -4097;
        }
        protoBuf$Function.versionRequirement_ = this.f446q;
        if ((i3 & 8192) == 8192) {
            i10 |= 256;
        }
        protoBuf$Function.contract_ = this.f447r;
        protoBuf$Function.bitField0_ = i10;
        return protoBuf$Function;
    }

    public final void f(ProtoBuf$Function protoBuf$Function) {
        if (protoBuf$Function == ProtoBuf$Function.getDefaultInstance()) {
            return;
        }
        if (protoBuf$Function.hasFlags()) {
            int flags = protoBuf$Function.getFlags();
            this.f435d |= 1;
            this.f436e = flags;
        }
        if (protoBuf$Function.hasOldFlags()) {
            int oldFlags = protoBuf$Function.getOldFlags();
            this.f435d |= 2;
            this.f437f = oldFlags;
        }
        if (protoBuf$Function.hasName()) {
            int name = protoBuf$Function.getName();
            this.f435d |= 4;
            this.f438g = name;
        }
        if (protoBuf$Function.hasReturnType()) {
            ProtoBuf$Type returnType = protoBuf$Function.getReturnType();
            if ((this.f435d & 8) != 8 || this.f439h == ProtoBuf$Type.getDefaultInstance()) {
                this.f439h = returnType;
            } else {
                t tVarNewBuilder = ProtoBuf$Type.newBuilder(this.f439h);
                tVarNewBuilder.e(returnType);
                this.f439h = tVarNewBuilder.d();
            }
            this.f435d |= 8;
        }
        if (protoBuf$Function.hasReturnTypeId()) {
            int returnTypeId = protoBuf$Function.getReturnTypeId();
            this.f435d |= 16;
            this.f440i = returnTypeId;
        }
        if (!protoBuf$Function.typeParameter_.isEmpty()) {
            if (this.j.isEmpty()) {
                this.j = protoBuf$Function.typeParameter_;
                this.f435d &= -33;
            } else {
                if ((this.f435d & 32) != 32) {
                    this.j = new ArrayList(this.j);
                    this.f435d |= 32;
                }
                this.j.addAll(protoBuf$Function.typeParameter_);
            }
        }
        if (protoBuf$Function.hasReceiverType()) {
            ProtoBuf$Type receiverType = protoBuf$Function.getReceiverType();
            if ((this.f435d & 64) != 64 || this.k == ProtoBuf$Type.getDefaultInstance()) {
                this.k = receiverType;
            } else {
                t tVarNewBuilder2 = ProtoBuf$Type.newBuilder(this.k);
                tVarNewBuilder2.e(receiverType);
                this.k = tVarNewBuilder2.d();
            }
            this.f435d |= 64;
        }
        if (protoBuf$Function.hasReceiverTypeId()) {
            int receiverTypeId = protoBuf$Function.getReceiverTypeId();
            this.f435d |= 128;
            this.f441l = receiverTypeId;
        }
        if (!protoBuf$Function.contextReceiverType_.isEmpty()) {
            if (this.f442m.isEmpty()) {
                this.f442m = protoBuf$Function.contextReceiverType_;
                this.f435d &= -257;
            } else {
                if ((this.f435d & 256) != 256) {
                    this.f442m = new ArrayList(this.f442m);
                    this.f435d |= 256;
                }
                this.f442m.addAll(protoBuf$Function.contextReceiverType_);
            }
        }
        if (!protoBuf$Function.contextReceiverTypeId_.isEmpty()) {
            if (this.f443n.isEmpty()) {
                this.f443n = protoBuf$Function.contextReceiverTypeId_;
                this.f435d &= -513;
            } else {
                if ((this.f435d & 512) != 512) {
                    this.f443n = new ArrayList(this.f443n);
                    this.f435d |= 512;
                }
                this.f443n.addAll(protoBuf$Function.contextReceiverTypeId_);
            }
        }
        if (!protoBuf$Function.valueParameter_.isEmpty()) {
            if (this.f444o.isEmpty()) {
                this.f444o = protoBuf$Function.valueParameter_;
                this.f435d &= -1025;
            } else {
                if ((this.f435d & 1024) != 1024) {
                    this.f444o = new ArrayList(this.f444o);
                    this.f435d |= 1024;
                }
                this.f444o.addAll(protoBuf$Function.valueParameter_);
            }
        }
        if (protoBuf$Function.hasTypeTable()) {
            ProtoBuf$TypeTable typeTable = protoBuf$Function.getTypeTable();
            if ((this.f435d & 2048) != 2048 || this.f445p == ProtoBuf$TypeTable.getDefaultInstance()) {
                this.f445p = typeTable;
            } else {
                m mVarNewBuilder = ProtoBuf$TypeTable.newBuilder(this.f445p);
                mVarNewBuilder.d(typeTable);
                this.f445p = mVarNewBuilder.c();
            }
            this.f435d |= 2048;
        }
        if (!protoBuf$Function.versionRequirement_.isEmpty()) {
            if (this.f446q.isEmpty()) {
                this.f446q = protoBuf$Function.versionRequirement_;
                this.f435d &= -4097;
            } else {
                if ((this.f435d & 4096) != 4096) {
                    this.f446q = new ArrayList(this.f446q);
                    this.f435d |= 4096;
                }
                this.f446q.addAll(protoBuf$Function.versionRequirement_);
            }
        }
        if (protoBuf$Function.hasContract()) {
            ProtoBuf$Contract contract = protoBuf$Function.getContract();
            if ((this.f435d & 8192) != 8192 || this.f447r == ProtoBuf$Contract.getDefaultInstance()) {
                this.f447r = contract;
            } else {
                e eVarNewBuilder = ProtoBuf$Contract.newBuilder(this.f447r);
                eVarNewBuilder.d(contract);
                this.f447r = eVarNewBuilder.c();
            }
            this.f435d |= 8192;
        }
        c(protoBuf$Function);
        this.f34532a = this.f34532a.b(protoBuf$Function.unknownFields);
    }
}
