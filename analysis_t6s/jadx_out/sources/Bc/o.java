package Bc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l;
import kotlin.reflect.jvm.internal.impl.protobuf.C1999e;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.x;
import kotlin.reflect.jvm.internal.impl.protobuf.y;
import kotlin.reflect.jvm.internal.impl.protobuf.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f489b;
    public List c;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$VersionRequirementTable protoBuf$VersionRequirementTable = null;
        try {
            try {
                d((ProtoBuf$VersionRequirementTable) ProtoBuf$VersionRequirementTable.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$VersionRequirementTable protoBuf$VersionRequirementTable2 = (ProtoBuf$VersionRequirementTable) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$VersionRequirementTable = protoBuf$VersionRequirementTable2;
                    if (protoBuf$VersionRequirementTable != null) {
                        d(protoBuf$VersionRequirementTable);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$VersionRequirementTable != null) {
                d(protoBuf$VersionRequirementTable);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((ProtoBuf$VersionRequirementTable) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        ProtoBuf$VersionRequirementTable protoBuf$VersionRequirementTableC = c();
        if (protoBuf$VersionRequirementTableC.isInitialized()) {
            return protoBuf$VersionRequirementTableC;
        }
        throw new UninitializedMessageException(protoBuf$VersionRequirementTableC);
    }

    public final ProtoBuf$VersionRequirementTable c() {
        ProtoBuf$VersionRequirementTable protoBuf$VersionRequirementTable = new ProtoBuf$VersionRequirementTable(this);
        if ((this.f489b & 1) == 1) {
            this.c = Collections.unmodifiableList(this.c);
            this.f489b &= -2;
        }
        protoBuf$VersionRequirementTable.requirement_ = this.c;
        return protoBuf$VersionRequirementTable;
    }

    public final Object clone() {
        o oVar = new o();
        oVar.c = Collections.EMPTY_LIST;
        oVar.d(c());
        return oVar;
    }

    public final void d(ProtoBuf$VersionRequirementTable protoBuf$VersionRequirementTable) {
        if (protoBuf$VersionRequirementTable == ProtoBuf$VersionRequirementTable.getDefaultInstance()) {
            return;
        }
        if (!protoBuf$VersionRequirementTable.requirement_.isEmpty()) {
            if (this.c.isEmpty()) {
                this.c = protoBuf$VersionRequirementTable.requirement_;
                this.f489b &= -2;
            } else {
                if ((this.f489b & 1) != 1) {
                    this.c = new ArrayList(this.c);
                    this.f489b |= 1;
                }
                this.c.addAll(protoBuf$VersionRequirementTable.requirement_);
            }
        }
        this.f34532a = this.f34532a.b(protoBuf$VersionRequirementTable.unknownFields);
    }
}
