package io.netty.handler.codec;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import io.netty.handler.codec.Headers;
import io.netty.util.HashingStrategy;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class DefaultHeaders<K, V, T extends Headers<K, V, T>> implements Headers<K, V, T> {
    static final int HASH_CODE_SEED = -1028477387;
    private final HeaderEntry<K, V>[] entries;
    private final byte hashMask;
    private final HashingStrategy<K> hashingStrategy;
    protected final HeaderEntry<K, V> head;
    private final NameValidator<K> nameValidator;
    int size;
    private final ValueConverter<V> valueConverter;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class HeaderIterator implements Iterator<Map.Entry<K, V>> {
        private HeaderEntry<K, V> current;

        private HeaderIterator() {
            this.current = DefaultHeaders.this.head;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.current.after != DefaultHeaders.this.head;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("read only");
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            HeaderEntry<K, V> headerEntry = this.current.after;
            this.current = headerEntry;
            if (headerEntry != DefaultHeaders.this.head) {
                return headerEntry;
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface NameValidator<K> {
        public static final NameValidator NOT_NULL = new NameValidator() { // from class: io.netty.handler.codec.DefaultHeaders.NameValidator.1
            @Override // io.netty.handler.codec.DefaultHeaders.NameValidator
            public void validateName(Object obj) {
                ObjectUtil.checkNotNull(obj, "name");
            }
        };

        void validateName(K k);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class ValueIterator implements Iterator<V> {
        private final int hash;
        private final K name;
        private HeaderEntry<K, V> next;

        public ValueIterator(K k) {
            this.name = (K) ObjectUtil.checkNotNull(k, "name");
            int iHashCode = DefaultHeaders.this.hashingStrategy.hashCode(k);
            this.hash = iHashCode;
            calculateNext(DefaultHeaders.this.entries[DefaultHeaders.this.index(iHashCode)]);
        }

        private void calculateNext(HeaderEntry<K, V> headerEntry) {
            while (headerEntry != null) {
                if (headerEntry.hash == this.hash && DefaultHeaders.this.hashingStrategy.equals(this.name, headerEntry.key)) {
                    this.next = headerEntry;
                    return;
                }
                headerEntry = headerEntry.next;
            }
            this.next = null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.next != null;
        }

        @Override // java.util.Iterator
        public V next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            HeaderEntry<K, V> headerEntry = this.next;
            calculateNext(headerEntry.next);
            return headerEntry.value;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("read only");
        }
    }

    public DefaultHeaders(ValueConverter<V> valueConverter) {
        this(HashingStrategy.JAVA_HASHER, valueConverter);
    }

    private void add0(int i3, int i10, K k, V v3) {
        HeaderEntry<K, V>[] headerEntryArr = this.entries;
        headerEntryArr[i10] = newHeaderEntry(i3, k, v3, headerEntryArr[i10]);
        this.size++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int index(int i3) {
        return i3 & this.hashMask;
    }

    private V remove0(int i3, int i10, K k) {
        HeaderEntry<K, V> headerEntry = this.entries[i10];
        V v3 = null;
        if (headerEntry == null) {
            return null;
        }
        for (HeaderEntry<K, V> headerEntry2 = headerEntry.next; headerEntry2 != null; headerEntry2 = headerEntry.next) {
            if (headerEntry2.hash == i3 && this.hashingStrategy.equals(k, headerEntry2.key)) {
                v3 = headerEntry2.value;
                headerEntry.next = headerEntry2.next;
                headerEntry2.remove();
                this.size--;
            } else {
                headerEntry = headerEntry2;
            }
        }
        HeaderEntry<K, V> headerEntry3 = this.entries[i10];
        if (headerEntry3.hash == i3 && this.hashingStrategy.equals(k, headerEntry3.key)) {
            if (v3 == null) {
                v3 = headerEntry3.value;
            }
            this.entries[i10] = headerEntry3.next;
            headerEntry3.remove();
            this.size--;
        }
        return v3;
    }

    @Override // io.netty.handler.codec.Headers
    public T add(K k, V v3) {
        this.nameValidator.validateName(k);
        ObjectUtil.checkNotNull(v3, TmpConstant.PROPERTY_VALUE);
        int iHashCode = this.hashingStrategy.hashCode(k);
        add0(iHashCode, index(iHashCode), k, v3);
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T addBoolean(K k, boolean z10) {
        return (T) add(k, this.valueConverter.convertBoolean(z10));
    }

    @Override // io.netty.handler.codec.Headers
    public T addByte(K k, byte b10) {
        return (T) add(k, this.valueConverter.convertByte(b10));
    }

    @Override // io.netty.handler.codec.Headers
    public T addChar(K k, char c) {
        return (T) add(k, this.valueConverter.convertChar(c));
    }

    @Override // io.netty.handler.codec.Headers
    public T addDouble(K k, double d10) {
        return (T) add(k, this.valueConverter.convertDouble(d10));
    }

    @Override // io.netty.handler.codec.Headers
    public T addFloat(K k, float f10) {
        return (T) add(k, this.valueConverter.convertFloat(f10));
    }

    public void addImpl(Headers<? extends K, ? extends V, ?> headers) {
        if (!(headers instanceof DefaultHeaders)) {
            for (Map.Entry<? extends K, ? extends V> entry : headers) {
                add(entry.getKey(), entry.getValue());
            }
            return;
        }
        DefaultHeaders defaultHeaders = (DefaultHeaders) headers;
        HeaderEntry<K, V> headerEntry = defaultHeaders.head.after;
        if (defaultHeaders.hashingStrategy == this.hashingStrategy && defaultHeaders.nameValidator == this.nameValidator) {
            while (headerEntry != defaultHeaders.head) {
                int i3 = headerEntry.hash;
                add0(i3, index(i3), headerEntry.key, headerEntry.value);
                headerEntry = headerEntry.after;
            }
        } else {
            while (headerEntry != defaultHeaders.head) {
                add(headerEntry.key, headerEntry.value);
                headerEntry = headerEntry.after;
            }
        }
    }

    @Override // io.netty.handler.codec.Headers
    public T addInt(K k, int i3) {
        return (T) add(k, this.valueConverter.convertInt(i3));
    }

    @Override // io.netty.handler.codec.Headers
    public T addLong(K k, long j) {
        return (T) add(k, this.valueConverter.convertLong(j));
    }

    @Override // io.netty.handler.codec.Headers
    public T addObject(K k, Object obj) {
        return (T) add(k, this.valueConverter.convertObject(ObjectUtil.checkNotNull(obj, TmpConstant.PROPERTY_VALUE)));
    }

    @Override // io.netty.handler.codec.Headers
    public T addShort(K k, short s10) {
        return (T) add(k, this.valueConverter.convertShort(s10));
    }

    @Override // io.netty.handler.codec.Headers
    public T addTimeMillis(K k, long j) {
        return (T) add(k, this.valueConverter.convertTimeMillis(j));
    }

    @Override // io.netty.handler.codec.Headers
    public T clear() {
        Arrays.fill(this.entries, (Object) null);
        HeaderEntry<K, V> headerEntry = this.head;
        headerEntry.after = headerEntry;
        headerEntry.before = headerEntry;
        this.size = 0;
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public boolean contains(K k) {
        return get(k) != null;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsBoolean(K k, boolean z10) {
        return contains(k, this.valueConverter.convertBoolean(z10));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsByte(K k, byte b10) {
        return contains(k, this.valueConverter.convertByte(b10));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsChar(K k, char c) {
        return contains(k, this.valueConverter.convertChar(c));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsDouble(K k, double d10) {
        return contains(k, this.valueConverter.convertDouble(d10));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsFloat(K k, float f10) {
        return contains(k, this.valueConverter.convertFloat(f10));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsInt(K k, int i3) {
        return contains(k, this.valueConverter.convertInt(i3));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsLong(K k, long j) {
        return contains(k, this.valueConverter.convertLong(j));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsObject(K k, Object obj) {
        return contains(k, this.valueConverter.convertObject(ObjectUtil.checkNotNull(obj, TmpConstant.PROPERTY_VALUE)));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsShort(K k, short s10) {
        return contains(k, this.valueConverter.convertShort(s10));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsTimeMillis(K k, long j) {
        return contains(k, this.valueConverter.convertTimeMillis(j));
    }

    public DefaultHeaders<K, V, T> copy() {
        DefaultHeaders<K, V, T> defaultHeaders = new DefaultHeaders<>(this.hashingStrategy, this.valueConverter, this.nameValidator, this.entries.length);
        defaultHeaders.addImpl(this);
        return defaultHeaders;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Headers) {
            return equals((Headers) obj, HashingStrategy.JAVA_HASHER);
        }
        return false;
    }

    @Override // io.netty.handler.codec.Headers
    public V get(K k) {
        ObjectUtil.checkNotNull(k, "name");
        int iHashCode = this.hashingStrategy.hashCode(k);
        V v3 = null;
        for (HeaderEntry<K, V> headerEntry = this.entries[index(iHashCode)]; headerEntry != null; headerEntry = headerEntry.next) {
            if (headerEntry.hash == iHashCode && this.hashingStrategy.equals(k, headerEntry.key)) {
                v3 = headerEntry.value;
            }
        }
        return v3;
    }

    @Override // io.netty.handler.codec.Headers
    public List<V> getAll(K k) {
        ObjectUtil.checkNotNull(k, "name");
        LinkedList linkedList = new LinkedList();
        int iHashCode = this.hashingStrategy.hashCode(k);
        for (HeaderEntry<K, V> headerEntry = this.entries[index(iHashCode)]; headerEntry != null; headerEntry = headerEntry.next) {
            if (headerEntry.hash == iHashCode && this.hashingStrategy.equals(k, headerEntry.key)) {
                linkedList.addFirst(headerEntry.getValue());
            }
        }
        return linkedList;
    }

    @Override // io.netty.handler.codec.Headers
    public List<V> getAllAndRemove(K k) {
        List<V> all = getAll(k);
        remove(k);
        return all;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.handler.codec.Headers
    public V getAndRemove(K k) {
        int iHashCode = this.hashingStrategy.hashCode(k);
        return (V) remove0(iHashCode, index(iHashCode), ObjectUtil.checkNotNull(k, "name"));
    }

    @Override // io.netty.handler.codec.Headers
    public Boolean getBoolean(K k) {
        V v3 = get(k);
        if (v3 != null) {
            try {
                return Boolean.valueOf(this.valueConverter.convertToBoolean(v3));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Boolean getBooleanAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Boolean.valueOf(this.valueConverter.convertToBoolean(andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Byte getByte(K k) {
        V v3 = get(k);
        if (v3 != null) {
            try {
                return Byte.valueOf(this.valueConverter.convertToByte(v3));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Byte getByteAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Byte.valueOf(this.valueConverter.convertToByte(andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Character getChar(K k) {
        V v3 = get(k);
        if (v3 != null) {
            try {
                return Character.valueOf(this.valueConverter.convertToChar(v3));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Character getCharAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Character.valueOf(this.valueConverter.convertToChar(andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Double getDouble(K k) {
        V v3 = get(k);
        if (v3 != null) {
            try {
                return Double.valueOf(this.valueConverter.convertToDouble(v3));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Double getDoubleAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Double.valueOf(this.valueConverter.convertToDouble(andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Float getFloat(K k) {
        V v3 = get(k);
        if (v3 != null) {
            try {
                return Float.valueOf(this.valueConverter.convertToFloat(v3));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Float getFloatAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Float.valueOf(this.valueConverter.convertToFloat(andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Integer getInt(K k) {
        V v3 = get(k);
        if (v3 != null) {
            try {
                return Integer.valueOf(this.valueConverter.convertToInt(v3));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Integer getIntAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Integer.valueOf(this.valueConverter.convertToInt(andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Long getLong(K k) {
        V v3 = get(k);
        if (v3 != null) {
            try {
                return Long.valueOf(this.valueConverter.convertToLong(v3));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Long getLongAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Long.valueOf(this.valueConverter.convertToLong(andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Short getShort(K k) {
        V v3 = get(k);
        if (v3 != null) {
            try {
                return Short.valueOf(this.valueConverter.convertToShort(v3));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Short getShortAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Short.valueOf(this.valueConverter.convertToShort(andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Long getTimeMillis(K k) {
        V v3 = get(k);
        if (v3 != null) {
            try {
                return Long.valueOf(this.valueConverter.convertToTimeMillis(v3));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Long getTimeMillisAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Long.valueOf(this.valueConverter.convertToTimeMillis(andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    public int hashCode() {
        return hashCode(HashingStrategy.JAVA_HASHER);
    }

    @Override // io.netty.handler.codec.Headers
    public boolean isEmpty() {
        HeaderEntry<K, V> headerEntry = this.head;
        return headerEntry == headerEntry.after;
    }

    @Override // io.netty.handler.codec.Headers, java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        return new HeaderIterator();
    }

    @Override // io.netty.handler.codec.Headers
    public Set<K> names() {
        if (isEmpty()) {
            return Collections.EMPTY_SET;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(size());
        for (HeaderEntry<K, V> headerEntry = this.head.after; headerEntry != this.head; headerEntry = headerEntry.after) {
            linkedHashSet.add(headerEntry.getKey());
        }
        return linkedHashSet;
    }

    public HeaderEntry<K, V> newHeaderEntry(int i3, K k, V v3, HeaderEntry<K, V> headerEntry) {
        return new HeaderEntry<>(i3, k, v3, headerEntry, this.head);
    }

    @Override // io.netty.handler.codec.Headers
    public boolean remove(K k) {
        return getAndRemove(k) != null;
    }

    @Override // io.netty.handler.codec.Headers
    public T set(K k, V v3) {
        this.nameValidator.validateName(k);
        ObjectUtil.checkNotNull(v3, TmpConstant.PROPERTY_VALUE);
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k);
        add0(iHashCode, iIndex, k, v3);
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T setAll(Headers<? extends K, ? extends V, ?> headers) {
        if (headers != this) {
            Iterator<? extends K> it = headers.names().iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            addImpl(headers);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T setBoolean(K k, boolean z10) {
        return (T) set(k, this.valueConverter.convertBoolean(z10));
    }

    @Override // io.netty.handler.codec.Headers
    public T setByte(K k, byte b10) {
        return (T) set(k, this.valueConverter.convertByte(b10));
    }

    @Override // io.netty.handler.codec.Headers
    public T setChar(K k, char c) {
        return (T) set(k, this.valueConverter.convertChar(c));
    }

    @Override // io.netty.handler.codec.Headers
    public T setDouble(K k, double d10) {
        return (T) set(k, this.valueConverter.convertDouble(d10));
    }

    @Override // io.netty.handler.codec.Headers
    public T setFloat(K k, float f10) {
        return (T) set(k, this.valueConverter.convertFloat(f10));
    }

    @Override // io.netty.handler.codec.Headers
    public T setInt(K k, int i3) {
        return (T) set(k, this.valueConverter.convertInt(i3));
    }

    @Override // io.netty.handler.codec.Headers
    public T setLong(K k, long j) {
        return (T) set(k, this.valueConverter.convertLong(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.handler.codec.Headers
    public T setObject(K k, Object obj) {
        ObjectUtil.checkNotNull(obj, TmpConstant.PROPERTY_VALUE);
        return (T) set(k, ObjectUtil.checkNotNull(this.valueConverter.convertObject(obj), "convertedValue"));
    }

    @Override // io.netty.handler.codec.Headers
    public T setShort(K k, short s10) {
        return (T) set(k, this.valueConverter.convertShort(s10));
    }

    @Override // io.netty.handler.codec.Headers
    public T setTimeMillis(K k, long j) {
        return (T) set(k, this.valueConverter.convertTimeMillis(j));
    }

    @Override // io.netty.handler.codec.Headers
    public int size() {
        return this.size;
    }

    public String toString() {
        return HeadersUtils.toString(getClass(), iterator(), size());
    }

    public ValueConverter<V> valueConverter() {
        return this.valueConverter;
    }

    public Iterator<V> valueIterator(K k) {
        return new ValueIterator(k);
    }

    public DefaultHeaders(ValueConverter<V> valueConverter, NameValidator<K> nameValidator) {
        this(HashingStrategy.JAVA_HASHER, valueConverter, nameValidator);
    }

    @Override // io.netty.handler.codec.Headers
    public T addObject(K k, Iterable<?> iterable) {
        Iterator<?> it = iterable.iterator();
        while (it.hasNext()) {
            addObject(k, it.next());
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public boolean contains(K k, V v3) {
        return contains(k, v3, HashingStrategy.JAVA_HASHER);
    }

    public final int hashCode(HashingStrategy<V> hashingStrategy) {
        int i3 = HASH_CODE_SEED;
        for (K k : names()) {
            int iHashCode = this.hashingStrategy.hashCode(k) + (i3 * 31);
            List<V> all = getAll(k);
            for (int i10 = 0; i10 < all.size(); i10++) {
                iHashCode = (iHashCode * 31) + hashingStrategy.hashCode(all.get(i10));
            }
            i3 = iHashCode;
        }
        return i3;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class HeaderEntry<K, V> implements Map.Entry<K, V> {
        protected HeaderEntry<K, V> after;
        protected HeaderEntry<K, V> before;
        protected final int hash;
        protected final K key;
        protected HeaderEntry<K, V> next;
        protected V value;

        public HeaderEntry(int i3, K k) {
            this.hash = i3;
            this.key = k;
        }

        public final HeaderEntry<K, V> after() {
            return this.after;
        }

        public final HeaderEntry<K, V> before() {
            return this.before;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (getKey() != null ? getKey().equals(entry.getKey()) : entry.getKey() == null) {
                if (getValue() == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (getValue().equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.key;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v3 = this.value;
            return iHashCode ^ (v3 != null ? v3.hashCode() : 0);
        }

        public final void pointNeighborsToThis() {
            this.before.after = this;
            this.after.before = this;
        }

        public void remove() {
            HeaderEntry<K, V> headerEntry = this.before;
            headerEntry.after = this.after;
            this.after.before = headerEntry;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v3) {
            ObjectUtil.checkNotNull(v3, TmpConstant.PROPERTY_VALUE);
            V v8 = this.value;
            this.value = v3;
            return v8;
        }

        public final String toString() {
            return this.key.toString() + '=' + this.value.toString();
        }

        public HeaderEntry(int i3, K k, V v3, HeaderEntry<K, V> headerEntry, HeaderEntry<K, V> headerEntry2) {
            this.hash = i3;
            this.key = k;
            this.value = v3;
            this.next = headerEntry;
            this.after = headerEntry2;
            this.before = headerEntry2.before;
            pointNeighborsToThis();
        }

        public HeaderEntry() {
            this.hash = -1;
            this.key = null;
            this.after = this;
            this.before = this;
        }
    }

    public DefaultHeaders(HashingStrategy<K> hashingStrategy, ValueConverter<V> valueConverter) {
        this(hashingStrategy, valueConverter, NameValidator.NOT_NULL);
    }

    public final boolean contains(K k, V v3, HashingStrategy<? super V> hashingStrategy) {
        ObjectUtil.checkNotNull(k, "name");
        int iHashCode = this.hashingStrategy.hashCode(k);
        for (HeaderEntry<K, V> headerEntry = this.entries[index(iHashCode)]; headerEntry != null; headerEntry = headerEntry.next) {
            if (headerEntry.hash == iHashCode && this.hashingStrategy.equals(k, headerEntry.key) && hashingStrategy.equals(v3, headerEntry.value)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Headers<K, V, ?> headers, HashingStrategy<V> hashingStrategy) {
        if (headers.size() != size()) {
            return false;
        }
        if (this == headers) {
            return true;
        }
        for (K k : names()) {
            List<V> all = headers.getAll(k);
            List<V> all2 = getAll(k);
            if (all.size() != all2.size()) {
                return false;
            }
            for (int i3 = 0; i3 < all.size(); i3++) {
                if (!hashingStrategy.equals(all.get(i3), all2.get(i3))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // io.netty.handler.codec.Headers
    public V getAndRemove(K k, V v3) {
        V andRemove = getAndRemove(k);
        return andRemove == null ? v3 : andRemove;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean getBoolean(K k, boolean z10) {
        Boolean bool = getBoolean(k);
        return bool != null ? bool.booleanValue() : z10;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean getBooleanAndRemove(K k, boolean z10) {
        Boolean booleanAndRemove = getBooleanAndRemove(k);
        return booleanAndRemove != null ? booleanAndRemove.booleanValue() : z10;
    }

    @Override // io.netty.handler.codec.Headers
    public byte getByte(K k, byte b10) {
        Byte b11 = getByte(k);
        return b11 != null ? b11.byteValue() : b10;
    }

    @Override // io.netty.handler.codec.Headers
    public byte getByteAndRemove(K k, byte b10) {
        Byte byteAndRemove = getByteAndRemove(k);
        return byteAndRemove != null ? byteAndRemove.byteValue() : b10;
    }

    @Override // io.netty.handler.codec.Headers
    public char getChar(K k, char c) {
        Character ch = getChar(k);
        return ch != null ? ch.charValue() : c;
    }

    @Override // io.netty.handler.codec.Headers
    public char getCharAndRemove(K k, char c) {
        Character charAndRemove = getCharAndRemove(k);
        return charAndRemove != null ? charAndRemove.charValue() : c;
    }

    @Override // io.netty.handler.codec.Headers
    public double getDouble(K k, double d10) {
        Double d11 = getDouble(k);
        return d11 != null ? d11.doubleValue() : d10;
    }

    @Override // io.netty.handler.codec.Headers
    public double getDoubleAndRemove(K k, double d10) {
        Double doubleAndRemove = getDoubleAndRemove(k);
        return doubleAndRemove != null ? doubleAndRemove.doubleValue() : d10;
    }

    @Override // io.netty.handler.codec.Headers
    public float getFloat(K k, float f10) {
        Float f11 = getFloat(k);
        return f11 != null ? f11.floatValue() : f10;
    }

    @Override // io.netty.handler.codec.Headers
    public float getFloatAndRemove(K k, float f10) {
        Float floatAndRemove = getFloatAndRemove(k);
        return floatAndRemove != null ? floatAndRemove.floatValue() : f10;
    }

    @Override // io.netty.handler.codec.Headers
    public int getInt(K k, int i3) {
        Integer num = getInt(k);
        return num != null ? num.intValue() : i3;
    }

    @Override // io.netty.handler.codec.Headers
    public int getIntAndRemove(K k, int i3) {
        Integer intAndRemove = getIntAndRemove(k);
        return intAndRemove != null ? intAndRemove.intValue() : i3;
    }

    @Override // io.netty.handler.codec.Headers
    public long getLong(K k, long j) {
        Long l3 = getLong(k);
        return l3 != null ? l3.longValue() : j;
    }

    @Override // io.netty.handler.codec.Headers
    public long getLongAndRemove(K k, long j) {
        Long longAndRemove = getLongAndRemove(k);
        return longAndRemove != null ? longAndRemove.longValue() : j;
    }

    @Override // io.netty.handler.codec.Headers
    public short getShort(K k, short s10) {
        Short sh = getShort(k);
        return sh != null ? sh.shortValue() : s10;
    }

    @Override // io.netty.handler.codec.Headers
    public short getShortAndRemove(K k, short s10) {
        Short shortAndRemove = getShortAndRemove(k);
        return shortAndRemove != null ? shortAndRemove.shortValue() : s10;
    }

    @Override // io.netty.handler.codec.Headers
    public long getTimeMillis(K k, long j) {
        Long timeMillis = getTimeMillis(k);
        return timeMillis != null ? timeMillis.longValue() : j;
    }

    @Override // io.netty.handler.codec.Headers
    public long getTimeMillisAndRemove(K k, long j) {
        Long timeMillisAndRemove = getTimeMillisAndRemove(k);
        return timeMillisAndRemove != null ? timeMillisAndRemove.longValue() : j;
    }

    public DefaultHeaders(HashingStrategy<K> hashingStrategy, ValueConverter<V> valueConverter, NameValidator<K> nameValidator) {
        this(hashingStrategy, valueConverter, nameValidator, 16);
    }

    @Override // io.netty.handler.codec.Headers
    public T setObject(K k, Iterable<?> iterable) {
        Object next;
        this.nameValidator.validateName(k);
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k);
        Iterator<?> it = iterable.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            add0(iHashCode, iIndex, k, this.valueConverter.convertObject(next));
        }
        return (T) thisT();
    }

    public DefaultHeaders(HashingStrategy<K> hashingStrategy, ValueConverter<V> valueConverter, NameValidator<K> nameValidator, int i3) {
        this.valueConverter = (ValueConverter) ObjectUtil.checkNotNull(valueConverter, "valueConverter");
        this.nameValidator = (NameValidator) ObjectUtil.checkNotNull(nameValidator, "nameValidator");
        this.hashingStrategy = (HashingStrategy) ObjectUtil.checkNotNull(hashingStrategy, "nameHashingStrategy");
        HeaderEntry<K, V>[] headerEntryArr = new HeaderEntry[MathUtil.findNextPositivePowerOfTwo(Math.max(2, Math.min(i3, 128)))];
        this.entries = headerEntryArr;
        this.hashMask = (byte) (headerEntryArr.length - 1);
        this.head = new HeaderEntry<>();
    }

    @Override // io.netty.handler.codec.Headers
    public T addObject(K k, Object... objArr) {
        for (Object obj : objArr) {
            addObject(k, obj);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T add(K k, Iterable<? extends V> iterable) {
        this.nameValidator.validateName(k);
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        Iterator<? extends V> it = iterable.iterator();
        while (it.hasNext()) {
            add0(iHashCode, iIndex, k, it.next());
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public V get(K k, V v3) {
        V v8 = get(k);
        return v8 == null ? v3 : v8;
    }

    @Override // io.netty.handler.codec.Headers
    public T set(K k, Iterable<? extends V> iterable) {
        V next;
        this.nameValidator.validateName(k);
        ObjectUtil.checkNotNull(iterable, "values");
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k);
        Iterator<? extends V> it = iterable.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            add0(iHashCode, iIndex, k, next);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T setObject(K k, Object... objArr) {
        this.nameValidator.validateName(k);
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k);
        for (Object obj : objArr) {
            if (obj == null) {
                break;
            }
            add0(iHashCode, iIndex, k, this.valueConverter.convertObject(obj));
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T add(K k, V... vArr) {
        this.nameValidator.validateName(k);
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        for (V v3 : vArr) {
            add0(iHashCode, iIndex, k, v3);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T set(K k, V... vArr) {
        this.nameValidator.validateName(k);
        ObjectUtil.checkNotNull(vArr, "values");
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k);
        for (V v3 : vArr) {
            if (v3 == null) {
                break;
            }
            add0(iHashCode, iIndex, k, v3);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T add(Headers<? extends K, ? extends V, ?> headers) {
        if (headers != this) {
            addImpl(headers);
            return (T) thisT();
        }
        throw new IllegalArgumentException("can't add to itself.");
    }

    private T thisT() {
        return this;
    }

    @Override // io.netty.handler.codec.Headers
    public T set(Headers<? extends K, ? extends V, ?> headers) {
        if (headers != this) {
            clear();
            addImpl(headers);
        }
        return (T) thisT();
    }
}
