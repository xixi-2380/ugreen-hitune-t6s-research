package p268w0;

import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements TextWatcher, SpanWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f38033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f38034b = new AtomicInteger(0);

    public r(Object obj) {
        this.f38033a = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.f38033a).afterTextChanged(editable);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i3, int i10, int i11) {
        ((TextWatcher) this.f38033a).beforeTextChanged(charSequence, i3, i10, i11);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i3, int i10) {
        if (this.f38034b.get() <= 0 || !(obj instanceof u)) {
            ((SpanWatcher) this.f38033a).onSpanAdded(spannable, obj, i3, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001c A[PHI: r11
  0x001c: PHI (r11v1 int) = (r11v0 int), (r11v3 int) binds: [B:8:0x0011, B:12:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i3, int i10, int i11, int i12) {
        int i13;
        int i14;
        if (this.f38034b.get() <= 0 || !(obj instanceof u)) {
            if (Build.VERSION.SDK_INT >= 28) {
                i13 = i3;
                i14 = i11;
            } else {
                if (i3 > i10) {
                    i3 = 0;
                }
                if (i11 > i12) {
                    i13 = i3;
                    i14 = 0;
                } else {
                    i13 = i3;
                    i14 = i11;
                }
            }
            ((SpanWatcher) this.f38033a).onSpanChanged(spannable, obj, i13, i10, i14, i12);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i3, int i10) {
        if (this.f38034b.get() <= 0 || !(obj instanceof u)) {
            ((SpanWatcher) this.f38033a).onSpanRemoved(spannable, obj, i3, i10);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i3, int i10, int i11) {
        ((TextWatcher) this.f38033a).onTextChanged(charSequence, i3, i10, i11);
    }
}
