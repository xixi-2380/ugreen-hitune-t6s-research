package com.bumptech.glide.load.engine;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class w implements Appendable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Appendable f19499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f19500b = true;

    public w(Appendable appendable) {
        this.f19499a = appendable;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) throws IOException {
        boolean z10 = this.f19500b;
        Appendable appendable = this.f19499a;
        if (z10) {
            this.f19500b = false;
            appendable.append("  ");
        }
        this.f19500b = c == '\n';
        appendable.append(c);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i3, int i10) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z10 = this.f19500b;
        Appendable appendable = this.f19499a;
        boolean z11 = false;
        if (z10) {
            this.f19500b = false;
            appendable.append("  ");
        }
        if (charSequence.length() > 0 && charSequence.charAt(i10 - 1) == '\n') {
            z11 = true;
        }
        this.f19500b = z11;
        appendable.append(charSequence, i3, i10);
        return this;
    }
}
