package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@CheckReturnValue
final class CodedOutputStreamWriter implements Writer {
    private final CodedOutputStream output;

    /* JADX INFO: renamed from: com.google.protobuf.CodedOutputStreamWriter$1, reason: invalid class name */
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
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private CodedOutputStreamWriter(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) Internal.checkNotNull(codedOutputStream, "output");
        this.output = codedOutputStream2;
        codedOutputStream2.wrapper = this;
    }

    public static CodedOutputStreamWriter forCodedOutput(CodedOutputStream codedOutputStream) {
        CodedOutputStreamWriter codedOutputStreamWriter = codedOutputStream.wrapper;
        return codedOutputStreamWriter != null ? codedOutputStreamWriter : new CodedOutputStreamWriter(codedOutputStream);
    }

    private void writeBoolListInternal(int i3, BooleanArrayList booleanArrayList, boolean z10) throws IOException {
        int i10 = 0;
        if (!z10) {
            while (i10 < booleanArrayList.size()) {
                this.output.writeBool(i3, booleanArrayList.getBoolean(i10));
                i10++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeBoolSizeNoTag = 0;
        for (int i11 = 0; i11 < booleanArrayList.size(); i11++) {
            iComputeBoolSizeNoTag += CodedOutputStream.computeBoolSizeNoTag(booleanArrayList.getBoolean(i11));
        }
        this.output.writeUInt32NoTag(iComputeBoolSizeNoTag);
        while (i10 < booleanArrayList.size()) {
            this.output.writeBoolNoTag(booleanArrayList.getBoolean(i10));
            i10++;
        }
    }

    private <V> void writeDeterministicBooleanMapEntry(int i3, boolean z10, V v3, MapEntryLite.Metadata<Boolean, V> metadata) throws IOException {
        this.output.writeTag(i3, 2);
        this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Boolean.valueOf(z10), v3));
        MapEntryLite.writeTo(this.output, metadata, Boolean.valueOf(z10), v3);
    }

    private <V> void writeDeterministicIntegerMap(int i3, MapEntryLite.Metadata<Integer, V> metadata, Map<Integer, V> map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = it.next().intValue();
            i10++;
        }
        Arrays.sort(iArr);
        for (int i11 = 0; i11 < size; i11++) {
            int i12 = iArr[i11];
            V v3 = map.get(Integer.valueOf(i12));
            this.output.writeTag(i3, 2);
            this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Integer.valueOf(i12), v3));
            MapEntryLite.writeTo(this.output, metadata, Integer.valueOf(i12), v3);
        }
    }

    private <V> void writeDeterministicLongMap(int i3, MapEntryLite.Metadata<Long, V> metadata, Map<Long, V> map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            jArr[i10] = it.next().longValue();
            i10++;
        }
        Arrays.sort(jArr);
        for (int i11 = 0; i11 < size; i11++) {
            long j = jArr[i11];
            V v3 = map.get(Long.valueOf(j));
            this.output.writeTag(i3, 2);
            this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Long.valueOf(j), v3));
            MapEntryLite.writeTo(this.output, metadata, Long.valueOf(j), v3);
        }
    }

    private <K, V> void writeDeterministicMap(int i3, MapEntryLite.Metadata<K, V> metadata, Map<K, V> map) throws IOException {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[metadata.keyType.ordinal()]) {
            case 1:
                V v3 = map.get(Boolean.FALSE);
                if (v3 != null) {
                    writeDeterministicBooleanMapEntry(i3, false, v3, metadata);
                }
                V v8 = map.get(Boolean.TRUE);
                if (v8 != null) {
                    writeDeterministicBooleanMapEntry(i3, true, v8, metadata);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                writeDeterministicIntegerMap(i3, metadata, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                writeDeterministicLongMap(i3, metadata, map);
                return;
            case 12:
                writeDeterministicStringMap(i3, metadata, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + metadata.keyType);
        }
    }

    private <V> void writeDeterministicStringMap(int i3, MapEntryLite.Metadata<String, V> metadata, Map<String, V> map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator<String> it = map.keySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            strArr[i10] = it.next();
            i10++;
        }
        Arrays.sort(strArr);
        for (int i11 = 0; i11 < size; i11++) {
            String str = strArr[i11];
            V v3 = map.get(str);
            this.output.writeTag(i3, 2);
            this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, str, v3));
            MapEntryLite.writeTo(this.output, metadata, str, v3);
        }
    }

    private void writeDoubleListInternal(int i3, DoubleArrayList doubleArrayList, boolean z10) throws IOException {
        int i10 = 0;
        if (!z10) {
            while (i10 < doubleArrayList.size()) {
                this.output.writeDouble(i3, doubleArrayList.getDouble(i10));
                i10++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeDoubleSizeNoTag = 0;
        for (int i11 = 0; i11 < doubleArrayList.size(); i11++) {
            iComputeDoubleSizeNoTag += CodedOutputStream.computeDoubleSizeNoTag(doubleArrayList.getDouble(i11));
        }
        this.output.writeUInt32NoTag(iComputeDoubleSizeNoTag);
        while (i10 < doubleArrayList.size()) {
            this.output.writeDoubleNoTag(doubleArrayList.getDouble(i10));
            i10++;
        }
    }

    private void writeEnumListInternal(int i3, IntArrayList intArrayList, boolean z10) throws IOException {
        int i10 = 0;
        if (!z10) {
            while (i10 < intArrayList.size()) {
                this.output.writeEnum(i3, intArrayList.getInt(i10));
                i10++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeEnumSizeNoTag = 0;
        for (int i11 = 0; i11 < intArrayList.size(); i11++) {
            iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(intArrayList.getInt(i11));
        }
        this.output.writeUInt32NoTag(iComputeEnumSizeNoTag);
        while (i10 < intArrayList.size()) {
            this.output.writeEnumNoTag(intArrayList.getInt(i10));
            i10++;
        }
    }

    private void writeFixed32ListInternal(int i3, IntArrayList intArrayList, boolean z10) throws IOException {
        int i10 = 0;
        if (!z10) {
            while (i10 < intArrayList.size()) {
                this.output.writeFixed32(i3, intArrayList.getInt(i10));
                i10++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeFixed32SizeNoTag = 0;
        for (int i11 = 0; i11 < intArrayList.size(); i11++) {
            iComputeFixed32SizeNoTag += CodedOutputStream.computeFixed32SizeNoTag(intArrayList.getInt(i11));
        }
        this.output.writeUInt32NoTag(iComputeFixed32SizeNoTag);
        while (i10 < intArrayList.size()) {
            this.output.writeFixed32NoTag(intArrayList.getInt(i10));
            i10++;
        }
    }

    private void writeFixed64ListInternal(int i3, LongArrayList longArrayList, boolean z10) throws IOException {
        int i10 = 0;
        if (!z10) {
            while (i10 < longArrayList.size()) {
                this.output.writeFixed64(i3, longArrayList.getLong(i10));
                i10++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeFixed64SizeNoTag = 0;
        for (int i11 = 0; i11 < longArrayList.size(); i11++) {
            iComputeFixed64SizeNoTag += CodedOutputStream.computeFixed64SizeNoTag(longArrayList.getLong(i11));
        }
        this.output.writeUInt32NoTag(iComputeFixed64SizeNoTag);
        while (i10 < longArrayList.size()) {
            this.output.writeFixed64NoTag(longArrayList.getLong(i10));
            i10++;
        }
    }

    private void writeFloatListInternal(int i3, FloatArrayList floatArrayList, boolean z10) throws IOException {
        int i10 = 0;
        if (!z10) {
            while (i10 < floatArrayList.size()) {
                this.output.writeFloat(i3, floatArrayList.getFloat(i10));
                i10++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeFloatSizeNoTag = 0;
        for (int i11 = 0; i11 < floatArrayList.size(); i11++) {
            iComputeFloatSizeNoTag += CodedOutputStream.computeFloatSizeNoTag(floatArrayList.getFloat(i11));
        }
        this.output.writeUInt32NoTag(iComputeFloatSizeNoTag);
        while (i10 < floatArrayList.size()) {
            this.output.writeFloatNoTag(floatArrayList.getFloat(i10));
            i10++;
        }
    }

    private void writeInt32ListInternal(int i3, IntArrayList intArrayList, boolean z10) throws IOException {
        int i10 = 0;
        if (!z10) {
            while (i10 < intArrayList.size()) {
                this.output.writeInt32(i3, intArrayList.getInt(i10));
                i10++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeInt32SizeNoTag = 0;
        for (int i11 = 0; i11 < intArrayList.size(); i11++) {
            iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(intArrayList.getInt(i11));
        }
        this.output.writeUInt32NoTag(iComputeInt32SizeNoTag);
        while (i10 < intArrayList.size()) {
            this.output.writeInt32NoTag(intArrayList.getInt(i10));
            i10++;
        }
    }

    private void writeInt64ListInternal(int i3, LongArrayList longArrayList, boolean z10) throws IOException {
        int i10 = 0;
        if (!z10) {
            while (i10 < longArrayList.size()) {
                this.output.writeInt64(i3, longArrayList.getLong(i10));
                i10++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeInt64SizeNoTag = 0;
        for (int i11 = 0; i11 < longArrayList.size(); i11++) {
            iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(longArrayList.getLong(i11));
        }
        this.output.writeUInt32NoTag(iComputeInt64SizeNoTag);
        while (i10 < longArrayList.size()) {
            this.output.writeInt64NoTag(longArrayList.getLong(i10));
            i10++;
        }
    }

    private void writeLazyString(int i3, Object obj) throws IOException {
        if (obj instanceof String) {
            this.output.writeString(i3, (String) obj);
        } else {
            this.output.writeBytes(i3, (ByteString) obj);
        }
    }

    private void writeSFixed32ListInternal(int i3, IntArrayList intArrayList, boolean z10) throws IOException {
        int i10 = 0;
        if (!z10) {
            while (i10 < intArrayList.size()) {
                this.output.writeSFixed32(i3, intArrayList.getInt(i10));
                i10++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeSFixed32SizeNoTag = 0;
        for (int i11 = 0; i11 < intArrayList.size(); i11++) {
            iComputeSFixed32SizeNoTag += CodedOutputStream.computeSFixed32SizeNoTag(intArrayList.getInt(i11));
        }
        this.output.writeUInt32NoTag(iComputeSFixed32SizeNoTag);
        while (i10 < intArrayList.size()) {
            this.output.writeSFixed32NoTag(intArrayList.getInt(i10));
            i10++;
        }
    }

    private void writeSFixed64ListInternal(int i3, LongArrayList longArrayList, boolean z10) throws IOException {
        int i10 = 0;
        if (!z10) {
            while (i10 < longArrayList.size()) {
                this.output.writeSFixed64(i3, longArrayList.getLong(i10));
                i10++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeSFixed64SizeNoTag = 0;
        for (int i11 = 0; i11 < longArrayList.size(); i11++) {
            iComputeSFixed64SizeNoTag += CodedOutputStream.computeSFixed64SizeNoTag(longArrayList.getLong(i11));
        }
        this.output.writeUInt32NoTag(iComputeSFixed64SizeNoTag);
        while (i10 < longArrayList.size()) {
            this.output.writeSFixed64NoTag(longArrayList.getLong(i10));
            i10++;
        }
    }

    private void writeSInt32ListInternal(int i3, IntArrayList intArrayList, boolean z10) throws IOException {
        int i10 = 0;
        if (!z10) {
            while (i10 < intArrayList.size()) {
                this.output.writeSInt32(i3, intArrayList.getInt(i10));
                i10++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeSInt32SizeNoTag = 0;
        for (int i11 = 0; i11 < intArrayList.size(); i11++) {
            iComputeSInt32SizeNoTag += CodedOutputStream.computeSInt32SizeNoTag(intArrayList.getInt(i11));
        }
        this.output.writeUInt32NoTag(iComputeSInt32SizeNoTag);
        while (i10 < intArrayList.size()) {
            this.output.writeSInt32NoTag(intArrayList.getInt(i10));
            i10++;
        }
    }

    private void writeSInt64ListInternal(int i3, LongArrayList longArrayList, boolean z10) throws IOException {
        int i10 = 0;
        if (!z10) {
            while (i10 < longArrayList.size()) {
                this.output.writeSInt64(i3, longArrayList.getLong(i10));
                i10++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeSInt64SizeNoTag = 0;
        for (int i11 = 0; i11 < longArrayList.size(); i11++) {
            iComputeSInt64SizeNoTag += CodedOutputStream.computeSInt64SizeNoTag(longArrayList.getLong(i11));
        }
        this.output.writeUInt32NoTag(iComputeSInt64SizeNoTag);
        while (i10 < longArrayList.size()) {
            this.output.writeSInt64NoTag(longArrayList.getLong(i10));
            i10++;
        }
    }

    private void writeUInt32ListInternal(int i3, IntArrayList intArrayList, boolean z10) throws IOException {
        int i10 = 0;
        if (!z10) {
            while (i10 < intArrayList.size()) {
                this.output.writeUInt32(i3, intArrayList.getInt(i10));
                i10++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeUInt32SizeNoTag = 0;
        for (int i11 = 0; i11 < intArrayList.size(); i11++) {
            iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(intArrayList.getInt(i11));
        }
        this.output.writeUInt32NoTag(iComputeUInt32SizeNoTag);
        while (i10 < intArrayList.size()) {
            this.output.writeUInt32NoTag(intArrayList.getInt(i10));
            i10++;
        }
    }

    private void writeUInt64ListInternal(int i3, LongArrayList longArrayList, boolean z10) throws IOException {
        int i10 = 0;
        if (!z10) {
            while (i10 < longArrayList.size()) {
                this.output.writeUInt64(i3, longArrayList.getLong(i10));
                i10++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeUInt64SizeNoTag = 0;
        for (int i11 = 0; i11 < longArrayList.size(); i11++) {
            iComputeUInt64SizeNoTag += CodedOutputStream.computeUInt64SizeNoTag(longArrayList.getLong(i11));
        }
        this.output.writeUInt32NoTag(iComputeUInt64SizeNoTag);
        while (i10 < longArrayList.size()) {
            this.output.writeUInt64NoTag(longArrayList.getLong(i10));
            i10++;
        }
    }

    @Override // com.google.protobuf.Writer
    public Writer.FieldOrder fieldOrder() {
        return Writer.FieldOrder.ASCENDING;
    }

    public int getTotalBytesWritten() {
        return this.output.getTotalBytesWritten();
    }

    @Override // com.google.protobuf.Writer
    public void writeBool(int i3, boolean z10) throws IOException {
        this.output.writeBool(i3, z10);
    }

    @Override // com.google.protobuf.Writer
    public void writeBoolList(int i3, List<Boolean> list, boolean z10) throws IOException {
        if (list instanceof BooleanArrayList) {
            writeBoolListInternal(i3, (BooleanArrayList) list, z10);
        } else {
            writeBoolListInternal(i3, list, z10);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeBytes(int i3, ByteString byteString) throws IOException {
        this.output.writeBytes(i3, byteString);
    }

    @Override // com.google.protobuf.Writer
    public void writeBytesList(int i3, List<ByteString> list) throws IOException {
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.output.writeBytes(i3, list.get(i10));
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeDouble(int i3, double d10) throws IOException {
        this.output.writeDouble(i3, d10);
    }

    @Override // com.google.protobuf.Writer
    public void writeDoubleList(int i3, List<Double> list, boolean z10) throws IOException {
        if (list instanceof DoubleArrayList) {
            writeDoubleListInternal(i3, (DoubleArrayList) list, z10);
        } else {
            writeDoubleListInternal(i3, list, z10);
        }
    }

    @Override // com.google.protobuf.Writer
    @Deprecated
    public void writeEndGroup(int i3) throws IOException {
        this.output.writeTag(i3, 4);
    }

    @Override // com.google.protobuf.Writer
    public void writeEnum(int i3, int i10) throws IOException {
        this.output.writeEnum(i3, i10);
    }

    @Override // com.google.protobuf.Writer
    public void writeEnumList(int i3, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof IntArrayList) {
            writeEnumListInternal(i3, (IntArrayList) list, z10);
        } else {
            writeEnumListInternal(i3, list, z10);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed32(int i3, int i10) throws IOException {
        this.output.writeFixed32(i3, i10);
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed32List(int i3, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof IntArrayList) {
            writeFixed32ListInternal(i3, (IntArrayList) list, z10);
        } else {
            writeFixed32ListInternal(i3, list, z10);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed64(int i3, long j) throws IOException {
        this.output.writeFixed64(i3, j);
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed64List(int i3, List<Long> list, boolean z10) throws IOException {
        if (list instanceof LongArrayList) {
            writeFixed64ListInternal(i3, (LongArrayList) list, z10);
        } else {
            writeFixed64ListInternal(i3, list, z10);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeFloat(int i3, float f10) throws IOException {
        this.output.writeFloat(i3, f10);
    }

    @Override // com.google.protobuf.Writer
    public void writeFloatList(int i3, List<Float> list, boolean z10) throws IOException {
        if (list instanceof FloatArrayList) {
            writeFloatListInternal(i3, (FloatArrayList) list, z10);
        } else {
            writeFloatListInternal(i3, list, z10);
        }
    }

    @Override // com.google.protobuf.Writer
    @Deprecated
    public void writeGroup(int i3, Object obj) throws IOException {
        this.output.writeGroup(i3, (MessageLite) obj);
    }

    @Override // com.google.protobuf.Writer
    @Deprecated
    public void writeGroupList(int i3, List<?> list) throws IOException {
        for (int i10 = 0; i10 < list.size(); i10++) {
            writeGroup(i3, list.get(i10));
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeInt32(int i3, int i10) throws IOException {
        this.output.writeInt32(i3, i10);
    }

    @Override // com.google.protobuf.Writer
    public void writeInt32List(int i3, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof IntArrayList) {
            writeInt32ListInternal(i3, (IntArrayList) list, z10);
        } else {
            writeInt32ListInternal(i3, list, z10);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeInt64(int i3, long j) throws IOException {
        this.output.writeInt64(i3, j);
    }

    @Override // com.google.protobuf.Writer
    public void writeInt64List(int i3, List<Long> list, boolean z10) throws IOException {
        if (list instanceof LongArrayList) {
            writeInt64ListInternal(i3, (LongArrayList) list, z10);
        } else {
            writeInt64ListInternal(i3, list, z10);
        }
    }

    @Override // com.google.protobuf.Writer
    public <K, V> void writeMap(int i3, MapEntryLite.Metadata<K, V> metadata, Map<K, V> map) throws IOException {
        if (this.output.isSerializationDeterministic()) {
            writeDeterministicMap(i3, metadata, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.output.writeTag(i3, 2);
            this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, entry.getKey(), entry.getValue()));
            MapEntryLite.writeTo(this.output, metadata, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeMessage(int i3, Object obj) throws IOException {
        this.output.writeMessage(i3, (MessageLite) obj);
    }

    @Override // com.google.protobuf.Writer
    public void writeMessageList(int i3, List<?> list) throws IOException {
        for (int i10 = 0; i10 < list.size(); i10++) {
            writeMessage(i3, list.get(i10));
        }
    }

    @Override // com.google.protobuf.Writer
    public final void writeMessageSetItem(int i3, Object obj) throws IOException {
        if (obj instanceof ByteString) {
            this.output.writeRawMessageSetExtension(i3, (ByteString) obj);
        } else {
            this.output.writeMessageSetExtension(i3, (MessageLite) obj);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed32(int i3, int i10) throws IOException {
        this.output.writeSFixed32(i3, i10);
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed32List(int i3, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof IntArrayList) {
            writeSFixed32ListInternal(i3, (IntArrayList) list, z10);
        } else {
            writeSFixed32ListInternal(i3, list, z10);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed64(int i3, long j) throws IOException {
        this.output.writeSFixed64(i3, j);
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed64List(int i3, List<Long> list, boolean z10) throws IOException {
        if (list instanceof LongArrayList) {
            writeSFixed64ListInternal(i3, (LongArrayList) list, z10);
        } else {
            writeSFixed64ListInternal(i3, list, z10);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt32(int i3, int i10) throws IOException {
        this.output.writeSInt32(i3, i10);
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt32List(int i3, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof IntArrayList) {
            writeSInt32ListInternal(i3, (IntArrayList) list, z10);
        } else {
            writeSInt32ListInternal(i3, list, z10);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt64(int i3, long j) throws IOException {
        this.output.writeSInt64(i3, j);
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt64List(int i3, List<Long> list, boolean z10) throws IOException {
        if (list instanceof LongArrayList) {
            writeSInt64ListInternal(i3, (LongArrayList) list, z10);
        } else {
            writeSInt64ListInternal(i3, list, z10);
        }
    }

    @Override // com.google.protobuf.Writer
    @Deprecated
    public void writeStartGroup(int i3) throws IOException {
        this.output.writeTag(i3, 3);
    }

    @Override // com.google.protobuf.Writer
    public void writeString(int i3, String str) throws IOException {
        this.output.writeString(i3, str);
    }

    @Override // com.google.protobuf.Writer
    public void writeStringList(int i3, List<String> list) throws IOException {
        int i10 = 0;
        if (!(list instanceof LazyStringList)) {
            while (i10 < list.size()) {
                this.output.writeString(i3, list.get(i10));
                i10++;
            }
        } else {
            LazyStringList lazyStringList = (LazyStringList) list;
            while (i10 < list.size()) {
                writeLazyString(i3, lazyStringList.getRaw(i10));
                i10++;
            }
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt32(int i3, int i10) throws IOException {
        this.output.writeUInt32(i3, i10);
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt32List(int i3, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof IntArrayList) {
            writeUInt32ListInternal(i3, (IntArrayList) list, z10);
        } else {
            writeUInt32ListInternal(i3, list, z10);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt64(int i3, long j) throws IOException {
        this.output.writeUInt64(i3, j);
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt64List(int i3, List<Long> list, boolean z10) throws IOException {
        if (list instanceof LongArrayList) {
            writeUInt64ListInternal(i3, (LongArrayList) list, z10);
        } else {
            writeUInt64ListInternal(i3, list, z10);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeGroup(int i3, Object obj, Schema schema) throws IOException {
        this.output.writeGroup(i3, (MessageLite) obj, schema);
    }

    @Override // com.google.protobuf.Writer
    public void writeMessage(int i3, Object obj, Schema schema) throws IOException {
        this.output.writeMessage(i3, (MessageLite) obj, schema);
    }

    @Override // com.google.protobuf.Writer
    public void writeGroupList(int i3, List<?> list, Schema schema) throws IOException {
        for (int i10 = 0; i10 < list.size(); i10++) {
            writeGroup(i3, list.get(i10), schema);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeMessageList(int i3, List<?> list, Schema schema) throws IOException {
        for (int i10 = 0; i10 < list.size(); i10++) {
            writeMessage(i3, list.get(i10), schema);
        }
    }

    private void writeBoolListInternal(int i3, List<Boolean> list, boolean z10) throws IOException {
        int i10 = 0;
        if (z10) {
            this.output.writeTag(i3, 2);
            int iComputeBoolSizeNoTag = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iComputeBoolSizeNoTag += CodedOutputStream.computeBoolSizeNoTag(list.get(i11).booleanValue());
            }
            this.output.writeUInt32NoTag(iComputeBoolSizeNoTag);
            while (i10 < list.size()) {
                this.output.writeBoolNoTag(list.get(i10).booleanValue());
                i10++;
            }
            return;
        }
        while (i10 < list.size()) {
            this.output.writeBool(i3, list.get(i10).booleanValue());
            i10++;
        }
    }

    private void writeDoubleListInternal(int i3, List<Double> list, boolean z10) throws IOException {
        int i10 = 0;
        if (z10) {
            this.output.writeTag(i3, 2);
            int iComputeDoubleSizeNoTag = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iComputeDoubleSizeNoTag += CodedOutputStream.computeDoubleSizeNoTag(list.get(i11).doubleValue());
            }
            this.output.writeUInt32NoTag(iComputeDoubleSizeNoTag);
            while (i10 < list.size()) {
                this.output.writeDoubleNoTag(list.get(i10).doubleValue());
                i10++;
            }
            return;
        }
        while (i10 < list.size()) {
            this.output.writeDouble(i3, list.get(i10).doubleValue());
            i10++;
        }
    }

    private void writeEnumListInternal(int i3, List<Integer> list, boolean z10) throws IOException {
        int i10 = 0;
        if (z10) {
            this.output.writeTag(i3, 2);
            int iComputeEnumSizeNoTag = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(list.get(i11).intValue());
            }
            this.output.writeUInt32NoTag(iComputeEnumSizeNoTag);
            while (i10 < list.size()) {
                this.output.writeEnumNoTag(list.get(i10).intValue());
                i10++;
            }
            return;
        }
        while (i10 < list.size()) {
            this.output.writeEnum(i3, list.get(i10).intValue());
            i10++;
        }
    }

    private void writeFixed32ListInternal(int i3, List<Integer> list, boolean z10) throws IOException {
        int i10 = 0;
        if (z10) {
            this.output.writeTag(i3, 2);
            int iComputeFixed32SizeNoTag = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iComputeFixed32SizeNoTag += CodedOutputStream.computeFixed32SizeNoTag(list.get(i11).intValue());
            }
            this.output.writeUInt32NoTag(iComputeFixed32SizeNoTag);
            while (i10 < list.size()) {
                this.output.writeFixed32NoTag(list.get(i10).intValue());
                i10++;
            }
            return;
        }
        while (i10 < list.size()) {
            this.output.writeFixed32(i3, list.get(i10).intValue());
            i10++;
        }
    }

    private void writeFixed64ListInternal(int i3, List<Long> list, boolean z10) throws IOException {
        int i10 = 0;
        if (z10) {
            this.output.writeTag(i3, 2);
            int iComputeFixed64SizeNoTag = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iComputeFixed64SizeNoTag += CodedOutputStream.computeFixed64SizeNoTag(list.get(i11).longValue());
            }
            this.output.writeUInt32NoTag(iComputeFixed64SizeNoTag);
            while (i10 < list.size()) {
                this.output.writeFixed64NoTag(list.get(i10).longValue());
                i10++;
            }
            return;
        }
        while (i10 < list.size()) {
            this.output.writeFixed64(i3, list.get(i10).longValue());
            i10++;
        }
    }

    private void writeFloatListInternal(int i3, List<Float> list, boolean z10) throws IOException {
        int i10 = 0;
        if (z10) {
            this.output.writeTag(i3, 2);
            int iComputeFloatSizeNoTag = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iComputeFloatSizeNoTag += CodedOutputStream.computeFloatSizeNoTag(list.get(i11).floatValue());
            }
            this.output.writeUInt32NoTag(iComputeFloatSizeNoTag);
            while (i10 < list.size()) {
                this.output.writeFloatNoTag(list.get(i10).floatValue());
                i10++;
            }
            return;
        }
        while (i10 < list.size()) {
            this.output.writeFloat(i3, list.get(i10).floatValue());
            i10++;
        }
    }

    private void writeInt32ListInternal(int i3, List<Integer> list, boolean z10) throws IOException {
        int i10 = 0;
        if (z10) {
            this.output.writeTag(i3, 2);
            int iComputeInt32SizeNoTag = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(list.get(i11).intValue());
            }
            this.output.writeUInt32NoTag(iComputeInt32SizeNoTag);
            while (i10 < list.size()) {
                this.output.writeInt32NoTag(list.get(i10).intValue());
                i10++;
            }
            return;
        }
        while (i10 < list.size()) {
            this.output.writeInt32(i3, list.get(i10).intValue());
            i10++;
        }
    }

    private void writeInt64ListInternal(int i3, List<Long> list, boolean z10) throws IOException {
        int i10 = 0;
        if (z10) {
            this.output.writeTag(i3, 2);
            int iComputeInt64SizeNoTag = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(list.get(i11).longValue());
            }
            this.output.writeUInt32NoTag(iComputeInt64SizeNoTag);
            while (i10 < list.size()) {
                this.output.writeInt64NoTag(list.get(i10).longValue());
                i10++;
            }
            return;
        }
        while (i10 < list.size()) {
            this.output.writeInt64(i3, list.get(i10).longValue());
            i10++;
        }
    }

    private void writeSFixed32ListInternal(int i3, List<Integer> list, boolean z10) throws IOException {
        int i10 = 0;
        if (z10) {
            this.output.writeTag(i3, 2);
            int iComputeSFixed32SizeNoTag = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iComputeSFixed32SizeNoTag += CodedOutputStream.computeSFixed32SizeNoTag(list.get(i11).intValue());
            }
            this.output.writeUInt32NoTag(iComputeSFixed32SizeNoTag);
            while (i10 < list.size()) {
                this.output.writeSFixed32NoTag(list.get(i10).intValue());
                i10++;
            }
            return;
        }
        while (i10 < list.size()) {
            this.output.writeSFixed32(i3, list.get(i10).intValue());
            i10++;
        }
    }

    private void writeSFixed64ListInternal(int i3, List<Long> list, boolean z10) throws IOException {
        int i10 = 0;
        if (z10) {
            this.output.writeTag(i3, 2);
            int iComputeSFixed64SizeNoTag = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iComputeSFixed64SizeNoTag += CodedOutputStream.computeSFixed64SizeNoTag(list.get(i11).longValue());
            }
            this.output.writeUInt32NoTag(iComputeSFixed64SizeNoTag);
            while (i10 < list.size()) {
                this.output.writeSFixed64NoTag(list.get(i10).longValue());
                i10++;
            }
            return;
        }
        while (i10 < list.size()) {
            this.output.writeSFixed64(i3, list.get(i10).longValue());
            i10++;
        }
    }

    private void writeSInt64ListInternal(int i3, List<Long> list, boolean z10) throws IOException {
        int i10 = 0;
        if (z10) {
            this.output.writeTag(i3, 2);
            int iComputeSInt64SizeNoTag = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iComputeSInt64SizeNoTag += CodedOutputStream.computeSInt64SizeNoTag(list.get(i11).longValue());
            }
            this.output.writeUInt32NoTag(iComputeSInt64SizeNoTag);
            while (i10 < list.size()) {
                this.output.writeSInt64NoTag(list.get(i10).longValue());
                i10++;
            }
            return;
        }
        while (i10 < list.size()) {
            this.output.writeSInt64(i3, list.get(i10).longValue());
            i10++;
        }
    }

    private void writeUInt64ListInternal(int i3, List<Long> list, boolean z10) throws IOException {
        int i10 = 0;
        if (z10) {
            this.output.writeTag(i3, 2);
            int iComputeUInt64SizeNoTag = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iComputeUInt64SizeNoTag += CodedOutputStream.computeUInt64SizeNoTag(list.get(i11).longValue());
            }
            this.output.writeUInt32NoTag(iComputeUInt64SizeNoTag);
            while (i10 < list.size()) {
                this.output.writeUInt64NoTag(list.get(i10).longValue());
                i10++;
            }
            return;
        }
        while (i10 < list.size()) {
            this.output.writeUInt64(i3, list.get(i10).longValue());
            i10++;
        }
    }

    public void writeSInt32ListInternal(int i3, List<Integer> list, boolean z10) throws IOException {
        int i10 = 0;
        if (z10) {
            this.output.writeTag(i3, 2);
            int iComputeSInt32SizeNoTag = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iComputeSInt32SizeNoTag += CodedOutputStream.computeSInt32SizeNoTag(list.get(i11).intValue());
            }
            this.output.writeUInt32NoTag(iComputeSInt32SizeNoTag);
            while (i10 < list.size()) {
                this.output.writeSInt32NoTag(list.get(i10).intValue());
                i10++;
            }
            return;
        }
        while (i10 < list.size()) {
            this.output.writeSInt32(i3, list.get(i10).intValue());
            i10++;
        }
    }

    public void writeUInt32ListInternal(int i3, List<Integer> list, boolean z10) throws IOException {
        int i10 = 0;
        if (z10) {
            this.output.writeTag(i3, 2);
            int iComputeUInt32SizeNoTag = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(list.get(i11).intValue());
            }
            this.output.writeUInt32NoTag(iComputeUInt32SizeNoTag);
            while (i10 < list.size()) {
                this.output.writeUInt32NoTag(list.get(i10).intValue());
                i10++;
            }
            return;
        }
        while (i10 < list.size()) {
            this.output.writeUInt32(i3, list.get(i10).intValue());
            i10++;
        }
    }
}
