package com.google.common.base;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class j {
    public static j compile(String str) {
        str.getClass();
        return new JdkPattern(Pattern.compile(str));
    }

    public static boolean isPcreLike() {
        return true;
    }

    public abstract int flags();

    public abstract i matcher(CharSequence charSequence);

    public abstract String pattern();
}
