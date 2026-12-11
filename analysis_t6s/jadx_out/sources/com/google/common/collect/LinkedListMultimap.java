package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class LinkedListMultimap<K, V> extends B implements Y1, Serializable {
    private static final long serialVersionUID = 0;
    private transient V1 head;
    private transient Map<K, U1> keyToKeyList;
    private transient int modCount;
    private transient int size;
    private transient V1 tail;

    private LinkedListMultimap(int i3) {
        this.keyToKeyList = CompactHashMap.createWithExpectedSize(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V1 addNode(K k, V v3, V1 v1) {
        V1 v8 = new V1(k, v3);
        if (this.head == null) {
            this.tail = v8;
            this.head = v8;
            this.keyToKeyList.put(k, new U1(v8));
            this.modCount++;
        } else if (v1 == null) {
            V1 v10 = this.tail;
            Objects.requireNonNull(v10);
            v10.c = v8;
            v8.f21761d = this.tail;
            this.tail = v8;
            U1 u3 = this.keyToKeyList.get(k);
            if (u3 == null) {
                this.keyToKeyList.put(k, new U1(v8));
                this.modCount++;
            } else {
                u3.c++;
                V1 v11 = u3.f21754b;
                v11.f21762e = v8;
                v8.f21763f = v11;
                u3.f21754b = v8;
            }
        } else {
            U1 u5 = this.keyToKeyList.get(k);
            Objects.requireNonNull(u5);
            u5.c++;
            v8.f21761d = v1.f21761d;
            v8.f21763f = v1.f21763f;
            v8.c = v1;
            v8.f21762e = v1;
            V1 v12 = v1.f21763f;
            if (v12 == null) {
                u5.f21753a = v8;
            } else {
                v12.f21762e = v8;
            }
            V1 v13 = v1.f21761d;
            if (v13 == null) {
                this.head = v8;
            } else {
                v13.c = v8;
            }
            v1.f21761d = v8;
            v1.f21763f = v8;
        }
        this.size++;
        return v8;
    }

    public static <K, V> LinkedListMultimap<K, V> create() {
        return new LinkedListMultimap<>();
    }

    private List<V> getCopy(K k) {
        return Collections.unmodifiableList(AbstractC1187a2.O(new X1(this, k)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.keyToKeyList = CompactLinkedHashMap.create();
        int i3 = objectInputStream.readInt();
        for (int i10 = 0; i10 < i3; i10++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAllNodes(K k) {
        AbstractC1187a2.s(new X1(this, k));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeNode(V1 v1) {
        V1 v3 = v1.f21761d;
        Object obj = v1.f21759a;
        if (v3 != null) {
            v3.c = v1.c;
        } else {
            this.head = v1.c;
        }
        V1 v8 = v1.c;
        if (v8 != null) {
            v8.f21761d = v3;
        } else {
            this.tail = v3;
        }
        if (v1.f21763f == null && v1.f21762e == null) {
            U1 u1Remove = this.keyToKeyList.remove(obj);
            Objects.requireNonNull(u1Remove);
            u1Remove.c = 0;
            this.modCount++;
        } else {
            U1 u3 = this.keyToKeyList.get(obj);
            Objects.requireNonNull(u3);
            u3.c--;
            V1 v10 = v1.f21763f;
            if (v10 == null) {
                V1 v11 = v1.f21762e;
                Objects.requireNonNull(v11);
                u3.f21753a = v11;
            } else {
                v10.f21762e = v1.f21762e;
            }
            V1 v12 = v1.f21762e;
            if (v12 == null) {
                V1 v13 = v1.f21763f;
                Objects.requireNonNull(v13);
                u3.f21754b = v13;
            } else {
                v12.f21763f = v1.f21763f;
            }
        }
        this.size--;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        for (Map.Entry<K, V> entry : entries()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.T2
    public void clear() {
        this.head = null;
        this.tail = null;
        this.keyToKeyList.clear();
        this.size = 0;
        this.modCount++;
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public /* bridge */ /* synthetic */ boolean containsEntry(Object obj, Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.T2
    public boolean containsKey(Object obj) {
        return this.keyToKeyList.containsKey(obj);
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // com.google.common.collect.B
    public Map<K, Collection<V>> createAsMap() {
        return new O3(this);
    }

    @Override // com.google.common.collect.B
    public Set<K> createKeySet() {
        return new G3(this, 1);
    }

    @Override // com.google.common.collect.B
    public InterfaceC1208e3 createKeys() {
        return new Z2(this);
    }

    @Override // com.google.common.collect.B
    public Iterator<Map.Entry<K, V>> entryIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public boolean isEmpty() {
        return this.head == null;
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public /* bridge */ /* synthetic */ InterfaceC1208e3 keys() {
        return super.keys();
    }

    @Override // com.google.common.collect.T2
    public boolean put(K k, V v3) {
        addNode(k, v3, null);
        return true;
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public /* bridge */ /* synthetic */ boolean putAll(T2 t3) {
        return super.putAll(t3);
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // com.google.common.collect.T2
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.B
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public static <K, V> LinkedListMultimap<K, V> create(int i3) {
        return new LinkedListMultimap<>(i3);
    }

    @Override // com.google.common.collect.B
    public List<Map.Entry<K, V>> createEntries() {
        return new S1(this, 0);
    }

    @Override // com.google.common.collect.B
    public List<V> createValues() {
        return new S1(this, 1);
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public List<Map.Entry<K, V>> entries() {
        return (List) super.entries();
    }

    @Override // com.google.common.collect.T2
    public List<V> get(K k) {
        return new R1(this, k);
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public /* bridge */ /* synthetic */ boolean putAll(Object obj, Iterable iterable) {
        return super.putAll(obj, iterable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.T2
    public List<V> removeAll(Object obj) {
        List<V> copy = getCopy(obj);
        removeAllNodes(obj);
        return copy;
    }

    @Override // com.google.common.collect.T2
    public List<V> replaceValues(K k, Iterable<? extends V> iterable) {
        List<V> copy = getCopy(k);
        X1 x1 = new X1(this, k);
        Iterator<? extends V> it = iterable.iterator();
        while (x1.hasNext() && it.hasNext()) {
            x1.next();
            x1.set(it.next());
        }
        while (x1.hasNext()) {
            x1.next();
            x1.remove();
        }
        while (it.hasNext()) {
            x1.add(it.next());
        }
        return copy;
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public List<V> values() {
        return (List) super.values();
    }

    public static <K, V> LinkedListMultimap<K, V> create(T2 t3) {
        return new LinkedListMultimap<>(t3);
    }

    public LinkedListMultimap() {
        this(12);
    }

    private LinkedListMultimap(T2 t3) {
        this(t3.keySet().size());
        putAll(t3);
    }
}
