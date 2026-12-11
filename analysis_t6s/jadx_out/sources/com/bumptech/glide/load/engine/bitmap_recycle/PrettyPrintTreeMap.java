package com.bumptech.glide.load.engine.bitmap_recycle;

import androidx.compose.foundation.text.o;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class PrettyPrintTreeMap<K, V> extends TreeMap<K, V> {
    @Override // java.util.AbstractMap
    public String toString() {
        StringBuilder sbW = o.w("( ");
        for (Map.Entry<K, V> entry : entrySet()) {
            sbW.append('{');
            sbW.append(entry.getKey());
            sbW.append(':');
            sbW.append(entry.getValue());
            sbW.append("}, ");
        }
        if (!isEmpty()) {
            sbW.replace(sbW.length() - 2, sbW.length(), "");
        }
        sbW.append(" )");
        return sbW.toString();
    }
}
