package Bc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable;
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
public final class h extends AbstractC2007m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ProtoBuf$TypeTable f452h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ProtoBuf$VersionRequirementTable f453i;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$Package protoBuf$Package = null;
        try {
            try {
                e((ProtoBuf$Package) ProtoBuf$Package.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$Package protoBuf$Package2 = (ProtoBuf$Package) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$Package = protoBuf$Package2;
                    if (protoBuf$Package != null) {
                        e(protoBuf$Package);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$Package != null) {
                e(protoBuf$Package);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        e((ProtoBuf$Package) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        ProtoBuf$Package protoBuf$PackageD = d();
        if (protoBuf$PackageD.isInitialized()) {
            return protoBuf$PackageD;
        }
        throw new UninitializedMessageException(protoBuf$PackageD);
    }

    public final Object clone() {
        h hVar = new h();
        List list = Collections.EMPTY_LIST;
        hVar.f449e = list;
        hVar.f450f = list;
        hVar.f451g = list;
        hVar.f452h = ProtoBuf$TypeTable.getDefaultInstance();
        hVar.f453i = ProtoBuf$VersionRequirementTable.getDefaultInstance();
        hVar.e(d());
        return hVar;
    }

    public final ProtoBuf$Package d() {
        ProtoBuf$Package protoBuf$Package = new ProtoBuf$Package(this);
        int i3 = this.f448d;
        if ((i3 & 1) == 1) {
            this.f449e = Collections.unmodifiableList(this.f449e);
            this.f448d &= -2;
        }
        protoBuf$Package.function_ = this.f449e;
        if ((this.f448d & 2) == 2) {
            this.f450f = Collections.unmodifiableList(this.f450f);
            this.f448d &= -3;
        }
        protoBuf$Package.property_ = this.f450f;
        if ((this.f448d & 4) == 4) {
            this.f451g = Collections.unmodifiableList(this.f451g);
            this.f448d &= -5;
        }
        protoBuf$Package.typeAlias_ = this.f451g;
        int i10 = (i3 & 8) != 8 ? 0 : 1;
        protoBuf$Package.typeTable_ = this.f452h;
        if ((i3 & 16) == 16) {
            i10 |= 2;
        }
        protoBuf$Package.versionRequirementTable_ = this.f453i;
        protoBuf$Package.bitField0_ = i10;
        return protoBuf$Package;
    }

    public final void e(ProtoBuf$Package protoBuf$Package) {
        if (protoBuf$Package == ProtoBuf$Package.getDefaultInstance()) {
            return;
        }
        if (!protoBuf$Package.function_.isEmpty()) {
            if (this.f449e.isEmpty()) {
                this.f449e = protoBuf$Package.function_;
                this.f448d &= -2;
            } else {
                if ((this.f448d & 1) != 1) {
                    this.f449e = new ArrayList(this.f449e);
                    this.f448d |= 1;
                }
                this.f449e.addAll(protoBuf$Package.function_);
            }
        }
        if (!protoBuf$Package.property_.isEmpty()) {
            if (this.f450f.isEmpty()) {
                this.f450f = protoBuf$Package.property_;
                this.f448d &= -3;
            } else {
                if ((this.f448d & 2) != 2) {
                    this.f450f = new ArrayList(this.f450f);
                    this.f448d |= 2;
                }
                this.f450f.addAll(protoBuf$Package.property_);
            }
        }
        if (!protoBuf$Package.typeAlias_.isEmpty()) {
            if (this.f451g.isEmpty()) {
                this.f451g = protoBuf$Package.typeAlias_;
                this.f448d &= -5;
            } else {
                if ((this.f448d & 4) != 4) {
                    this.f451g = new ArrayList(this.f451g);
                    this.f448d |= 4;
                }
                this.f451g.addAll(protoBuf$Package.typeAlias_);
            }
        }
        if (protoBuf$Package.hasTypeTable()) {
            ProtoBuf$TypeTable typeTable = protoBuf$Package.getTypeTable();
            if ((this.f448d & 8) != 8 || this.f452h == ProtoBuf$TypeTable.getDefaultInstance()) {
                this.f452h = typeTable;
            } else {
                m mVarNewBuilder = ProtoBuf$TypeTable.newBuilder(this.f452h);
                mVarNewBuilder.d(typeTable);
                this.f452h = mVarNewBuilder.c();
            }
            this.f448d |= 8;
        }
        if (protoBuf$Package.hasVersionRequirementTable()) {
            ProtoBuf$VersionRequirementTable versionRequirementTable = protoBuf$Package.getVersionRequirementTable();
            if ((this.f448d & 16) != 16 || this.f453i == ProtoBuf$VersionRequirementTable.getDefaultInstance()) {
                this.f453i = versionRequirementTable;
            } else {
                o oVarNewBuilder = ProtoBuf$VersionRequirementTable.newBuilder(this.f453i);
                oVarNewBuilder.d(versionRequirementTable);
                this.f453i = oVarNewBuilder.c();
            }
            this.f448d |= 16;
        }
        c(protoBuf$Package);
        this.f34532a = this.f34532a.b(protoBuf$Package.unknownFields);
    }
}
