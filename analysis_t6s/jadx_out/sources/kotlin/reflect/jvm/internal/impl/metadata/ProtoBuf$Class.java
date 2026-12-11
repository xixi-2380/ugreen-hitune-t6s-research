package kotlin.reflect.jvm.internal.impl.metadata;

import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.jieli.jl_rcsp.constant.Command;
import com.jieli.lib.gif.GifError;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.A;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1996b;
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
public final class ProtoBuf$Class extends GeneratedMessageLite.ExtendableMessage<ProtoBuf$Class> {
    public static A PARSER = new Bc.b(1);
    private static final ProtoBuf$Class defaultInstance;
    private int bitField0_;
    private int companionObjectName_;
    private List<ProtoBuf$Constructor> constructor_;
    private int contextReceiverTypeIdMemoizedSerializedSize;
    private List<Integer> contextReceiverTypeId_;
    private List<ProtoBuf$Type> contextReceiverType_;
    private List<ProtoBuf$EnumEntry> enumEntry_;
    private int flags_;
    private int fqName_;
    private List<ProtoBuf$Function> function_;
    private int inlineClassUnderlyingPropertyName_;
    private int inlineClassUnderlyingTypeId_;
    private ProtoBuf$Type inlineClassUnderlyingType_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int multiFieldValueClassUnderlyingNameMemoizedSerializedSize;
    private List<Integer> multiFieldValueClassUnderlyingName_;
    private int multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize;
    private List<Integer> multiFieldValueClassUnderlyingTypeId_;
    private List<ProtoBuf$Type> multiFieldValueClassUnderlyingType_;
    private int nestedClassNameMemoizedSerializedSize;
    private List<Integer> nestedClassName_;
    private List<ProtoBuf$Property> property_;
    private int sealedSubclassFqNameMemoizedSerializedSize;
    private List<Integer> sealedSubclassFqName_;
    private int supertypeIdMemoizedSerializedSize;
    private List<Integer> supertypeId_;
    private List<ProtoBuf$Type> supertype_;
    private List<ProtoBuf$TypeAlias> typeAlias_;
    private List<ProtoBuf$TypeParameter> typeParameter_;
    private ProtoBuf$TypeTable typeTable_;
    private final AbstractC1998d unknownFields;
    private ProtoBuf$VersionRequirementTable versionRequirementTable_;
    private List<Integer> versionRequirement_;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum Kind implements kotlin.reflect.jvm.internal.impl.protobuf.q {
        CLASS(0, 0),
        INTERFACE(1, 1),
        ENUM_CLASS(2, 2),
        ENUM_ENTRY(3, 3),
        ANNOTATION_CLASS(4, 4),
        OBJECT(5, 5),
        COMPANION_OBJECT(6, 6);

        private static kotlin.reflect.jvm.internal.impl.protobuf.r internalValueMap = new g();
        private final int value;

        Kind(int i3, int i10) {
            this.value = i10;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        public final int getNumber() {
            return this.value;
        }

        public static Kind valueOf(int i3) {
            switch (i3) {
                case 0:
                    return CLASS;
                case 1:
                    return INTERFACE;
                case 2:
                    return ENUM_CLASS;
                case 3:
                    return ENUM_ENTRY;
                case 4:
                    return ANNOTATION_CLASS;
                case 5:
                    return OBJECT;
                case 6:
                    return COMPANION_OBJECT;
                default:
                    return null;
            }
        }
    }

    static {
        ProtoBuf$Class protoBuf$Class = new ProtoBuf$Class(true);
        defaultInstance = protoBuf$Class;
        protoBuf$Class.initFields();
    }

    public static ProtoBuf$Class getDefaultInstance() {
        return defaultInstance;
    }

    private void initFields() {
        this.flags_ = 6;
        this.fqName_ = 0;
        this.companionObjectName_ = 0;
        List list = Collections.EMPTY_LIST;
        this.typeParameter_ = list;
        this.supertype_ = list;
        this.supertypeId_ = list;
        this.nestedClassName_ = list;
        this.contextReceiverType_ = list;
        this.contextReceiverTypeId_ = list;
        this.constructor_ = list;
        this.function_ = list;
        this.property_ = list;
        this.typeAlias_ = list;
        this.enumEntry_ = list;
        this.sealedSubclassFqName_ = list;
        this.inlineClassUnderlyingPropertyName_ = 0;
        this.inlineClassUnderlyingType_ = ProtoBuf$Type.getDefaultInstance();
        this.inlineClassUnderlyingTypeId_ = 0;
        this.multiFieldValueClassUnderlyingName_ = list;
        this.multiFieldValueClassUnderlyingType_ = list;
        this.multiFieldValueClassUnderlyingTypeId_ = list;
        this.typeTable_ = ProtoBuf$TypeTable.getDefaultInstance();
        this.versionRequirement_ = list;
        this.versionRequirementTable_ = ProtoBuf$VersionRequirementTable.getDefaultInstance();
    }

    public static Bc.c newBuilder(ProtoBuf$Class protoBuf$Class) {
        Bc.c cVarNewBuilder = newBuilder();
        cVarNewBuilder.f(protoBuf$Class);
        return cVarNewBuilder;
    }

    public static ProtoBuf$Class parseFrom(InputStream inputStream, C2002h c2002h) throws IOException {
        AbstractC1996b abstractC1996b = (AbstractC1996b) PARSER;
        abstractC1996b.getClass();
        C1999e c1999e = new C1999e(inputStream);
        kotlin.reflect.jvm.internal.impl.protobuf.y yVar = (kotlin.reflect.jvm.internal.impl.protobuf.y) abstractC1996b.a(c1999e, c2002h);
        try {
            if (c1999e.f34516f != 0) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
            AbstractC1996b.b(yVar);
            return (ProtoBuf$Class) yVar;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(yVar);
        }
    }

    public int getCompanionObjectName() {
        return this.companionObjectName_;
    }

    public ProtoBuf$Constructor getConstructor(int i3) {
        return this.constructor_.get(i3);
    }

    public int getConstructorCount() {
        return this.constructor_.size();
    }

    public List<ProtoBuf$Constructor> getConstructorList() {
        return this.constructor_;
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

    public ProtoBuf$EnumEntry getEnumEntry(int i3) {
        return this.enumEntry_.get(i3);
    }

    public int getEnumEntryCount() {
        return this.enumEntry_.size();
    }

    public List<ProtoBuf$EnumEntry> getEnumEntryList() {
        return this.enumEntry_;
    }

    public int getFlags() {
        return this.flags_;
    }

    public int getFqName() {
        return this.fqName_;
    }

    public ProtoBuf$Function getFunction(int i3) {
        return this.function_.get(i3);
    }

    public int getFunctionCount() {
        return this.function_.size();
    }

    public List<ProtoBuf$Function> getFunctionList() {
        return this.function_;
    }

    public int getInlineClassUnderlyingPropertyName() {
        return this.inlineClassUnderlyingPropertyName_;
    }

    public ProtoBuf$Type getInlineClassUnderlyingType() {
        return this.inlineClassUnderlyingType_;
    }

    public int getInlineClassUnderlyingTypeId() {
        return this.inlineClassUnderlyingTypeId_;
    }

    public int getMultiFieldValueClassUnderlyingNameCount() {
        return this.multiFieldValueClassUnderlyingName_.size();
    }

    public List<Integer> getMultiFieldValueClassUnderlyingNameList() {
        return this.multiFieldValueClassUnderlyingName_;
    }

    public ProtoBuf$Type getMultiFieldValueClassUnderlyingType(int i3) {
        return this.multiFieldValueClassUnderlyingType_.get(i3);
    }

    public int getMultiFieldValueClassUnderlyingTypeCount() {
        return this.multiFieldValueClassUnderlyingType_.size();
    }

    public int getMultiFieldValueClassUnderlyingTypeIdCount() {
        return this.multiFieldValueClassUnderlyingTypeId_.size();
    }

    public List<Integer> getMultiFieldValueClassUnderlyingTypeIdList() {
        return this.multiFieldValueClassUnderlyingTypeId_;
    }

    public List<ProtoBuf$Type> getMultiFieldValueClassUnderlyingTypeList() {
        return this.multiFieldValueClassUnderlyingType_;
    }

    public List<Integer> getNestedClassNameList() {
        return this.nestedClassName_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public A getParserForType() {
        return PARSER;
    }

    public ProtoBuf$Property getProperty(int i3) {
        return this.property_.get(i3);
    }

    public int getPropertyCount() {
        return this.property_.size();
    }

    public List<ProtoBuf$Property> getPropertyList() {
        return this.property_;
    }

    public List<Integer> getSealedSubclassFqNameList() {
        return this.sealedSubclassFqName_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public int getSerializedSize() {
        int i3 = this.memoizedSerializedSize;
        if (i3 != -1) {
            return i3;
        }
        int iB = (this.bitField0_ & 1) == 1 ? C2000f.b(1, this.flags_) : 0;
        int iC = 0;
        for (int i10 = 0; i10 < this.supertypeId_.size(); i10++) {
            iC += C2000f.c(this.supertypeId_.get(i10).intValue());
        }
        int iD = iB + iC;
        if (!getSupertypeIdList().isEmpty()) {
            iD = iD + 1 + C2000f.c(iC);
        }
        this.supertypeIdMemoizedSerializedSize = iC;
        if ((this.bitField0_ & 2) == 2) {
            iD += C2000f.b(3, this.fqName_);
        }
        if ((this.bitField0_ & 4) == 4) {
            iD += C2000f.b(4, this.companionObjectName_);
        }
        for (int i11 = 0; i11 < this.typeParameter_.size(); i11++) {
            iD += C2000f.d(5, this.typeParameter_.get(i11));
        }
        for (int i12 = 0; i12 < this.supertype_.size(); i12++) {
            iD += C2000f.d(6, this.supertype_.get(i12));
        }
        int iC2 = 0;
        for (int i13 = 0; i13 < this.nestedClassName_.size(); i13++) {
            iC2 += C2000f.c(this.nestedClassName_.get(i13).intValue());
        }
        int iD2 = iD + iC2;
        if (!getNestedClassNameList().isEmpty()) {
            iD2 = iD2 + 1 + C2000f.c(iC2);
        }
        this.nestedClassNameMemoizedSerializedSize = iC2;
        for (int i14 = 0; i14 < this.constructor_.size(); i14++) {
            iD2 += C2000f.d(8, this.constructor_.get(i14));
        }
        for (int i15 = 0; i15 < this.function_.size(); i15++) {
            iD2 += C2000f.d(9, this.function_.get(i15));
        }
        for (int i16 = 0; i16 < this.property_.size(); i16++) {
            iD2 += C2000f.d(10, this.property_.get(i16));
        }
        for (int i17 = 0; i17 < this.typeAlias_.size(); i17++) {
            iD2 += C2000f.d(11, this.typeAlias_.get(i17));
        }
        for (int i18 = 0; i18 < this.enumEntry_.size(); i18++) {
            iD2 += C2000f.d(13, this.enumEntry_.get(i18));
        }
        int iC3 = 0;
        for (int i19 = 0; i19 < this.sealedSubclassFqName_.size(); i19++) {
            iC3 += C2000f.c(this.sealedSubclassFqName_.get(i19).intValue());
        }
        int iD3 = iD2 + iC3;
        if (!getSealedSubclassFqNameList().isEmpty()) {
            iD3 = iD3 + 2 + C2000f.c(iC3);
        }
        this.sealedSubclassFqNameMemoizedSerializedSize = iC3;
        if ((this.bitField0_ & 8) == 8) {
            iD3 += C2000f.b(17, this.inlineClassUnderlyingPropertyName_);
        }
        if ((this.bitField0_ & 16) == 16) {
            iD3 += C2000f.d(18, this.inlineClassUnderlyingType_);
        }
        if ((this.bitField0_ & 32) == 32) {
            iD3 += C2000f.b(19, this.inlineClassUnderlyingTypeId_);
        }
        for (int i20 = 0; i20 < this.contextReceiverType_.size(); i20++) {
            iD3 += C2000f.d(20, this.contextReceiverType_.get(i20));
        }
        int iC4 = 0;
        for (int i21 = 0; i21 < this.contextReceiverTypeId_.size(); i21++) {
            iC4 += C2000f.c(this.contextReceiverTypeId_.get(i21).intValue());
        }
        int iC5 = iD3 + iC4;
        if (!getContextReceiverTypeIdList().isEmpty()) {
            iC5 = iC5 + 2 + C2000f.c(iC4);
        }
        this.contextReceiverTypeIdMemoizedSerializedSize = iC4;
        int iC6 = 0;
        for (int i22 = 0; i22 < this.multiFieldValueClassUnderlyingName_.size(); i22++) {
            iC6 += C2000f.c(this.multiFieldValueClassUnderlyingName_.get(i22).intValue());
        }
        int iD4 = iC5 + iC6;
        if (!getMultiFieldValueClassUnderlyingNameList().isEmpty()) {
            iD4 = iD4 + 2 + C2000f.c(iC6);
        }
        this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = iC6;
        for (int i23 = 0; i23 < this.multiFieldValueClassUnderlyingType_.size(); i23++) {
            iD4 += C2000f.d(23, this.multiFieldValueClassUnderlyingType_.get(i23));
        }
        int iC7 = 0;
        for (int i24 = 0; i24 < this.multiFieldValueClassUnderlyingTypeId_.size(); i24++) {
            iC7 += C2000f.c(this.multiFieldValueClassUnderlyingTypeId_.get(i24).intValue());
        }
        int iD5 = iD4 + iC7;
        if (!getMultiFieldValueClassUnderlyingTypeIdList().isEmpty()) {
            iD5 = iD5 + 2 + C2000f.c(iC7);
        }
        this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = iC7;
        if ((this.bitField0_ & 64) == 64) {
            iD5 += C2000f.d(30, this.typeTable_);
        }
        int iC8 = 0;
        for (int i25 = 0; i25 < this.versionRequirement_.size(); i25++) {
            iC8 += C2000f.c(this.versionRequirement_.get(i25).intValue());
        }
        int size = (getVersionRequirementList().size() * 2) + iD5 + iC8;
        if ((this.bitField0_ & 128) == 128) {
            size += C2000f.d(32, this.versionRequirementTable_);
        }
        int size2 = this.unknownFields.size() + extensionsSerializedSize() + size;
        this.memoizedSerializedSize = size2;
        return size2;
    }

    public ProtoBuf$Type getSupertype(int i3) {
        return this.supertype_.get(i3);
    }

    public int getSupertypeCount() {
        return this.supertype_.size();
    }

    public List<Integer> getSupertypeIdList() {
        return this.supertypeId_;
    }

    public List<ProtoBuf$Type> getSupertypeList() {
        return this.supertype_;
    }

    public ProtoBuf$TypeAlias getTypeAlias(int i3) {
        return this.typeAlias_.get(i3);
    }

    public int getTypeAliasCount() {
        return this.typeAlias_.size();
    }

    public List<ProtoBuf$TypeAlias> getTypeAliasList() {
        return this.typeAlias_;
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

    public ProtoBuf$TypeTable getTypeTable() {
        return this.typeTable_;
    }

    public List<Integer> getVersionRequirementList() {
        return this.versionRequirement_;
    }

    public ProtoBuf$VersionRequirementTable getVersionRequirementTable() {
        return this.versionRequirementTable_;
    }

    public boolean hasCompanionObjectName() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasFqName() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasInlineClassUnderlyingPropertyName() {
        return (this.bitField0_ & 8) == 8;
    }

    public boolean hasInlineClassUnderlyingType() {
        return (this.bitField0_ & 16) == 16;
    }

    public boolean hasInlineClassUnderlyingTypeId() {
        return (this.bitField0_ & 32) == 32;
    }

    public boolean hasTypeTable() {
        return (this.bitField0_ & 64) == 64;
    }

    public boolean hasVersionRequirementTable() {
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
        if (!hasFqName()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        for (int i3 = 0; i3 < getTypeParameterCount(); i3++) {
            if (!getTypeParameter(i3).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i10 = 0; i10 < getSupertypeCount(); i10++) {
            if (!getSupertype(i10).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < getContextReceiverTypeCount(); i11++) {
            if (!getContextReceiverType(i11).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < getConstructorCount(); i12++) {
            if (!getConstructor(i12).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < getFunctionCount(); i13++) {
            if (!getFunction(i13).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < getPropertyCount(); i14++) {
            if (!getProperty(i14).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < getTypeAliasCount(); i15++) {
            if (!getTypeAlias(i15).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < getEnumEntryCount(); i16++) {
            if (!getEnumEntry(i16).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        if (hasInlineClassUnderlyingType() && !getInlineClassUnderlyingType().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        for (int i17 = 0; i17 < getMultiFieldValueClassUnderlyingTypeCount(); i17++) {
            if (!getMultiFieldValueClassUnderlyingType(i17).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        if (hasTypeTable() && !getTypeTable().isInitialized()) {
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
        if ((this.bitField0_ & 1) == 1) {
            c2000f.l(1, this.flags_);
        }
        if (getSupertypeIdList().size() > 0) {
            c2000f.t(18);
            c2000f.t(this.supertypeIdMemoizedSerializedSize);
        }
        for (int i3 = 0; i3 < this.supertypeId_.size(); i3++) {
            c2000f.m(this.supertypeId_.get(i3).intValue());
        }
        if ((this.bitField0_ & 2) == 2) {
            c2000f.l(3, this.fqName_);
        }
        if ((this.bitField0_ & 4) == 4) {
            c2000f.l(4, this.companionObjectName_);
        }
        for (int i10 = 0; i10 < this.typeParameter_.size(); i10++) {
            c2000f.n(5, this.typeParameter_.get(i10));
        }
        for (int i11 = 0; i11 < this.supertype_.size(); i11++) {
            c2000f.n(6, this.supertype_.get(i11));
        }
        if (getNestedClassNameList().size() > 0) {
            c2000f.t(58);
            c2000f.t(this.nestedClassNameMemoizedSerializedSize);
        }
        for (int i12 = 0; i12 < this.nestedClassName_.size(); i12++) {
            c2000f.m(this.nestedClassName_.get(i12).intValue());
        }
        for (int i13 = 0; i13 < this.constructor_.size(); i13++) {
            c2000f.n(8, this.constructor_.get(i13));
        }
        for (int i14 = 0; i14 < this.function_.size(); i14++) {
            c2000f.n(9, this.function_.get(i14));
        }
        for (int i15 = 0; i15 < this.property_.size(); i15++) {
            c2000f.n(10, this.property_.get(i15));
        }
        for (int i16 = 0; i16 < this.typeAlias_.size(); i16++) {
            c2000f.n(11, this.typeAlias_.get(i16));
        }
        for (int i17 = 0; i17 < this.enumEntry_.size(); i17++) {
            c2000f.n(13, this.enumEntry_.get(i17));
        }
        if (getSealedSubclassFqNameList().size() > 0) {
            c2000f.t(130);
            c2000f.t(this.sealedSubclassFqNameMemoizedSerializedSize);
        }
        for (int i18 = 0; i18 < this.sealedSubclassFqName_.size(); i18++) {
            c2000f.m(this.sealedSubclassFqName_.get(i18).intValue());
        }
        if ((this.bitField0_ & 8) == 8) {
            c2000f.l(17, this.inlineClassUnderlyingPropertyName_);
        }
        if ((this.bitField0_ & 16) == 16) {
            c2000f.n(18, this.inlineClassUnderlyingType_);
        }
        if ((this.bitField0_ & 32) == 32) {
            c2000f.l(19, this.inlineClassUnderlyingTypeId_);
        }
        for (int i19 = 0; i19 < this.contextReceiverType_.size(); i19++) {
            c2000f.n(20, this.contextReceiverType_.get(i19));
        }
        if (getContextReceiverTypeIdList().size() > 0) {
            c2000f.t(170);
            c2000f.t(this.contextReceiverTypeIdMemoizedSerializedSize);
        }
        for (int i20 = 0; i20 < this.contextReceiverTypeId_.size(); i20++) {
            c2000f.m(this.contextReceiverTypeId_.get(i20).intValue());
        }
        if (getMultiFieldValueClassUnderlyingNameList().size() > 0) {
            c2000f.t(Opcodes.GETSTATIC);
            c2000f.t(this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize);
        }
        for (int i21 = 0; i21 < this.multiFieldValueClassUnderlyingName_.size(); i21++) {
            c2000f.m(this.multiFieldValueClassUnderlyingName_.get(i21).intValue());
        }
        for (int i22 = 0; i22 < this.multiFieldValueClassUnderlyingType_.size(); i22++) {
            c2000f.n(23, this.multiFieldValueClassUnderlyingType_.get(i22));
        }
        if (getMultiFieldValueClassUnderlyingTypeIdList().size() > 0) {
            c2000f.t(194);
            c2000f.t(this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize);
        }
        for (int i23 = 0; i23 < this.multiFieldValueClassUnderlyingTypeId_.size(); i23++) {
            c2000f.m(this.multiFieldValueClassUnderlyingTypeId_.get(i23).intValue());
        }
        if ((this.bitField0_ & 64) == 64) {
            c2000f.n(30, this.typeTable_);
        }
        for (int i24 = 0; i24 < this.versionRequirement_.size(); i24++) {
            c2000f.l(31, this.versionRequirement_.get(i24).intValue());
        }
        if ((this.bitField0_ & 128) == 128) {
            c2000f.n(32, this.versionRequirementTable_);
        }
        c2008nNewExtensionWriter.a(19000, c2000f);
        c2000f.p(this.unknownFields);
    }

    public static Bc.c newBuilder() {
        return Bc.c.e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public ProtoBuf$Class getDefaultInstanceForType() {
        return defaultInstance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public Bc.c newBuilderForType() {
        return newBuilder();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public Bc.c toBuilder() {
        return newBuilder(this);
    }

    private ProtoBuf$Class(AbstractC2007m abstractC2007m) {
        super(abstractC2007m);
        this.supertypeIdMemoizedSerializedSize = -1;
        this.nestedClassNameMemoizedSerializedSize = -1;
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
        this.sealedSubclassFqNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = abstractC2007m.f34532a;
    }

    private ProtoBuf$Class(boolean z10) {
        this.supertypeIdMemoizedSerializedSize = -1;
        this.nestedClassNameMemoizedSerializedSize = -1;
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
        this.sealedSubclassFqNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = AbstractC1998d.f34511a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x004d  */
    /* JADX WARN: Multi-variable type inference failed */
    private ProtoBuf$Class(C1999e c1999e, C2002h c2002h) throws Throwable {
        this.supertypeIdMemoizedSerializedSize = -1;
        this.nestedClassNameMemoizedSerializedSize = -1;
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
        this.sealedSubclassFqNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        initFields();
        C1997c c1997cI = AbstractC1998d.i();
        boolean z10 = true;
        C2000f c2000fI = C2000f.i(c1997cI, 1);
        boolean z11 = false;
        int i3 = 0;
        while (true) {
            boolean z12 = z10;
            if (!z11) {
                try {
                    try {
                        int iM = c1999e.m();
                        switch (iM) {
                            case 0:
                                z11 = z12;
                                z10 = z12;
                                break;
                            case 8:
                                this.bitField0_ |= 1;
                                this.flags_ = c1999e.e();
                                z10 = z12;
                                break;
                            case 16:
                                if ((i3 & 32) != 32) {
                                    this.supertypeId_ = new ArrayList();
                                    i3 |= 32;
                                }
                                this.supertypeId_.add(Integer.valueOf(c1999e.e()));
                                z10 = z12;
                                break;
                            case 18:
                                int iC = c1999e.c(c1999e.j());
                                if ((i3 & 32) != 32 && c1999e.a() > 0) {
                                    this.supertypeId_ = new ArrayList();
                                    i3 |= 32;
                                }
                                while (c1999e.a() > 0) {
                                    this.supertypeId_.add(Integer.valueOf(c1999e.e()));
                                }
                                c1999e.b(iC);
                                z10 = z12;
                                break;
                            case 24:
                                this.bitField0_ |= 2;
                                this.fqName_ = c1999e.e();
                                z10 = z12;
                                break;
                            case 32:
                                this.bitField0_ |= 4;
                                this.companionObjectName_ = c1999e.e();
                                z10 = z12;
                                break;
                            case 42:
                                if ((i3 & 8) != 8) {
                                    this.typeParameter_ = new ArrayList();
                                    i3 |= 8;
                                }
                                this.typeParameter_.add((ProtoBuf$TypeParameter) c1999e.f(ProtoBuf$TypeParameter.PARSER, c2002h));
                                z10 = z12;
                                break;
                            case 50:
                                if ((i3 & 16) != 16) {
                                    this.supertype_ = new ArrayList();
                                    i3 |= 16;
                                }
                                this.supertype_.add((ProtoBuf$Type) c1999e.f(ProtoBuf$Type.PARSER, c2002h));
                                z10 = z12;
                                break;
                            case 56:
                                if ((i3 & 64) != 64) {
                                    this.nestedClassName_ = new ArrayList();
                                    i3 |= 64;
                                }
                                this.nestedClassName_.add(Integer.valueOf(c1999e.e()));
                                z10 = z12;
                                break;
                            case 58:
                                int iC2 = c1999e.c(c1999e.j());
                                if ((i3 & 64) != 64 && c1999e.a() > 0) {
                                    this.nestedClassName_ = new ArrayList();
                                    i3 |= 64;
                                }
                                while (c1999e.a() > 0) {
                                    this.nestedClassName_.add(Integer.valueOf(c1999e.e()));
                                }
                                c1999e.b(iC2);
                                z10 = z12;
                                break;
                            case 66:
                                if ((i3 & 512) != 512) {
                                    this.constructor_ = new ArrayList();
                                    i3 |= 512;
                                }
                                this.constructor_.add((ProtoBuf$Constructor) c1999e.f(ProtoBuf$Constructor.PARSER, c2002h));
                                z10 = z12;
                                break;
                            case 74:
                                if ((i3 & 1024) != 1024) {
                                    this.function_ = new ArrayList();
                                    i3 |= 1024;
                                }
                                this.function_.add((ProtoBuf$Function) c1999e.f(ProtoBuf$Function.PARSER, c2002h));
                                z10 = z12;
                                break;
                            case 82:
                                if ((i3 & 2048) != 2048) {
                                    this.property_ = new ArrayList();
                                    i3 |= 2048;
                                }
                                this.property_.add((ProtoBuf$Property) c1999e.f(ProtoBuf$Property.PARSER, c2002h));
                                z10 = z12;
                                break;
                            case 90:
                                if ((i3 & 4096) != 4096) {
                                    this.typeAlias_ = new ArrayList();
                                    i3 |= 4096;
                                }
                                this.typeAlias_.add((ProtoBuf$TypeAlias) c1999e.f(ProtoBuf$TypeAlias.PARSER, c2002h));
                                z10 = z12;
                                break;
                            case GifError.ERR_D_NO_COLOR_MAP /* 106 */:
                                if ((i3 & 8192) != 8192) {
                                    this.enumEntry_ = new ArrayList();
                                    i3 |= 8192;
                                }
                                this.enumEntry_.add((ProtoBuf$EnumEntry) c1999e.f(ProtoBuf$EnumEntry.PARSER, c2002h));
                                z10 = z12;
                                break;
                            case 128:
                                if ((i3 & 16384) != 16384) {
                                    this.sealedSubclassFqName_ = new ArrayList();
                                    i3 |= 16384;
                                }
                                this.sealedSubclassFqName_.add(Integer.valueOf(c1999e.e()));
                                z10 = z12;
                                break;
                            case 130:
                                int iC3 = c1999e.c(c1999e.j());
                                if ((i3 & 16384) != 16384 && c1999e.a() > 0) {
                                    this.sealedSubclassFqName_ = new ArrayList();
                                    i3 |= 16384;
                                }
                                while (c1999e.a() > 0) {
                                    this.sealedSubclassFqName_.add(Integer.valueOf(c1999e.e()));
                                }
                                c1999e.b(iC3);
                                z10 = z12;
                                break;
                            case OptionNumberRegistry.RESERVED_3 /* 136 */:
                                this.bitField0_ |= 8;
                                this.inlineClassUnderlyingPropertyName_ = c1999e.e();
                                z10 = z12;
                                break;
                            case 146:
                                t builder = (this.bitField0_ & 16) == 16 ? this.inlineClassUnderlyingType_.toBuilder() : null;
                                ProtoBuf$Type protoBuf$Type = (ProtoBuf$Type) c1999e.f(ProtoBuf$Type.PARSER, c2002h);
                                this.inlineClassUnderlyingType_ = protoBuf$Type;
                                if (builder != 0) {
                                    builder.e(protoBuf$Type);
                                    this.inlineClassUnderlyingType_ = builder.d();
                                }
                                this.bitField0_ |= 16;
                                z10 = z12;
                                break;
                            case 152:
                                this.bitField0_ |= 32;
                                this.inlineClassUnderlyingTypeId_ = c1999e.e();
                                z10 = z12;
                                break;
                            case 162:
                                if ((i3 & 128) != 128) {
                                    this.contextReceiverType_ = new ArrayList();
                                    i3 |= 128;
                                }
                                this.contextReceiverType_.add((ProtoBuf$Type) c1999e.f(ProtoBuf$Type.PARSER, c2002h));
                                z10 = z12;
                                break;
                            case 168:
                                if ((i3 & 256) != 256) {
                                    this.contextReceiverTypeId_ = new ArrayList();
                                    i3 |= 256;
                                }
                                this.contextReceiverTypeId_.add(Integer.valueOf(c1999e.e()));
                                z10 = z12;
                                break;
                            case 170:
                                int iC4 = c1999e.c(c1999e.j());
                                if ((i3 & 256) != 256 && c1999e.a() > 0) {
                                    this.contextReceiverTypeId_ = new ArrayList();
                                    i3 |= 256;
                                }
                                while (c1999e.a() > 0) {
                                    this.contextReceiverTypeId_.add(Integer.valueOf(c1999e.e()));
                                }
                                c1999e.b(iC4);
                                z10 = z12;
                                break;
                            case Opcodes.ARETURN /* 176 */:
                                if ((i3 & 262144) != 262144) {
                                    this.multiFieldValueClassUnderlyingName_ = new ArrayList();
                                    i3 |= 262144;
                                }
                                this.multiFieldValueClassUnderlyingName_.add(Integer.valueOf(c1999e.e()));
                                z10 = z12;
                                break;
                            case Opcodes.GETSTATIC /* 178 */:
                                int iC5 = c1999e.c(c1999e.j());
                                if ((i3 & 262144) != 262144 && c1999e.a() > 0) {
                                    this.multiFieldValueClassUnderlyingName_ = new ArrayList();
                                    i3 |= 262144;
                                }
                                while (c1999e.a() > 0) {
                                    this.multiFieldValueClassUnderlyingName_.add(Integer.valueOf(c1999e.e()));
                                }
                                c1999e.b(iC5);
                                z10 = z12;
                                break;
                            case 186:
                                if ((i3 & 524288) != 524288) {
                                    this.multiFieldValueClassUnderlyingType_ = new ArrayList();
                                    i3 |= 524288;
                                }
                                this.multiFieldValueClassUnderlyingType_.add((ProtoBuf$Type) c1999e.f(ProtoBuf$Type.PARSER, c2002h));
                                z10 = z12;
                                break;
                            case 192:
                                if ((i3 & 1048576) != 1048576) {
                                    this.multiFieldValueClassUnderlyingTypeId_ = new ArrayList();
                                    i3 |= 1048576;
                                }
                                this.multiFieldValueClassUnderlyingTypeId_.add(Integer.valueOf(c1999e.e()));
                                z10 = z12;
                                break;
                            case 194:
                                int iC6 = c1999e.c(c1999e.j());
                                if ((i3 & 1048576) != 1048576 && c1999e.a() > 0) {
                                    this.multiFieldValueClassUnderlyingTypeId_ = new ArrayList();
                                    i3 |= 1048576;
                                }
                                while (c1999e.a() > 0) {
                                    this.multiFieldValueClassUnderlyingTypeId_.add(Integer.valueOf(c1999e.e()));
                                }
                                c1999e.b(iC6);
                                z10 = z12;
                                break;
                            case Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE /* 242 */:
                                Bc.m builder2 = (this.bitField0_ & 64) == 64 ? this.typeTable_.toBuilder() : null;
                                ProtoBuf$TypeTable protoBuf$TypeTable = (ProtoBuf$TypeTable) c1999e.f(ProtoBuf$TypeTable.PARSER, c2002h);
                                this.typeTable_ = protoBuf$TypeTable;
                                if (builder2 != 0) {
                                    builder2.d(protoBuf$TypeTable);
                                    this.typeTable_ = builder2.c();
                                }
                                this.bitField0_ |= 64;
                                z10 = z12;
                                break;
                            case 248:
                                if ((i3 & 4194304) != 4194304) {
                                    this.versionRequirement_ = new ArrayList();
                                    i3 |= 4194304;
                                }
                                this.versionRequirement_.add(Integer.valueOf(c1999e.e()));
                                z10 = z12;
                                break;
                            case 250:
                                int iC7 = c1999e.c(c1999e.j());
                                if ((i3 & 4194304) != 4194304 && c1999e.a() > 0) {
                                    this.versionRequirement_ = new ArrayList();
                                    i3 |= 4194304;
                                }
                                while (c1999e.a() > 0) {
                                    this.versionRequirement_.add(Integer.valueOf(c1999e.e()));
                                }
                                c1999e.b(iC7);
                                z10 = z12;
                                break;
                            case 258:
                                try {
                                    Bc.o builder3 = (this.bitField0_ & 128) == 128 ? this.versionRequirementTable_.toBuilder() : null;
                                    ProtoBuf$VersionRequirementTable protoBuf$VersionRequirementTable = (ProtoBuf$VersionRequirementTable) c1999e.f(ProtoBuf$VersionRequirementTable.PARSER, c2002h);
                                    this.versionRequirementTable_ = protoBuf$VersionRequirementTable;
                                    if (builder3 != 0) {
                                        builder3.d(protoBuf$VersionRequirementTable);
                                        this.versionRequirementTable_ = builder3.c();
                                    }
                                    this.bitField0_ |= 128;
                                    z10 = z12;
                                } catch (InvalidProtocolBufferException e10) {
                                    e = e10;
                                    throw e.setUnfinishedMessage(this);
                                } catch (IOException e11) {
                                    e = e11;
                                    throw new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this);
                                } catch (Throwable th) {
                                    th = th;
                                    if ((i3 & 32) == 32) {
                                        this.supertypeId_ = Collections.unmodifiableList(this.supertypeId_);
                                    }
                                    if ((i3 & 8) == 8) {
                                        this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                                    }
                                    if ((i3 & 16) == 16) {
                                        this.supertype_ = Collections.unmodifiableList(this.supertype_);
                                    }
                                    if ((i3 & 64) == 64) {
                                        this.nestedClassName_ = Collections.unmodifiableList(this.nestedClassName_);
                                    }
                                    if ((i3 & 512) == 512) {
                                        this.constructor_ = Collections.unmodifiableList(this.constructor_);
                                    }
                                    if ((i3 & 1024) == 1024) {
                                        this.function_ = Collections.unmodifiableList(this.function_);
                                    }
                                    if ((i3 & 2048) == 2048) {
                                        this.property_ = Collections.unmodifiableList(this.property_);
                                    }
                                    if ((i3 & 4096) == 4096) {
                                        this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
                                    }
                                    if ((i3 & 8192) == 8192) {
                                        this.enumEntry_ = Collections.unmodifiableList(this.enumEntry_);
                                    }
                                    if ((i3 & 16384) == 16384) {
                                        this.sealedSubclassFqName_ = Collections.unmodifiableList(this.sealedSubclassFqName_);
                                    }
                                    if ((i3 & 128) == 128) {
                                        this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                                    }
                                    if ((i3 & 256) == 256) {
                                        this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                                    }
                                    if ((i3 & 262144) == 262144) {
                                        this.multiFieldValueClassUnderlyingName_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingName_);
                                    }
                                    if ((i3 & 524288) == 524288) {
                                        this.multiFieldValueClassUnderlyingType_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingType_);
                                    }
                                    if ((i3 & 1048576) == 1048576) {
                                        this.multiFieldValueClassUnderlyingTypeId_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingTypeId_);
                                    }
                                    if ((i3 & 4194304) == 4194304) {
                                        this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                                    }
                                    try {
                                        c2000fI.h();
                                        break;
                                    } catch (IOException unused) {
                                    } finally {
                                        this.unknownFields = c1997cI.d();
                                    }
                                    makeExtensionsImmutable();
                                    throw th;
                                }
                                break;
                            default:
                                if (!parseUnknownField(c1999e, c2000fI, c2002h, iM)) {
                                    z11 = z12;
                                }
                                z10 = z12;
                                break;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (InvalidProtocolBufferException e12) {
                    e = e12;
                } catch (IOException e13) {
                    e = e13;
                }
            } else {
                if ((i3 & 32) == 32) {
                    this.supertypeId_ = Collections.unmodifiableList(this.supertypeId_);
                }
                if ((i3 & 8) == 8) {
                    this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                }
                if ((i3 & 16) == 16) {
                    this.supertype_ = Collections.unmodifiableList(this.supertype_);
                }
                if ((i3 & 64) == 64) {
                    this.nestedClassName_ = Collections.unmodifiableList(this.nestedClassName_);
                }
                if ((i3 & 512) == 512) {
                    this.constructor_ = Collections.unmodifiableList(this.constructor_);
                }
                if ((i3 & 1024) == 1024) {
                    this.function_ = Collections.unmodifiableList(this.function_);
                }
                if ((i3 & 2048) == 2048) {
                    this.property_ = Collections.unmodifiableList(this.property_);
                }
                if ((i3 & 4096) == 4096) {
                    this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
                }
                if ((i3 & 8192) == 8192) {
                    this.enumEntry_ = Collections.unmodifiableList(this.enumEntry_);
                }
                if ((i3 & 16384) == 16384) {
                    this.sealedSubclassFqName_ = Collections.unmodifiableList(this.sealedSubclassFqName_);
                }
                if ((i3 & 128) == 128) {
                    this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                }
                if ((i3 & 256) == 256) {
                    this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                }
                if ((i3 & 262144) == 262144) {
                    this.multiFieldValueClassUnderlyingName_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingName_);
                }
                if ((i3 & 524288) == 524288) {
                    this.multiFieldValueClassUnderlyingType_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingType_);
                }
                if ((i3 & 1048576) == 1048576) {
                    this.multiFieldValueClassUnderlyingTypeId_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingTypeId_);
                }
                if ((i3 & 4194304) == 4194304) {
                    this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                }
                try {
                    c2000fI.h();
                } catch (IOException unused2) {
                } finally {
                    this.unknownFields = c1997cI.d();
                }
                makeExtensionsImmutable();
                return;
            }
        }
    }
}
