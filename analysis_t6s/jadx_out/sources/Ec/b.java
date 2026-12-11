package Ec;

import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmFieldSignature;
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
public final class b extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1403b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1404d;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        JvmProtoBuf$JvmFieldSignature jvmProtoBuf$JvmFieldSignature = null;
        try {
            try {
                d((JvmProtoBuf$JvmFieldSignature) JvmProtoBuf$JvmFieldSignature.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                JvmProtoBuf$JvmFieldSignature jvmProtoBuf$JvmFieldSignature2 = (JvmProtoBuf$JvmFieldSignature) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    jvmProtoBuf$JvmFieldSignature = jvmProtoBuf$JvmFieldSignature2;
                    if (jvmProtoBuf$JvmFieldSignature != null) {
                        d(jvmProtoBuf$JvmFieldSignature);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (jvmProtoBuf$JvmFieldSignature != null) {
                d(jvmProtoBuf$JvmFieldSignature);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((JvmProtoBuf$JvmFieldSignature) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        JvmProtoBuf$JvmFieldSignature jvmProtoBuf$JvmFieldSignatureC = c();
        if (jvmProtoBuf$JvmFieldSignatureC.isInitialized()) {
            return jvmProtoBuf$JvmFieldSignatureC;
        }
        throw new UninitializedMessageException(jvmProtoBuf$JvmFieldSignatureC);
    }

    public final JvmProtoBuf$JvmFieldSignature c() {
        JvmProtoBuf$JvmFieldSignature jvmProtoBuf$JvmFieldSignature = new JvmProtoBuf$JvmFieldSignature(this);
        int i3 = this.f1403b;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        jvmProtoBuf$JvmFieldSignature.name_ = this.c;
        if ((i3 & 2) == 2) {
            i10 |= 2;
        }
        jvmProtoBuf$JvmFieldSignature.desc_ = this.f1404d;
        jvmProtoBuf$JvmFieldSignature.bitField0_ = i10;
        return jvmProtoBuf$JvmFieldSignature;
    }

    public final Object clone() {
        b bVar = new b();
        bVar.d(c());
        return bVar;
    }

    public final void d(JvmProtoBuf$JvmFieldSignature jvmProtoBuf$JvmFieldSignature) {
        if (jvmProtoBuf$JvmFieldSignature == JvmProtoBuf$JvmFieldSignature.getDefaultInstance()) {
            return;
        }
        if (jvmProtoBuf$JvmFieldSignature.hasName()) {
            int name = jvmProtoBuf$JvmFieldSignature.getName();
            this.f1403b |= 1;
            this.c = name;
        }
        if (jvmProtoBuf$JvmFieldSignature.hasDesc()) {
            int desc = jvmProtoBuf$JvmFieldSignature.getDesc();
            this.f1403b |= 2;
            this.f1404d = desc;
        }
        this.f34532a = this.f34532a.b(jvmProtoBuf$JvmFieldSignature.unknownFields);
    }
}
