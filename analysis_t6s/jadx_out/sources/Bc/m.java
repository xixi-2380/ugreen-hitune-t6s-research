package Bc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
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
public final class m extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f481b;
    public List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f482d;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$TypeTable protoBuf$TypeTable = null;
        try {
            try {
                d((ProtoBuf$TypeTable) ProtoBuf$TypeTable.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$TypeTable protoBuf$TypeTable2 = (ProtoBuf$TypeTable) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$TypeTable = protoBuf$TypeTable2;
                    if (protoBuf$TypeTable != null) {
                        d(protoBuf$TypeTable);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$TypeTable != null) {
                d(protoBuf$TypeTable);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((ProtoBuf$TypeTable) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        ProtoBuf$TypeTable protoBuf$TypeTableC = c();
        if (protoBuf$TypeTableC.isInitialized()) {
            return protoBuf$TypeTableC;
        }
        throw new UninitializedMessageException(protoBuf$TypeTableC);
    }

    public final ProtoBuf$TypeTable c() {
        ProtoBuf$TypeTable protoBuf$TypeTable = new ProtoBuf$TypeTable(this);
        int i3 = this.f481b;
        if ((i3 & 1) == 1) {
            this.c = Collections.unmodifiableList(this.c);
            this.f481b &= -2;
        }
        protoBuf$TypeTable.type_ = this.c;
        int i10 = (i3 & 2) != 2 ? 0 : 1;
        protoBuf$TypeTable.firstNullable_ = this.f482d;
        protoBuf$TypeTable.bitField0_ = i10;
        return protoBuf$TypeTable;
    }

    public final Object clone() {
        m mVar = new m();
        mVar.c = Collections.EMPTY_LIST;
        mVar.f482d = -1;
        mVar.d(c());
        return mVar;
    }

    public final void d(ProtoBuf$TypeTable protoBuf$TypeTable) {
        if (protoBuf$TypeTable == ProtoBuf$TypeTable.getDefaultInstance()) {
            return;
        }
        if (!protoBuf$TypeTable.type_.isEmpty()) {
            if (this.c.isEmpty()) {
                this.c = protoBuf$TypeTable.type_;
                this.f481b &= -2;
            } else {
                if ((this.f481b & 1) != 1) {
                    this.c = new ArrayList(this.c);
                    this.f481b |= 1;
                }
                this.c.addAll(protoBuf$TypeTable.type_);
            }
        }
        if (protoBuf$TypeTable.hasFirstNullable()) {
            int firstNullable = protoBuf$TypeTable.getFirstNullable();
            this.f481b |= 2;
            this.f482d = firstNullable;
        }
        this.f34532a = this.f34532a.b(protoBuf$TypeTable.unknownFields);
    }
}
