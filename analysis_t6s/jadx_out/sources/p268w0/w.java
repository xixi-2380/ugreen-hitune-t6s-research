package p268w0;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;
import p206q2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class w implements Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f38044a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Spannable f38045b;

    public w(Spannable spannable) {
        this.f38045b = spannable;
    }

    public final void a() {
        Spannable spannable = this.f38045b;
        if (!this.f38044a) {
            if ((Build.VERSION.SDK_INT < 28 ? new a(26) : new v(26)).n(spannable)) {
                this.f38045b = new SpannableString(spannable);
            }
        }
        this.f38044a = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i3) {
        return this.f38045b.charAt(i3);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f38045b.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f38045b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f38045b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f38045b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f38045b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i3, int i10, Class cls) {
        return this.f38045b.getSpans(i3, i10, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f38045b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i3, int i10, Class cls) {
        return this.f38045b.nextSpanTransition(i3, i10, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.f38045b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i3, int i10, int i11) {
        a();
        this.f38045b.setSpan(obj, i3, i10, i11);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i3, int i10) {
        return this.f38045b.subSequence(i3, i10);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f38045b.toString();
    }
}
