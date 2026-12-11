package Bc;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$StringTable;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l;
import kotlin.reflect.jvm.internal.impl.protobuf.C1999e;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.t;
import kotlin.reflect.jvm.internal.impl.protobuf.u;
import kotlin.reflect.jvm.internal.impl.protobuf.x;
import kotlin.reflect.jvm.internal.impl.protobuf.y;
import kotlin.reflect.jvm.internal.impl.protobuf.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f472b;
    public u c;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$StringTable protoBuf$StringTable = null;
        try {
            try {
                d((ProtoBuf$StringTable) ProtoBuf$StringTable.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$StringTable protoBuf$StringTable2 = (ProtoBuf$StringTable) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$StringTable = protoBuf$StringTable2;
                    if (protoBuf$StringTable != null) {
                        d(protoBuf$StringTable);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$StringTable != null) {
                d(protoBuf$StringTable);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((ProtoBuf$StringTable) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        ProtoBuf$StringTable protoBuf$StringTableC = c();
        if (protoBuf$StringTableC.isInitialized()) {
            return protoBuf$StringTableC;
        }
        throw new UninitializedMessageException(protoBuf$StringTableC);
    }

    public final ProtoBuf$StringTable c() {
        ProtoBuf$StringTable protoBuf$StringTable = new ProtoBuf$StringTable(this);
        if ((this.f472b & 1) == 1) {
            this.c = this.c.getUnmodifiableView();
            this.f472b &= -2;
        }
        protoBuf$StringTable.string_ = this.c;
        return protoBuf$StringTable;
    }

    public final Object clone() {
        k kVar = new k();
        kVar.c = t.f34545b;
        kVar.d(c());
        return kVar;
    }

    public final void d(ProtoBuf$StringTable protoBuf$StringTable) {
        if (protoBuf$StringTable == ProtoBuf$StringTable.getDefaultInstance()) {
            return;
        }
        if (!protoBuf$StringTable.string_.isEmpty()) {
            if (this.c.isEmpty()) {
                this.c = protoBuf$StringTable.string_;
                this.f472b &= -2;
            } else {
                if ((this.f472b & 1) != 1) {
                    this.c = new t(this.c);
                    this.f472b |= 1;
                }
                this.c.addAll(protoBuf$StringTable.string_);
            }
        }
        this.f34532a = this.f34532a.b(protoBuf$StringTable.unknownFields);
    }
}
