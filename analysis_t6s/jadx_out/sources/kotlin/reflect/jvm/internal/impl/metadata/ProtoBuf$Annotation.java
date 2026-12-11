package kotlin.reflect.jvm.internal.impl.metadata;

import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.A;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l;
import kotlin.reflect.jvm.internal.impl.protobuf.C1997c;
import kotlin.reflect.jvm.internal.impl.protobuf.C1999e;
import kotlin.reflect.jvm.internal.impl.protobuf.C2000f;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ProtoBuf$Annotation extends GeneratedMessageLite implements z {
    public static A PARSER = new Bc.b(0);
    private static final ProtoBuf$Annotation defaultInstance;
    private List<Argument> argument_;
    private int bitField0_;
    private int id_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private final AbstractC1998d unknownFields;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Argument extends GeneratedMessageLite implements z {
        public static A PARSER = new a();
        private static final Argument defaultInstance;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int nameId_;
        private final AbstractC1998d unknownFields;
        private Value value_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Value extends GeneratedMessageLite implements z {
            public static A PARSER = new c();
            private static final Value defaultInstance;
            private ProtoBuf$Annotation annotation_;
            private int arrayDimensionCount_;
            private List<Value> arrayElement_;
            private int bitField0_;
            private int classId_;
            private double doubleValue_;
            private int enumValueId_;
            private int flags_;
            private float floatValue_;
            private long intValue_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private int stringValue_;
            private Type type_;
            private final AbstractC1998d unknownFields;

            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            public enum Type implements kotlin.reflect.jvm.internal.impl.protobuf.q {
                BYTE(0, 0),
                CHAR(1, 1),
                SHORT(2, 2),
                INT(3, 3),
                LONG(4, 4),
                FLOAT(5, 5),
                DOUBLE(6, 6),
                BOOLEAN(7, 7),
                STRING(8, 8),
                CLASS(9, 9),
                ENUM(10, 10),
                ANNOTATION(11, 11),
                ARRAY(12, 12);

                private static kotlin.reflect.jvm.internal.impl.protobuf.r internalValueMap = new e();
                private final int value;

                Type(int i3, int i10) {
                    this.value = i10;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
                public final int getNumber() {
                    return this.value;
                }

                public static Type valueOf(int i3) {
                    switch (i3) {
                        case 0:
                            return BYTE;
                        case 1:
                            return CHAR;
                        case 2:
                            return SHORT;
                        case 3:
                            return INT;
                        case 4:
                            return LONG;
                        case 5:
                            return FLOAT;
                        case 6:
                            return DOUBLE;
                        case 7:
                            return BOOLEAN;
                        case 8:
                            return STRING;
                        case 9:
                            return CLASS;
                        case 10:
                            return ENUM;
                        case 11:
                            return ANNOTATION;
                        case 12:
                            return ARRAY;
                        default:
                            return null;
                    }
                }
            }

            static {
                Value value = new Value(true);
                defaultInstance = value;
                value.initFields();
            }

            public static Value getDefaultInstance() {
                return defaultInstance;
            }

            private void initFields() {
                this.type_ = Type.BYTE;
                this.intValue_ = 0L;
                this.floatValue_ = CropImageView.DEFAULT_ASPECT_RATIO;
                this.doubleValue_ = 0.0d;
                this.stringValue_ = 0;
                this.classId_ = 0;
                this.enumValueId_ = 0;
                this.annotation_ = ProtoBuf$Annotation.getDefaultInstance();
                this.arrayElement_ = Collections.EMPTY_LIST;
                this.arrayDimensionCount_ = 0;
                this.flags_ = 0;
            }

            public static d newBuilder(Value value) {
                d dVarNewBuilder = newBuilder();
                dVarNewBuilder.d(value);
                return dVarNewBuilder;
            }

            public ProtoBuf$Annotation getAnnotation() {
                return this.annotation_;
            }

            public int getArrayDimensionCount() {
                return this.arrayDimensionCount_;
            }

            public Value getArrayElement(int i3) {
                return this.arrayElement_.get(i3);
            }

            public int getArrayElementCount() {
                return this.arrayElement_.size();
            }

            public List<Value> getArrayElementList() {
                return this.arrayElement_;
            }

            public int getClassId() {
                return this.classId_;
            }

            public double getDoubleValue() {
                return this.doubleValue_;
            }

            public int getEnumValueId() {
                return this.enumValueId_;
            }

            public int getFlags() {
                return this.flags_;
            }

            public float getFloatValue() {
                return this.floatValue_;
            }

            public long getIntValue() {
                return this.intValue_;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
            public A getParserForType() {
                return PARSER;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
            public int getSerializedSize() {
                int i3 = this.memoizedSerializedSize;
                if (i3 != -1) {
                    return i3;
                }
                int iA = (this.bitField0_ & 1) == 1 ? C2000f.a(1, this.type_.getNumber()) : 0;
                if ((this.bitField0_ & 2) == 2) {
                    long j = this.intValue_;
                    iA += C2000f.f((j >> 63) ^ (j << 1)) + C2000f.g(2);
                }
                if ((this.bitField0_ & 4) == 4) {
                    iA += C2000f.g(3) + 4;
                }
                if ((this.bitField0_ & 8) == 8) {
                    iA += C2000f.g(4) + 8;
                }
                if ((this.bitField0_ & 16) == 16) {
                    iA += C2000f.b(5, this.stringValue_);
                }
                if ((this.bitField0_ & 32) == 32) {
                    iA += C2000f.b(6, this.classId_);
                }
                if ((this.bitField0_ & 64) == 64) {
                    iA += C2000f.b(7, this.enumValueId_);
                }
                if ((this.bitField0_ & 128) == 128) {
                    iA += C2000f.d(8, this.annotation_);
                }
                for (int i10 = 0; i10 < this.arrayElement_.size(); i10++) {
                    iA += C2000f.d(9, this.arrayElement_.get(i10));
                }
                if ((this.bitField0_ & 512) == 512) {
                    iA += C2000f.b(10, this.flags_);
                }
                if ((this.bitField0_ & 256) == 256) {
                    iA += C2000f.b(11, this.arrayDimensionCount_);
                }
                int size = this.unknownFields.size() + iA;
                this.memoizedSerializedSize = size;
                return size;
            }

            public int getStringValue() {
                return this.stringValue_;
            }

            public Type getType() {
                return this.type_;
            }

            public boolean hasAnnotation() {
                return (this.bitField0_ & 128) == 128;
            }

            public boolean hasArrayDimensionCount() {
                return (this.bitField0_ & 256) == 256;
            }

            public boolean hasClassId() {
                return (this.bitField0_ & 32) == 32;
            }

            public boolean hasDoubleValue() {
                return (this.bitField0_ & 8) == 8;
            }

            public boolean hasEnumValueId() {
                return (this.bitField0_ & 64) == 64;
            }

            public boolean hasFlags() {
                return (this.bitField0_ & 512) == 512;
            }

            public boolean hasFloatValue() {
                return (this.bitField0_ & 4) == 4;
            }

            public boolean hasIntValue() {
                return (this.bitField0_ & 2) == 2;
            }

            public boolean hasStringValue() {
                return (this.bitField0_ & 16) == 16;
            }

            public boolean hasType() {
                return (this.bitField0_ & 1) == 1;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.z
            public final boolean isInitialized() {
                byte b10 = this.memoizedIsInitialized;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                if (hasAnnotation() && !getAnnotation().isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
                for (int i3 = 0; i3 < getArrayElementCount(); i3++) {
                    if (!getArrayElement(i3).isInitialized()) {
                        this.memoizedIsInitialized = (byte) 0;
                        return false;
                    }
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
            public void writeTo(C2000f c2000f) throws IOException {
                getSerializedSize();
                if ((this.bitField0_ & 1) == 1) {
                    c2000f.k(1, this.type_.getNumber());
                }
                if ((this.bitField0_ & 2) == 2) {
                    long j = this.intValue_;
                    c2000f.v(2, 0);
                    c2000f.u((j >> 63) ^ (j << 1));
                }
                if ((this.bitField0_ & 4) == 4) {
                    float f10 = this.floatValue_;
                    c2000f.v(3, 5);
                    c2000f.r(Float.floatToRawIntBits(f10));
                }
                if ((this.bitField0_ & 8) == 8) {
                    double d10 = this.doubleValue_;
                    c2000f.v(4, 1);
                    c2000f.s(Double.doubleToRawLongBits(d10));
                }
                if ((this.bitField0_ & 16) == 16) {
                    c2000f.l(5, this.stringValue_);
                }
                if ((this.bitField0_ & 32) == 32) {
                    c2000f.l(6, this.classId_);
                }
                if ((this.bitField0_ & 64) == 64) {
                    c2000f.l(7, this.enumValueId_);
                }
                if ((this.bitField0_ & 128) == 128) {
                    c2000f.n(8, this.annotation_);
                }
                for (int i3 = 0; i3 < this.arrayElement_.size(); i3++) {
                    c2000f.n(9, this.arrayElement_.get(i3));
                }
                if ((this.bitField0_ & 512) == 512) {
                    c2000f.l(10, this.flags_);
                }
                if ((this.bitField0_ & 256) == 256) {
                    c2000f.l(11, this.arrayDimensionCount_);
                }
                c2000f.p(this.unknownFields);
            }

            public static d newBuilder() {
                d dVar = new d();
                dVar.c = Type.BYTE;
                dVar.j = ProtoBuf$Annotation.getDefaultInstance();
                dVar.k = Collections.EMPTY_LIST;
                return dVar;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
            public Value getDefaultInstanceForType() {
                return defaultInstance;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
            public d newBuilderForType() {
                return newBuilder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
            public d toBuilder() {
                return newBuilder(this);
            }

            private Value(AbstractC2006l abstractC2006l) {
                super(abstractC2006l);
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = abstractC2006l.f34532a;
            }

            private Value(boolean z10) {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = AbstractC1998d.f34511a;
            }

            private Value(C1999e c1999e, C2002h c2002h) throws InvalidProtocolBufferException {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                initFields();
                C1997c c1997c = new C1997c();
                C2000f c2000fI = C2000f.i(c1997c, 1);
                boolean z10 = false;
                char c = 0;
                while (!z10) {
                    try {
                        try {
                            int iM = c1999e.m();
                            switch (iM) {
                                case 0:
                                    break;
                                case 8:
                                    int iJ = c1999e.j();
                                    Type typeValueOf = Type.valueOf(iJ);
                                    if (typeValueOf == null) {
                                        c2000fI.t(iM);
                                        c2000fI.t(iJ);
                                    } else {
                                        this.bitField0_ |= 1;
                                        this.type_ = typeValueOf;
                                        continue;
                                    }
                                    break;
                                case 16:
                                    this.bitField0_ |= 2;
                                    long jK = c1999e.k();
                                    this.intValue_ = (-(jK & 1)) ^ (jK >>> 1);
                                    continue;
                                case 29:
                                    this.bitField0_ |= 4;
                                    this.floatValue_ = Float.intBitsToFloat(c1999e.h());
                                    continue;
                                case 33:
                                    this.bitField0_ |= 8;
                                    this.doubleValue_ = Double.longBitsToDouble(c1999e.i());
                                    continue;
                                case 40:
                                    this.bitField0_ |= 16;
                                    this.stringValue_ = c1999e.j();
                                    continue;
                                case 48:
                                    this.bitField0_ |= 32;
                                    this.classId_ = c1999e.j();
                                    continue;
                                case 56:
                                    this.bitField0_ |= 64;
                                    this.enumValueId_ = c1999e.j();
                                    continue;
                                case 66:
                                    f builder = (this.bitField0_ & 128) == 128 ? this.annotation_.toBuilder() : null;
                                    ProtoBuf$Annotation protoBuf$Annotation = (ProtoBuf$Annotation) c1999e.f(ProtoBuf$Annotation.PARSER, c2002h);
                                    this.annotation_ = protoBuf$Annotation;
                                    if (builder != null) {
                                        builder.d(protoBuf$Annotation);
                                        this.annotation_ = builder.c();
                                    }
                                    this.bitField0_ |= 128;
                                    continue;
                                case 74:
                                    if ((c & 256) != 256) {
                                        this.arrayElement_ = new ArrayList();
                                        c = 256;
                                    }
                                    this.arrayElement_.add((Value) c1999e.f(PARSER, c2002h));
                                    continue;
                                case 80:
                                    this.bitField0_ |= 512;
                                    this.flags_ = c1999e.j();
                                    continue;
                                case 88:
                                    this.bitField0_ |= 256;
                                    this.arrayDimensionCount_ = c1999e.j();
                                    continue;
                                default:
                                    if (!parseUnknownField(c1999e, c2000fI, c2002h, iM)) {
                                        break;
                                    }
                                    break;
                            }
                            z10 = true;
                        } catch (Throwable th) {
                            if ((c & 256) == 256) {
                                this.arrayElement_ = Collections.unmodifiableList(this.arrayElement_);
                            }
                            try {
                                c2000fI.h();
                            } catch (IOException unused) {
                            } finally {
                                this.unknownFields = c1997c.d();
                            }
                            makeExtensionsImmutable();
                            throw th;
                        }
                    } catch (InvalidProtocolBufferException e10) {
                        throw e10.setUnfinishedMessage(this);
                    } catch (IOException e11) {
                        throw new InvalidProtocolBufferException(e11.getMessage()).setUnfinishedMessage(this);
                    }
                }
                if ((c & 256) == 256) {
                    this.arrayElement_ = Collections.unmodifiableList(this.arrayElement_);
                }
                try {
                    c2000fI.h();
                } catch (IOException unused2) {
                } finally {
                    this.unknownFields = c1997c.d();
                }
                makeExtensionsImmutable();
            }
        }

        static {
            Argument argument = new Argument(true);
            defaultInstance = argument;
            argument.initFields();
        }

        public static Argument getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.nameId_ = 0;
            this.value_ = Value.getDefaultInstance();
        }

        public static b newBuilder(Argument argument) {
            b bVarNewBuilder = newBuilder();
            bVarNewBuilder.d(argument);
            return bVarNewBuilder;
        }

        public int getNameId() {
            return this.nameId_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public A getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
        public int getSerializedSize() {
            int i3 = this.memoizedSerializedSize;
            if (i3 != -1) {
                return i3;
            }
            int iB = (this.bitField0_ & 1) == 1 ? C2000f.b(1, this.nameId_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                iB += C2000f.d(2, this.value_);
            }
            int size = this.unknownFields.size() + iB;
            this.memoizedSerializedSize = size;
            return size;
        }

        public Value getValue() {
            return this.value_;
        }

        public boolean hasNameId() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasValue() {
            return (this.bitField0_ & 2) == 2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.z
        public final boolean isInitialized() {
            byte b10 = this.memoizedIsInitialized;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!hasNameId()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (!hasValue()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (getValue().isInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
        public void writeTo(C2000f c2000f) throws IOException {
            getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                c2000f.l(1, this.nameId_);
            }
            if ((this.bitField0_ & 2) == 2) {
                c2000f.n(2, this.value_);
            }
            c2000f.p(this.unknownFields);
        }

        public static b newBuilder() {
            b bVar = new b();
            bVar.f34376d = Value.getDefaultInstance();
            return bVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public Argument getDefaultInstanceForType() {
            return defaultInstance;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
        public b newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
        public b toBuilder() {
            return newBuilder(this);
        }

        private Argument(AbstractC2006l abstractC2006l) {
            super(abstractC2006l);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC2006l.f34532a;
        }

        private Argument(boolean z10) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC1998d.f34511a;
        }

        private Argument(C1999e c1999e, C2002h c2002h) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            C1997c c1997c = new C1997c();
            C2000f c2000fI = C2000f.i(c1997c, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iM = c1999e.m();
                        if (iM != 0) {
                            if (iM == 8) {
                                this.bitField0_ |= 1;
                                this.nameId_ = c1999e.j();
                            } else if (iM != 18) {
                                if (!parseUnknownField(c1999e, c2000fI, c2002h, iM)) {
                                }
                            } else {
                                d builder = (this.bitField0_ & 2) == 2 ? this.value_.toBuilder() : null;
                                Value value = (Value) c1999e.f(Value.PARSER, c2002h);
                                this.value_ = value;
                                if (builder != null) {
                                    builder.d(value);
                                    this.value_ = builder.c();
                                }
                                this.bitField0_ |= 2;
                            }
                        }
                        z10 = true;
                    } catch (Throwable th) {
                        try {
                            c2000fI.h();
                        } catch (IOException unused) {
                        } finally {
                            this.unknownFields = c1997c.d();
                        }
                        makeExtensionsImmutable();
                        throw th;
                    }
                } catch (InvalidProtocolBufferException e10) {
                    throw e10.setUnfinishedMessage(this);
                } catch (IOException e11) {
                    throw new InvalidProtocolBufferException(e11.getMessage()).setUnfinishedMessage(this);
                }
            }
            try {
                c2000fI.h();
            } catch (IOException unused2) {
            } finally {
                this.unknownFields = c1997c.d();
            }
            makeExtensionsImmutable();
        }
    }

    static {
        ProtoBuf$Annotation protoBuf$Annotation = new ProtoBuf$Annotation(true);
        defaultInstance = protoBuf$Annotation;
        protoBuf$Annotation.initFields();
    }

    public static ProtoBuf$Annotation getDefaultInstance() {
        return defaultInstance;
    }

    private void initFields() {
        this.id_ = 0;
        this.argument_ = Collections.EMPTY_LIST;
    }

    public static f newBuilder(ProtoBuf$Annotation protoBuf$Annotation) {
        f fVarNewBuilder = newBuilder();
        fVarNewBuilder.d(protoBuf$Annotation);
        return fVarNewBuilder;
    }

    public Argument getArgument(int i3) {
        return this.argument_.get(i3);
    }

    public int getArgumentCount() {
        return this.argument_.size();
    }

    public List<Argument> getArgumentList() {
        return this.argument_;
    }

    public int getId() {
        return this.id_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public A getParserForType() {
        return PARSER;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public int getSerializedSize() {
        int i3 = this.memoizedSerializedSize;
        if (i3 != -1) {
            return i3;
        }
        int iB = (this.bitField0_ & 1) == 1 ? C2000f.b(1, this.id_) : 0;
        for (int i10 = 0; i10 < this.argument_.size(); i10++) {
            iB += C2000f.d(2, this.argument_.get(i10));
        }
        int size = this.unknownFields.size() + iB;
        this.memoizedSerializedSize = size;
        return size;
    }

    public boolean hasId() {
        return (this.bitField0_ & 1) == 1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.z
    public final boolean isInitialized() {
        byte b10 = this.memoizedIsInitialized;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!hasId()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        for (int i3 = 0; i3 < getArgumentCount(); i3++) {
            if (!getArgument(i3).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public void writeTo(C2000f c2000f) throws IOException {
        getSerializedSize();
        if ((this.bitField0_ & 1) == 1) {
            c2000f.l(1, this.id_);
        }
        for (int i3 = 0; i3 < this.argument_.size(); i3++) {
            c2000f.n(2, this.argument_.get(i3));
        }
        c2000f.p(this.unknownFields);
    }

    public static f newBuilder() {
        f fVar = new f();
        fVar.f34387d = Collections.EMPTY_LIST;
        return fVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public ProtoBuf$Annotation getDefaultInstanceForType() {
        return defaultInstance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public f newBuilderForType() {
        return newBuilder();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public f toBuilder() {
        return newBuilder(this);
    }

    private ProtoBuf$Annotation(AbstractC2006l abstractC2006l) {
        super(abstractC2006l);
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = abstractC2006l.f34532a;
    }

    private ProtoBuf$Annotation(boolean z10) {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = AbstractC1998d.f34511a;
    }

    private ProtoBuf$Annotation(C1999e c1999e, C2002h c2002h) throws InvalidProtocolBufferException {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        initFields();
        C1997c c1997c = new C1997c();
        C2000f c2000fI = C2000f.i(c1997c, 1);
        boolean z10 = false;
        char c = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iM = c1999e.m();
                        if (iM != 0) {
                            if (iM == 8) {
                                this.bitField0_ |= 1;
                                this.id_ = c1999e.j();
                            } else if (iM != 18) {
                                if (!parseUnknownField(c1999e, c2000fI, c2002h, iM)) {
                                }
                            } else {
                                if ((c & 2) != 2) {
                                    this.argument_ = new ArrayList();
                                    c = 2;
                                }
                                this.argument_.add((Argument) c1999e.f(Argument.PARSER, c2002h));
                            }
                        }
                        z10 = true;
                    } catch (InvalidProtocolBufferException e10) {
                        throw e10.setUnfinishedMessage(this);
                    }
                } catch (IOException e11) {
                    throw new InvalidProtocolBufferException(e11.getMessage()).setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                if ((c & 2) == 2) {
                    this.argument_ = Collections.unmodifiableList(this.argument_);
                }
                try {
                    c2000fI.h();
                } catch (IOException unused) {
                } finally {
                    this.unknownFields = c1997c.d();
                }
                makeExtensionsImmutable();
                throw th;
            }
        }
        if ((c & 2) == 2) {
            this.argument_ = Collections.unmodifiableList(this.argument_);
        }
        try {
            c2000fI.h();
        } catch (IOException unused2) {
        } finally {
            this.unknownFields = c1997c.d();
        }
        makeExtensionsImmutable();
    }
}
