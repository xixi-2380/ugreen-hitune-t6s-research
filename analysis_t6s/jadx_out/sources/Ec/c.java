package Ec;

import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmMethodSignature;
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
public final class c extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1405b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1406d;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        JvmProtoBuf$JvmMethodSignature jvmProtoBuf$JvmMethodSignature = null;
        try {
            try {
                d((JvmProtoBuf$JvmMethodSignature) JvmProtoBuf$JvmMethodSignature.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                JvmProtoBuf$JvmMethodSignature jvmProtoBuf$JvmMethodSignature2 = (JvmProtoBuf$JvmMethodSignature) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    jvmProtoBuf$JvmMethodSignature = jvmProtoBuf$JvmMethodSignature2;
                    if (jvmProtoBuf$JvmMethodSignature != null) {
                        d(jvmProtoBuf$JvmMethodSignature);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (jvmProtoBuf$JvmMethodSignature != null) {
                d(jvmProtoBuf$JvmMethodSignature);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((JvmProtoBuf$JvmMethodSignature) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        JvmProtoBuf$JvmMethodSignature jvmProtoBuf$JvmMethodSignatureC = c();
        if (jvmProtoBuf$JvmMethodSignatureC.isInitialized()) {
            return jvmProtoBuf$JvmMethodSignatureC;
        }
        throw new UninitializedMessageException(jvmProtoBuf$JvmMethodSignatureC);
    }

    public final JvmProtoBuf$JvmMethodSignature c() {
        JvmProtoBuf$JvmMethodSignature jvmProtoBuf$JvmMethodSignature = new JvmProtoBuf$JvmMethodSignature(this);
        int i3 = this.f1405b;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        jvmProtoBuf$JvmMethodSignature.name_ = this.c;
        if ((i3 & 2) == 2) {
            i10 |= 2;
        }
        jvmProtoBuf$JvmMethodSignature.desc_ = this.f1406d;
        jvmProtoBuf$JvmMethodSignature.bitField0_ = i10;
        return jvmProtoBuf$JvmMethodSignature;
    }

    public final Object clone() {
        c cVar = new c();
        cVar.d(c());
        return cVar;
    }

    public final void d(JvmProtoBuf$JvmMethodSignature jvmProtoBuf$JvmMethodSignature) {
        if (jvmProtoBuf$JvmMethodSignature == JvmProtoBuf$JvmMethodSignature.getDefaultInstance()) {
            return;
        }
        if (jvmProtoBuf$JvmMethodSignature.hasName()) {
            int name = jvmProtoBuf$JvmMethodSignature.getName();
            this.f1405b |= 1;
            this.c = name;
        }
        if (jvmProtoBuf$JvmMethodSignature.hasDesc()) {
            int desc = jvmProtoBuf$JvmMethodSignature.getDesc();
            this.f1405b |= 2;
            this.f1406d = desc;
        }
        this.f34532a = this.f34532a.b(jvmProtoBuf$JvmMethodSignature.unknownFields);
    }
}
