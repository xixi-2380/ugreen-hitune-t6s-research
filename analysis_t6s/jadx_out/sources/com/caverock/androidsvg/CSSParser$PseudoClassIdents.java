package com.caverock.androidsvg;

import java.util.HashMap;
import java.util.Map;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
enum CSSParser$PseudoClassIdents {
    target,
    root,
    nth_child,
    nth_last_child,
    nth_of_type,
    nth_last_of_type,
    first_child,
    last_child,
    first_of_type,
    last_of_type,
    only_child,
    only_of_type,
    empty,
    not,
    lang,
    link,
    visited,
    hover,
    active,
    focus,
    enabled,
    disabled,
    checked,
    indeterminate,
    UNSUPPORTED;

    private static final Map<String, CSSParser$PseudoClassIdents> cache = new HashMap();

    static {
        for (CSSParser$PseudoClassIdents cSSParser$PseudoClassIdents : values()) {
            if (cSSParser$PseudoClassIdents != UNSUPPORTED) {
                cache.put(cSSParser$PseudoClassIdents.name().replace('_', Soundex.SILENT_MARKER), cSSParser$PseudoClassIdents);
            }
        }
    }

    public static CSSParser$PseudoClassIdents fromString(String str) {
        CSSParser$PseudoClassIdents cSSParser$PseudoClassIdents = cache.get(str);
        return cSSParser$PseudoClassIdents != null ? cSSParser$PseudoClassIdents : UNSUPPORTED;
    }
}
