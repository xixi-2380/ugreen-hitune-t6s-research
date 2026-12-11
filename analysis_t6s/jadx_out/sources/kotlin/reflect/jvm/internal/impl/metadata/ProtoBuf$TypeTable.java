package kotlin.reflect.jvm.internal.impl.metadata;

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
public final class ProtoBuf$TypeTable extends GeneratedMessageLite implements z {
    public static A PARSER = new Bc.b(16);
    private static final ProtoBuf$TypeTable defaultInstance;
    private int bitField0_;
    private int firstNullable_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private List<ProtoBuf$Type> type_;
    private final AbstractC1998d unknownFields;

    static {
        ProtoBuf$TypeTable protoBuf$TypeTable = new ProtoBuf$TypeTable(true);
        defaultInstance = protoBuf$TypeTable;
        protoBuf$TypeTable.initFields();
    }

    public static ProtoBuf$TypeTable getDefaultInstance() {
        return defaultInstance;
    }

    private void initFields() {
        this.type_ = Collections.EMPTY_LIST;
        this.firstNullable_ = -1;
    }

    public static Bc.m newBuilder(ProtoBuf$TypeTable protoBuf$TypeTable) {
        Bc.m mVarNewBuilder = newBuilder();
        mVarNewBuilder.d(protoBuf$TypeTable);
        return mVarNewBuilder;
    }

    public int getFirstNullable() {
        return this.firstNullable_;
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
        int iB = 0;
        for (int i10 = 0; i10 < this.type_.size(); i10++) {
            iB += C2000f.d(1, this.type_.get(i10));
        }
        if ((this.bitField0_ & 1) == 1) {
            iB += C2000f.b(2, this.firstNullable_);
        }
        int size = this.unknownFields.size() + iB;
        this.memoizedSerializedSize = size;
        return size;
    }

    public ProtoBuf$Type getType(int i3) {
        return this.type_.get(i3);
    }

    public int getTypeCount() {
        return this.type_.size();
    }

    public List<ProtoBuf$Type> getTypeList() {
        return this.type_;
    }

    public boolean hasFirstNullable() {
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
        for (int i3 = 0; i3 < getTypeCount(); i3++) {
            if (!getType(i3).isInitialized()) {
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
        for (int i3 = 0; i3 < this.type_.size(); i3++) {
            c2000f.n(1, this.type_.get(i3));
        }
        if ((this.bitField0_ & 1) == 1) {
            c2000f.l(2, this.firstNullable_);
        }
        c2000f.p(this.unknownFields);
    }

    public static Bc.m newBuilder() {
        Bc.m mVar = new Bc.m();
        mVar.c = Collections.EMPTY_LIST;
        mVar.f482d = -1;
        return mVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public ProtoBuf$TypeTable getDefaultInstanceForType() {
        return defaultInstance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public Bc.m newBuilderForType() {
        return newBuilder();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public Bc.m toBuilder() {
        return newBuilder(this);
    }

    private ProtoBuf$TypeTable(AbstractC2006l abstractC2006l) {
        super(abstractC2006l);
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = abstractC2006l.f34532a;
    }

    private ProtoBuf$TypeTable(boolean z10) {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = AbstractC1998d.f34511a;
    }

    private ProtoBuf$TypeTable(C1999e c1999e, C2002h c2002h) throws InvalidProtocolBufferException {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        initFields();
        C1997c c1997c = new C1997c();
        C2000f c2000fI = C2000f.i(c1997c, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int iM = c1999e.m();
                    if (iM != 0) {
                        if (iM == 10) {
                            if (!z11) {
                                this.type_ = new ArrayList();
                                z11 = true;
                            }
                            this.type_.add((ProtoBuf$Type) c1999e.f(ProtoBuf$Type.PARSER, c2002h));
                        } else if (iM != 16) {
                            if (!parseUnknownField(c1999e, c2000fI, c2002h, iM)) {
                            }
                        } else {
                            this.bitField0_ |= 1;
                            this.firstNullable_ = c1999e.j();
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if (z11) {
                        this.type_ = Collections.unmodifiableList(this.type_);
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
        if (z11) {
            this.type_ = Collections.unmodifiableList(this.type_);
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
