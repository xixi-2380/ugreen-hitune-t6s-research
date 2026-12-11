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
public final class ProtoBuf$Constructor extends GeneratedMessageLite.ExtendableMessage<ProtoBuf$Constructor> {
    public static A PARSER = new Bc.b(2);
    private static final ProtoBuf$Constructor defaultInstance;
    private int bitField0_;
    private int flags_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private final AbstractC1998d unknownFields;
    private List<ProtoBuf$ValueParameter> valueParameter_;
    private List<Integer> versionRequirement_;

    static {
        ProtoBuf$Constructor protoBuf$Constructor = new ProtoBuf$Constructor(true);
        defaultInstance = protoBuf$Constructor;
        protoBuf$Constructor.initFields();
    }

    public static ProtoBuf$Constructor getDefaultInstance() {
        return defaultInstance;
    }

    private void initFields() {
        this.flags_ = 6;
        List list = Collections.EMPTY_LIST;
        this.valueParameter_ = list;
        this.versionRequirement_ = list;
    }

    public static Bc.d newBuilder(ProtoBuf$Constructor protoBuf$Constructor) {
        Bc.d dVarNewBuilder = newBuilder();
        dVarNewBuilder.e(protoBuf$Constructor);
        return dVarNewBuilder;
    }

    public int getFlags() {
        return this.flags_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public A getParserForType() {
        return PARSER;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public int getSerializedSize() {
        int i3 = this.memoizedSerializedSize;
        if (i3 != -1) {
            return i3;
        }
        int iB = (this.bitField0_ & 1) == 1 ? C2000f.b(1, this.flags_) : 0;
        for (int i10 = 0; i10 < this.valueParameter_.size(); i10++) {
            iB += C2000f.d(2, this.valueParameter_.get(i10));
        }
        int iC = 0;
        for (int i11 = 0; i11 < this.versionRequirement_.size(); i11++) {
            iC += C2000f.c(this.versionRequirement_.get(i11).intValue());
        }
        int size = this.unknownFields.size() + extensionsSerializedSize() + (getVersionRequirementList().size() * 2) + iB + iC;
        this.memoizedSerializedSize = size;
        return size;
    }

    public ProtoBuf$ValueParameter getValueParameter(int i3) {
        return this.valueParameter_.get(i3);
    }

    public int getValueParameterCount() {
        return this.valueParameter_.size();
    }

    public List<ProtoBuf$ValueParameter> getValueParameterList() {
        return this.valueParameter_;
    }

    public List<Integer> getVersionRequirementList() {
        return this.versionRequirement_;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 1) == 1;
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
        for (int i3 = 0; i3 < getValueParameterCount(); i3++) {
            if (!getValueParameter(i3).isInitialized()) {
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
            c2000f.l(1, this.flags_);
        }
        for (int i3 = 0; i3 < this.valueParameter_.size(); i3++) {
            c2000f.n(2, this.valueParameter_.get(i3));
        }
        for (int i10 = 0; i10 < this.versionRequirement_.size(); i10++) {
            c2000f.l(31, this.versionRequirement_.get(i10).intValue());
        }
        c2008nNewExtensionWriter.a(19000, c2000f);
        c2000f.p(this.unknownFields);
    }

    public static Bc.d newBuilder() {
        Bc.d dVar = new Bc.d();
        dVar.f429e = 6;
        List list = Collections.EMPTY_LIST;
        dVar.f430f = list;
        dVar.f431g = list;
        return dVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public ProtoBuf$Constructor getDefaultInstanceForType() {
        return defaultInstance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public Bc.d newBuilderForType() {
        return newBuilder();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public Bc.d toBuilder() {
        return newBuilder(this);
    }

    private ProtoBuf$Constructor(AbstractC2007m abstractC2007m) {
        super(abstractC2007m);
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = abstractC2007m.f34532a;
    }

    private ProtoBuf$Constructor(boolean z10) {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = AbstractC1998d.f34511a;
    }

    private ProtoBuf$Constructor(C1999e c1999e, C2002h c2002h) throws InvalidProtocolBufferException {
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
                            this.flags_ = c1999e.j();
                        } else if (iM == 18) {
                            if ((i3 & 2) != 2) {
                                this.valueParameter_ = new ArrayList();
                                i3 |= 2;
                            }
                            this.valueParameter_.add((ProtoBuf$ValueParameter) c1999e.f(ProtoBuf$ValueParameter.PARSER, c2002h));
                        } else if (iM == 248) {
                            if ((i3 & 4) != 4) {
                                this.versionRequirement_ = new ArrayList();
                                i3 |= 4;
                            }
                            this.versionRequirement_.add(Integer.valueOf(c1999e.j()));
                        } else if (iM != 250) {
                            if (!parseUnknownField(c1999e, c2000fI, c2002h, iM)) {
                            }
                        } else {
                            int iC = c1999e.c(c1999e.j());
                            if ((i3 & 4) != 4 && c1999e.a() > 0) {
                                this.versionRequirement_ = new ArrayList();
                                i3 |= 4;
                            }
                            while (c1999e.a() > 0) {
                                this.versionRequirement_.add(Integer.valueOf(c1999e.j()));
                            }
                            c1999e.b(iC);
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((i3 & 2) == 2) {
                        this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
                    }
                    if ((i3 & 4) == 4) {
                        this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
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
        if ((i3 & 2) == 2) {
            this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
        }
        if ((i3 & 4) == 4) {
            this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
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
