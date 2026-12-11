package kotlin.reflect.jvm.internal.impl.metadata.jvm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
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
public final class a extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34392b;
    public List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f34393d;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        JvmProtoBuf$StringTableTypes jvmProtoBuf$StringTableTypes = null;
        try {
            try {
                d((JvmProtoBuf$StringTableTypes) JvmProtoBuf$StringTableTypes.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                JvmProtoBuf$StringTableTypes jvmProtoBuf$StringTableTypes2 = (JvmProtoBuf$StringTableTypes) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    jvmProtoBuf$StringTableTypes = jvmProtoBuf$StringTableTypes2;
                    if (jvmProtoBuf$StringTableTypes != null) {
                        d(jvmProtoBuf$StringTableTypes);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (jvmProtoBuf$StringTableTypes != null) {
                d(jvmProtoBuf$StringTableTypes);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((JvmProtoBuf$StringTableTypes) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        JvmProtoBuf$StringTableTypes jvmProtoBuf$StringTableTypesC = c();
        if (jvmProtoBuf$StringTableTypesC.isInitialized()) {
            return jvmProtoBuf$StringTableTypesC;
        }
        throw new UninitializedMessageException(jvmProtoBuf$StringTableTypesC);
    }

    public final JvmProtoBuf$StringTableTypes c() {
        JvmProtoBuf$StringTableTypes jvmProtoBuf$StringTableTypes = new JvmProtoBuf$StringTableTypes(this);
        if ((this.f34392b & 1) == 1) {
            this.c = Collections.unmodifiableList(this.c);
            this.f34392b &= -2;
        }
        jvmProtoBuf$StringTableTypes.record_ = this.c;
        if ((this.f34392b & 2) == 2) {
            this.f34393d = Collections.unmodifiableList(this.f34393d);
            this.f34392b &= -3;
        }
        jvmProtoBuf$StringTableTypes.localName_ = this.f34393d;
        return jvmProtoBuf$StringTableTypes;
    }

    public final Object clone() {
        a aVar = new a();
        List list = Collections.EMPTY_LIST;
        aVar.c = list;
        aVar.f34393d = list;
        aVar.d(c());
        return aVar;
    }

    public final void d(JvmProtoBuf$StringTableTypes jvmProtoBuf$StringTableTypes) {
        if (jvmProtoBuf$StringTableTypes == JvmProtoBuf$StringTableTypes.getDefaultInstance()) {
            return;
        }
        if (!jvmProtoBuf$StringTableTypes.record_.isEmpty()) {
            if (this.c.isEmpty()) {
                this.c = jvmProtoBuf$StringTableTypes.record_;
                this.f34392b &= -2;
            } else {
                if ((this.f34392b & 1) != 1) {
                    this.c = new ArrayList(this.c);
                    this.f34392b |= 1;
                }
                this.c.addAll(jvmProtoBuf$StringTableTypes.record_);
            }
        }
        if (!jvmProtoBuf$StringTableTypes.localName_.isEmpty()) {
            if (this.f34393d.isEmpty()) {
                this.f34393d = jvmProtoBuf$StringTableTypes.localName_;
                this.f34392b &= -3;
            } else {
                if ((this.f34392b & 2) != 2) {
                    this.f34393d = new ArrayList(this.f34393d);
                    this.f34392b |= 2;
                }
                this.f34393d.addAll(jvmProtoBuf$StringTableTypes.localName_);
            }
        }
        this.f34532a = this.f34532a.b(jvmProtoBuf$StringTableTypes.unknownFields);
    }
}
