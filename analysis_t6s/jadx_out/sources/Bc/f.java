package Bc;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry;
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
public final class f extends AbstractC2007m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f434e;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$EnumEntry protoBuf$EnumEntry = null;
        try {
            try {
                d((ProtoBuf$EnumEntry) ProtoBuf$EnumEntry.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$EnumEntry protoBuf$EnumEntry2 = (ProtoBuf$EnumEntry) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$EnumEntry = protoBuf$EnumEntry2;
                    if (protoBuf$EnumEntry != null) {
                        d(protoBuf$EnumEntry);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$EnumEntry != null) {
                d(protoBuf$EnumEntry);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((ProtoBuf$EnumEntry) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        ProtoBuf$EnumEntry protoBuf$EnumEntry = new ProtoBuf$EnumEntry(this);
        int i3 = (this.f433d & 1) != 1 ? 0 : 1;
        protoBuf$EnumEntry.name_ = this.f434e;
        protoBuf$EnumEntry.bitField0_ = i3;
        if (protoBuf$EnumEntry.isInitialized()) {
            return protoBuf$EnumEntry;
        }
        throw new UninitializedMessageException(protoBuf$EnumEntry);
    }

    public final Object clone() {
        f fVar = new f();
        ProtoBuf$EnumEntry protoBuf$EnumEntry = new ProtoBuf$EnumEntry(this);
        int i3 = (this.f433d & 1) != 1 ? 0 : 1;
        protoBuf$EnumEntry.name_ = this.f434e;
        protoBuf$EnumEntry.bitField0_ = i3;
        fVar.d(protoBuf$EnumEntry);
        return fVar;
    }

    public final void d(ProtoBuf$EnumEntry protoBuf$EnumEntry) {
        if (protoBuf$EnumEntry == ProtoBuf$EnumEntry.getDefaultInstance()) {
            return;
        }
        if (protoBuf$EnumEntry.hasName()) {
            int name = protoBuf$EnumEntry.getName();
            this.f433d |= 1;
            this.f434e = name;
        }
        c(protoBuf$EnumEntry);
        this.f34532a = this.f34532a.b(protoBuf$EnumEntry.unknownFields);
    }
}
