package kotlin.reflect.jvm.internal.impl.metadata;

import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l;
import kotlin.reflect.jvm.internal.impl.protobuf.C1999e;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34408b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ProtoBuf$QualifiedNameTable.QualifiedName.Kind f34410e;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$QualifiedNameTable.QualifiedName qualifiedName = null;
        try {
            try {
                d((ProtoBuf$QualifiedNameTable.QualifiedName) ProtoBuf$QualifiedNameTable.QualifiedName.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$QualifiedNameTable.QualifiedName qualifiedName2 = (ProtoBuf$QualifiedNameTable.QualifiedName) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    qualifiedName = qualifiedName2;
                    if (qualifiedName != null) {
                        d(qualifiedName);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (qualifiedName != null) {
                d(qualifiedName);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((ProtoBuf$QualifiedNameTable.QualifiedName) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.y build() {
        ProtoBuf$QualifiedNameTable.QualifiedName qualifiedNameC = c();
        if (qualifiedNameC.isInitialized()) {
            return qualifiedNameC;
        }
        throw new UninitializedMessageException(qualifiedNameC);
    }

    public final ProtoBuf$QualifiedNameTable.QualifiedName c() {
        ProtoBuf$QualifiedNameTable.QualifiedName qualifiedName = new ProtoBuf$QualifiedNameTable.QualifiedName(this);
        int i3 = this.f34408b;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        qualifiedName.parentQualifiedName_ = this.c;
        if ((i3 & 2) == 2) {
            i10 |= 2;
        }
        qualifiedName.shortName_ = this.f34409d;
        if ((i3 & 4) == 4) {
            i10 |= 4;
        }
        qualifiedName.kind_ = this.f34410e;
        qualifiedName.bitField0_ = i10;
        return qualifiedName;
    }

    public final Object clone() {
        o oVar = new o();
        oVar.c = -1;
        oVar.f34410e = ProtoBuf$QualifiedNameTable.QualifiedName.Kind.PACKAGE;
        oVar.d(c());
        return oVar;
    }

    public final void d(ProtoBuf$QualifiedNameTable.QualifiedName qualifiedName) {
        if (qualifiedName == ProtoBuf$QualifiedNameTable.QualifiedName.getDefaultInstance()) {
            return;
        }
        if (qualifiedName.hasParentQualifiedName()) {
            int parentQualifiedName = qualifiedName.getParentQualifiedName();
            this.f34408b |= 1;
            this.c = parentQualifiedName;
        }
        if (qualifiedName.hasShortName()) {
            int shortName = qualifiedName.getShortName();
            this.f34408b |= 2;
            this.f34409d = shortName;
        }
        if (qualifiedName.hasKind()) {
            ProtoBuf$QualifiedNameTable.QualifiedName.Kind kind = qualifiedName.getKind();
            kind.getClass();
            this.f34408b |= 4;
            this.f34410e = kind;
        }
        this.f34532a = this.f34532a.b(qualifiedName.unknownFields);
    }
}
