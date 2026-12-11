package com.google.protobuf;

import D0.c;
import androidx.media3.common.d;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@CheckReturnValue
final class MessageSchema<T> implements Schema<T> {
    private static final int CHECK_INITIALIZED_BIT = 1024;
    private static final int ENFORCE_UTF8_MASK = 536870912;
    private static final int FIELD_TYPE_MASK = 267386880;
    private static final int HAS_HAS_BIT = 4096;
    private static final int INTS_PER_FIELD = 3;
    private static final int LEGACY_ENUM_IS_CLOSED_BIT = 2048;
    private static final int LEGACY_ENUM_IS_CLOSED_MASK = Integer.MIN_VALUE;
    private static final int NO_PRESENCE_SENTINEL = 1048575;
    private static final int OFFSET_BITS = 20;
    private static final int OFFSET_MASK = 1048575;
    static final int ONEOF_TYPE_OFFSET = 51;
    private static final int REQUIRED_BIT = 256;
    private static final int REQUIRED_MASK = 268435456;
    private static final int UTF8_CHECK_BIT = 512;
    private final int[] buffer;
    private final int checkInitializedCount;
    private final MessageLite defaultInstance;
    private final ExtensionSchema<?> extensionSchema;
    private final boolean hasExtensions;
    private final int[] intArray;
    private final ListFieldSchema listFieldSchema;
    private final boolean lite;
    private final MapFieldSchema mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final NewInstanceSchema newInstanceSchema;
    private final Object[] objects;
    private final int repeatedFieldOffsetStart;
    private final UnknownFieldSchema<?, ?> unknownFieldSchema;
    private final boolean useCachedSizeField;
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final Unsafe UNSAFE = UnsafeUtil.getUnsafe();

    /* JADX INFO: renamed from: com.google.protobuf.MessageSchema$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private MessageSchema(int[] iArr, Object[] objArr, int i3, int i10, MessageLite messageLite, boolean z10, int[] iArr2, int i11, int i12, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        this.buffer = iArr;
        this.objects = objArr;
        this.minFieldNumber = i3;
        this.maxFieldNumber = i10;
        this.lite = messageLite instanceof GeneratedMessageLite;
        this.hasExtensions = extensionSchema != null && extensionSchema.hasExtensions(messageLite);
        this.useCachedSizeField = z10;
        this.intArray = iArr2;
        this.checkInitializedCount = i11;
        this.repeatedFieldOffsetStart = i12;
        this.newInstanceSchema = newInstanceSchema;
        this.listFieldSchema = listFieldSchema;
        this.unknownFieldSchema = unknownFieldSchema;
        this.extensionSchema = extensionSchema;
        this.defaultInstance = messageLite;
        this.mapFieldSchema = mapFieldSchema;
    }

    private boolean arePresentForEquals(T t3, T t8, int i3) {
        return isFieldPresent(t3, i3) == isFieldPresent(t8, i3);
    }

    private static <T> boolean booleanAt(T t3, long j) {
        return UnsafeUtil.getBoolean(t3, j);
    }

    private static void checkMutable(Object obj) {
        if (!isMutable(obj)) {
            throw new IllegalArgumentException(d.f(obj, "Mutating immutable message: "));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int decodeMapEntry(byte[] bArr, int i3, int i10, MapEntryLite.Metadata<K, V> metadata, Map<K, V> map, ArrayDecoders.Registers registers) throws IOException {
        int iDecodeVarint32 = ArrayDecoders.decodeVarint32(bArr, i3, registers);
        int i11 = registers.int1;
        if (i11 < 0 || i11 > i10 - iDecodeVarint32) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i12 = iDecodeVarint32 + i11;
        Object obj = metadata.defaultKey;
        Object obj2 = metadata.defaultValue;
        while (iDecodeVarint32 < i12) {
            int iDecodeVarint33 = iDecodeVarint32 + 1;
            int i13 = bArr[iDecodeVarint32];
            if (i13 < 0) {
                iDecodeVarint33 = ArrayDecoders.decodeVarint32(i13, bArr, iDecodeVarint33, registers);
                i13 = registers.int1;
            }
            int i14 = iDecodeVarint33;
            int i15 = i13 >>> 3;
            int i16 = i13 & 7;
            if (i15 != 1) {
                if (i15 == 2 && i16 == metadata.valueType.getWireType()) {
                    iDecodeVarint32 = decodeMapEntryValue(bArr, i14, i10, metadata.valueType, metadata.defaultValue.getClass(), registers);
                    obj2 = registers.object1;
                } else {
                    iDecodeVarint32 = ArrayDecoders.skipField(i13, bArr, i14, i10, registers);
                }
            } else if (i16 == metadata.keyType.getWireType()) {
                iDecodeVarint32 = decodeMapEntryValue(bArr, i14, i10, metadata.keyType, null, registers);
                obj = registers.object1;
            } else {
                iDecodeVarint32 = ArrayDecoders.skipField(i13, bArr, i14, i10, registers);
            }
        }
        if (iDecodeVarint32 != i12) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        map.put(obj, obj2);
        return i12;
    }

    private int decodeMapEntryValue(byte[] bArr, int i3, int i10, WireFormat.FieldType fieldType, Class<?> cls, ArrayDecoders.Registers registers) throws IOException {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                int iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr, i3, registers);
                registers.object1 = Boolean.valueOf(registers.long1 != 0);
                return iDecodeVarint64;
            case 2:
                return ArrayDecoders.decodeBytes(bArr, i3, registers);
            case 3:
                registers.object1 = Double.valueOf(ArrayDecoders.decodeDouble(bArr, i3));
                return i3 + 8;
            case 4:
            case 5:
                registers.object1 = Integer.valueOf(ArrayDecoders.decodeFixed32(bArr, i3));
                return i3 + 4;
            case 6:
            case 7:
                registers.object1 = Long.valueOf(ArrayDecoders.decodeFixed64(bArr, i3));
                return i3 + 8;
            case 8:
                registers.object1 = Float.valueOf(ArrayDecoders.decodeFloat(bArr, i3));
                return i3 + 4;
            case 9:
            case 10:
            case 11:
                int iDecodeVarint32 = ArrayDecoders.decodeVarint32(bArr, i3, registers);
                registers.object1 = Integer.valueOf(registers.int1);
                return iDecodeVarint32;
            case 12:
            case 13:
                int iDecodeVarint65 = ArrayDecoders.decodeVarint64(bArr, i3, registers);
                registers.object1 = Long.valueOf(registers.long1);
                return iDecodeVarint65;
            case 14:
                return ArrayDecoders.decodeMessageField(Protobuf.getInstance().schemaFor((Class) cls), bArr, i3, i10, registers);
            case 15:
                int iDecodeVarint33 = ArrayDecoders.decodeVarint32(bArr, i3, registers);
                registers.object1 = Integer.valueOf(CodedInputStream.decodeZigZag32(registers.int1));
                return iDecodeVarint33;
            case 16:
                int iDecodeVarint66 = ArrayDecoders.decodeVarint64(bArr, i3, registers);
                registers.object1 = Long.valueOf(CodedInputStream.decodeZigZag64(registers.long1));
                return iDecodeVarint66;
            case 17:
                return ArrayDecoders.decodeStringRequireUtf8(bArr, i3, registers);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private static <T> double doubleAt(T t3, long j) {
        return UnsafeUtil.getDouble(t3, j);
    }

    private <UT, UB> UB filterMapUnknownEnumValues(Object obj, int i3, UB ub2, UnknownFieldSchema<UT, UB> unknownFieldSchema, Object obj2) {
        Internal.EnumVerifier enumFieldVerifier;
        int iNumberAt = numberAt(i3);
        Object object = UnsafeUtil.getObject(obj, offset(typeAndOffsetAt(i3)));
        return (object == null || (enumFieldVerifier = getEnumFieldVerifier(i3)) == null) ? ub2 : (UB) filterUnknownEnumMap(i3, iNumberAt, this.mapFieldSchema.forMutableMapData(object), enumFieldVerifier, ub2, unknownFieldSchema, obj2);
    }

    private <K, V, UT, UB> UB filterUnknownEnumMap(int i3, int i10, Map<K, V> map, Internal.EnumVerifier enumVerifier, UB ub2, UnknownFieldSchema<UT, UB> unknownFieldSchema, Object obj) {
        MapEntryLite.Metadata<?, ?> metadataForMapMetadata = this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i3));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!enumVerifier.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub2 == null) {
                    ub2 = unknownFieldSchema.getBuilderFromMessage(obj);
                }
                ByteString.CodedBuilder codedBuilderNewCodedBuilder = ByteString.newCodedBuilder(MapEntryLite.computeSerializedSize(metadataForMapMetadata, next.getKey(), next.getValue()));
                try {
                    MapEntryLite.writeTo(codedBuilderNewCodedBuilder.getCodedOutput(), metadataForMapMetadata, next.getKey(), next.getValue());
                    unknownFieldSchema.addLengthDelimited(ub2, i10, codedBuilderNewCodedBuilder.build());
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return ub2;
    }

    private static <T> float floatAt(T t3, long j) {
        return UnsafeUtil.getFloat(t3, j);
    }

    private Internal.EnumVerifier getEnumFieldVerifier(int i3) {
        return (Internal.EnumVerifier) this.objects[((i3 / 3) * 2) + 1];
    }

    private Object getMapFieldDefaultEntry(int i3) {
        return this.objects[(i3 / 3) * 2];
    }

    private Schema getMessageFieldSchema(int i3) {
        int i10 = (i3 / 3) * 2;
        Schema schema = (Schema) this.objects[i10];
        if (schema != null) {
            return schema;
        }
        Schema<T> schemaSchemaFor = Protobuf.getInstance().schemaFor((Class) this.objects[i10 + 1]);
        this.objects[i10] = schemaSchemaFor;
        return schemaSchemaFor;
    }

    public static UnknownFieldSetLite getMutableUnknownFields(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite != UnknownFieldSetLite.getDefaultInstance()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        generatedMessageLite.unknownFields = unknownFieldSetLiteNewInstance;
        return unknownFieldSetLiteNewInstance;
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t3) {
        return unknownFieldSchema.getSerializedSize(unknownFieldSchema.getFromMessage(t3));
    }

    private static <T> int intAt(T t3, long j) {
        return UnsafeUtil.getInt(t3, j);
    }

    private static boolean isEnforceUtf8(int i3) {
        return (i3 & ENFORCE_UTF8_MASK) != 0;
    }

    private boolean isFieldPresent(T t3, int i3, int i10, int i11, int i12) {
        if (i10 == 1048575) {
            return isFieldPresent(t3, i3);
        }
        return (i11 & i12) != 0;
    }

    private static boolean isLegacyEnumIsClosed(int i3) {
        return (i3 & Integer.MIN_VALUE) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean isListInitialized(Object obj, int i3, int i10) {
        List list = (List) UnsafeUtil.getObject(obj, offset(i3));
        if (list.isEmpty()) {
            return true;
        }
        Schema messageFieldSchema = getMessageFieldSchema(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (!messageFieldSchema.isInitialized(list.get(i11))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.google.protobuf.Schema] */
    private boolean isMapInitialized(T t3, int i3, int i10) {
        Map<?, ?> mapForMapData = this.mapFieldSchema.forMapData(UnsafeUtil.getObject(t3, offset(i3)));
        if (mapForMapData.isEmpty()) {
            return true;
        }
        if (this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i10)).valueType.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        ?? SchemaFor = 0;
        for (Object obj : mapForMapData.values()) {
            if (SchemaFor == 0) {
                SchemaFor = SchemaFor;
                SchemaFor = Protobuf.getInstance().schemaFor((Class) obj.getClass());
            }
            SchemaFor = SchemaFor;
            if (!SchemaFor.isInitialized(obj)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isMutable(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).isMutable();
        }
        return true;
    }

    private boolean isOneofCaseEqual(T t3, T t8, int i3) {
        long jPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i3) & ErrorCode.ERR_UNKNOWN;
        return UnsafeUtil.getInt(t3, jPresenceMaskAndOffsetAt) == UnsafeUtil.getInt(t8, jPresenceMaskAndOffsetAt);
    }

    private boolean isOneofPresent(T t3, int i3, int i10) {
        return UnsafeUtil.getInt(t3, (long) (presenceMaskAndOffsetAt(i10) & ErrorCode.ERR_UNKNOWN)) == i3;
    }

    private static boolean isRequired(int i3) {
        return (i3 & 268435456) != 0;
    }

    private static <T> long longAt(T t3, long j) {
        return UnsafeUtil.getLong(t3, j);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20401. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private <UT, UB, ET extends com.google.protobuf.FieldSet.FieldDescriptorLite<ET>> void mergeFromHelper(com.google.protobuf.UnknownFieldSchema<UT, UB> r18, com.google.protobuf.ExtensionSchema<ET> r19, T r20, com.google.protobuf.Reader r21, com.google.protobuf.ExtensionRegistryLite r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2040
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.MessageSchema.mergeFromHelper(com.google.protobuf.UnknownFieldSchema, com.google.protobuf.ExtensionSchema, java.lang.Object, com.google.protobuf.Reader, com.google.protobuf.ExtensionRegistryLite):void");
    }

    private final <K, V> void mergeMap(Object obj, int i3, Object obj2, ExtensionRegistryLite extensionRegistryLite, Reader reader) throws IOException {
        long jOffset = offset(typeAndOffsetAt(i3));
        Object object = UnsafeUtil.getObject(obj, jOffset);
        if (object == null) {
            object = this.mapFieldSchema.newMapField(obj2);
            UnsafeUtil.putObject(obj, jOffset, object);
        } else if (this.mapFieldSchema.isImmutable(object)) {
            Object objNewMapField = this.mapFieldSchema.newMapField(obj2);
            this.mapFieldSchema.mergeFrom(objNewMapField, object);
            UnsafeUtil.putObject(obj, jOffset, objNewMapField);
            object = objNewMapField;
        }
        reader.readMap(this.mapFieldSchema.forMutableMapData(object), this.mapFieldSchema.forMapMetadata(obj2), extensionRegistryLite);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void mergeMessage(T t3, T t8, int i3) {
        if (isFieldPresent(t8, i3)) {
            long jOffset = offset(typeAndOffsetAt(i3));
            Unsafe unsafe = UNSAFE;
            Object object = unsafe.getObject(t8, jOffset);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + numberAt(i3) + " is present but null: " + t8);
            }
            Schema messageFieldSchema = getMessageFieldSchema(i3);
            if (!isFieldPresent(t3, i3)) {
                if (isMutable(object)) {
                    Object objNewInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(objNewInstance, object);
                    unsafe.putObject(t3, jOffset, objNewInstance);
                } else {
                    unsafe.putObject(t3, jOffset, object);
                }
                setFieldPresent(t3, i3);
                return;
            }
            Object object2 = unsafe.getObject(t3, jOffset);
            if (!isMutable(object2)) {
                Object objNewInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(t3, jOffset, objNewInstance2);
                object2 = objNewInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void mergeOneofMessage(T t3, T t8, int i3) {
        int iNumberAt = numberAt(i3);
        if (isOneofPresent(t8, iNumberAt, i3)) {
            long jOffset = offset(typeAndOffsetAt(i3));
            Unsafe unsafe = UNSAFE;
            Object object = unsafe.getObject(t8, jOffset);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + numberAt(i3) + " is present but null: " + t8);
            }
            Schema messageFieldSchema = getMessageFieldSchema(i3);
            if (!isOneofPresent(t3, iNumberAt, i3)) {
                if (isMutable(object)) {
                    Object objNewInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(objNewInstance, object);
                    unsafe.putObject(t3, jOffset, objNewInstance);
                } else {
                    unsafe.putObject(t3, jOffset, object);
                }
                setOneofPresent(t3, iNumberAt, i3);
                return;
            }
            Object object2 = unsafe.getObject(t3, jOffset);
            if (!isMutable(object2)) {
                Object objNewInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(t3, jOffset, objNewInstance2);
                object2 = objNewInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
        }
    }

    private void mergeSingleField(T t3, T t8, int i3) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i3);
        long jOffset = offset(iTypeAndOffsetAt);
        int iNumberAt = numberAt(i3);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                if (isFieldPresent(t8, i3)) {
                    UnsafeUtil.putDouble(t3, jOffset, UnsafeUtil.getDouble(t8, jOffset));
                    setFieldPresent(t3, i3);
                }
                break;
            case 1:
                if (isFieldPresent(t8, i3)) {
                    UnsafeUtil.putFloat(t3, jOffset, UnsafeUtil.getFloat(t8, jOffset));
                    setFieldPresent(t3, i3);
                }
                break;
            case 2:
                if (isFieldPresent(t8, i3)) {
                    UnsafeUtil.putLong(t3, jOffset, UnsafeUtil.getLong(t8, jOffset));
                    setFieldPresent(t3, i3);
                }
                break;
            case 3:
                if (isFieldPresent(t8, i3)) {
                    UnsafeUtil.putLong(t3, jOffset, UnsafeUtil.getLong(t8, jOffset));
                    setFieldPresent(t3, i3);
                }
                break;
            case 4:
                if (isFieldPresent(t8, i3)) {
                    UnsafeUtil.putInt(t3, jOffset, UnsafeUtil.getInt(t8, jOffset));
                    setFieldPresent(t3, i3);
                }
                break;
            case 5:
                if (isFieldPresent(t8, i3)) {
                    UnsafeUtil.putLong(t3, jOffset, UnsafeUtil.getLong(t8, jOffset));
                    setFieldPresent(t3, i3);
                }
                break;
            case 6:
                if (isFieldPresent(t8, i3)) {
                    UnsafeUtil.putInt(t3, jOffset, UnsafeUtil.getInt(t8, jOffset));
                    setFieldPresent(t3, i3);
                }
                break;
            case 7:
                if (isFieldPresent(t8, i3)) {
                    UnsafeUtil.putBoolean(t3, jOffset, UnsafeUtil.getBoolean(t8, jOffset));
                    setFieldPresent(t3, i3);
                }
                break;
            case 8:
                if (isFieldPresent(t8, i3)) {
                    UnsafeUtil.putObject(t3, jOffset, UnsafeUtil.getObject(t8, jOffset));
                    setFieldPresent(t3, i3);
                }
                break;
            case 9:
                mergeMessage(t3, t8, i3);
                break;
            case 10:
                if (isFieldPresent(t8, i3)) {
                    UnsafeUtil.putObject(t3, jOffset, UnsafeUtil.getObject(t8, jOffset));
                    setFieldPresent(t3, i3);
                }
                break;
            case 11:
                if (isFieldPresent(t8, i3)) {
                    UnsafeUtil.putInt(t3, jOffset, UnsafeUtil.getInt(t8, jOffset));
                    setFieldPresent(t3, i3);
                }
                break;
            case 12:
                if (isFieldPresent(t8, i3)) {
                    UnsafeUtil.putInt(t3, jOffset, UnsafeUtil.getInt(t8, jOffset));
                    setFieldPresent(t3, i3);
                }
                break;
            case 13:
                if (isFieldPresent(t8, i3)) {
                    UnsafeUtil.putInt(t3, jOffset, UnsafeUtil.getInt(t8, jOffset));
                    setFieldPresent(t3, i3);
                }
                break;
            case 14:
                if (isFieldPresent(t8, i3)) {
                    UnsafeUtil.putLong(t3, jOffset, UnsafeUtil.getLong(t8, jOffset));
                    setFieldPresent(t3, i3);
                }
                break;
            case 15:
                if (isFieldPresent(t8, i3)) {
                    UnsafeUtil.putInt(t3, jOffset, UnsafeUtil.getInt(t8, jOffset));
                    setFieldPresent(t3, i3);
                }
                break;
            case 16:
                if (isFieldPresent(t8, i3)) {
                    UnsafeUtil.putLong(t3, jOffset, UnsafeUtil.getLong(t8, jOffset));
                    setFieldPresent(t3, i3);
                }
                break;
            case 17:
                mergeMessage(t3, t8, i3);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.listFieldSchema.mergeListsAt(t3, t8, jOffset);
                break;
            case 50:
                SchemaUtil.mergeMap(this.mapFieldSchema, t3, t8, jOffset);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (isOneofPresent(t8, iNumberAt, i3)) {
                    UnsafeUtil.putObject(t3, jOffset, UnsafeUtil.getObject(t8, jOffset));
                    setOneofPresent(t3, iNumberAt, i3);
                }
                break;
            case 60:
                mergeOneofMessage(t3, t8, i3);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (isOneofPresent(t8, iNumberAt, i3)) {
                    UnsafeUtil.putObject(t3, jOffset, UnsafeUtil.getObject(t8, jOffset));
                    setOneofPresent(t3, iNumberAt, i3);
                }
                break;
            case 68:
                mergeOneofMessage(t3, t8, i3);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object mutableMessageFieldForMerge(T t3, int i3) {
        Schema messageFieldSchema = getMessageFieldSchema(i3);
        long jOffset = offset(typeAndOffsetAt(i3));
        if (!isFieldPresent(t3, i3)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(t3, jOffset);
        if (isMutable(object)) {
            return object;
        }
        Object objNewInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object mutableOneofMessageFieldForMerge(T t3, int i3, int i10) {
        Schema messageFieldSchema = getMessageFieldSchema(i10);
        if (!isOneofPresent(t3, i3, i10)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(t3, offset(typeAndOffsetAt(i10)));
        if (isMutable(object)) {
            return object;
        }
        Object objNewInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    public static <T> MessageSchema<T> newSchema(Class<T> cls, MessageInfo messageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        return messageInfo instanceof RawMessageInfo ? newSchemaForRawMessageInfo((RawMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema) : newSchemaForMessageInfo((StructuralMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    public static <T> MessageSchema<T> newSchemaForMessageInfo(StructuralMessageInfo structuralMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        int fieldNumber;
        int fieldNumber2;
        int[] iArr;
        FieldInfo[] fields = structuralMessageInfo.getFields();
        if (fields.length == 0) {
            fieldNumber = 0;
            fieldNumber2 = 0;
        } else {
            fieldNumber = fields[0].getFieldNumber();
            fieldNumber2 = fields[fields.length - 1].getFieldNumber();
        }
        int length = fields.length;
        int[] iArr2 = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i3 = 0;
        int i10 = 0;
        for (FieldInfo fieldInfo : fields) {
            if (fieldInfo.getType() == FieldType.MAP) {
                i3++;
            } else if (fieldInfo.getType().id() >= 18 && fieldInfo.getType().id() <= 49) {
                i10++;
            }
        }
        int[] iArr3 = i3 > 0 ? new int[i3] : null;
        int[] iArr4 = i10 > 0 ? new int[i10] : null;
        int[] checkInitialized = structuralMessageInfo.getCheckInitialized();
        if (checkInitialized == null) {
            checkInitialized = EMPTY_INT_ARRAY;
        }
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i11 < fields.length) {
            FieldInfo fieldInfo2 = fields[i11];
            int fieldNumber3 = fieldInfo2.getFieldNumber();
            storeFieldData(fieldInfo2, iArr2, i12, objArr);
            if (i13 < checkInitialized.length && checkInitialized[i13] == fieldNumber3) {
                checkInitialized[i13] = i12;
                i13++;
            }
            if (fieldInfo2.getType() == FieldType.MAP) {
                iArr3[i14] = i12;
                i14++;
            } else {
                if (fieldInfo2.getType().id() >= 18 && fieldInfo2.getType().id() <= 49) {
                    iArr4[i15] = (int) UnsafeUtil.objectFieldOffset(fieldInfo2.getField());
                    i15++;
                }
                i11++;
                i12 += 3;
            }
            i11++;
            i12 += 3;
        }
        if (iArr3 == null) {
            iArr3 = EMPTY_INT_ARRAY;
        }
        if (iArr4 == null) {
            iArr4 = EMPTY_INT_ARRAY;
        }
        int length2 = checkInitialized.length + iArr3.length + iArr4.length;
        if (length2 > 0) {
            iArr = new int[length2];
            System.arraycopy(checkInitialized, 0, iArr, 0, checkInitialized.length);
            System.arraycopy(iArr3, 0, iArr, checkInitialized.length, iArr3.length);
            System.arraycopy(iArr4, 0, iArr, checkInitialized.length + iArr3.length, iArr4.length);
        } else {
            iArr = EMPTY_INT_ARRAY;
        }
        return new MessageSchema<>(iArr2, objArr, fieldNumber, fieldNumber2, structuralMessageInfo.getDefaultInstance(), true, iArr, checkInitialized.length, checkInitialized.length + iArr3.length, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x025a  */
    /* JADX WARN: Code duplicated, block: B:123:0x025e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0278  */
    /* JADX WARN: Code duplicated, block: B:127:0x027b  */
    /* JADX WARN: Code duplicated, block: B:164:0x0336  */
    /* JADX WARN: Code duplicated, block: B:180:0x0384  */
    /* JADX WARN: Code duplicated, block: B:183:0x038f  */
    public static <T> MessageSchema<T> newSchemaForRawMessageInfo(RawMessageInfo rawMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        int i3;
        int iCharAt;
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr;
        int i14;
        int i15;
        int i16;
        char cCharAt;
        int i17;
        char cCharAt2;
        int i18;
        char cCharAt3;
        int i19;
        char cCharAt4;
        int i20;
        char cCharAt5;
        int i21;
        char cCharAt6;
        int i22;
        char cCharAt7;
        int i23;
        char cCharAt8;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i29;
        int i30;
        java.lang.reflect.Field fieldReflectField;
        char cCharAt9;
        int i31;
        int i32;
        int i33;
        Object obj;
        java.lang.reflect.Field fieldReflectField2;
        int i34;
        Object obj2;
        java.lang.reflect.Field fieldReflectField3;
        int i35;
        char cCharAt10;
        int i36;
        char cCharAt11;
        int i37;
        char cCharAt12;
        int i38;
        char cCharAt13;
        String stringInfo = rawMessageInfo.getStringInfo();
        int length = stringInfo.length();
        char c = 55296;
        if (stringInfo.charAt(0) >= 55296) {
            int i39 = 1;
            while (true) {
                i3 = i39 + 1;
                if (stringInfo.charAt(i39) < 55296) {
                    break;
                }
                i39 = i3;
            }
        } else {
            i3 = 1;
        }
        int i40 = i3 + 1;
        int iCharAt2 = stringInfo.charAt(i3);
        if (iCharAt2 >= 55296) {
            int i41 = iCharAt2 & 8191;
            int i42 = 13;
            while (true) {
                i38 = i40 + 1;
                cCharAt13 = stringInfo.charAt(i40);
                if (cCharAt13 < 55296) {
                    break;
                }
                i41 |= (cCharAt13 & 8191) << i42;
                i42 += 13;
                i40 = i38;
            }
            iCharAt2 = i41 | (cCharAt13 << i42);
            i40 = i38;
        }
        if (iCharAt2 == 0) {
            i11 = 0;
            i13 = 0;
            iCharAt = 0;
            i10 = 0;
            i12 = 0;
            i15 = 0;
            iArr = EMPTY_INT_ARRAY;
            i14 = 0;
        } else {
            int i43 = i40 + 1;
            int iCharAt3 = stringInfo.charAt(i40);
            if (iCharAt3 >= 55296) {
                int i44 = iCharAt3 & 8191;
                int i45 = 13;
                while (true) {
                    i23 = i43 + 1;
                    cCharAt8 = stringInfo.charAt(i43);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt8 & 8191) << i45;
                    i45 += 13;
                    i43 = i23;
                }
                iCharAt3 = i44 | (cCharAt8 << i45);
                i43 = i23;
            }
            int i46 = i43 + 1;
            int iCharAt4 = stringInfo.charAt(i43);
            if (iCharAt4 >= 55296) {
                int i47 = iCharAt4 & 8191;
                int i48 = 13;
                while (true) {
                    i22 = i46 + 1;
                    cCharAt7 = stringInfo.charAt(i46);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt7 & 8191) << i48;
                    i48 += 13;
                    i46 = i22;
                }
                iCharAt4 = i47 | (cCharAt7 << i48);
                i46 = i22;
            }
            int i49 = i46 + 1;
            int iCharAt5 = stringInfo.charAt(i46);
            if (iCharAt5 >= 55296) {
                int i50 = iCharAt5 & 8191;
                int i51 = 13;
                while (true) {
                    i21 = i49 + 1;
                    cCharAt6 = stringInfo.charAt(i49);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt6 & 8191) << i51;
                    i51 += 13;
                    i49 = i21;
                }
                iCharAt5 = i50 | (cCharAt6 << i51);
                i49 = i21;
            }
            int i52 = i49 + 1;
            int iCharAt6 = stringInfo.charAt(i49);
            if (iCharAt6 >= 55296) {
                int i53 = iCharAt6 & 8191;
                int i54 = 13;
                while (true) {
                    i20 = i52 + 1;
                    cCharAt5 = stringInfo.charAt(i52);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt5 & 8191) << i54;
                    i54 += 13;
                    i52 = i20;
                }
                iCharAt6 = i53 | (cCharAt5 << i54);
                i52 = i20;
            }
            int i55 = i52 + 1;
            iCharAt = stringInfo.charAt(i52);
            if (iCharAt >= 55296) {
                int i56 = iCharAt & 8191;
                int i57 = 13;
                while (true) {
                    i19 = i55 + 1;
                    cCharAt4 = stringInfo.charAt(i55);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt4 & 8191) << i57;
                    i57 += 13;
                    i55 = i19;
                }
                iCharAt = i56 | (cCharAt4 << i57);
                i55 = i19;
            }
            int i58 = i55 + 1;
            int iCharAt7 = stringInfo.charAt(i55);
            if (iCharAt7 >= 55296) {
                int i59 = iCharAt7 & 8191;
                int i60 = 13;
                while (true) {
                    i18 = i58 + 1;
                    cCharAt3 = stringInfo.charAt(i58);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt3 & 8191) << i60;
                    i60 += 13;
                    i58 = i18;
                }
                iCharAt7 = i59 | (cCharAt3 << i60);
                i58 = i18;
            }
            int i61 = i58 + 1;
            int iCharAt8 = stringInfo.charAt(i58);
            if (iCharAt8 >= 55296) {
                int i62 = iCharAt8 & 8191;
                int i63 = 13;
                while (true) {
                    i17 = i61 + 1;
                    cCharAt2 = stringInfo.charAt(i61);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i62 |= (cCharAt2 & 8191) << i63;
                    i63 += 13;
                    i61 = i17;
                }
                iCharAt8 = i62 | (cCharAt2 << i63);
                i61 = i17;
            }
            int i64 = i61 + 1;
            int iCharAt9 = stringInfo.charAt(i61);
            if (iCharAt9 >= 55296) {
                int i65 = iCharAt9 & 8191;
                int i66 = 13;
                while (true) {
                    i16 = i64 + 1;
                    cCharAt = stringInfo.charAt(i64);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i65 |= (cCharAt & 8191) << i66;
                    i66 += 13;
                    i64 = i16;
                }
                iCharAt9 = i65 | (cCharAt << i66);
                i64 = i16;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i67 = (iCharAt3 * 2) + iCharAt4;
            int i68 = iCharAt7;
            i10 = iCharAt5;
            i11 = i68;
            i12 = iCharAt6;
            i13 = i67;
            iArr = iArr2;
            i14 = iCharAt3;
            i15 = iCharAt9;
            i40 = i64;
        }
        Unsafe unsafe = UNSAFE;
        Object[] objects = rawMessageInfo.getObjects();
        Class<?> cls = rawMessageInfo.getDefaultInstance().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i69 = i15 + i11;
        int i70 = i69;
        int i71 = i15;
        int i72 = 0;
        int i73 = 0;
        while (i40 < length) {
            int i74 = i40 + 1;
            int iCharAt10 = stringInfo.charAt(i40);
            if (iCharAt10 >= c) {
                int i75 = iCharAt10 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i37 = i76 + 1;
                    cCharAt12 = stringInfo.charAt(i76);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i75 |= (cCharAt12 & 8191) << i77;
                    i77 += 13;
                    i76 = i37;
                }
                iCharAt10 = i75 | (cCharAt12 << i77);
                i24 = i37;
            } else {
                i24 = i74;
            }
            int i78 = i24 + 1;
            int iCharAt11 = stringInfo.charAt(i24);
            if (iCharAt11 >= c) {
                int i79 = iCharAt11 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i36 = i80 + 1;
                    cCharAt11 = stringInfo.charAt(i80);
                    i25 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i79 |= (cCharAt11 & 8191) << i81;
                    i81 += 13;
                    i80 = i36;
                    length = i25;
                }
                iCharAt11 = i79 | (cCharAt11 << i81);
                i26 = i36;
            } else {
                i25 = length;
                i26 = i78;
            }
            int i82 = iCharAt11 & 255;
            int i83 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i72] = i73;
                i72++;
            }
            int[] iArr4 = iArr3;
            if (i82 >= 51) {
                int i84 = i26 + 1;
                int iCharAt12 = stringInfo.charAt(i26);
                char c10 = 55296;
                if (iCharAt12 >= 55296) {
                    int i85 = iCharAt12 & 8191;
                    int i86 = 13;
                    while (true) {
                        i35 = i84 + 1;
                        cCharAt10 = stringInfo.charAt(i84);
                        if (cCharAt10 < c10) {
                            break;
                        }
                        i85 |= (cCharAt10 & 8191) << i86;
                        i86 += 13;
                        i84 = i35;
                        c10 = 55296;
                    }
                    iCharAt12 = i85 | (cCharAt10 << i86);
                    i84 = i35;
                }
                int i87 = i82 - 51;
                int i88 = iCharAt12;
                if (i87 == 9 || i87 == 17) {
                    i32 = i13 + 1;
                    objArr[((i73 / 3) * 2) + 1] = objects[i13];
                } else {
                    if (i87 == 12 && (rawMessageInfo.getSyntax().equals(ProtoSyntax.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i32 = i13 + 1;
                        objArr[((i73 / 3) * 2) + 1] = objects[i13];
                    }
                    i33 = i88 * 2;
                    obj = objects[i33];
                    if (obj instanceof java.lang.reflect.Field) {
                        fieldReflectField2 = (java.lang.reflect.Field) obj;
                    } else {
                        fieldReflectField2 = reflectField(cls, (String) obj);
                        objects[i33] = fieldReflectField2;
                    }
                    int i89 = i84;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldReflectField2);
                    i34 = i33 + 1;
                    obj2 = objects[i34];
                    if (obj2 instanceof java.lang.reflect.Field) {
                        fieldReflectField3 = (java.lang.reflect.Field) obj2;
                    } else {
                        fieldReflectField3 = reflectField(cls, (String) obj2);
                        objects[i34] = fieldReflectField3;
                    }
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i29 = i89;
                    i27 = i14;
                    i28 = i13;
                    stringInfo = stringInfo;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField3);
                    i30 = 0;
                }
                i13 = i32;
                i33 = i88 * 2;
                obj = objects[i33];
                if (obj instanceof java.lang.reflect.Field) {
                    fieldReflectField2 = (java.lang.reflect.Field) obj;
                } else {
                    fieldReflectField2 = reflectField(cls, (String) obj);
                    objects[i33] = fieldReflectField2;
                }
                int i810 = i84;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldReflectField2);
                i34 = i33 + 1;
                obj2 = objects[i34];
                if (obj2 instanceof java.lang.reflect.Field) {
                    fieldReflectField3 = (java.lang.reflect.Field) obj2;
                } else {
                    fieldReflectField3 = reflectField(cls, (String) obj2);
                    objects[i34] = fieldReflectField3;
                }
                iObjectFieldOffset = iObjectFieldOffset4;
                i29 = i810;
                i27 = i14;
                i28 = i13;
                stringInfo = stringInfo;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField3);
                i30 = 0;
            } else {
                int i90 = i13 + 1;
                java.lang.reflect.Field fieldReflectField4 = reflectField(cls, (String) objects[i13]);
                if (i82 == 9 || i82 == 17) {
                    i27 = i14;
                    objArr[((i73 / 3) * 2) + 1] = fieldReflectField4.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        i27 = i14;
                        i31 = i13 + 2;
                        objArr[((i73 / 3) * 2) + 1] = objects[i90];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        i27 = i14;
                        if (rawMessageInfo.getSyntax() == ProtoSyntax.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i31 = i13 + 2;
                            objArr[((i73 / 3) * 2) + 1] = objects[i90];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
                        if ((iCharAt11 & 4096) != 0 || i82 > 17) {
                            iObjectFieldOffset2 = ErrorCode.ERR_UNKNOWN;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            int i91 = i26 + 1;
                            int iCharAt13 = stringInfo.charAt(i26);
                            if (iCharAt13 >= 55296) {
                                int i92 = iCharAt13 & 8191;
                                int i93 = 13;
                                while (true) {
                                    i29 = i91 + 1;
                                    cCharAt9 = stringInfo.charAt(i91);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i92 |= (cCharAt9 & 8191) << i93;
                                    i93 += 13;
                                    i91 = i29;
                                }
                                iCharAt13 = i92 | (cCharAt9 << i93);
                            } else {
                                i29 = i91;
                            }
                            int i94 = (iCharAt13 / 32) + (i27 * 2);
                            Object obj3 = objects[i94];
                            if (obj3 instanceof java.lang.reflect.Field) {
                                fieldReflectField = (java.lang.reflect.Field) obj3;
                            } else {
                                fieldReflectField = reflectField(cls, (String) obj3);
                                objects[i94] = fieldReflectField;
                            }
                            int i95 = iCharAt13;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField);
                            i30 = i95 % 32;
                        }
                        if (i82 >= 18 && i82 <= 49) {
                            iArr[i70] = iObjectFieldOffset;
                            i70++;
                        }
                    } else {
                        if (i82 == 50) {
                            int i96 = i71 + 1;
                            iArr[i71] = i73;
                            int i97 = (i73 / 3) * 2;
                            int i98 = i13 + 2;
                            objArr[i97] = objects[i90];
                            if ((iCharAt11 & 2048) != 0) {
                                objArr[i97 + 1] = objects[i98];
                                i27 = i14;
                                i71 = i96;
                                i28 = i13 + 3;
                            } else {
                                i27 = i14;
                                i28 = i98;
                                i71 = i96;
                            }
                        } else {
                            i27 = i14;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = ErrorCode.ERR_UNKNOWN;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            iObjectFieldOffset2 = ErrorCode.ERR_UNKNOWN;
                            i29 = i26;
                            i30 = 0;
                        }
                        if (i82 >= 18) {
                            iArr[i70] = iObjectFieldOffset;
                            i70++;
                        }
                    }
                    i28 = i31;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = ErrorCode.ERR_UNKNOWN;
                        i29 = i26;
                        i30 = 0;
                    } else {
                        iObjectFieldOffset2 = ErrorCode.ERR_UNKNOWN;
                        i29 = i26;
                        i30 = 0;
                    }
                    if (i82 >= 18) {
                        iArr[i70] = iObjectFieldOffset;
                        i70++;
                    }
                }
                i28 = i90;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = ErrorCode.ERR_UNKNOWN;
                    i29 = i26;
                    i30 = 0;
                } else {
                    iObjectFieldOffset2 = ErrorCode.ERR_UNKNOWN;
                    i29 = i26;
                    i30 = 0;
                }
                if (i82 >= 18) {
                    iArr[i70] = iObjectFieldOffset;
                    i70++;
                }
            }
            int i99 = i73 + 1;
            iArr4[i73] = i83;
            int i100 = i73 + 2;
            int i101 = iObjectFieldOffset2;
            iArr4[i99] = ((iCharAt11 & 512) != 0 ? ENFORCE_UTF8_MASK : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i82 << 20) | iObjectFieldOffset;
            i73 += 3;
            iArr4[i100] = (i30 << 20) | i101;
            stringInfo = stringInfo;
            length = i25;
            i40 = i29;
            iArr3 = iArr4;
            c = 55296;
            i13 = i28;
            i14 = i27;
        }
        return new MessageSchema<>(iArr3, objArr, i10, i12, rawMessageInfo.getDefaultInstance(), false, iArr, i15, i69, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    private int numberAt(int i3) {
        return this.buffer[i3];
    }

    private static long offset(int i3) {
        return i3 & ErrorCode.ERR_UNKNOWN;
    }

    private static <T> boolean oneofBooleanAt(T t3, long j) {
        return ((Boolean) UnsafeUtil.getObject(t3, j)).booleanValue();
    }

    private static <T> double oneofDoubleAt(T t3, long j) {
        return ((Double) UnsafeUtil.getObject(t3, j)).doubleValue();
    }

    private static <T> float oneofFloatAt(T t3, long j) {
        return ((Float) UnsafeUtil.getObject(t3, j)).floatValue();
    }

    private static <T> int oneofIntAt(T t3, long j) {
        return ((Integer) UnsafeUtil.getObject(t3, j)).intValue();
    }

    private static <T> long oneofLongAt(T t3, long j) {
        return ((Long) UnsafeUtil.getObject(t3, j)).longValue();
    }

    private <K, V> int parseMapField(T t3, byte[] bArr, int i3, int i10, int i11, long j, ArrayDecoders.Registers registers) throws IOException {
        Unsafe unsafe = UNSAFE;
        Object mapFieldDefaultEntry = getMapFieldDefaultEntry(i11);
        Object object = unsafe.getObject(t3, j);
        if (this.mapFieldSchema.isImmutable(object)) {
            Object objNewMapField = this.mapFieldSchema.newMapField(mapFieldDefaultEntry);
            this.mapFieldSchema.mergeFrom(objNewMapField, object);
            unsafe.putObject(t3, j, objNewMapField);
            object = objNewMapField;
        }
        return decodeMapEntry(bArr, i3, i10, this.mapFieldSchema.forMapMetadata(mapFieldDefaultEntry), this.mapFieldSchema.forMutableMapData(object), registers);
    }

    private int parseOneofField(T t3, byte[] bArr, int i3, int i10, int i11, int i12, int i13, int i14, int i15, long j, int i16, ArrayDecoders.Registers registers) throws IOException {
        Unsafe unsafe = UNSAFE;
        long j2 = this.buffer[i16 + 2] & ErrorCode.ERR_UNKNOWN;
        switch (i15) {
            case 51:
                if (i13 != 1) {
                    return i3;
                }
                unsafe.putObject(t3, j, Double.valueOf(ArrayDecoders.decodeDouble(bArr, i3)));
                int i17 = i3 + 8;
                unsafe.putInt(t3, j2, i12);
                return i17;
            case 52:
                if (i13 != 5) {
                    return i3;
                }
                unsafe.putObject(t3, j, Float.valueOf(ArrayDecoders.decodeFloat(bArr, i3)));
                int i18 = i3 + 4;
                unsafe.putInt(t3, j2, i12);
                return i18;
            case 53:
            case 54:
                if (i13 != 0) {
                    return i3;
                }
                int iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr, i3, registers);
                unsafe.putObject(t3, j, Long.valueOf(registers.long1));
                unsafe.putInt(t3, j2, i12);
                return iDecodeVarint64;
            case 55:
            case 62:
                if (i13 != 0) {
                    return i3;
                }
                int iDecodeVarint32 = ArrayDecoders.decodeVarint32(bArr, i3, registers);
                unsafe.putObject(t3, j, Integer.valueOf(registers.int1));
                unsafe.putInt(t3, j2, i12);
                return iDecodeVarint32;
            case 56:
            case 65:
                if (i13 != 1) {
                    return i3;
                }
                unsafe.putObject(t3, j, Long.valueOf(ArrayDecoders.decodeFixed64(bArr, i3)));
                int i19 = i3 + 8;
                unsafe.putInt(t3, j2, i12);
                return i19;
            case 57:
            case 64:
                if (i13 != 5) {
                    return i3;
                }
                unsafe.putObject(t3, j, Integer.valueOf(ArrayDecoders.decodeFixed32(bArr, i3)));
                int i20 = i3 + 4;
                unsafe.putInt(t3, j2, i12);
                return i20;
            case 58:
                if (i13 != 0) {
                    return i3;
                }
                int iDecodeVarint65 = ArrayDecoders.decodeVarint64(bArr, i3, registers);
                unsafe.putObject(t3, j, Boolean.valueOf(registers.long1 != 0));
                unsafe.putInt(t3, j2, i12);
                return iDecodeVarint65;
            case 59:
                if (i13 != 2) {
                    return i3;
                }
                int iDecodeVarint33 = ArrayDecoders.decodeVarint32(bArr, i3, registers);
                int i21 = registers.int1;
                if (i21 == 0) {
                    unsafe.putObject(t3, j, "");
                } else {
                    if ((i14 & ENFORCE_UTF8_MASK) != 0 && !Utf8.isValidUtf8(bArr, iDecodeVarint33, iDecodeVarint33 + i21)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    unsafe.putObject(t3, j, new String(bArr, iDecodeVarint33, i21, Internal.UTF_8));
                    iDecodeVarint33 += i21;
                }
                unsafe.putInt(t3, j2, i12);
                return iDecodeVarint33;
            case 60:
                if (i13 != 2) {
                    return i3;
                }
                Object objMutableOneofMessageFieldForMerge = mutableOneofMessageFieldForMerge(t3, i12, i16);
                int iMergeMessageField = ArrayDecoders.mergeMessageField(objMutableOneofMessageFieldForMerge, getMessageFieldSchema(i16), bArr, i3, i10, registers);
                storeOneofMessageField(t3, i12, i16, objMutableOneofMessageFieldForMerge);
                return iMergeMessageField;
            case 61:
                if (i13 != 2) {
                    return i3;
                }
                int iDecodeBytes = ArrayDecoders.decodeBytes(bArr, i3, registers);
                unsafe.putObject(t3, j, registers.object1);
                unsafe.putInt(t3, j2, i12);
                return iDecodeBytes;
            case 63:
                if (i13 != 0) {
                    return i3;
                }
                int iDecodeVarint34 = ArrayDecoders.decodeVarint32(bArr, i3, registers);
                int i22 = registers.int1;
                Internal.EnumVerifier enumFieldVerifier = getEnumFieldVerifier(i16);
                if (enumFieldVerifier != null && !enumFieldVerifier.isInRange(i22)) {
                    getMutableUnknownFields(t3).storeField(i11, Long.valueOf(i22));
                    return iDecodeVarint34;
                }
                unsafe.putObject(t3, j, Integer.valueOf(i22));
                unsafe.putInt(t3, j2, i12);
                return iDecodeVarint34;
            case 66:
                if (i13 != 0) {
                    return i3;
                }
                int iDecodeVarint35 = ArrayDecoders.decodeVarint32(bArr, i3, registers);
                unsafe.putObject(t3, j, Integer.valueOf(CodedInputStream.decodeZigZag32(registers.int1)));
                unsafe.putInt(t3, j2, i12);
                return iDecodeVarint35;
            case 67:
                if (i13 != 0) {
                    return i3;
                }
                int iDecodeVarint66 = ArrayDecoders.decodeVarint64(bArr, i3, registers);
                unsafe.putObject(t3, j, Long.valueOf(CodedInputStream.decodeZigZag64(registers.long1)));
                unsafe.putInt(t3, j2, i12);
                return iDecodeVarint66;
            case 68:
                if (i13 == 3) {
                    Object objMutableOneofMessageFieldForMerge2 = mutableOneofMessageFieldForMerge(t3, i12, i16);
                    int iMergeGroupField = ArrayDecoders.mergeGroupField(objMutableOneofMessageFieldForMerge2, getMessageFieldSchema(i16), bArr, i3, i10, (i11 & (-8)) | 4, registers);
                    storeOneofMessageField(t3, i12, i16, objMutableOneofMessageFieldForMerge2);
                    return iMergeGroupField;
                }
                break;
        }
        return i3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int parseRepeatedField(T t3, byte[] bArr, int i3, int i10, int i11, int i12, int i13, int i14, long j, int i15, long j2, ArrayDecoders.Registers registers) throws IOException {
        int iDecodeVarint32List;
        Unsafe unsafe = UNSAFE;
        Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe.getObject(t3, j2);
        if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
            protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(protobufListMutableCopyWithCapacity2.size() * 2);
            unsafe.putObject(t3, j2, protobufListMutableCopyWithCapacity2);
        }
        Internal.ProtobufList protobufList = protobufListMutableCopyWithCapacity2;
        switch (i15) {
            case 18:
            case 35:
                if (i13 == 2) {
                    return ArrayDecoders.decodePackedDoubleList(bArr, i3, protobufList, registers);
                }
                if (i13 == 1) {
                    return ArrayDecoders.decodeDoubleList(i11, bArr, i3, i10, protobufList, registers);
                }
                return i3;
            case 19:
            case 36:
                if (i13 == 2) {
                    return ArrayDecoders.decodePackedFloatList(bArr, i3, protobufList, registers);
                }
                if (i13 == 5) {
                    return ArrayDecoders.decodeFloatList(i11, bArr, i3, i10, protobufList, registers);
                }
                return i3;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i13 == 2) {
                    return ArrayDecoders.decodePackedVarint64List(bArr, i3, protobufList, registers);
                }
                if (i13 == 0) {
                    return ArrayDecoders.decodeVarint64List(i11, bArr, i3, i10, protobufList, registers);
                }
                return i3;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i13 == 2) {
                    return ArrayDecoders.decodePackedVarint32List(bArr, i3, protobufList, registers);
                }
                if (i13 == 0) {
                    return ArrayDecoders.decodeVarint32List(i11, bArr, i3, i10, protobufList, registers);
                }
                return i3;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i13 == 2) {
                    return ArrayDecoders.decodePackedFixed64List(bArr, i3, protobufList, registers);
                }
                if (i13 == 1) {
                    return ArrayDecoders.decodeFixed64List(i11, bArr, i3, i10, protobufList, registers);
                }
                return i3;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i13 == 2) {
                    return ArrayDecoders.decodePackedFixed32List(bArr, i3, protobufList, registers);
                }
                if (i13 == 5) {
                    return ArrayDecoders.decodeFixed32List(i11, bArr, i3, i10, protobufList, registers);
                }
                return i3;
            case 25:
            case 42:
                if (i13 == 2) {
                    return ArrayDecoders.decodePackedBoolList(bArr, i3, protobufList, registers);
                }
                if (i13 == 0) {
                    return ArrayDecoders.decodeBoolList(i11, bArr, i3, i10, protobufList, registers);
                }
                return i3;
            case 26:
                if (i13 == 2) {
                    return (j & 536870912) == 0 ? ArrayDecoders.decodeStringList(i11, bArr, i3, i10, protobufList, registers) : ArrayDecoders.decodeStringListRequireUtf8(i11, bArr, i3, i10, protobufList, registers);
                }
                return i3;
            case 27:
                if (i13 == 2) {
                    return ArrayDecoders.decodeMessageList(getMessageFieldSchema(i14), i11, bArr, i3, i10, protobufList, registers);
                }
                return i3;
            case 28:
                if (i13 == 2) {
                    return ArrayDecoders.decodeBytesList(i11, bArr, i3, i10, protobufList, registers);
                }
                return i3;
            case 30:
            case 44:
                if (i13 != 2) {
                    if (i13 == 0) {
                        iDecodeVarint32List = ArrayDecoders.decodeVarint32List(i11, bArr, i3, i10, protobufList, registers);
                    }
                    return i3;
                }
                iDecodeVarint32List = ArrayDecoders.decodePackedVarint32List(bArr, i3, protobufList, registers);
                SchemaUtil.filterUnknownEnumList((Object) t3, i12, (List<Integer>) protobufList, getEnumFieldVerifier(i14), (Object) null, (UnknownFieldSchema<UT, Object>) this.unknownFieldSchema);
                return iDecodeVarint32List;
            case 33:
            case 47:
                if (i13 == 2) {
                    return ArrayDecoders.decodePackedSInt32List(bArr, i3, protobufList, registers);
                }
                if (i13 == 0) {
                    return ArrayDecoders.decodeSInt32List(i11, bArr, i3, i10, protobufList, registers);
                }
                return i3;
            case 34:
            case 48:
                if (i13 == 2) {
                    return ArrayDecoders.decodePackedSInt64List(bArr, i3, protobufList, registers);
                }
                if (i13 == 0) {
                    return ArrayDecoders.decodeSInt64List(i11, bArr, i3, i10, protobufList, registers);
                }
                return i3;
            case 49:
                if (i13 == 3) {
                    return ArrayDecoders.decodeGroupList(getMessageFieldSchema(i14), i11, bArr, i3, i10, protobufList, registers);
                }
                return i3;
            default:
                return i3;
        }
    }

    private int positionForFieldNumber(int i3) {
        if (i3 < this.minFieldNumber || i3 > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i3, 0);
    }

    private int presenceMaskAndOffsetAt(int i3) {
        return this.buffer[i3 + 2];
    }

    private <E> void readGroupList(Object obj, long j, Reader reader, Schema<E> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        reader.readGroupList(this.listFieldSchema.mutableListAt(obj, j), schema, extensionRegistryLite);
    }

    private <E> void readMessageList(Object obj, int i3, Reader reader, Schema<E> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        reader.readMessageList(this.listFieldSchema.mutableListAt(obj, offset(i3)), schema, extensionRegistryLite);
    }

    private void readString(Object obj, int i3, Reader reader) throws IOException {
        if (isEnforceUtf8(i3)) {
            UnsafeUtil.putObject(obj, offset(i3), reader.readStringRequireUtf8());
        } else if (this.lite) {
            UnsafeUtil.putObject(obj, offset(i3), reader.readString());
        } else {
            UnsafeUtil.putObject(obj, offset(i3), reader.readBytes());
        }
    }

    private void readStringList(Object obj, int i3, Reader reader) throws IOException {
        if (isEnforceUtf8(i3)) {
            reader.readStringListRequireUtf8(this.listFieldSchema.mutableListAt(obj, offset(i3)));
        } else {
            reader.readStringList(this.listFieldSchema.mutableListAt(obj, offset(i3)));
        }
    }

    private static java.lang.reflect.Field reflectField(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            java.lang.reflect.Field[] declaredFields = cls.getDeclaredFields();
            for (java.lang.reflect.Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbS = c.s("Field ", str, " for ");
            sbS.append(cls.getName());
            sbS.append(" not found. Known fields are ");
            sbS.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbS.toString());
        }
    }

    private void setFieldPresent(T t3, int i3) {
        int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i3);
        long j = 1048575 & iPresenceMaskAndOffsetAt;
        if (j == 1048575) {
            return;
        }
        UnsafeUtil.putInt(t3, j, (1 << (iPresenceMaskAndOffsetAt >>> 20)) | UnsafeUtil.getInt(t3, j));
    }

    private void setOneofPresent(T t3, int i3, int i10) {
        UnsafeUtil.putInt(t3, presenceMaskAndOffsetAt(i10) & ErrorCode.ERR_UNKNOWN, i3);
    }

    private int slowPositionForFieldNumber(int i3, int i10) {
        int length = (this.buffer.length / 3) - 1;
        while (i10 <= length) {
            int i11 = (length + i10) >>> 1;
            int i12 = i11 * 3;
            int iNumberAt = numberAt(i12);
            if (i3 == iNumberAt) {
                return i12;
            }
            if (i3 < iNumberAt) {
                length = i11 - 1;
            } else {
                i10 = i11 + 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0084  */
    /* JADX WARN: Code duplicated, block: B:28:0x009e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:32:0x00af  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    private static void storeFieldData(FieldInfo fieldInfo, int[] iArr, int i3, Object[] objArr) {
        int iObjectFieldOffset;
        int iId;
        long jObjectFieldOffset;
        int iObjectFieldOffset2;
        int iNumberOfTrailingZeros;
        int i10;
        Class<?> messageFieldClass;
        int i11;
        OneofInfo oneof = fieldInfo.getOneof();
        if (oneof == null) {
            FieldType type = fieldInfo.getType();
            iObjectFieldOffset = (int) UnsafeUtil.objectFieldOffset(fieldInfo.getField());
            iId = type.id();
            if (!type.isList() && !type.isMap()) {
                java.lang.reflect.Field presenceField = fieldInfo.getPresenceField();
                iObjectFieldOffset2 = presenceField == null ? ErrorCode.ERR_UNKNOWN : (int) UnsafeUtil.objectFieldOffset(presenceField);
                iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(fieldInfo.getPresenceMask());
            } else if (fieldInfo.getCachedSizeField() == null) {
                iObjectFieldOffset2 = 0;
                iNumberOfTrailingZeros = 0;
            } else {
                jObjectFieldOffset = UnsafeUtil.objectFieldOffset(fieldInfo.getCachedSizeField());
            }
            iArr[i3] = fieldInfo.getFieldNumber();
            int i12 = i3 + 1;
            if (fieldInfo.isEnforceUtf8()) {
                i10 = ENFORCE_UTF8_MASK;
            } else {
                i10 = 0;
            }
            iArr[i12] = (fieldInfo.isRequired() ? 268435456 : 0) | i10 | (iId << 20) | iObjectFieldOffset;
            iArr[i3 + 2] = iObjectFieldOffset2 | (iNumberOfTrailingZeros << 20);
            messageFieldClass = fieldInfo.getMessageFieldClass();
            if (fieldInfo.getMapDefaultEntry() != null) {
                if (messageFieldClass != null) {
                    objArr[((i3 / 3) * 2) + 1] = messageFieldClass;
                    return;
                } else {
                    if (fieldInfo.getEnumVerifier() != null) {
                        objArr[((i3 / 3) * 2) + 1] = fieldInfo.getEnumVerifier();
                        return;
                    }
                    return;
                }
            }
            i11 = (i3 / 3) * 2;
            objArr[i11] = fieldInfo.getMapDefaultEntry();
            if (messageFieldClass != null) {
                objArr[i11 + 1] = messageFieldClass;
            } else if (fieldInfo.getEnumVerifier() != null) {
                objArr[i11 + 1] = fieldInfo.getEnumVerifier();
            }
        }
        iId = fieldInfo.getType().id() + 51;
        iObjectFieldOffset = (int) UnsafeUtil.objectFieldOffset(oneof.getValueField());
        jObjectFieldOffset = UnsafeUtil.objectFieldOffset(oneof.getCaseField());
        iObjectFieldOffset2 = (int) jObjectFieldOffset;
        iNumberOfTrailingZeros = 0;
        iArr[i3] = fieldInfo.getFieldNumber();
        int i13 = i3 + 1;
        if (fieldInfo.isEnforceUtf8()) {
            i10 = ENFORCE_UTF8_MASK;
        } else {
            i10 = 0;
        }
        iArr[i13] = (fieldInfo.isRequired() ? 268435456 : 0) | i10 | (iId << 20) | iObjectFieldOffset;
        iArr[i3 + 2] = iObjectFieldOffset2 | (iNumberOfTrailingZeros << 20);
        messageFieldClass = fieldInfo.getMessageFieldClass();
        if (fieldInfo.getMapDefaultEntry() != null) {
            if (messageFieldClass != null) {
                objArr[((i3 / 3) * 2) + 1] = messageFieldClass;
                return;
            } else {
                if (fieldInfo.getEnumVerifier() != null) {
                    objArr[((i3 / 3) * 2) + 1] = fieldInfo.getEnumVerifier();
                    return;
                }
                return;
            }
        }
        i11 = (i3 / 3) * 2;
        objArr[i11] = fieldInfo.getMapDefaultEntry();
        if (messageFieldClass != null) {
            objArr[i11 + 1] = messageFieldClass;
        } else if (fieldInfo.getEnumVerifier() != null) {
            objArr[i11 + 1] = fieldInfo.getEnumVerifier();
        }
    }

    private void storeMessageField(T t3, int i3, Object obj) {
        UNSAFE.putObject(t3, offset(typeAndOffsetAt(i3)), obj);
        setFieldPresent(t3, i3);
    }

    private void storeOneofMessageField(T t3, int i3, int i10, Object obj) {
        UNSAFE.putObject(t3, offset(typeAndOffsetAt(i10)), obj);
        setOneofPresent(t3, i3, i10);
    }

    private static int type(int i3) {
        return (i3 & FIELD_TYPE_MASK) >>> 20;
    }

    private int typeAndOffsetAt(int i3) {
        return this.buffer[i3 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    private void writeFieldsInAscendingOrder(T t3, Writer writer) throws IOException {
        Map.Entry<?, ?> entry;
        Iterator it;
        boolean z10;
        int i3;
        int i10;
        int i11;
        boolean z11;
        MessageSchema<T> messageSchema = this;
        if (messageSchema.hasExtensions) {
            FieldSet<T> extensions = messageSchema.extensionSchema.getExtensions(t3);
            if (extensions.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator it2 = extensions.iterator();
                entry = (Map.Entry) it2.next();
                it = it2;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = messageSchema.buffer.length;
        Unsafe unsafe = UNSAFE;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < length) {
            int iTypeAndOffsetAt = messageSchema.typeAndOffsetAt(i13);
            int iNumberAt = messageSchema.numberAt(i13);
            int iType = type(iTypeAndOffsetAt);
            if (iType <= 17) {
                int i15 = messageSchema.buffer[i13 + 2];
                z10 = true;
                int i16 = i15 & ErrorCode.ERR_UNKNOWN;
                if (i16 != i12) {
                    i14 = i16 == 1048575 ? 0 : unsafe.getInt(t3, i16);
                    i12 = i16;
                }
                i3 = i12;
                i10 = i14;
                i11 = 1 << (i15 >>> 20);
            } else {
                z10 = true;
                i3 = i12;
                i10 = i14;
                i11 = 0;
            }
            while (entry != null && messageSchema.extensionSchema.extensionNumber(entry) <= iNumberAt) {
                messageSchema.extensionSchema.serializeExtension(writer, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jOffset = offset(iTypeAndOffsetAt);
            switch (iType) {
                case 0:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        writer.writeDouble(iNumberAt, doubleAt(t3, jOffset));
                    }
                    break;
                case 1:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        writer.writeFloat(iNumberAt, floatAt(t3, jOffset));
                    }
                    messageSchema = this;
                    break;
                case 2:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        writer.writeInt64(iNumberAt, unsafe.getLong(t3, jOffset));
                    }
                    messageSchema = this;
                    break;
                case 3:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        writer.writeUInt64(iNumberAt, unsafe.getLong(t3, jOffset));
                    }
                    messageSchema = this;
                    break;
                case 4:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        writer.writeInt32(iNumberAt, unsafe.getInt(t3, jOffset));
                    }
                    messageSchema = this;
                    break;
                case 5:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        writer.writeFixed64(iNumberAt, unsafe.getLong(t3, jOffset));
                    }
                    messageSchema = this;
                    break;
                case 6:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        writer.writeFixed32(iNumberAt, unsafe.getInt(t3, jOffset));
                    }
                    messageSchema = this;
                    break;
                case 7:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        writer.writeBool(iNumberAt, booleanAt(t3, jOffset));
                    }
                    messageSchema = this;
                    break;
                case 8:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        messageSchema.writeString(iNumberAt, unsafe.getObject(t3, jOffset), writer);
                    }
                    break;
                case 9:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        writer.writeMessage(iNumberAt, unsafe.getObject(t3, jOffset), messageSchema.getMessageFieldSchema(i13));
                    }
                    break;
                case 10:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        writer.writeBytes(iNumberAt, (ByteString) unsafe.getObject(t3, jOffset));
                    }
                    messageSchema = this;
                    break;
                case 11:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        writer.writeUInt32(iNumberAt, unsafe.getInt(t3, jOffset));
                    }
                    messageSchema = this;
                    break;
                case 12:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        writer.writeEnum(iNumberAt, unsafe.getInt(t3, jOffset));
                    }
                    messageSchema = this;
                    break;
                case 13:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        writer.writeSFixed32(iNumberAt, unsafe.getInt(t3, jOffset));
                    }
                    messageSchema = this;
                    break;
                case 14:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        writer.writeSFixed64(iNumberAt, unsafe.getLong(t3, jOffset));
                    }
                    messageSchema = this;
                    break;
                case 15:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        writer.writeSInt32(iNumberAt, unsafe.getInt(t3, jOffset));
                    }
                    messageSchema = this;
                    break;
                case 16:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        writer.writeSInt64(iNumberAt, unsafe.getLong(t3, jOffset));
                    }
                    messageSchema = this;
                    break;
                case 17:
                    if (messageSchema.isFieldPresent(t3, i13, i3, i10, i11)) {
                        writer.writeGroup(iNumberAt, unsafe.getObject(t3, jOffset), messageSchema.getMessageFieldSchema(i13));
                    }
                    break;
                case 18:
                    SchemaUtil.writeDoubleList(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, false);
                    break;
                case 19:
                    SchemaUtil.writeFloatList(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, false);
                    break;
                case 20:
                    SchemaUtil.writeInt64List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, false);
                    break;
                case 21:
                    SchemaUtil.writeUInt64List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, false);
                    break;
                case 22:
                    SchemaUtil.writeInt32List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, false);
                    break;
                case 23:
                    SchemaUtil.writeFixed64List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, false);
                    break;
                case 24:
                    SchemaUtil.writeFixed32List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, false);
                    break;
                case 25:
                    SchemaUtil.writeBoolList(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, false);
                    break;
                case 26:
                    SchemaUtil.writeStringList(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer);
                    break;
                case 27:
                    SchemaUtil.writeMessageList(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, messageSchema.getMessageFieldSchema(i13));
                    break;
                case 28:
                    SchemaUtil.writeBytesList(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer);
                    break;
                case 29:
                    z11 = false;
                    SchemaUtil.writeUInt32List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, false);
                    break;
                case 30:
                    z11 = false;
                    SchemaUtil.writeEnumList(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, false);
                    break;
                case 31:
                    z11 = false;
                    SchemaUtil.writeSFixed32List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, false);
                    break;
                case 32:
                    z11 = false;
                    SchemaUtil.writeSFixed64List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, false);
                    break;
                case 33:
                    z11 = false;
                    SchemaUtil.writeSInt32List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, false);
                    break;
                case 34:
                    z11 = false;
                    SchemaUtil.writeSInt64List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, false);
                    break;
                case 35:
                    SchemaUtil.writeDoubleList(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, z10);
                    break;
                case 36:
                    SchemaUtil.writeFloatList(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, z10);
                    break;
                case 37:
                    SchemaUtil.writeInt64List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, z10);
                    break;
                case 38:
                    SchemaUtil.writeUInt64List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, z10);
                    break;
                case 39:
                    SchemaUtil.writeInt32List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, z10);
                    break;
                case 40:
                    SchemaUtil.writeFixed64List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, z10);
                    break;
                case 41:
                    SchemaUtil.writeFixed32List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, z10);
                    break;
                case 42:
                    SchemaUtil.writeBoolList(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, z10);
                    break;
                case 43:
                    SchemaUtil.writeUInt32List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, z10);
                    break;
                case 44:
                    SchemaUtil.writeEnumList(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, z10);
                    break;
                case 45:
                    SchemaUtil.writeSFixed32List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, z10);
                    break;
                case 46:
                    SchemaUtil.writeSFixed64List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, z10);
                    break;
                case 47:
                    SchemaUtil.writeSInt32List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, z10);
                    break;
                case 48:
                    SchemaUtil.writeSInt64List(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, z10);
                    break;
                case 49:
                    SchemaUtil.writeGroupList(messageSchema.numberAt(i13), (List) unsafe.getObject(t3, jOffset), writer, messageSchema.getMessageFieldSchema(i13));
                    break;
                case 50:
                    messageSchema.writeMapHelper(writer, iNumberAt, unsafe.getObject(t3, jOffset), i13);
                    break;
                case 51:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(t3, jOffset));
                    }
                    break;
                case 52:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(t3, jOffset));
                    }
                    break;
                case 53:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(t3, jOffset));
                    }
                    break;
                case 54:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(t3, jOffset));
                    }
                    break;
                case 55:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(t3, jOffset));
                    }
                    break;
                case 56:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(t3, jOffset));
                    }
                    break;
                case 57:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(t3, jOffset));
                    }
                    break;
                case 58:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(t3, jOffset));
                    }
                    break;
                case 59:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        messageSchema.writeString(iNumberAt, unsafe.getObject(t3, jOffset), writer);
                    }
                    break;
                case 60:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        writer.writeMessage(iNumberAt, unsafe.getObject(t3, jOffset), messageSchema.getMessageFieldSchema(i13));
                    }
                    break;
                case 61:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        writer.writeBytes(iNumberAt, (ByteString) unsafe.getObject(t3, jOffset));
                    }
                    break;
                case 62:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(t3, jOffset));
                    }
                    break;
                case 63:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(t3, jOffset));
                    }
                    break;
                case 64:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(t3, jOffset));
                    }
                    break;
                case 65:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(t3, jOffset));
                    }
                    break;
                case 66:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(t3, jOffset));
                    }
                    break;
                case 67:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(t3, jOffset));
                    }
                    break;
                case 68:
                    if (messageSchema.isOneofPresent(t3, iNumberAt, i13)) {
                        writer.writeGroup(iNumberAt, unsafe.getObject(t3, jOffset), messageSchema.getMessageFieldSchema(i13));
                    }
                    break;
                default:
                    break;
            }
            i13 += 3;
            i14 = i10;
            i12 = i3;
            entry = entry;
        }
        while (entry != null) {
            messageSchema.extensionSchema.serializeExtension(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        messageSchema.writeUnknownInMessageTo(messageSchema.unknownFieldSchema, t3, writer);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void writeFieldsInDescendingOrder(T t3, Writer writer) throws IOException {
        Iterator itDescendingIterator;
        Map.Entry<?, ?> entry;
        writeUnknownInMessageTo(this.unknownFieldSchema, t3, writer);
        if (this.hasExtensions) {
            FieldSet<T> extensions = this.extensionSchema.getExtensions(t3);
            if (extensions.isEmpty()) {
                itDescendingIterator = null;
                entry = null;
            } else {
                itDescendingIterator = extensions.descendingIterator();
                entry = (Map.Entry) itDescendingIterator.next();
            }
        } else {
            itDescendingIterator = null;
            entry = null;
        }
        for (int length = this.buffer.length - 3; length >= 0; length -= 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(length);
            int iNumberAt = numberAt(length);
            while (entry != null && this.extensionSchema.extensionNumber(entry) > iNumberAt) {
                this.extensionSchema.serializeExtension(writer, entry);
                entry = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
            }
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    if (isFieldPresent(t3, length)) {
                        writer.writeDouble(iNumberAt, doubleAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 1:
                    if (isFieldPresent(t3, length)) {
                        writer.writeFloat(iNumberAt, floatAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 2:
                    if (isFieldPresent(t3, length)) {
                        writer.writeInt64(iNumberAt, longAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 3:
                    if (isFieldPresent(t3, length)) {
                        writer.writeUInt64(iNumberAt, longAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 4:
                    if (isFieldPresent(t3, length)) {
                        writer.writeInt32(iNumberAt, intAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 5:
                    if (isFieldPresent(t3, length)) {
                        writer.writeFixed64(iNumberAt, longAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 6:
                    if (isFieldPresent(t3, length)) {
                        writer.writeFixed32(iNumberAt, intAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 7:
                    if (isFieldPresent(t3, length)) {
                        writer.writeBool(iNumberAt, booleanAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 8:
                    if (isFieldPresent(t3, length)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 9:
                    if (isFieldPresent(t3, length)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 10:
                    if (isFieldPresent(t3, length)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 11:
                    if (isFieldPresent(t3, length)) {
                        writer.writeUInt32(iNumberAt, intAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 12:
                    if (isFieldPresent(t3, length)) {
                        writer.writeEnum(iNumberAt, intAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 13:
                    if (isFieldPresent(t3, length)) {
                        writer.writeSFixed32(iNumberAt, intAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 14:
                    if (isFieldPresent(t3, length)) {
                        writer.writeSFixed64(iNumberAt, longAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 15:
                    if (isFieldPresent(t3, length)) {
                        writer.writeSInt32(iNumberAt, intAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 16:
                    if (isFieldPresent(t3, length)) {
                        writer.writeSInt64(iNumberAt, longAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 17:
                    if (isFieldPresent(t3, length)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 18:
                    SchemaUtil.writeDoubleList(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 19:
                    SchemaUtil.writeFloatList(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 20:
                    SchemaUtil.writeInt64List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 21:
                    SchemaUtil.writeUInt64List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 22:
                    SchemaUtil.writeInt32List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 23:
                    SchemaUtil.writeFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 24:
                    SchemaUtil.writeFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 25:
                    SchemaUtil.writeBoolList(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 26:
                    SchemaUtil.writeStringList(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 27:
                    SchemaUtil.writeMessageList(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(length));
                    break;
                case 28:
                    SchemaUtil.writeBytesList(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 29:
                    SchemaUtil.writeUInt32List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 30:
                    SchemaUtil.writeEnumList(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 31:
                    SchemaUtil.writeSFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 32:
                    SchemaUtil.writeSFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 33:
                    SchemaUtil.writeSInt32List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 34:
                    SchemaUtil.writeSInt64List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 35:
                    SchemaUtil.writeDoubleList(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 36:
                    SchemaUtil.writeFloatList(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 37:
                    SchemaUtil.writeInt64List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 38:
                    SchemaUtil.writeUInt64List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 39:
                    SchemaUtil.writeInt32List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 40:
                    SchemaUtil.writeFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 41:
                    SchemaUtil.writeFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 42:
                    SchemaUtil.writeBoolList(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 43:
                    SchemaUtil.writeUInt32List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 44:
                    SchemaUtil.writeEnumList(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 45:
                    SchemaUtil.writeSFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 46:
                    SchemaUtil.writeSFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 47:
                    SchemaUtil.writeSInt32List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 48:
                    SchemaUtil.writeSInt64List(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 49:
                    SchemaUtil.writeGroupList(numberAt(length), (List) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(length));
                    break;
                case 50:
                    writeMapHelper(writer, iNumberAt, UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), length);
                    break;
                case 51:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 52:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 53:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 54:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 55:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 56:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 57:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 58:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 59:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 60:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 61:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 62:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 63:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 64:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 65:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 66:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 67:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(t3, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 68:
                    if (isOneofPresent(t3, iNumberAt, length)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t3, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.extensionSchema.serializeExtension(writer, entry);
            entry = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
        }
    }

    private <K, V> void writeMapHelper(Writer writer, int i3, Object obj, int i10) throws IOException {
        if (obj != null) {
            writer.writeMap(i3, this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i10)), this.mapFieldSchema.forMapData(obj));
        }
    }

    private void writeString(int i3, Object obj, Writer writer) throws IOException {
        if (obj instanceof String) {
            writer.writeString(i3, (String) obj);
        } else {
            writer.writeBytes(i3, (ByteString) obj);
        }
    }

    private <UT, UB> void writeUnknownInMessageTo(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t3, Writer writer) throws IOException {
        unknownFieldSchema.writeTo(unknownFieldSchema.getFromMessage(t3), writer);
    }

    @Override // com.google.protobuf.Schema
    public boolean equals(T t3, T t8) {
        int length = this.buffer.length;
        for (int i3 = 0; i3 < length; i3 += 3) {
            if (!equals(t3, t8, i3)) {
                return false;
            }
        }
        if (!this.unknownFieldSchema.getFromMessage(t3).equals(this.unknownFieldSchema.getFromMessage(t8))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(t3).equals(this.extensionSchema.getExtensions(t8));
        }
        return true;
    }

    public int getSchemaSize() {
        return this.buffer.length * 3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:251:0x0559 A[PHI: r0 r1
  0x0559: PHI (r0v2 com.google.protobuf.MessageSchema<T>) = 
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v26 com.google.protobuf.MessageSchema<T>)
  (r0v32 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
  (r0v1 com.google.protobuf.MessageSchema<T>)
 binds: [B:22:0x005b, B:249:0x054f, B:218:0x04b0, B:204:0x0467, B:196:0x0440, B:189:0x0419, B:166:0x0330, B:160:0x0312, B:154:0x02f4, B:148:0x02d6, B:142:0x02b8, B:136:0x029a, B:130:0x027c, B:124:0x025e, B:118:0x0240, B:112:0x0223, B:106:0x0206, B:100:0x01e9, B:94:0x01cc, B:87:0x01aa, B:82:0x0176, B:79:0x016a, B:76:0x015a, B:73:0x014a, B:70:0x013a, B:67:0x012e, B:64:0x0122, B:61:0x0115, B:54:0x00f5, B:50:0x00df, B:47:0x00ce, B:44:0x00bf, B:41:0x00b0, B:38:0x00a5, B:35:0x009a, B:32:0x008b, B:29:0x007c, B:25:0x0064] A[DONT_GENERATE, DONT_INLINE]
  0x0559: PHI (r1v4 T) = 
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v5 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
 binds: [B:22:0x005b, B:249:0x054f, B:218:0x04b0, B:204:0x0467, B:196:0x0440, B:189:0x0419, B:166:0x0330, B:160:0x0312, B:154:0x02f4, B:148:0x02d6, B:142:0x02b8, B:136:0x029a, B:130:0x027c, B:124:0x025e, B:118:0x0240, B:112:0x0223, B:106:0x0206, B:100:0x01e9, B:94:0x01cc, B:87:0x01aa, B:82:0x0176, B:79:0x016a, B:76:0x015a, B:73:0x014a, B:70:0x013a, B:67:0x012e, B:64:0x0122, B:61:0x0115, B:54:0x00f5, B:50:0x00df, B:47:0x00ce, B:44:0x00bf, B:41:0x00b0, B:38:0x00a5, B:35:0x009a, B:32:0x008b, B:29:0x007c, B:25:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.protobuf.Schema
    public int getSerializedSize(T t3) {
        int i3;
        int iComputeDoubleSize;
        int iComputeFloatSize;
        int iComputeInt64Size;
        int iComputeSizeMessage;
        int iComputeSizeFixed64ListNoTag;
        int iComputeTagSize;
        int iComputeUInt32SizeNoTag;
        MessageSchema<T> messageSchema = this;
        T t8 = t3;
        Unsafe unsafe = UNSAFE;
        int i10 = ErrorCode.ERR_UNKNOWN;
        int i11 = 0;
        int i12 = 0;
        int iComputeBytesSize = 0;
        int i13 = 1048575;
        while (i11 < messageSchema.buffer.length) {
            int iTypeAndOffsetAt = messageSchema.typeAndOffsetAt(i11);
            int iType = type(iTypeAndOffsetAt);
            int iNumberAt = messageSchema.numberAt(i11);
            int i14 = messageSchema.buffer[i11 + 2];
            int i15 = i14 & i10;
            if (iType <= 17) {
                if (i15 != i13) {
                    i12 = i15 == i10 ? 0 : unsafe.getInt(t8, i15);
                    i13 = i15;
                }
                i3 = 1 << (i14 >>> 20);
            } else {
                i3 = 0;
            }
            int i16 = iComputeBytesSize;
            long jOffset = offset(iTypeAndOffsetAt);
            if (iType < FieldType.DOUBLE_LIST_PACKED.id() || iType > FieldType.SINT64_LIST_PACKED.id()) {
                i15 = 0;
            }
            switch (iType) {
                case 0:
                    if (!messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                case 1:
                    if (messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        iComputeFloatSize = CodedOutputStream.computeFloatSize(iNumberAt, CropImageView.DEFAULT_ASPECT_RATIO);
                        iComputeBytesSize = iComputeFloatSize + i16;
                        messageSchema = this;
                        t8 = t3;
                    }
                    messageSchema = this;
                    t8 = t3;
                    iComputeBytesSize = i16;
                    break;
                case 2:
                    if (messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        iComputeInt64Size = CodedOutputStream.computeInt64Size(iNumberAt, unsafe.getLong(t8, jOffset));
                        iComputeBytesSize = iComputeInt64Size + i16;
                        messageSchema = this;
                    }
                    messageSchema = this;
                    iComputeBytesSize = i16;
                    break;
                case 3:
                    if (messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        iComputeInt64Size = CodedOutputStream.computeUInt64Size(iNumberAt, unsafe.getLong(t8, jOffset));
                        iComputeBytesSize = iComputeInt64Size + i16;
                        messageSchema = this;
                    }
                    messageSchema = this;
                    iComputeBytesSize = i16;
                    break;
                case 4:
                    if (messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        iComputeInt64Size = CodedOutputStream.computeInt32Size(iNumberAt, unsafe.getInt(t8, jOffset));
                        iComputeBytesSize = iComputeInt64Size + i16;
                        messageSchema = this;
                    }
                    messageSchema = this;
                    iComputeBytesSize = i16;
                    break;
                case 5:
                    if (messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        iComputeFloatSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        iComputeBytesSize = iComputeFloatSize + i16;
                        messageSchema = this;
                        t8 = t3;
                    }
                    messageSchema = this;
                    t8 = t3;
                    iComputeBytesSize = i16;
                    break;
                case 6:
                    if (messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        iComputeFloatSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        iComputeBytesSize = iComputeFloatSize + i16;
                        messageSchema = this;
                        t8 = t3;
                    }
                    messageSchema = this;
                    t8 = t3;
                    iComputeBytesSize = i16;
                    break;
                case 7:
                    if (messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        iComputeFloatSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        iComputeBytesSize = iComputeFloatSize + i16;
                        messageSchema = this;
                        t8 = t3;
                    }
                    messageSchema = this;
                    t8 = t3;
                    iComputeBytesSize = i16;
                    break;
                case 8:
                    if (messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        Object object = unsafe.getObject(t8, jOffset);
                        iComputeBytesSize = (object instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object) : CodedOutputStream.computeStringSize(iNumberAt, (String) object)) + i16;
                        messageSchema = this;
                    }
                    messageSchema = this;
                    iComputeBytesSize = i16;
                    break;
                case 9:
                    if (!messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeSizeMessage = SchemaUtil.computeSizeMessage(iNumberAt, unsafe.getObject(t8, jOffset), messageSchema.getMessageFieldSchema(i11));
                        iComputeBytesSize = i16 + iComputeSizeMessage;
                    }
                    break;
                case 10:
                    if (messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        iComputeInt64Size = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) unsafe.getObject(t8, jOffset));
                        iComputeBytesSize = iComputeInt64Size + i16;
                        messageSchema = this;
                    }
                    messageSchema = this;
                    iComputeBytesSize = i16;
                    break;
                case 11:
                    if (messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        iComputeInt64Size = CodedOutputStream.computeUInt32Size(iNumberAt, unsafe.getInt(t8, jOffset));
                        iComputeBytesSize = iComputeInt64Size + i16;
                        messageSchema = this;
                    }
                    messageSchema = this;
                    iComputeBytesSize = i16;
                    break;
                case 12:
                    if (messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        iComputeInt64Size = CodedOutputStream.computeEnumSize(iNumberAt, unsafe.getInt(t8, jOffset));
                        iComputeBytesSize = iComputeInt64Size + i16;
                        messageSchema = this;
                    }
                    messageSchema = this;
                    iComputeBytesSize = i16;
                    break;
                case 13:
                    if (messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        iComputeFloatSize = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        iComputeBytesSize = iComputeFloatSize + i16;
                        messageSchema = this;
                        t8 = t3;
                    }
                    messageSchema = this;
                    t8 = t3;
                    iComputeBytesSize = i16;
                    break;
                case 14:
                    if (messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        iComputeFloatSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        iComputeBytesSize = iComputeFloatSize + i16;
                        messageSchema = this;
                        t8 = t3;
                    }
                    messageSchema = this;
                    t8 = t3;
                    iComputeBytesSize = i16;
                    break;
                case 15:
                    if (messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        iComputeInt64Size = CodedOutputStream.computeSInt32Size(iNumberAt, unsafe.getInt(t8, jOffset));
                        iComputeBytesSize = iComputeInt64Size + i16;
                        messageSchema = this;
                    }
                    messageSchema = this;
                    iComputeBytesSize = i16;
                    break;
                case 16:
                    if (messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        iComputeInt64Size = CodedOutputStream.computeSInt64Size(iNumberAt, unsafe.getLong(t8, jOffset));
                        iComputeBytesSize = iComputeInt64Size + i16;
                        messageSchema = this;
                    }
                    messageSchema = this;
                    iComputeBytesSize = i16;
                    break;
                case 17:
                    if (!messageSchema.isFieldPresent(t8, i11, i13, i12, i3)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) unsafe.getObject(t8, jOffset), messageSchema.getMessageFieldSchema(i11));
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                case 18:
                    iComputeSizeMessage = SchemaUtil.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t8, jOffset), false);
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 19:
                    iComputeSizeMessage = SchemaUtil.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t8, jOffset), false);
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 20:
                    iComputeSizeMessage = SchemaUtil.computeSizeInt64List(iNumberAt, (List) unsafe.getObject(t8, jOffset), false);
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 21:
                    iComputeSizeMessage = SchemaUtil.computeSizeUInt64List(iNumberAt, (List) unsafe.getObject(t8, jOffset), false);
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 22:
                    iComputeSizeMessage = SchemaUtil.computeSizeInt32List(iNumberAt, (List) unsafe.getObject(t8, jOffset), false);
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 23:
                    iComputeSizeMessage = SchemaUtil.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t8, jOffset), false);
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 24:
                    iComputeSizeMessage = SchemaUtil.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t8, jOffset), false);
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 25:
                    iComputeSizeMessage = SchemaUtil.computeSizeBoolList(iNumberAt, (List) unsafe.getObject(t8, jOffset), false);
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 26:
                    iComputeSizeMessage = SchemaUtil.computeSizeStringList(iNumberAt, (List) unsafe.getObject(t8, jOffset));
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 27:
                    iComputeSizeMessage = SchemaUtil.computeSizeMessageList(iNumberAt, (List) unsafe.getObject(t8, jOffset), messageSchema.getMessageFieldSchema(i11));
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 28:
                    iComputeSizeMessage = SchemaUtil.computeSizeByteStringList(iNumberAt, (List) unsafe.getObject(t8, jOffset));
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 29:
                    iComputeSizeMessage = SchemaUtil.computeSizeUInt32List(iNumberAt, (List) unsafe.getObject(t8, jOffset), false);
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 30:
                    iComputeSizeMessage = SchemaUtil.computeSizeEnumList(iNumberAt, (List) unsafe.getObject(t8, jOffset), false);
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 31:
                    iComputeSizeMessage = SchemaUtil.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t8, jOffset), false);
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 32:
                    iComputeSizeMessage = SchemaUtil.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t8, jOffset), false);
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 33:
                    iComputeSizeMessage = SchemaUtil.computeSizeSInt32List(iNumberAt, (List) unsafe.getObject(t8, jOffset), false);
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 34:
                    iComputeSizeMessage = SchemaUtil.computeSizeSInt64List(iNumberAt, (List) unsafe.getObject(t8, jOffset), false);
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 35:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t8, jOffset));
                    if (iComputeSizeFixed64ListNoTag <= 0) {
                        iComputeBytesSize = i16;
                    } else {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(t8, i15, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag + i16;
                    }
                    break;
                case 36:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t8, jOffset));
                    if (iComputeSizeFixed64ListNoTag <= 0) {
                        iComputeBytesSize = i16;
                    } else {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(t8, i15, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag + i16;
                    }
                    break;
                case 37:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeInt64ListNoTag((List) unsafe.getObject(t8, jOffset));
                    if (iComputeSizeFixed64ListNoTag <= 0) {
                        iComputeBytesSize = i16;
                    } else {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(t8, i15, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag + i16;
                    }
                    break;
                case 38:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeUInt64ListNoTag((List) unsafe.getObject(t8, jOffset));
                    if (iComputeSizeFixed64ListNoTag <= 0) {
                        iComputeBytesSize = i16;
                    } else {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(t8, i15, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag + i16;
                    }
                    break;
                case 39:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeInt32ListNoTag((List) unsafe.getObject(t8, jOffset));
                    if (iComputeSizeFixed64ListNoTag <= 0) {
                        iComputeBytesSize = i16;
                    } else {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(t8, i15, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag + i16;
                    }
                    break;
                case 40:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t8, jOffset));
                    if (iComputeSizeFixed64ListNoTag <= 0) {
                        iComputeBytesSize = i16;
                    } else {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(t8, i15, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag + i16;
                    }
                    break;
                case 41:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t8, jOffset));
                    if (iComputeSizeFixed64ListNoTag <= 0) {
                        iComputeBytesSize = i16;
                    } else {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(t8, i15, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag + i16;
                    }
                    break;
                case 42:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeBoolListNoTag((List) unsafe.getObject(t8, jOffset));
                    if (iComputeSizeFixed64ListNoTag <= 0) {
                        iComputeBytesSize = i16;
                    } else {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(t8, i15, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag + i16;
                    }
                    break;
                case 43:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeUInt32ListNoTag((List) unsafe.getObject(t8, jOffset));
                    if (iComputeSizeFixed64ListNoTag <= 0) {
                        iComputeBytesSize = i16;
                    } else {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(t8, i15, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag + i16;
                    }
                    break;
                case 44:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeEnumListNoTag((List) unsafe.getObject(t8, jOffset));
                    if (iComputeSizeFixed64ListNoTag <= 0) {
                        iComputeBytesSize = i16;
                    } else {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(t8, i15, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag + i16;
                    }
                    break;
                case 45:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t8, jOffset));
                    if (iComputeSizeFixed64ListNoTag <= 0) {
                        iComputeBytesSize = i16;
                    } else {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(t8, i15, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag + i16;
                    }
                    break;
                case 46:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t8, jOffset));
                    if (iComputeSizeFixed64ListNoTag <= 0) {
                        iComputeBytesSize = i16;
                    } else {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(t8, i15, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag + i16;
                    }
                    break;
                case 47:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeSInt32ListNoTag((List) unsafe.getObject(t8, jOffset));
                    if (iComputeSizeFixed64ListNoTag <= 0) {
                        iComputeBytesSize = i16;
                    } else {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(t8, i15, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag + i16;
                    }
                    break;
                case 48:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeSInt64ListNoTag((List) unsafe.getObject(t8, jOffset));
                    if (iComputeSizeFixed64ListNoTag <= 0) {
                        iComputeBytesSize = i16;
                    } else {
                        if (messageSchema.useCachedSizeField) {
                            unsafe.putInt(t8, i15, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeBytesSize = iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag + i16;
                    }
                    break;
                case 49:
                    iComputeSizeMessage = SchemaUtil.computeSizeGroupList(iNumberAt, (List) unsafe.getObject(t8, jOffset), messageSchema.getMessageFieldSchema(i11));
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 50:
                    iComputeSizeMessage = messageSchema.mapFieldSchema.getSerializedSize(iNumberAt, unsafe.getObject(t8, jOffset), messageSchema.getMapFieldDefaultEntry(i11));
                    iComputeBytesSize = i16 + iComputeSizeMessage;
                    break;
                case 51:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                case 52:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(iNumberAt, CropImageView.DEFAULT_ASPECT_RATIO);
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                case 53:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(iNumberAt, oneofLongAt(t8, jOffset));
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                case 54:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(iNumberAt, oneofLongAt(t8, jOffset));
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                case 55:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(iNumberAt, oneofIntAt(t8, jOffset));
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                case 56:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                case 57:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                case 58:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                case 59:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        Object object2 = unsafe.getObject(t8, jOffset);
                        iComputeBytesSize = (object2 instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object2) : CodedOutputStream.computeStringSize(iNumberAt, (String) object2)) + i16;
                    }
                    break;
                case 60:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeSizeMessage = SchemaUtil.computeSizeMessage(iNumberAt, unsafe.getObject(t8, jOffset), messageSchema.getMessageFieldSchema(i11));
                        iComputeBytesSize = i16 + iComputeSizeMessage;
                    }
                    break;
                case 61:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) unsafe.getObject(t8, jOffset));
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                case 62:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeUInt32Size(iNumberAt, oneofIntAt(t8, jOffset));
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                case 63:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeEnumSize(iNumberAt, oneofIntAt(t8, jOffset));
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                case 64:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                case 65:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                case 66:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeSInt32Size(iNumberAt, oneofIntAt(t8, jOffset));
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                case 67:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeSInt64Size(iNumberAt, oneofLongAt(t8, jOffset));
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                case 68:
                    if (!messageSchema.isOneofPresent(t8, iNumberAt, i11)) {
                        iComputeBytesSize = i16;
                    } else {
                        iComputeDoubleSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) unsafe.getObject(t8, jOffset), messageSchema.getMessageFieldSchema(i11));
                        iComputeBytesSize = iComputeDoubleSize + i16;
                    }
                    break;
                default:
                    iComputeBytesSize = i16;
                    break;
            }
            i11 += 3;
            i10 = ErrorCode.ERR_UNKNOWN;
        }
        int unknownFieldsSerializedSize = iComputeBytesSize + messageSchema.getUnknownFieldsSerializedSize(messageSchema.unknownFieldSchema, t8);
        return messageSchema.hasExtensions ? unknownFieldsSerializedSize + messageSchema.extensionSchema.getExtensions(t8).getSerializedSize() : unknownFieldsSerializedSize;
    }

    @Override // com.google.protobuf.Schema
    public int hashCode(T t3) {
        int i3;
        int iHashLong;
        int i10;
        int iOneofIntAt;
        int length = this.buffer.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i12);
            int iNumberAt = numberAt(i12);
            long jOffset = offset(iTypeAndOffsetAt);
            int iHashCode = 37;
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    i3 = i11 * 53;
                    iHashLong = Internal.hashLong(Double.doubleToLongBits(UnsafeUtil.getDouble(t3, jOffset)));
                    i11 = iHashLong + i3;
                    break;
                case 1:
                    i3 = i11 * 53;
                    iHashLong = Float.floatToIntBits(UnsafeUtil.getFloat(t3, jOffset));
                    i11 = iHashLong + i3;
                    break;
                case 2:
                    i3 = i11 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t3, jOffset));
                    i11 = iHashLong + i3;
                    break;
                case 3:
                    i3 = i11 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t3, jOffset));
                    i11 = iHashLong + i3;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iOneofIntAt = UnsafeUtil.getInt(t3, jOffset);
                    i11 = i10 + iOneofIntAt;
                    break;
                case 5:
                    i3 = i11 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t3, jOffset));
                    i11 = iHashLong + i3;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iOneofIntAt = UnsafeUtil.getInt(t3, jOffset);
                    i11 = i10 + iOneofIntAt;
                    break;
                case 7:
                    i3 = i11 * 53;
                    iHashLong = Internal.hashBoolean(UnsafeUtil.getBoolean(t3, jOffset));
                    i11 = iHashLong + i3;
                    break;
                case 8:
                    i3 = i11 * 53;
                    iHashLong = ((String) UnsafeUtil.getObject(t3, jOffset)).hashCode();
                    i11 = iHashLong + i3;
                    break;
                case 9:
                    Object object = UnsafeUtil.getObject(t3, jOffset);
                    if (object != null) {
                        iHashCode = object.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i3 = i11 * 53;
                    iHashLong = UnsafeUtil.getObject(t3, jOffset).hashCode();
                    i11 = iHashLong + i3;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iOneofIntAt = UnsafeUtil.getInt(t3, jOffset);
                    i11 = i10 + iOneofIntAt;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iOneofIntAt = UnsafeUtil.getInt(t3, jOffset);
                    i11 = i10 + iOneofIntAt;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iOneofIntAt = UnsafeUtil.getInt(t3, jOffset);
                    i11 = i10 + iOneofIntAt;
                    break;
                case 14:
                    i3 = i11 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t3, jOffset));
                    i11 = iHashLong + i3;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iOneofIntAt = UnsafeUtil.getInt(t3, jOffset);
                    i11 = i10 + iOneofIntAt;
                    break;
                case 16:
                    i3 = i11 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t3, jOffset));
                    i11 = iHashLong + i3;
                    break;
                case 17:
                    Object object2 = UnsafeUtil.getObject(t3, jOffset);
                    if (object2 != null) {
                        iHashCode = object2.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i3 = i11 * 53;
                    iHashLong = UnsafeUtil.getObject(t3, jOffset).hashCode();
                    i11 = iHashLong + i3;
                    break;
                case 50:
                    i3 = i11 * 53;
                    iHashLong = UnsafeUtil.getObject(t3, jOffset).hashCode();
                    i11 = iHashLong + i3;
                    break;
                case 51:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i3 = i11 * 53;
                        iHashLong = Internal.hashLong(Double.doubleToLongBits(oneofDoubleAt(t3, jOffset)));
                        i11 = iHashLong + i3;
                    }
                    break;
                case 52:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i3 = i11 * 53;
                        iHashLong = Float.floatToIntBits(oneofFloatAt(t3, jOffset));
                        i11 = iHashLong + i3;
                    }
                    break;
                case 53:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i3 = i11 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t3, jOffset));
                        i11 = iHashLong + i3;
                    }
                    break;
                case 54:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i3 = i11 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t3, jOffset));
                        i11 = iHashLong + i3;
                    }
                    break;
                case 55:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i10 = i11 * 53;
                        iOneofIntAt = oneofIntAt(t3, jOffset);
                        i11 = i10 + iOneofIntAt;
                    }
                    break;
                case 56:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i3 = i11 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t3, jOffset));
                        i11 = iHashLong + i3;
                    }
                    break;
                case 57:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i10 = i11 * 53;
                        iOneofIntAt = oneofIntAt(t3, jOffset);
                        i11 = i10 + iOneofIntAt;
                    }
                    break;
                case 58:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i3 = i11 * 53;
                        iHashLong = Internal.hashBoolean(oneofBooleanAt(t3, jOffset));
                        i11 = iHashLong + i3;
                    }
                    break;
                case 59:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i3 = i11 * 53;
                        iHashLong = ((String) UnsafeUtil.getObject(t3, jOffset)).hashCode();
                        i11 = iHashLong + i3;
                    }
                    break;
                case 60:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i3 = i11 * 53;
                        iHashLong = UnsafeUtil.getObject(t3, jOffset).hashCode();
                        i11 = iHashLong + i3;
                    }
                    break;
                case 61:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i3 = i11 * 53;
                        iHashLong = UnsafeUtil.getObject(t3, jOffset).hashCode();
                        i11 = iHashLong + i3;
                    }
                    break;
                case 62:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i10 = i11 * 53;
                        iOneofIntAt = oneofIntAt(t3, jOffset);
                        i11 = i10 + iOneofIntAt;
                    }
                    break;
                case 63:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i10 = i11 * 53;
                        iOneofIntAt = oneofIntAt(t3, jOffset);
                        i11 = i10 + iOneofIntAt;
                    }
                    break;
                case 64:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i10 = i11 * 53;
                        iOneofIntAt = oneofIntAt(t3, jOffset);
                        i11 = i10 + iOneofIntAt;
                    }
                    break;
                case 65:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i3 = i11 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t3, jOffset));
                        i11 = iHashLong + i3;
                    }
                    break;
                case 66:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i10 = i11 * 53;
                        iOneofIntAt = oneofIntAt(t3, jOffset);
                        i11 = i10 + iOneofIntAt;
                    }
                    break;
                case 67:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i3 = i11 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t3, jOffset));
                        i11 = iHashLong + i3;
                    }
                    break;
                case 68:
                    if (isOneofPresent(t3, iNumberAt, i12)) {
                        i3 = i11 * 53;
                        iHashLong = UnsafeUtil.getObject(t3, jOffset).hashCode();
                        i11 = iHashLong + i3;
                    }
                    break;
            }
        }
        int iHashCode2 = this.unknownFieldSchema.getFromMessage(t3).hashCode() + (i11 * 53);
        return this.hasExtensions ? (iHashCode2 * 53) + this.extensionSchema.getExtensions(t3).hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // com.google.protobuf.Schema
    public final boolean isInitialized(T t3) {
        int i3;
        int i10;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        while (i12 < this.checkInitializedCount) {
            int i14 = this.intArray[i12];
            int iNumberAt = numberAt(i14);
            int iTypeAndOffsetAt = typeAndOffsetAt(i14);
            int i15 = this.buffer[i14 + 2];
            int i16 = i15 & ErrorCode.ERR_UNKNOWN;
            int i17 = 1 << (i15 >>> 20);
            if (i16 != i11) {
                if (i16 != 1048575) {
                    i13 = UNSAFE.getInt(t3, i16);
                }
                i10 = i13;
                i3 = i16;
            } else {
                i3 = i11;
                i10 = i13;
            }
            T t8 = t3;
            if (isRequired(iTypeAndOffsetAt) && !isFieldPresent(t8, i14, i3, i10, i17)) {
                return false;
            }
            int iType = type(iTypeAndOffsetAt);
            if (iType == 9 || iType == 17) {
                if (isFieldPresent(t8, i14, i3, i10, i17) && !isInitialized(t8, iTypeAndOffsetAt, getMessageFieldSchema(i14))) {
                    return false;
                }
            } else if (iType == 27) {
                if (!isListInitialized(t8, iTypeAndOffsetAt, i14)) {
                    return false;
                }
            } else if (iType == 60 || iType == 68) {
                if (isOneofPresent(t8, iNumberAt, i14) && !isInitialized(t8, iTypeAndOffsetAt, getMessageFieldSchema(i14))) {
                    return false;
                }
            } else if (iType != 49) {
                if (iType == 50 && !isMapInitialized(t8, iTypeAndOffsetAt, i14)) {
                    return false;
                }
            } else if (!isListInitialized(t8, iTypeAndOffsetAt, i14)) {
                return false;
            }
            i12++;
            t3 = t8;
            i11 = i3;
            i13 = i10;
        }
        return !this.hasExtensions || this.extensionSchema.getExtensions(t3).isInitialized();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.Schema
    public void makeImmutable(T t3) {
        if (isMutable(t3)) {
            if (t3 instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t3;
                generatedMessageLite.clearMemoizedSerializedSize();
                generatedMessageLite.clearMemoizedHashCode();
                generatedMessageLite.markImmutable();
            }
            int length = this.buffer.length;
            for (int i3 = 0; i3 < length; i3 += 3) {
                int iTypeAndOffsetAt = typeAndOffsetAt(i3);
                long jOffset = offset(iTypeAndOffsetAt);
                int iType = type(iTypeAndOffsetAt);
                if (iType != 9) {
                    if (iType != 60 && iType != 68) {
                        switch (iType) {
                            case 17:
                                if (isFieldPresent(t3, i3)) {
                                    getMessageFieldSchema(i3).makeImmutable(UNSAFE.getObject(t3, jOffset));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.listFieldSchema.makeImmutableListAt(t3, jOffset);
                                break;
                            case 50:
                                Unsafe unsafe = UNSAFE;
                                Object object = unsafe.getObject(t3, jOffset);
                                if (object != null) {
                                    unsafe.putObject(t3, jOffset, this.mapFieldSchema.toImmutable(object));
                                }
                                break;
                        }
                    } else if (isOneofPresent(t3, numberAt(i3), i3)) {
                        getMessageFieldSchema(i3).makeImmutable(UNSAFE.getObject(t3, jOffset));
                    }
                } else if (isFieldPresent(t3, i3)) {
                    getMessageFieldSchema(i3).makeImmutable(UNSAFE.getObject(t3, jOffset));
                }
            }
            this.unknownFieldSchema.makeImmutable(t3);
            if (this.hasExtensions) {
                this.extensionSchema.makeImmutable(t3);
            }
        }
    }

    @Override // com.google.protobuf.Schema
    public void mergeFrom(T t3, T t8) {
        checkMutable(t3);
        t8.getClass();
        for (int i3 = 0; i3 < this.buffer.length; i3 += 3) {
            mergeSingleField(t3, t8, i3);
        }
        SchemaUtil.mergeUnknownFields(this.unknownFieldSchema, t3, t8);
        if (this.hasExtensions) {
            SchemaUtil.mergeExtensions(this.extensionSchema, t3, t8);
        }
    }

    @Override // com.google.protobuf.Schema
    public T newInstance() {
        return (T) this.newInstanceSchema.newInstance(this.defaultInstance);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12321. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @com.google.protobuf.CanIgnoreReturnValue
    public int parseMessage(T r27, byte[] r28, int r29, int r30, int r31, com.google.protobuf.ArrayDecoders.Registers r32) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.MessageSchema.parseMessage(java.lang.Object, byte[], int, int, int, com.google.protobuf.ArrayDecoders$Registers):int");
    }

    @Override // com.google.protobuf.Schema
    public void writeTo(T t3, Writer writer) throws IOException {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            writeFieldsInDescendingOrder(t3, writer);
        } else {
            writeFieldsInAscendingOrder(t3, writer);
        }
    }

    private boolean isFieldPresent(T t3, int i3) {
        boolean zEquals;
        int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i3);
        long j = 1048575 & iPresenceMaskAndOffsetAt;
        if (j != 1048575) {
            return (UnsafeUtil.getInt(t3, j) & (1 << (iPresenceMaskAndOffsetAt >>> 20))) != 0;
        }
        int iTypeAndOffsetAt = typeAndOffsetAt(i3);
        long jOffset = offset(iTypeAndOffsetAt);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                return Double.doubleToRawLongBits(UnsafeUtil.getDouble(t3, jOffset)) != 0;
            case 1:
                return Float.floatToRawIntBits(UnsafeUtil.getFloat(t3, jOffset)) != 0;
            case 2:
                return UnsafeUtil.getLong(t3, jOffset) != 0;
            case 3:
                return UnsafeUtil.getLong(t3, jOffset) != 0;
            case 4:
                return UnsafeUtil.getInt(t3, jOffset) != 0;
            case 5:
                return UnsafeUtil.getLong(t3, jOffset) != 0;
            case 6:
                return UnsafeUtil.getInt(t3, jOffset) != 0;
            case 7:
                return UnsafeUtil.getBoolean(t3, jOffset);
            case 8:
                Object object = UnsafeUtil.getObject(t3, jOffset);
                if (object instanceof String) {
                    zEquals = ((String) object).isEmpty();
                } else {
                    if (!(object instanceof ByteString)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = ByteString.EMPTY.equals(object);
                }
                break;
            case 9:
                return UnsafeUtil.getObject(t3, jOffset) != null;
            case 10:
                zEquals = ByteString.EMPTY.equals(UnsafeUtil.getObject(t3, jOffset));
                break;
            case 11:
                return UnsafeUtil.getInt(t3, jOffset) != 0;
            case 12:
                return UnsafeUtil.getInt(t3, jOffset) != 0;
            case 13:
                return UnsafeUtil.getInt(t3, jOffset) != 0;
            case 14:
                return UnsafeUtil.getLong(t3, jOffset) != 0;
            case 15:
                return UnsafeUtil.getInt(t3, jOffset) != 0;
            case 16:
                return UnsafeUtil.getLong(t3, jOffset) != 0;
            case 17:
                return UnsafeUtil.getObject(t3, jOffset) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    private int positionForFieldNumber(int i3, int i10) {
        if (i3 < this.minFieldNumber || i3 > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i3, i10);
    }

    @Override // com.google.protobuf.Schema
    public void mergeFrom(T t3, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        extensionRegistryLite.getClass();
        checkMutable(t3);
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, t3, reader, extensionRegistryLite);
    }

    private boolean equals(T t3, T t8, int i3) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i3);
        long jOffset = offset(iTypeAndOffsetAt);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                return arePresentForEquals(t3, t8, i3) && Double.doubleToLongBits(UnsafeUtil.getDouble(t3, jOffset)) == Double.doubleToLongBits(UnsafeUtil.getDouble(t8, jOffset));
            case 1:
                return arePresentForEquals(t3, t8, i3) && Float.floatToIntBits(UnsafeUtil.getFloat(t3, jOffset)) == Float.floatToIntBits(UnsafeUtil.getFloat(t8, jOffset));
            case 2:
                return arePresentForEquals(t3, t8, i3) && UnsafeUtil.getLong(t3, jOffset) == UnsafeUtil.getLong(t8, jOffset);
            case 3:
                return arePresentForEquals(t3, t8, i3) && UnsafeUtil.getLong(t3, jOffset) == UnsafeUtil.getLong(t8, jOffset);
            case 4:
                return arePresentForEquals(t3, t8, i3) && UnsafeUtil.getInt(t3, jOffset) == UnsafeUtil.getInt(t8, jOffset);
            case 5:
                return arePresentForEquals(t3, t8, i3) && UnsafeUtil.getLong(t3, jOffset) == UnsafeUtil.getLong(t8, jOffset);
            case 6:
                return arePresentForEquals(t3, t8, i3) && UnsafeUtil.getInt(t3, jOffset) == UnsafeUtil.getInt(t8, jOffset);
            case 7:
                return arePresentForEquals(t3, t8, i3) && UnsafeUtil.getBoolean(t3, jOffset) == UnsafeUtil.getBoolean(t8, jOffset);
            case 8:
                return arePresentForEquals(t3, t8, i3) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t3, jOffset), UnsafeUtil.getObject(t8, jOffset));
            case 9:
                return arePresentForEquals(t3, t8, i3) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t3, jOffset), UnsafeUtil.getObject(t8, jOffset));
            case 10:
                return arePresentForEquals(t3, t8, i3) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t3, jOffset), UnsafeUtil.getObject(t8, jOffset));
            case 11:
                return arePresentForEquals(t3, t8, i3) && UnsafeUtil.getInt(t3, jOffset) == UnsafeUtil.getInt(t8, jOffset);
            case 12:
                return arePresentForEquals(t3, t8, i3) && UnsafeUtil.getInt(t3, jOffset) == UnsafeUtil.getInt(t8, jOffset);
            case 13:
                return arePresentForEquals(t3, t8, i3) && UnsafeUtil.getInt(t3, jOffset) == UnsafeUtil.getInt(t8, jOffset);
            case 14:
                return arePresentForEquals(t3, t8, i3) && UnsafeUtil.getLong(t3, jOffset) == UnsafeUtil.getLong(t8, jOffset);
            case 15:
                return arePresentForEquals(t3, t8, i3) && UnsafeUtil.getInt(t3, jOffset) == UnsafeUtil.getInt(t8, jOffset);
            case 16:
                return arePresentForEquals(t3, t8, i3) && UnsafeUtil.getLong(t3, jOffset) == UnsafeUtil.getLong(t8, jOffset);
            case 17:
                return arePresentForEquals(t3, t8, i3) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t3, jOffset), UnsafeUtil.getObject(t8, jOffset));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return SchemaUtil.safeEquals(UnsafeUtil.getObject(t3, jOffset), UnsafeUtil.getObject(t8, jOffset));
            case 50:
                return SchemaUtil.safeEquals(UnsafeUtil.getObject(t3, jOffset), UnsafeUtil.getObject(t8, jOffset));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return isOneofCaseEqual(t3, t8, i3) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t3, jOffset), UnsafeUtil.getObject(t8, jOffset));
            default:
                return true;
        }
    }

    @Override // com.google.protobuf.Schema
    public void mergeFrom(T t3, byte[] bArr, int i3, int i10, ArrayDecoders.Registers registers) throws IOException {
        parseMessage(t3, bArr, i3, i10, 0, registers);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean isInitialized(Object obj, int i3, Schema schema) {
        return schema.isInitialized(UnsafeUtil.getObject(obj, offset(i3)));
    }
}
