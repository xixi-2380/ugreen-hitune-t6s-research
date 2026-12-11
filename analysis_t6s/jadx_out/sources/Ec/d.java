package Ec;

import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmFieldSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmMethodSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature;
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
public final class d extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1407b;
    public JvmProtoBuf$JvmFieldSignature c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JvmProtoBuf$JvmMethodSignature f1408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JvmProtoBuf$JvmMethodSignature f1409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public JvmProtoBuf$JvmMethodSignature f1410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public JvmProtoBuf$JvmMethodSignature f1411g;

    public static d d() {
        d dVar = new d();
        dVar.c = JvmProtoBuf$JvmFieldSignature.getDefaultInstance();
        dVar.f1408d = JvmProtoBuf$JvmMethodSignature.getDefaultInstance();
        dVar.f1409e = JvmProtoBuf$JvmMethodSignature.getDefaultInstance();
        dVar.f1410f = JvmProtoBuf$JvmMethodSignature.getDefaultInstance();
        dVar.f1411g = JvmProtoBuf$JvmMethodSignature.getDefaultInstance();
        return dVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        JvmProtoBuf$JvmPropertySignature jvmProtoBuf$JvmPropertySignature = null;
        try {
            try {
                e((JvmProtoBuf$JvmPropertySignature) JvmProtoBuf$JvmPropertySignature.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                JvmProtoBuf$JvmPropertySignature jvmProtoBuf$JvmPropertySignature2 = (JvmProtoBuf$JvmPropertySignature) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    jvmProtoBuf$JvmPropertySignature = jvmProtoBuf$JvmPropertySignature2;
                    if (jvmProtoBuf$JvmPropertySignature != null) {
                        e(jvmProtoBuf$JvmPropertySignature);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (jvmProtoBuf$JvmPropertySignature != null) {
                e(jvmProtoBuf$JvmPropertySignature);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        e((JvmProtoBuf$JvmPropertySignature) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        JvmProtoBuf$JvmPropertySignature jvmProtoBuf$JvmPropertySignatureC = c();
        if (jvmProtoBuf$JvmPropertySignatureC.isInitialized()) {
            return jvmProtoBuf$JvmPropertySignatureC;
        }
        throw new UninitializedMessageException(jvmProtoBuf$JvmPropertySignatureC);
    }

    public final JvmProtoBuf$JvmPropertySignature c() {
        JvmProtoBuf$JvmPropertySignature jvmProtoBuf$JvmPropertySignature = new JvmProtoBuf$JvmPropertySignature(this);
        int i3 = this.f1407b;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        jvmProtoBuf$JvmPropertySignature.field_ = this.c;
        if ((i3 & 2) == 2) {
            i10 |= 2;
        }
        jvmProtoBuf$JvmPropertySignature.syntheticMethod_ = this.f1408d;
        if ((i3 & 4) == 4) {
            i10 |= 4;
        }
        jvmProtoBuf$JvmPropertySignature.getter_ = this.f1409e;
        if ((i3 & 8) == 8) {
            i10 |= 8;
        }
        jvmProtoBuf$JvmPropertySignature.setter_ = this.f1410f;
        if ((i3 & 16) == 16) {
            i10 |= 16;
        }
        jvmProtoBuf$JvmPropertySignature.delegateMethod_ = this.f1411g;
        jvmProtoBuf$JvmPropertySignature.bitField0_ = i10;
        return jvmProtoBuf$JvmPropertySignature;
    }

    public final Object clone() {
        d dVarD = d();
        dVarD.e(c());
        return dVarD;
    }

    public final void e(JvmProtoBuf$JvmPropertySignature jvmProtoBuf$JvmPropertySignature) {
        if (jvmProtoBuf$JvmPropertySignature == JvmProtoBuf$JvmPropertySignature.getDefaultInstance()) {
            return;
        }
        if (jvmProtoBuf$JvmPropertySignature.hasField()) {
            JvmProtoBuf$JvmFieldSignature field = jvmProtoBuf$JvmPropertySignature.getField();
            if ((this.f1407b & 1) != 1 || this.c == JvmProtoBuf$JvmFieldSignature.getDefaultInstance()) {
                this.c = field;
            } else {
                b bVarNewBuilder = JvmProtoBuf$JvmFieldSignature.newBuilder(this.c);
                bVarNewBuilder.d(field);
                this.c = bVarNewBuilder.c();
            }
            this.f1407b |= 1;
        }
        if (jvmProtoBuf$JvmPropertySignature.hasSyntheticMethod()) {
            JvmProtoBuf$JvmMethodSignature syntheticMethod = jvmProtoBuf$JvmPropertySignature.getSyntheticMethod();
            if ((this.f1407b & 2) != 2 || this.f1408d == JvmProtoBuf$JvmMethodSignature.getDefaultInstance()) {
                this.f1408d = syntheticMethod;
            } else {
                c cVarNewBuilder = JvmProtoBuf$JvmMethodSignature.newBuilder(this.f1408d);
                cVarNewBuilder.d(syntheticMethod);
                this.f1408d = cVarNewBuilder.c();
            }
            this.f1407b |= 2;
        }
        if (jvmProtoBuf$JvmPropertySignature.hasGetter()) {
            JvmProtoBuf$JvmMethodSignature getter = jvmProtoBuf$JvmPropertySignature.getGetter();
            if ((this.f1407b & 4) != 4 || this.f1409e == JvmProtoBuf$JvmMethodSignature.getDefaultInstance()) {
                this.f1409e = getter;
            } else {
                c cVarNewBuilder2 = JvmProtoBuf$JvmMethodSignature.newBuilder(this.f1409e);
                cVarNewBuilder2.d(getter);
                this.f1409e = cVarNewBuilder2.c();
            }
            this.f1407b |= 4;
        }
        if (jvmProtoBuf$JvmPropertySignature.hasSetter()) {
            JvmProtoBuf$JvmMethodSignature setter = jvmProtoBuf$JvmPropertySignature.getSetter();
            if ((this.f1407b & 8) != 8 || this.f1410f == JvmProtoBuf$JvmMethodSignature.getDefaultInstance()) {
                this.f1410f = setter;
            } else {
                c cVarNewBuilder3 = JvmProtoBuf$JvmMethodSignature.newBuilder(this.f1410f);
                cVarNewBuilder3.d(setter);
                this.f1410f = cVarNewBuilder3.c();
            }
            this.f1407b |= 8;
        }
        if (jvmProtoBuf$JvmPropertySignature.hasDelegateMethod()) {
            JvmProtoBuf$JvmMethodSignature delegateMethod = jvmProtoBuf$JvmPropertySignature.getDelegateMethod();
            if ((this.f1407b & 16) != 16 || this.f1411g == JvmProtoBuf$JvmMethodSignature.getDefaultInstance()) {
                this.f1411g = delegateMethod;
            } else {
                c cVarNewBuilder4 = JvmProtoBuf$JvmMethodSignature.newBuilder(this.f1411g);
                cVarNewBuilder4.d(delegateMethod);
                this.f1411g = cVarNewBuilder4.c();
            }
            this.f1407b |= 16;
        }
        this.f34532a = this.f34532a.b(jvmProtoBuf$JvmPropertySignature.unknownFields);
    }
}
