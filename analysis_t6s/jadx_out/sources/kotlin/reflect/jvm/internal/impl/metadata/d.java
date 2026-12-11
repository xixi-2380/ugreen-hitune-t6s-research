package kotlin.reflect.jvm.internal.impl.metadata;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l;
import kotlin.reflect.jvm.internal.impl.protobuf.C1999e;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34377b;
    public ProtoBuf$Annotation.Argument.Value.Type c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f34378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f34379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f34380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f34383i;
    public ProtoBuf$Annotation j;
    public List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f34384l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f34385m;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$Annotation.Argument.Value value = null;
        try {
            try {
                d((ProtoBuf$Annotation.Argument.Value) ProtoBuf$Annotation.Argument.Value.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$Annotation.Argument.Value value2 = (ProtoBuf$Annotation.Argument.Value) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    value = value2;
                    if (value != null) {
                        d(value);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (value != null) {
                d(value);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((ProtoBuf$Annotation.Argument.Value) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.y build() {
        ProtoBuf$Annotation.Argument.Value valueC = c();
        if (valueC.isInitialized()) {
            return valueC;
        }
        throw new UninitializedMessageException(valueC);
    }

    public final ProtoBuf$Annotation.Argument.Value c() {
        ProtoBuf$Annotation.Argument.Value value = new ProtoBuf$Annotation.Argument.Value(this);
        int i3 = this.f34377b;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        value.type_ = this.c;
        if ((i3 & 2) == 2) {
            i10 |= 2;
        }
        value.intValue_ = this.f34378d;
        if ((i3 & 4) == 4) {
            i10 |= 4;
        }
        value.floatValue_ = this.f34379e;
        if ((i3 & 8) == 8) {
            i10 |= 8;
        }
        value.doubleValue_ = this.f34380f;
        if ((i3 & 16) == 16) {
            i10 |= 16;
        }
        value.stringValue_ = this.f34381g;
        if ((i3 & 32) == 32) {
            i10 |= 32;
        }
        value.classId_ = this.f34382h;
        if ((i3 & 64) == 64) {
            i10 |= 64;
        }
        value.enumValueId_ = this.f34383i;
        if ((i3 & 128) == 128) {
            i10 |= 128;
        }
        value.annotation_ = this.j;
        if ((this.f34377b & 256) == 256) {
            this.k = Collections.unmodifiableList(this.k);
            this.f34377b &= -257;
        }
        value.arrayElement_ = this.k;
        if ((i3 & 512) == 512) {
            i10 |= 256;
        }
        value.arrayDimensionCount_ = this.f34384l;
        if ((i3 & 1024) == 1024) {
            i10 |= 512;
        }
        value.flags_ = this.f34385m;
        value.bitField0_ = i10;
        return value;
    }

    public final Object clone() {
        d dVar = new d();
        dVar.c = ProtoBuf$Annotation.Argument.Value.Type.BYTE;
        dVar.j = ProtoBuf$Annotation.getDefaultInstance();
        dVar.k = Collections.EMPTY_LIST;
        dVar.d(c());
        return dVar;
    }

    public final void d(ProtoBuf$Annotation.Argument.Value value) {
        if (value == ProtoBuf$Annotation.Argument.Value.getDefaultInstance()) {
            return;
        }
        if (value.hasType()) {
            ProtoBuf$Annotation.Argument.Value.Type type = value.getType();
            type.getClass();
            this.f34377b |= 1;
            this.c = type;
        }
        if (value.hasIntValue()) {
            long intValue = value.getIntValue();
            this.f34377b |= 2;
            this.f34378d = intValue;
        }
        if (value.hasFloatValue()) {
            float floatValue = value.getFloatValue();
            this.f34377b |= 4;
            this.f34379e = floatValue;
        }
        if (value.hasDoubleValue()) {
            double doubleValue = value.getDoubleValue();
            this.f34377b |= 8;
            this.f34380f = doubleValue;
        }
        if (value.hasStringValue()) {
            int stringValue = value.getStringValue();
            this.f34377b |= 16;
            this.f34381g = stringValue;
        }
        if (value.hasClassId()) {
            int classId = value.getClassId();
            this.f34377b |= 32;
            this.f34382h = classId;
        }
        if (value.hasEnumValueId()) {
            int enumValueId = value.getEnumValueId();
            this.f34377b |= 64;
            this.f34383i = enumValueId;
        }
        if (value.hasAnnotation()) {
            ProtoBuf$Annotation annotation = value.getAnnotation();
            if ((this.f34377b & 128) != 128 || this.j == ProtoBuf$Annotation.getDefaultInstance()) {
                this.j = annotation;
            } else {
                f fVarNewBuilder = ProtoBuf$Annotation.newBuilder(this.j);
                fVarNewBuilder.d(annotation);
                this.j = fVarNewBuilder.c();
            }
            this.f34377b |= 128;
        }
        if (!value.arrayElement_.isEmpty()) {
            if (this.k.isEmpty()) {
                this.k = value.arrayElement_;
                this.f34377b &= -257;
            } else {
                if ((this.f34377b & 256) != 256) {
                    this.k = new ArrayList(this.k);
                    this.f34377b |= 256;
                }
                this.k.addAll(value.arrayElement_);
            }
        }
        if (value.hasArrayDimensionCount()) {
            int arrayDimensionCount = value.getArrayDimensionCount();
            this.f34377b |= 512;
            this.f34384l = arrayDimensionCount;
        }
        if (value.hasFlags()) {
            int flags = value.getFlags();
            this.f34377b |= 1024;
            this.f34385m = flags;
        }
        this.f34532a = this.f34532a.b(value.unknownFields);
    }
}
