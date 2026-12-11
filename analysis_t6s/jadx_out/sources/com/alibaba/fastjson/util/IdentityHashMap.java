package com.alibaba.fastjson.util;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class IdentityHashMap<K, V> {
    public static final int DEFAULT_SIZE = 8192;
    private final Entry<K, V>[] buckets;
    private final int indexMask;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Entry<K, V> {
        public final int hashCode;
        public final K key;
        public final Entry<K, V> next;
        public V value;

        public Entry(K k, V v3, int i3, Entry<K, V> entry) {
            this.key = k;
            this.value = v3;
            this.next = entry;
            this.hashCode = i3;
        }
    }

    public IdentityHashMap() {
        this(8192);
    }

    public void clear() {
        Arrays.fill(this.buckets, (Object) null);
    }

    public Class findClass(String str) {
        int i3 = 0;
        while (true) {
            Entry<K, V>[] entryArr = this.buckets;
            if (i3 >= entryArr.length) {
                return null;
            }
            Entry<K, V> entry = entryArr[i3];
            if (entry != null) {
                for (Entry<K, V> entry2 = entry; entry2 != null; entry2 = entry2.next) {
                    K k = entry.key;
                    if (k instanceof Class) {
                        Class cls = (Class) k;
                        if (cls.getName().equals(str)) {
                            return cls;
                        }
                    }
                }
            }
            i3++;
        }
    }

    public final V get(K k) {
        for (Entry<K, V> entry = this.buckets[System.identityHashCode(k) & this.indexMask]; entry != null; entry = entry.next) {
            if (k == entry.key) {
                return entry.value;
            }
        }
        return null;
    }

    public boolean put(K k, V v3) {
        int iIdentityHashCode = System.identityHashCode(k);
        int i3 = this.indexMask & iIdentityHashCode;
        for (Entry<K, V> entry = this.buckets[i3]; entry != null; entry = entry.next) {
            if (k == entry.key) {
                entry.value = v3;
                return true;
            }
        }
        this.buckets[i3] = new Entry<>(k, v3, iIdentityHashCode, this.buckets[i3]);
        return false;
    }

    public int size() {
        int i3 = 0;
        for (Entry<K, V> entry : this.buckets) {
            for (; entry != null; entry = entry.next) {
                i3++;
            }
        }
        return i3;
    }

    public IdentityHashMap(int i3) {
        this.indexMask = i3 - 1;
        this.buckets = new Entry[i3];
    }
}
