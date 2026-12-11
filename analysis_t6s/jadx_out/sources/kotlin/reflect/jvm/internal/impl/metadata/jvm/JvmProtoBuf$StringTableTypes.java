package kotlin.reflect.jvm.internal.impl.metadata.jvm;

import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.A;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1996b;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l;
import kotlin.reflect.jvm.internal.impl.protobuf.C1997c;
import kotlin.reflect.jvm.internal.impl.protobuf.C1999e;
import kotlin.reflect.jvm.internal.impl.protobuf.C2000f;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.q;
import kotlin.reflect.jvm.internal.impl.protobuf.r;
import kotlin.reflect.jvm.internal.impl.protobuf.w;
import kotlin.reflect.jvm.internal.impl.protobuf.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class JvmProtoBuf$StringTableTypes extends GeneratedMessageLite implements z {
    public static A PARSER = new Bc.b(23);
    private static final JvmProtoBuf$StringTableTypes defaultInstance;
    private int localNameMemoizedSerializedSize;
    private List<Integer> localName_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private List<Record> record_;
    private final AbstractC1998d unknownFields;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Record extends GeneratedMessageLite implements z {
        public static A PARSER = new b();
        private static final Record defaultInstance;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private Operation operation_;
        private int predefinedIndex_;
        private int range_;
        private int replaceCharMemoizedSerializedSize;
        private List<Integer> replaceChar_;
        private Object string_;
        private int substringIndexMemoizedSerializedSize;
        private List<Integer> substringIndex_;
        private final AbstractC1998d unknownFields;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public enum Operation implements q {
            NONE(0, 0),
            INTERNAL_TO_CLASS_ID(1, 1),
            DESC_TO_CLASS_ID(2, 2);

            private static r internalValueMap = new d();
            private final int value;

            Operation(int i3, int i10) {
                this.value = i10;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
            public final int getNumber() {
                return this.value;
            }

            public static Operation valueOf(int i3) {
                if (i3 == 0) {
                    return NONE;
                }
                if (i3 == 1) {
                    return INTERNAL_TO_CLASS_ID;
                }
                if (i3 != 2) {
                    return null;
                }
                return DESC_TO_CLASS_ID;
            }
        }

        static {
            Record record = new Record(true);
            defaultInstance = record;
            record.initFields();
        }

        public static Record getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.range_ = 1;
            this.predefinedIndex_ = 0;
            this.string_ = "";
            this.operation_ = Operation.NONE;
            List<Integer> list = Collections.EMPTY_LIST;
            this.substringIndex_ = list;
            this.replaceChar_ = list;
        }

        public static c newBuilder(Record record) {
            c cVarNewBuilder = newBuilder();
            cVarNewBuilder.d(record);
            return cVarNewBuilder;
        }

        public Operation getOperation() {
            return this.operation_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public A getParserForType() {
            return PARSER;
        }

        public int getPredefinedIndex() {
            return this.predefinedIndex_;
        }

        public int getRange() {
            return this.range_;
        }

        public int getReplaceCharCount() {
            return this.replaceChar_.size();
        }

        public List<Integer> getReplaceCharList() {
            return this.replaceChar_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
        public int getSerializedSize() {
            int i3 = this.memoizedSerializedSize;
            if (i3 != -1) {
                return i3;
            }
            int iB = (this.bitField0_ & 1) == 1 ? C2000f.b(1, this.range_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                iB += C2000f.b(2, this.predefinedIndex_);
            }
            if ((this.bitField0_ & 8) == 8) {
                iB += C2000f.a(3, this.operation_.getNumber());
            }
            int iC = 0;
            for (int i10 = 0; i10 < this.substringIndex_.size(); i10++) {
                iC += C2000f.c(this.substringIndex_.get(i10).intValue());
            }
            int iC2 = iB + iC;
            if (!getSubstringIndexList().isEmpty()) {
                iC2 = iC2 + 1 + C2000f.c(iC);
            }
            this.substringIndexMemoizedSerializedSize = iC;
            int iC3 = 0;
            for (int i11 = 0; i11 < this.replaceChar_.size(); i11++) {
                iC3 += C2000f.c(this.replaceChar_.get(i11).intValue());
            }
            int size = iC2 + iC3;
            if (!getReplaceCharList().isEmpty()) {
                size = size + 1 + C2000f.c(iC3);
            }
            this.replaceCharMemoizedSerializedSize = iC3;
            if ((this.bitField0_ & 4) == 4) {
                AbstractC1998d stringBytes = getStringBytes();
                size += stringBytes.size() + C2000f.e(stringBytes.size()) + C2000f.g(6);
            }
            int size2 = this.unknownFields.size() + size;
            this.memoizedSerializedSize = size2;
            return size2;
        }

        public String getString() {
            Object obj = this.string_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC1998d abstractC1998d = (AbstractC1998d) obj;
            String strP = abstractC1998d.p();
            if (abstractC1998d.h()) {
                this.string_ = strP;
            }
            return strP;
        }

        public AbstractC1998d getStringBytes() {
            Object obj = this.string_;
            if (!(obj instanceof String)) {
                return (AbstractC1998d) obj;
            }
            try {
                w wVar = new w(((String) obj).getBytes("UTF-8"));
                this.string_ = wVar;
                return wVar;
            } catch (UnsupportedEncodingException e10) {
                throw new RuntimeException("UTF-8 not supported?", e10);
            }
        }

        public int getSubstringIndexCount() {
            return this.substringIndex_.size();
        }

        public List<Integer> getSubstringIndexList() {
            return this.substringIndex_;
        }

        public boolean hasOperation() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasPredefinedIndex() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasRange() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasString() {
            return (this.bitField0_ & 4) == 4;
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
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
        public void writeTo(C2000f c2000f) throws IOException {
            getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                c2000f.l(1, this.range_);
            }
            if ((this.bitField0_ & 2) == 2) {
                c2000f.l(2, this.predefinedIndex_);
            }
            if ((this.bitField0_ & 8) == 8) {
                c2000f.k(3, this.operation_.getNumber());
            }
            if (getSubstringIndexList().size() > 0) {
                c2000f.t(34);
                c2000f.t(this.substringIndexMemoizedSerializedSize);
            }
            for (int i3 = 0; i3 < this.substringIndex_.size(); i3++) {
                c2000f.m(this.substringIndex_.get(i3).intValue());
            }
            if (getReplaceCharList().size() > 0) {
                c2000f.t(42);
                c2000f.t(this.replaceCharMemoizedSerializedSize);
            }
            for (int i10 = 0; i10 < this.replaceChar_.size(); i10++) {
                c2000f.m(this.replaceChar_.get(i10).intValue());
            }
            if ((this.bitField0_ & 4) == 4) {
                AbstractC1998d stringBytes = getStringBytes();
                c2000f.v(6, 2);
                c2000f.t(stringBytes.size());
                c2000f.p(stringBytes);
            }
            c2000f.p(this.unknownFields);
        }

        public static c newBuilder() {
            c cVar = new c();
            cVar.c = 1;
            cVar.f34396e = "";
            cVar.f34397f = Operation.NONE;
            List list = Collections.EMPTY_LIST;
            cVar.f34398g = list;
            cVar.f34399h = list;
            return cVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public Record getDefaultInstanceForType() {
            return defaultInstance;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
        public c newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
        public c toBuilder() {
            return newBuilder(this);
        }

        private Record(AbstractC2006l abstractC2006l) {
            super(abstractC2006l);
            this.substringIndexMemoizedSerializedSize = -1;
            this.replaceCharMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = abstractC2006l.f34532a;
        }

        private Record(boolean z10) {
            this.substringIndexMemoizedSerializedSize = -1;
            this.replaceCharMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = AbstractC1998d.f34511a;
        }

        private Record(C1999e c1999e, C2002h c2002h) throws InvalidProtocolBufferException {
            this.substringIndexMemoizedSerializedSize = -1;
            this.replaceCharMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            C1997c c1997c = new C1997c();
            C2000f c2000fI = C2000f.i(c1997c, 1);
            boolean z10 = false;
            int i3 = 0;
            while (!z10) {
                try {
                    try {
                        int iM = c1999e.m();
                        if (iM != 0) {
                            if (iM == 8) {
                                this.bitField0_ |= 1;
                                this.range_ = c1999e.j();
                            } else if (iM == 16) {
                                this.bitField0_ |= 2;
                                this.predefinedIndex_ = c1999e.j();
                            } else if (iM == 24) {
                                int iJ = c1999e.j();
                                Operation operationValueOf = Operation.valueOf(iJ);
                                if (operationValueOf == null) {
                                    c2000fI.t(iM);
                                    c2000fI.t(iJ);
                                } else {
                                    this.bitField0_ |= 8;
                                    this.operation_ = operationValueOf;
                                }
                            } else if (iM == 32) {
                                if ((i3 & 16) != 16) {
                                    this.substringIndex_ = new ArrayList();
                                    i3 |= 16;
                                }
                                this.substringIndex_.add(Integer.valueOf(c1999e.j()));
                            } else if (iM == 34) {
                                int iC = c1999e.c(c1999e.j());
                                if ((i3 & 16) != 16 && c1999e.a() > 0) {
                                    this.substringIndex_ = new ArrayList();
                                    i3 |= 16;
                                }
                                while (c1999e.a() > 0) {
                                    this.substringIndex_.add(Integer.valueOf(c1999e.j()));
                                }
                                c1999e.b(iC);
                            } else if (iM == 40) {
                                if ((i3 & 32) != 32) {
                                    this.replaceChar_ = new ArrayList();
                                    i3 |= 32;
                                }
                                this.replaceChar_.add(Integer.valueOf(c1999e.j()));
                            } else if (iM == 42) {
                                int iC2 = c1999e.c(c1999e.j());
                                if ((i3 & 32) != 32 && c1999e.a() > 0) {
                                    this.replaceChar_ = new ArrayList();
                                    i3 |= 32;
                                }
                                while (c1999e.a() > 0) {
                                    this.replaceChar_.add(Integer.valueOf(c1999e.j()));
                                }
                                c1999e.b(iC2);
                            } else if (iM != 50) {
                                if (!parseUnknownField(c1999e, c2000fI, c2002h, iM)) {
                                }
                            } else {
                                w wVarD = c1999e.d();
                                this.bitField0_ |= 4;
                                this.string_ = wVarD;
                            }
                        }
                        z10 = true;
                    } catch (InvalidProtocolBufferException e10) {
                        throw e10.setUnfinishedMessage(this);
                    } catch (IOException e11) {
                        throw new InvalidProtocolBufferException(e11.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if ((i3 & 16) == 16) {
                        this.substringIndex_ = Collections.unmodifiableList(this.substringIndex_);
                    }
                    if ((i3 & 32) == 32) {
                        this.replaceChar_ = Collections.unmodifiableList(this.replaceChar_);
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
            if ((i3 & 16) == 16) {
                this.substringIndex_ = Collections.unmodifiableList(this.substringIndex_);
            }
            if ((i3 & 32) == 32) {
                this.replaceChar_ = Collections.unmodifiableList(this.replaceChar_);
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
        JvmProtoBuf$StringTableTypes jvmProtoBuf$StringTableTypes = new JvmProtoBuf$StringTableTypes(true);
        defaultInstance = jvmProtoBuf$StringTableTypes;
        jvmProtoBuf$StringTableTypes.initFields();
    }

    public static JvmProtoBuf$StringTableTypes getDefaultInstance() {
        return defaultInstance;
    }

    private void initFields() {
        List list = Collections.EMPTY_LIST;
        this.record_ = list;
        this.localName_ = list;
    }

    public static a newBuilder(JvmProtoBuf$StringTableTypes jvmProtoBuf$StringTableTypes) {
        a aVarNewBuilder = newBuilder();
        aVarNewBuilder.d(jvmProtoBuf$StringTableTypes);
        return aVarNewBuilder;
    }

    public static JvmProtoBuf$StringTableTypes parseDelimitedFrom(InputStream inputStream, C2002h c2002h) throws IOException {
        return (JvmProtoBuf$StringTableTypes) ((AbstractC1996b) PARSER).c(inputStream, c2002h);
    }

    public List<Integer> getLocalNameList() {
        return this.localName_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public A getParserForType() {
        return PARSER;
    }

    public List<Record> getRecordList() {
        return this.record_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public int getSerializedSize() {
        int i3 = this.memoizedSerializedSize;
        if (i3 != -1) {
            return i3;
        }
        int iD = 0;
        for (int i10 = 0; i10 < this.record_.size(); i10++) {
            iD += C2000f.d(1, this.record_.get(i10));
        }
        int iC = 0;
        for (int i11 = 0; i11 < this.localName_.size(); i11++) {
            iC += C2000f.c(this.localName_.get(i11).intValue());
        }
        int iC2 = iD + iC;
        if (!getLocalNameList().isEmpty()) {
            iC2 = iC2 + 1 + C2000f.c(iC);
        }
        this.localNameMemoizedSerializedSize = iC;
        int size = this.unknownFields.size() + iC2;
        this.memoizedSerializedSize = size;
        return size;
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
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public void writeTo(C2000f c2000f) throws IOException {
        getSerializedSize();
        for (int i3 = 0; i3 < this.record_.size(); i3++) {
            c2000f.n(1, this.record_.get(i3));
        }
        if (getLocalNameList().size() > 0) {
            c2000f.t(42);
            c2000f.t(this.localNameMemoizedSerializedSize);
        }
        for (int i10 = 0; i10 < this.localName_.size(); i10++) {
            c2000f.m(this.localName_.get(i10).intValue());
        }
        c2000f.p(this.unknownFields);
    }

    public static a newBuilder() {
        a aVar = new a();
        List list = Collections.EMPTY_LIST;
        aVar.c = list;
        aVar.f34393d = list;
        return aVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public JvmProtoBuf$StringTableTypes getDefaultInstanceForType() {
        return defaultInstance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public a newBuilderForType() {
        return newBuilder();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public a toBuilder() {
        return newBuilder(this);
    }

    private JvmProtoBuf$StringTableTypes(AbstractC2006l abstractC2006l) {
        super(abstractC2006l);
        this.localNameMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = abstractC2006l.f34532a;
    }

    private JvmProtoBuf$StringTableTypes(boolean z10) {
        this.localNameMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = AbstractC1998d.f34511a;
    }

    private JvmProtoBuf$StringTableTypes(C1999e c1999e, C2002h c2002h) throws InvalidProtocolBufferException {
        this.localNameMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        initFields();
        C1997c c1997c = new C1997c();
        C2000f c2000fI = C2000f.i(c1997c, 1);
        boolean z10 = false;
        int i3 = 0;
        while (!z10) {
            try {
                try {
                    int iM = c1999e.m();
                    if (iM != 0) {
                        if (iM == 10) {
                            if ((i3 & 1) != 1) {
                                this.record_ = new ArrayList();
                                i3 |= 1;
                            }
                            this.record_.add((Record) c1999e.f(Record.PARSER, c2002h));
                        } else if (iM == 40) {
                            if ((i3 & 2) != 2) {
                                this.localName_ = new ArrayList();
                                i3 |= 2;
                            }
                            this.localName_.add(Integer.valueOf(c1999e.j()));
                        } else if (iM != 42) {
                            if (!parseUnknownField(c1999e, c2000fI, c2002h, iM)) {
                            }
                        } else {
                            int iC = c1999e.c(c1999e.j());
                            if ((i3 & 2) != 2 && c1999e.a() > 0) {
                                this.localName_ = new ArrayList();
                                i3 |= 2;
                            }
                            while (c1999e.a() > 0) {
                                this.localName_.add(Integer.valueOf(c1999e.j()));
                            }
                            c1999e.b(iC);
                        }
                    }
                    z10 = true;
                } catch (InvalidProtocolBufferException e10) {
                    throw e10.setUnfinishedMessage(this);
                } catch (IOException e11) {
                    throw new InvalidProtocolBufferException(e11.getMessage()).setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                if ((i3 & 1) == 1) {
                    this.record_ = Collections.unmodifiableList(this.record_);
                }
                if ((i3 & 2) == 2) {
                    this.localName_ = Collections.unmodifiableList(this.localName_);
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
        if ((i3 & 1) == 1) {
            this.record_ = Collections.unmodifiableList(this.record_);
        }
        if ((i3 & 2) == 2) {
            this.localName_ = Collections.unmodifiableList(this.localName_);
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
