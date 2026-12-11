package com.google.common.collect;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class CompactLinkedHashMap<K, V> extends CompactHashMap<K, V> {
    private static final int ENDPOINT = -2;
    private final boolean accessOrder;
    private transient int firstEntry;
    private transient int lastEntry;
    transient long[] links;

    public CompactLinkedHashMap() {
        this(3);
    }

    public static <K, V> CompactLinkedHashMap<K, V> create() {
        return new CompactLinkedHashMap<>();
    }

    public static <K, V> CompactLinkedHashMap<K, V> createWithExpectedSize(int i3) {
        return new CompactLinkedHashMap<>(i3);
    }

    private int getPredecessor(int i3) {
        return ((int) (link(i3) >>> 32)) - 1;
    }

    private long link(int i3) {
        return requireLinks()[i3];
    }

    private long[] requireLinks() {
        long[] jArr = this.links;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    private void setLink(int i3, long j) {
        requireLinks()[i3] = j;
    }

    private void setPredecessor(int i3, int i10) {
        setLink(i3, (link(i3) & 4294967295L) | (((long) (i10 + 1)) << 32));
    }

    private void setSucceeds(int i3, int i10) {
        if (i3 == -2) {
            this.firstEntry = i10;
        } else {
            setSuccessor(i3, i10);
        }
        if (i10 == -2) {
            this.lastEntry = i3;
        } else {
            setPredecessor(i10, i3);
        }
    }

    private void setSuccessor(int i3, int i10) {
        setLink(i3, (link(i3) & (-4294967296L)) | (((long) (i10 + 1)) & 4294967295L));
    }

    @Override // com.google.common.collect.CompactHashMap
    public void accessEntry(int i3) {
        if (this.accessOrder) {
            setSucceeds(getPredecessor(i3), getSuccessor(i3));
            setSucceeds(this.lastEntry, i3);
            setSucceeds(i3, -2);
            incrementModCount();
        }
    }

    @Override // com.google.common.collect.CompactHashMap
    public int adjustAfterRemove(int i3, int i10) {
        return i3 >= size() ? i10 : i3;
    }

    @Override // com.google.common.collect.CompactHashMap
    public int allocArrays() {
        int iAllocArrays = super.allocArrays();
        this.links = new long[iAllocArrays];
        return iAllocArrays;
    }

    @Override // com.google.common.collect.CompactHashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        this.firstEntry = -2;
        this.lastEntry = -2;
        long[] jArr = this.links;
        if (jArr != null) {
            Arrays.fill(jArr, 0, size(), 0L);
        }
        super.clear();
    }

    @Override // com.google.common.collect.CompactHashMap
    public Map<K, V> convertToHashFloodingResistantImplementation() {
        Map<K, V> mapConvertToHashFloodingResistantImplementation = super.convertToHashFloodingResistantImplementation();
        this.links = null;
        return mapConvertToHashFloodingResistantImplementation;
    }

    @Override // com.google.common.collect.CompactHashMap
    public Map<K, V> createHashFloodingResistantDelegate(int i3) {
        return new LinkedHashMap(i3, 1.0f, this.accessOrder);
    }

    @Override // com.google.common.collect.CompactHashMap
    public int firstEntryIndex() {
        return this.firstEntry;
    }

    @Override // com.google.common.collect.CompactHashMap
    public int getSuccessor(int i3) {
        return ((int) link(i3)) - 1;
    }

    @Override // com.google.common.collect.CompactHashMap
    public void init(int i3) {
        super.init(i3);
        this.firstEntry = -2;
        this.lastEntry = -2;
    }

    @Override // com.google.common.collect.CompactHashMap
    public void insertEntry(int i3, K k, V v3, int i10, int i11) {
        super.insertEntry(i3, k, v3, i10, i11);
        setSucceeds(this.lastEntry, i3);
        setSucceeds(i3, -2);
    }

    @Override // com.google.common.collect.CompactHashMap
    public void moveLastEntry(int i3, int i10) {
        int size = size() - 1;
        super.moveLastEntry(i3, i10);
        setSucceeds(getPredecessor(i3), getSuccessor(i3));
        if (i3 < size) {
            setSucceeds(getPredecessor(size), i3);
            setSucceeds(i3, getSuccessor(size));
        }
        setLink(size, 0L);
    }

    @Override // com.google.common.collect.CompactHashMap
    public void resizeEntries(int i3) {
        super.resizeEntries(i3);
        this.links = Arrays.copyOf(requireLinks(), i3);
    }

    public CompactLinkedHashMap(int i3) {
        this(i3, false);
    }

    public CompactLinkedHashMap(int i3, boolean z10) {
        super(i3);
        this.accessOrder = z10;
    }
}
