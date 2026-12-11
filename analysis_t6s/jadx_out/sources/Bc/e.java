package Bc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Contract;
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
public final class e extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f432b;
    public List c;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$Contract protoBuf$Contract = null;
        try {
            try {
                d((ProtoBuf$Contract) ProtoBuf$Contract.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$Contract protoBuf$Contract2 = (ProtoBuf$Contract) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$Contract = protoBuf$Contract2;
                    if (protoBuf$Contract != null) {
                        d(protoBuf$Contract);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$Contract != null) {
                d(protoBuf$Contract);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((ProtoBuf$Contract) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        ProtoBuf$Contract protoBuf$ContractC = c();
        if (protoBuf$ContractC.isInitialized()) {
            return protoBuf$ContractC;
        }
        throw new UninitializedMessageException(protoBuf$ContractC);
    }

    public final ProtoBuf$Contract c() {
        ProtoBuf$Contract protoBuf$Contract = new ProtoBuf$Contract(this);
        if ((this.f432b & 1) == 1) {
            this.c = Collections.unmodifiableList(this.c);
            this.f432b &= -2;
        }
        protoBuf$Contract.effect_ = this.c;
        return protoBuf$Contract;
    }

    public final Object clone() {
        e eVar = new e();
        eVar.c = Collections.EMPTY_LIST;
        eVar.d(c());
        return eVar;
    }

    public final void d(ProtoBuf$Contract protoBuf$Contract) {
        if (protoBuf$Contract == ProtoBuf$Contract.getDefaultInstance()) {
            return;
        }
        if (!protoBuf$Contract.effect_.isEmpty()) {
            if (this.c.isEmpty()) {
                this.c = protoBuf$Contract.effect_;
                this.f432b &= -2;
            } else {
                if ((this.f432b & 1) != 1) {
                    this.c = new ArrayList(this.c);
                    this.f432b |= 1;
                }
                this.c.addAll(protoBuf$Contract.effect_);
            }
        }
        this.f34532a = this.f34532a.b(protoBuf$Contract.unknownFields);
    }
}
