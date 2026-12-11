package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.A;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2007m;
import kotlin.reflect.jvm.internal.impl.protobuf.C1997c;
import kotlin.reflect.jvm.internal.impl.protobuf.C1999e;
import kotlin.reflect.jvm.internal.impl.protobuf.C2000f;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.C2008n;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ProtoBuf$TypeParameter extends GeneratedMessageLite.ExtendableMessage<ProtoBuf$TypeParameter> {
    public static A PARSER = new Bc.b(15);
    private static final ProtoBuf$TypeParameter defaultInstance;
    private int bitField0_;
    private int id_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int name_;
    private boolean reified_;
    private final AbstractC1998d unknownFields;
    private int upperBoundIdMemoizedSerializedSize;
    private List<Integer> upperBoundId_;
    private List<ProtoBuf$Type> upperBound_;
    private Variance variance_;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum Variance implements kotlin.reflect.jvm.internal.impl.protobuf.q {
        IN(0, 0),
        OUT(1, 1),
        INV(2, 2);

        private static kotlin.reflect.jvm.internal.impl.protobuf.r internalValueMap = new v();
        private final int value;

        Variance(int i3, int i10) {
            this.value = i10;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        public final int getNumber() {
            return this.value;
        }

        public static Variance valueOf(int i3) {
            if (i3 == 0) {
                return IN;
            }
            if (i3 == 1) {
                return OUT;
            }
            if (i3 != 2) {
                return null;
            }
            return INV;
        }
    }

    static {
        ProtoBuf$TypeParameter protoBuf$TypeParameter = new ProtoBuf$TypeParameter(true);
        defaultInstance = protoBuf$TypeParameter;
        protoBuf$TypeParameter.initFields();
    }

    public static ProtoBuf$TypeParameter getDefaultInstance() {
        return defaultInstance;
    }

    private void initFields() {
        this.id_ = 0;
        this.name_ = 0;
        this.reified_ = false;
        this.variance_ = Variance.INV;
        List list = Collections.EMPTY_LIST;
        this.upperBound_ = list;
        this.upperBoundId_ = list;
    }

    public static u newBuilder(ProtoBuf$TypeParameter protoBuf$TypeParameter) {
        u uVarNewBuilder = newBuilder();
        uVarNewBuilder.e(protoBuf$TypeParameter);
        return uVarNewBuilder;
    }

    public int getId() {
        return this.id_;
    }

    public int getName() {
        return this.name_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public A getParserForType() {
        return PARSER;
    }

    public boolean getReified() {
        return this.reified_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public int getSerializedSize() {
        int i3 = this.memoizedSerializedSize;
        if (i3 != -1) {
            return i3;
        }
        int iB = (this.bitField0_ & 1) == 1 ? C2000f.b(1, this.id_) : 0;
        if ((this.bitField0_ & 2) == 2) {
            iB += C2000f.b(2, this.name_);
        }
        if ((this.bitField0_ & 4) == 4) {
            iB += C2000f.g(3) + 1;
        }
        if ((this.bitField0_ & 8) == 8) {
            iB += C2000f.a(4, this.variance_.getNumber());
        }
        for (int i10 = 0; i10 < this.upperBound_.size(); i10++) {
            iB += C2000f.d(5, this.upperBound_.get(i10));
        }
        int iC = 0;
        for (int i11 = 0; i11 < this.upperBoundId_.size(); i11++) {
            iC += C2000f.c(this.upperBoundId_.get(i11).intValue());
        }
        int iC2 = iB + iC;
        if (!getUpperBoundIdList().isEmpty()) {
            iC2 = iC2 + 1 + C2000f.c(iC);
        }
        this.upperBoundIdMemoizedSerializedSize = iC;
        int size = this.unknownFields.size() + extensionsSerializedSize() + iC2;
        this.memoizedSerializedSize = size;
        return size;
    }

    public ProtoBuf$Type getUpperBound(int i3) {
        return this.upperBound_.get(i3);
    }

    public int getUpperBoundCount() {
        return this.upperBound_.size();
    }

    public List<Integer> getUpperBoundIdList() {
        return this.upperBoundId_;
    }

    public List<ProtoBuf$Type> getUpperBoundList() {
        return this.upperBound_;
    }

    public Variance getVariance() {
        return this.variance_;
    }

    public boolean hasId() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasName() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasReified() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean hasVariance() {
        return (this.bitField0_ & 8) == 8;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.z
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
        if (!hasName()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        for (int i3 = 0; i3 < getUpperBoundCount(); i3++) {
            if (!getUpperBound(i3).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        if (extensionsAreInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public void writeTo(C2000f c2000f) throws IOException {
        getSerializedSize();
        C2008n c2008nNewExtensionWriter = newExtensionWriter();
        if ((this.bitField0_ & 1) == 1) {
            c2000f.l(1, this.id_);
        }
        if ((this.bitField0_ & 2) == 2) {
            c2000f.l(2, this.name_);
        }
        if ((this.bitField0_ & 4) == 4) {
            boolean z10 = this.reified_;
            c2000f.v(3, 0);
            c2000f.o(z10 ? 1 : 0);
        }
        if ((this.bitField0_ & 8) == 8) {
            c2000f.k(4, this.variance_.getNumber());
        }
        for (int i3 = 0; i3 < this.upperBound_.size(); i3++) {
            c2000f.n(5, this.upperBound_.get(i3));
        }
        if (getUpperBoundIdList().size() > 0) {
            c2000f.t(50);
            c2000f.t(this.upperBoundIdMemoizedSerializedSize);
        }
        for (int i10 = 0; i10 < this.upperBoundId_.size(); i10++) {
            c2000f.m(this.upperBoundId_.get(i10).intValue());
        }
        c2008nNewExtensionWriter.a(1000, c2000f);
        c2000f.p(this.unknownFields);
    }

    public static u newBuilder() {
        u uVar = new u();
        uVar.f34431h = Variance.INV;
        List list = Collections.EMPTY_LIST;
        uVar.f34432i = list;
        uVar.j = list;
        return uVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public ProtoBuf$TypeParameter getDefaultInstanceForType() {
        return defaultInstance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public u newBuilderForType() {
        return newBuilder();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public u toBuilder() {
        return newBuilder(this);
    }

    private ProtoBuf$TypeParameter(AbstractC2007m abstractC2007m) {
        super(abstractC2007m);
        this.upperBoundIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = abstractC2007m.f34532a;
    }

    private ProtoBuf$TypeParameter(boolean z10) {
        this.upperBoundIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = AbstractC1998d.f34511a;
    }

    private ProtoBuf$TypeParameter(C1999e c1999e, C2002h c2002h) throws InvalidProtocolBufferException {
        this.upperBoundIdMemoizedSerializedSize = -1;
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
                            this.id_ = c1999e.j();
                        } else if (iM == 16) {
                            this.bitField0_ |= 2;
                            this.name_ = c1999e.j();
                        } else if (iM == 24) {
                            this.bitField0_ |= 4;
                            this.reified_ = c1999e.k() != 0;
                        } else if (iM == 32) {
                            int iJ = c1999e.j();
                            Variance varianceValueOf = Variance.valueOf(iJ);
                            if (varianceValueOf == null) {
                                c2000fI.t(iM);
                                c2000fI.t(iJ);
                            } else {
                                this.bitField0_ |= 8;
                                this.variance_ = varianceValueOf;
                            }
                        } else if (iM == 42) {
                            if ((i3 & 16) != 16) {
                                this.upperBound_ = new ArrayList();
                                i3 |= 16;
                            }
                            this.upperBound_.add((ProtoBuf$Type) c1999e.f(ProtoBuf$Type.PARSER, c2002h));
                        } else if (iM == 48) {
                            if ((i3 & 32) != 32) {
                                this.upperBoundId_ = new ArrayList();
                                i3 |= 32;
                            }
                            this.upperBoundId_.add(Integer.valueOf(c1999e.j()));
                        } else if (iM != 50) {
                            if (!parseUnknownField(c1999e, c2000fI, c2002h, iM)) {
                            }
                        } else {
                            int iC = c1999e.c(c1999e.j());
                            if ((i3 & 32) != 32 && c1999e.a() > 0) {
                                this.upperBoundId_ = new ArrayList();
                                i3 |= 32;
                            }
                            while (c1999e.a() > 0) {
                                this.upperBoundId_.add(Integer.valueOf(c1999e.j()));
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
                if ((i3 & 16) == 16) {
                    this.upperBound_ = Collections.unmodifiableList(this.upperBound_);
                }
                if ((i3 & 32) == 32) {
                    this.upperBoundId_ = Collections.unmodifiableList(this.upperBoundId_);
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
            this.upperBound_ = Collections.unmodifiableList(this.upperBound_);
        }
        if ((i3 & 32) == 32) {
            this.upperBoundId_ = Collections.unmodifiableList(this.upperBoundId_);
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
