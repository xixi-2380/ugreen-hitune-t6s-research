package io.netty.util;

import androidx.compose.foundation.text.o;
import io.netty.util.internal.ObjectUtil;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class DomainNameMappingBuilder<V> {
    private final V defaultValue;
    private final Map<String, V> map;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class ImmutableDomainNameMapping<V> extends DomainNameMapping<V> {
        private static final int REPR_CONST_PART_LENGTH = 46;
        private static final String REPR_HEADER = "ImmutableDomainNameMapping(default: ";
        private static final String REPR_MAP_CLOSING = "})";
        private static final String REPR_MAP_OPENING = ", map: {";
        private final String[] domainNamePatterns;
        private final Map<String, V> map;
        private final V[] values;

        private StringBuilder appendMapping(StringBuilder sb2, int i3) {
            return appendMapping(sb2, this.domainNamePatterns[i3], this.values[i3].toString());
        }

        private static int estimateBufferSize(int i3, int i10, int i11) {
            return REPR_CONST_PART_LENGTH + i3 + ((int) (((double) (i11 * i10)) * 1.1d));
        }

        @Override // io.netty.util.DomainNameMapping
        @Deprecated
        public DomainNameMapping<V> add(String str, V v3) {
            throw new UnsupportedOperationException("Immutable DomainNameMapping does not support modification after initial creation");
        }

        @Override // io.netty.util.DomainNameMapping
        public Map<String, V> asMap() {
            return this.map;
        }

        @Override // io.netty.util.DomainNameMapping
        public String toString() {
            String string = this.defaultValue.toString();
            String[] strArr = this.domainNamePatterns;
            int length = strArr.length;
            if (length == 0) {
                return o.C(REPR_HEADER, string, ", map: {})");
            }
            String str = strArr[0];
            String string2 = this.values[0].toString();
            StringBuilder sb2 = new StringBuilder(estimateBufferSize(string.length(), length, string2.length() + str.length() + 3));
            sb2.append(REPR_HEADER);
            sb2.append(string);
            sb2.append(REPR_MAP_OPENING);
            appendMapping(sb2, str, string2);
            for (int i3 = 1; i3 < length; i3++) {
                sb2.append(", ");
                appendMapping(sb2, i3);
            }
            sb2.append(REPR_MAP_CLOSING);
            return sb2.toString();
        }

        private ImmutableDomainNameMapping(V v3, Map<String, V> map) {
            super((Map) null, v3);
            Set<Map.Entry<String, V>> setEntrySet = map.entrySet();
            int size = setEntrySet.size();
            this.domainNamePatterns = new String[size];
            this.values = (V[]) new Object[size];
            LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
            int i3 = 0;
            for (Map.Entry<String, V> entry : setEntrySet) {
                String strNormalizeHostname = DomainNameMapping.normalizeHostname(entry.getKey());
                V value = entry.getValue();
                this.domainNamePatterns[i3] = strNormalizeHostname;
                this.values[i3] = value;
                linkedHashMap.put(strNormalizeHostname, value);
                i3++;
            }
            this.map = Collections.unmodifiableMap(linkedHashMap);
        }

        private static StringBuilder appendMapping(StringBuilder sb2, String str, String str2) {
            sb2.append(str);
            sb2.append('=');
            sb2.append(str2);
            return sb2;
        }

        @Override // io.netty.util.DomainNameMapping, io.netty.util.Mapping
        public V map(String str) {
            if (str != null) {
                String strNormalizeHostname = DomainNameMapping.normalizeHostname(str);
                int length = this.domainNamePatterns.length;
                for (int i3 = 0; i3 < length; i3++) {
                    if (DomainNameMapping.matches(this.domainNamePatterns[i3], strNormalizeHostname)) {
                        return this.values[i3];
                    }
                }
            }
            return this.defaultValue;
        }
    }

    public DomainNameMappingBuilder(V v3) {
        this(4, v3);
    }

    public DomainNameMappingBuilder<V> add(String str, V v3) {
        this.map.put((String) ObjectUtil.checkNotNull(str, "hostname"), (V) ObjectUtil.checkNotNull(v3, "output"));
        return this;
    }

    public DomainNameMapping<V> build() {
        return new ImmutableDomainNameMapping(this.defaultValue, this.map);
    }

    public DomainNameMappingBuilder(int i3, V v3) {
        this.defaultValue = (V) ObjectUtil.checkNotNull(v3, "defaultValue");
        this.map = new LinkedHashMap(i3);
    }
}
