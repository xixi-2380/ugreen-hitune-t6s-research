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
public final class b extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34375b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ProtoBuf$Annotation.Argument.Value f34376d;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$Annotation.Argument argument = null;
        try {
            try {
                d((ProtoBuf$Annotation.Argument) ProtoBuf$Annotation.Argument.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$Annotation.Argument argument2 = (ProtoBuf$Annotation.Argument) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    argument = argument2;
                    if (argument != null) {
                        d(argument);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (argument != null) {
                d(argument);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((ProtoBuf$Annotation.Argument) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.y build() {
        ProtoBuf$Annotation.Argument argumentC = c();
        if (argumentC.isInitialized()) {
            return argumentC;
        }
        throw new UninitializedMessageException(argumentC);
    }

    public final ProtoBuf$Annotation.Argument c() {
        ProtoBuf$Annotation.Argument argument = new ProtoBuf$Annotation.Argument(this);
        int i3 = this.f34375b;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        argument.nameId_ = this.c;
        if ((i3 & 2) == 2) {
            i10 |= 2;
        }
        argument.value_ = this.f34376d;
        argument.bitField0_ = i10;
        return argument;
    }

    public final Object clone() {
        b bVar = new b();
        bVar.f34376d = ProtoBuf$Annotation.Argument.Value.getDefaultInstance();
        bVar.d(c());
        return bVar;
    }

    public final void d(ProtoBuf$Annotation.Argument argument) {
        if (argument == ProtoBuf$Annotation.Argument.getDefaultInstance()) {
            return;
        }
        if (argument.hasNameId()) {
            int nameId = argument.getNameId();
            this.f34375b |= 1;
            this.c = nameId;
        }
        if (argument.hasValue()) {
            ProtoBuf$Annotation.Argument.Value value = argument.getValue();
            if ((this.f34375b & 2) != 2 || this.f34376d == ProtoBuf$Annotation.Argument.Value.getDefaultInstance()) {
                this.f34376d = value;
            } else {
                d dVarNewBuilder = ProtoBuf$Annotation.Argument.Value.newBuilder(this.f34376d);
                dVarNewBuilder.d(value);
                this.f34376d = dVarNewBuilder.c();
            }
            this.f34375b |= 2;
        }
        this.f34532a = this.f34532a.b(argument.unknownFields);
    }
}
