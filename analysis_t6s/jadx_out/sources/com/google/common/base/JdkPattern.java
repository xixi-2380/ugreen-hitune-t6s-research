package com.google.common.base;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class JdkPattern extends j implements Serializable {
    private static final long serialVersionUID = 0;
    private final Pattern pattern;

    public JdkPattern(Pattern pattern) {
        pattern.getClass();
        this.pattern = pattern;
    }

    @Override // com.google.common.base.j
    public int flags() {
        return this.pattern.flags();
    }

    @Override // com.google.common.base.j
    public i matcher(CharSequence charSequence) {
        return new r(this.pattern.matcher(charSequence));
    }

    @Override // com.google.common.base.j
    public String pattern() {
        return this.pattern.pattern();
    }

    public String toString() {
        return this.pattern.toString();
    }
}
