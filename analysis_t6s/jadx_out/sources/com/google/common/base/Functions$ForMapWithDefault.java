package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Functions$ForMapWithDefault<K, V> implements p, Serializable {
    private static final long serialVersionUID = 0;
    final V defaultValue;
    final Map<K, ? extends V> map;

    public Functions$ForMapWithDefault(Map<K, ? extends V> map, V v3) {
        map.getClass();
        this.map = map;
        this.defaultValue = v3;
    }

    @Override // com.google.common.base.p
    public V apply(K k) {
        V v3 = this.map.get(k);
        return (v3 != null || this.map.containsKey(k)) ? v3 : this.defaultValue;
    }

    @Override // com.google.common.base.p
    public boolean equals(Object obj) {
        if (obj instanceof Functions$ForMapWithDefault) {
            Functions$ForMapWithDefault functions$ForMapWithDefault = (Functions$ForMapWithDefault) obj;
            if (this.map.equals(functions$ForMapWithDefault.map) && y.u(this.defaultValue, functions$ForMapWithDefault.defaultValue)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.map, this.defaultValue});
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Functions.forMap(");
        sb2.append(this.map);
        sb2.append(", defaultValue=");
        return androidx.compose.foundation.text.o.s(sb2, this.defaultValue, ")");
    }
}
