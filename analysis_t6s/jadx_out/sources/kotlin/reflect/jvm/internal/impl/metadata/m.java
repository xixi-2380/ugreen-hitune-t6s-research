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
public final class m extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34407b;
    public List c;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$QualifiedNameTable protoBuf$QualifiedNameTable = null;
        try {
            try {
                d((ProtoBuf$QualifiedNameTable) ProtoBuf$QualifiedNameTable.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$QualifiedNameTable protoBuf$QualifiedNameTable2 = (ProtoBuf$QualifiedNameTable) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$QualifiedNameTable = protoBuf$QualifiedNameTable2;
                    if (protoBuf$QualifiedNameTable != null) {
                        d(protoBuf$QualifiedNameTable);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$QualifiedNameTable != null) {
                d(protoBuf$QualifiedNameTable);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((ProtoBuf$QualifiedNameTable) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.y build() {
        ProtoBuf$QualifiedNameTable protoBuf$QualifiedNameTableC = c();
        if (protoBuf$QualifiedNameTableC.isInitialized()) {
            return protoBuf$QualifiedNameTableC;
        }
        throw new UninitializedMessageException(protoBuf$QualifiedNameTableC);
    }

    public final ProtoBuf$QualifiedNameTable c() {
        ProtoBuf$QualifiedNameTable protoBuf$QualifiedNameTable = new ProtoBuf$QualifiedNameTable(this);
        if ((this.f34407b & 1) == 1) {
            this.c = Collections.unmodifiableList(this.c);
            this.f34407b &= -2;
        }
        protoBuf$QualifiedNameTable.qualifiedName_ = this.c;
        return protoBuf$QualifiedNameTable;
    }

    public final Object clone() {
        m mVar = new m();
        mVar.c = Collections.EMPTY_LIST;
        mVar.d(c());
        return mVar;
    }

    public final void d(ProtoBuf$QualifiedNameTable protoBuf$QualifiedNameTable) {
        if (protoBuf$QualifiedNameTable == ProtoBuf$QualifiedNameTable.getDefaultInstance()) {
            return;
        }
        if (!protoBuf$QualifiedNameTable.qualifiedName_.isEmpty()) {
            if (this.c.isEmpty()) {
                this.c = protoBuf$QualifiedNameTable.qualifiedName_;
                this.f34407b &= -2;
            } else {
                if ((this.f34407b & 1) != 1) {
                    this.c = new ArrayList(this.c);
                    this.f34407b |= 1;
                }
                this.c.addAll(protoBuf$QualifiedNameTable.qualifiedName_);
            }
        }
        this.f34532a = this.f34532a.b(protoBuf$QualifiedNameTable.unknownFields);
    }
}
