package kotlin.reflect.jvm.internal.impl.metadata;

import com.jieli.lib.gif.GifError;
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
public final class ProtoBuf$Property extends GeneratedMessageLite.ExtendableMessage<ProtoBuf$Property> {
    public static A PARSER = new Bc.b(10);
    private static final ProtoBuf$Property defaultInstance;
    private int bitField0_;
    private int contextReceiverTypeIdMemoizedSerializedSize;
    private List<Integer> contextReceiverTypeId_;
    private List<ProtoBuf$Type> contextReceiverType_;
    private int flags_;
    private int getterFlags_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int name_;
    private int oldFlags_;
    private int receiverTypeId_;
    private ProtoBuf$Type receiverType_;
    private int returnTypeId_;
    private ProtoBuf$Type returnType_;
    private int setterFlags_;
    private ProtoBuf$ValueParameter setterValueParameter_;
    private List<ProtoBuf$TypeParameter> typeParameter_;
    private final AbstractC1998d unknownFields;
    private List<Integer> versionRequirement_;

    static {
        ProtoBuf$Property protoBuf$Property = new ProtoBuf$Property(true);
        defaultInstance = protoBuf$Property;
        protoBuf$Property.initFields();
    }

    public static ProtoBuf$Property getDefaultInstance() {
        return defaultInstance;
    }

    private void initFields() {
        this.flags_ = 518;
        this.oldFlags_ = 2054;
        this.name_ = 0;
        this.returnType_ = ProtoBuf$Type.getDefaultInstance();
        this.returnTypeId_ = 0;
        List list = Collections.EMPTY_LIST;
        this.typeParameter_ = list;
        this.receiverType_ = ProtoBuf$Type.getDefaultInstance();
        this.receiverTypeId_ = 0;
        this.contextReceiverType_ = list;
        this.contextReceiverTypeId_ = list;
        this.setterValueParameter_ = ProtoBuf$ValueParameter.getDefaultInstance();
        this.getterFlags_ = 0;
        this.setterFlags_ = 0;
        this.versionRequirement_ = list;
    }

    public static Bc.j newBuilder(ProtoBuf$Property protoBuf$Property) {
        Bc.j jVarNewBuilder = newBuilder();
        jVarNewBuilder.f(protoBuf$Property);
        return jVarNewBuilder;
    }

    public ProtoBuf$Type getContextReceiverType(int i3) {
        return this.contextReceiverType_.get(i3);
    }

    public int getContextReceiverTypeCount() {
        return this.contextReceiverType_.size();
    }

    public List<Integer> getContextReceiverTypeIdList() {
        return this.contextReceiverTypeId_;
    }

    public List<ProtoBuf$Type> getContextReceiverTypeList() {
        return this.contextReceiverType_;
    }

    public int getFlags() {
        return this.flags_;
    }

    public int getGetterFlags() {
        return this.getterFlags_;
    }

    public int getName() {
        return this.name_;
    }

    public int getOldFlags() {
        return this.oldFlags_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public A getParserForType() {
        return PARSER;
    }

    public ProtoBuf$Type getReceiverType() {
        return this.receiverType_;
    }

    public int getReceiverTypeId() {
        return this.receiverTypeId_;
    }

    public ProtoBuf$Type getReturnType() {
        return this.returnType_;
    }

    public int getReturnTypeId() {
        return this.returnTypeId_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public int getSerializedSize() {
        int i3 = this.memoizedSerializedSize;
        if (i3 != -1) {
            return i3;
        }
        int iB = (this.bitField0_ & 2) == 2 ? C2000f.b(1, this.oldFlags_) : 0;
        if ((this.bitField0_ & 4) == 4) {
            iB += C2000f.b(2, this.name_);
        }
        if ((this.bitField0_ & 8) == 8) {
            iB += C2000f.d(3, this.returnType_);
        }
        for (int i10 = 0; i10 < this.typeParameter_.size(); i10++) {
            iB += C2000f.d(4, this.typeParameter_.get(i10));
        }
        if ((this.bitField0_ & 32) == 32) {
            iB += C2000f.d(5, this.receiverType_);
        }
        if ((this.bitField0_ & 128) == 128) {
            iB += C2000f.d(6, this.setterValueParameter_);
        }
        if ((this.bitField0_ & 256) == 256) {
            iB += C2000f.b(7, this.getterFlags_);
        }
        if ((this.bitField0_ & 512) == 512) {
            iB += C2000f.b(8, this.setterFlags_);
        }
        if ((this.bitField0_ & 16) == 16) {
            iB += C2000f.b(9, this.returnTypeId_);
        }
        if ((this.bitField0_ & 64) == 64) {
            iB += C2000f.b(10, this.receiverTypeId_);
        }
        if ((this.bitField0_ & 1) == 1) {
            iB += C2000f.b(11, this.flags_);
        }
        for (int i11 = 0; i11 < this.contextReceiverType_.size(); i11++) {
            iB += C2000f.d(12, this.contextReceiverType_.get(i11));
        }
        int iC = 0;
        for (int i12 = 0; i12 < this.contextReceiverTypeId_.size(); i12++) {
            iC += C2000f.c(this.contextReceiverTypeId_.get(i12).intValue());
        }
        int iC2 = iB + iC;
        if (!getContextReceiverTypeIdList().isEmpty()) {
            iC2 = iC2 + 1 + C2000f.c(iC);
        }
        this.contextReceiverTypeIdMemoizedSerializedSize = iC;
        int iC3 = 0;
        for (int i13 = 0; i13 < this.versionRequirement_.size(); i13++) {
            iC3 += C2000f.c(this.versionRequirement_.get(i13).intValue());
        }
        int size = this.unknownFields.size() + extensionsSerializedSize() + (getVersionRequirementList().size() * 2) + iC2 + iC3;
        this.memoizedSerializedSize = size;
        return size;
    }

    public int getSetterFlags() {
        return this.setterFlags_;
    }

    public ProtoBuf$ValueParameter getSetterValueParameter() {
        return this.setterValueParameter_;
    }

    public ProtoBuf$TypeParameter getTypeParameter(int i3) {
        return this.typeParameter_.get(i3);
    }

    public int getTypeParameterCount() {
        return this.typeParameter_.size();
    }

    public List<ProtoBuf$TypeParameter> getTypeParameterList() {
        return this.typeParameter_;
    }

    public List<Integer> getVersionRequirementList() {
        return this.versionRequirement_;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasGetterFlags() {
        return (this.bitField0_ & 256) == 256;
    }

    public boolean hasName() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean hasOldFlags() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasReceiverType() {
        return (this.bitField0_ & 32) == 32;
    }

    public boolean hasReceiverTypeId() {
        return (this.bitField0_ & 64) == 64;
    }

    public boolean hasReturnType() {
        return (this.bitField0_ & 8) == 8;
    }

    public boolean hasReturnTypeId() {
        return (this.bitField0_ & 16) == 16;
    }

    public boolean hasSetterFlags() {
        return (this.bitField0_ & 512) == 512;
    }

    public boolean hasSetterValueParameter() {
        return (this.bitField0_ & 128) == 128;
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
        if (!hasName()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        if (hasReturnType() && !getReturnType().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        for (int i3 = 0; i3 < getTypeParameterCount(); i3++) {
            if (!getTypeParameter(i3).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        if (hasReceiverType() && !getReceiverType().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < getContextReceiverTypeCount(); i10++) {
            if (!getContextReceiverType(i10).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        if (hasSetterValueParameter() && !getSetterValueParameter().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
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
        if ((this.bitField0_ & 2) == 2) {
            c2000f.l(1, this.oldFlags_);
        }
        if ((this.bitField0_ & 4) == 4) {
            c2000f.l(2, this.name_);
        }
        if ((this.bitField0_ & 8) == 8) {
            c2000f.n(3, this.returnType_);
        }
        for (int i3 = 0; i3 < this.typeParameter_.size(); i3++) {
            c2000f.n(4, this.typeParameter_.get(i3));
        }
        if ((this.bitField0_ & 32) == 32) {
            c2000f.n(5, this.receiverType_);
        }
        if ((this.bitField0_ & 128) == 128) {
            c2000f.n(6, this.setterValueParameter_);
        }
        if ((this.bitField0_ & 256) == 256) {
            c2000f.l(7, this.getterFlags_);
        }
        if ((this.bitField0_ & 512) == 512) {
            c2000f.l(8, this.setterFlags_);
        }
        if ((this.bitField0_ & 16) == 16) {
            c2000f.l(9, this.returnTypeId_);
        }
        if ((this.bitField0_ & 64) == 64) {
            c2000f.l(10, this.receiverTypeId_);
        }
        if ((this.bitField0_ & 1) == 1) {
            c2000f.l(11, this.flags_);
        }
        for (int i10 = 0; i10 < this.contextReceiverType_.size(); i10++) {
            c2000f.n(12, this.contextReceiverType_.get(i10));
        }
        if (getContextReceiverTypeIdList().size() > 0) {
            c2000f.t(GifError.ERR_D_NO_COLOR_MAP);
            c2000f.t(this.contextReceiverTypeIdMemoizedSerializedSize);
        }
        for (int i11 = 0; i11 < this.contextReceiverTypeId_.size(); i11++) {
            c2000f.m(this.contextReceiverTypeId_.get(i11).intValue());
        }
        for (int i12 = 0; i12 < this.versionRequirement_.size(); i12++) {
            c2000f.l(31, this.versionRequirement_.get(i12).intValue());
        }
        c2008nNewExtensionWriter.a(19000, c2000f);
        c2000f.p(this.unknownFields);
    }

    public static Bc.j newBuilder() {
        return Bc.j.e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public ProtoBuf$Property getDefaultInstanceForType() {
        return defaultInstance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public Bc.j newBuilderForType() {
        return newBuilder();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public Bc.j toBuilder() {
        return newBuilder(this);
    }

    private ProtoBuf$Property(AbstractC2007m abstractC2007m) {
        super(abstractC2007m);
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = abstractC2007m.f34532a;
    }

    private ProtoBuf$Property(boolean z10) {
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = AbstractC1998d.f34511a;
    }

    private ProtoBuf$Property(C1999e c1999e, C2002h c2002h) throws InvalidProtocolBufferException {
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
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
                    try {
                        int iM = c1999e.m();
                        switch (iM) {
                            case 0:
                                break;
                            case 8:
                                this.bitField0_ |= 2;
                                this.oldFlags_ = c1999e.j();
                                continue;
                            case 16:
                                this.bitField0_ |= 4;
                                this.name_ = c1999e.j();
                                continue;
                            case 26:
                                t builder = (this.bitField0_ & 8) == 8 ? this.returnType_.toBuilder() : null;
                                ProtoBuf$Type protoBuf$Type = (ProtoBuf$Type) c1999e.f(ProtoBuf$Type.PARSER, c2002h);
                                this.returnType_ = protoBuf$Type;
                                if (builder != null) {
                                    builder.e(protoBuf$Type);
                                    this.returnType_ = builder.d();
                                }
                                this.bitField0_ |= 8;
                                continue;
                            case 34:
                                int i10 = (i3 == true ? 1 : 0) & 32;
                                i3 = i3;
                                if (i10 != 32) {
                                    this.typeParameter_ = new ArrayList();
                                    i3 = (i3 == true ? 1 : 0) | 32;
                                }
                                this.typeParameter_.add((ProtoBuf$TypeParameter) c1999e.f(ProtoBuf$TypeParameter.PARSER, c2002h));
                                continue;
                            case 42:
                                t builder2 = (this.bitField0_ & 32) == 32 ? this.receiverType_.toBuilder() : null;
                                ProtoBuf$Type protoBuf$Type2 = (ProtoBuf$Type) c1999e.f(ProtoBuf$Type.PARSER, c2002h);
                                this.receiverType_ = protoBuf$Type2;
                                if (builder2 != null) {
                                    builder2.e(protoBuf$Type2);
                                    this.receiverType_ = builder2.d();
                                }
                                this.bitField0_ |= 32;
                                continue;
                            case 50:
                                Bc.n builder3 = (this.bitField0_ & 128) == 128 ? this.setterValueParameter_.toBuilder() : null;
                                ProtoBuf$ValueParameter protoBuf$ValueParameter = (ProtoBuf$ValueParameter) c1999e.f(ProtoBuf$ValueParameter.PARSER, c2002h);
                                this.setterValueParameter_ = protoBuf$ValueParameter;
                                if (builder3 != null) {
                                    builder3.e(protoBuf$ValueParameter);
                                    this.setterValueParameter_ = builder3.d();
                                }
                                this.bitField0_ |= 128;
                                continue;
                            case 56:
                                this.bitField0_ |= 256;
                                this.getterFlags_ = c1999e.j();
                                continue;
                            case 64:
                                this.bitField0_ |= 512;
                                this.setterFlags_ = c1999e.j();
                                continue;
                            case 72:
                                this.bitField0_ |= 16;
                                this.returnTypeId_ = c1999e.j();
                                continue;
                            case 80:
                                this.bitField0_ |= 64;
                                this.receiverTypeId_ = c1999e.j();
                                continue;
                            case 88:
                                this.bitField0_ |= 1;
                                this.flags_ = c1999e.j();
                                continue;
                            case 98:
                                int i11 = (i3 == true ? 1 : 0) & 256;
                                i3 = i3;
                                if (i11 != 256) {
                                    this.contextReceiverType_ = new ArrayList();
                                    i3 = (i3 == true ? 1 : 0) | 256;
                                }
                                this.contextReceiverType_.add((ProtoBuf$Type) c1999e.f(ProtoBuf$Type.PARSER, c2002h));
                                continue;
                            case 104:
                                int i12 = (i3 == true ? 1 : 0) & 512;
                                i3 = i3;
                                if (i12 != 512) {
                                    this.contextReceiverTypeId_ = new ArrayList();
                                    i3 = (i3 == true ? 1 : 0) | 512;
                                }
                                this.contextReceiverTypeId_.add(Integer.valueOf(c1999e.j()));
                                continue;
                            case GifError.ERR_D_NO_COLOR_MAP /* 106 */:
                                int iC = c1999e.c(c1999e.j());
                                int i13 = (i3 == true ? 1 : 0) & 512;
                                i3 = i3;
                                if (i13 != 512 && c1999e.a() > 0) {
                                    i3 = i3;
                                    this.contextReceiverTypeId_ = new ArrayList();
                                    i3 = (i3 == true ? 1 : 0) | 512;
                                }
                                i3 = i3;
                                while (c1999e.a() > 0) {
                                    this.contextReceiverTypeId_.add(Integer.valueOf(c1999e.j()));
                                }
                                c1999e.b(iC);
                                continue;
                            case 248:
                                int i14 = (i3 == true ? 1 : 0) & 8192;
                                i3 = i3;
                                if (i14 != 8192) {
                                    this.versionRequirement_ = new ArrayList();
                                    i3 = (i3 == true ? 1 : 0) | 8192;
                                }
                                this.versionRequirement_.add(Integer.valueOf(c1999e.j()));
                                continue;
                            case 250:
                                int iC2 = c1999e.c(c1999e.j());
                                int i15 = (i3 == true ? 1 : 0) & 8192;
                                i3 = i3;
                                if (i15 != 8192 && c1999e.a() > 0) {
                                    i3 = i3;
                                    this.versionRequirement_ = new ArrayList();
                                    i3 = (i3 == true ? 1 : 0) | 8192;
                                }
                                i3 = i3;
                                while (c1999e.a() > 0) {
                                    this.versionRequirement_.add(Integer.valueOf(c1999e.j()));
                                }
                                c1999e.b(iC2);
                                continue;
                            default:
                                if (!parseUnknownField(c1999e, c2000fI, c2002h, iM)) {
                                    break;
                                }
                                break;
                        }
                        z10 = true;
                    } catch (IOException e10) {
                        throw new InvalidProtocolBufferException(e10.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                if (((i3 == true ? 1 : 0) & 32) == 32) {
                    this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                }
                if (((i3 == true ? 1 : 0) & 256) == 256) {
                    this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                }
                if (((i3 == true ? 1 : 0) & 512) == 512) {
                    this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                }
                if (((i3 == true ? 1 : 0) & 8192) == 8192) {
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
        }
        if (((i3 == true ? 1 : 0) & 32) == 32) {
            this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
        }
        if (((i3 == true ? 1 : 0) & 256) == 256) {
            this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
        }
        if (((i3 == true ? 1 : 0) & 512) == 512) {
            this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
        }
        if (((i3 == true ? 1 : 0) & 8192) == 8192) {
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
