package io.mimi.sdk.ux.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.quick.qt.analytics.pro.az;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.util.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lio/mimi/sdk/ux/widget/StyledTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Lkotlin/Function0;", "Lkotlin/m;", az.av, "Ldc/a;", "getOnLinkClick", "()Ldc/a;", "setOnLinkClick", "(Ldc/a;)V", "onLinkClick", "libux_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class StyledTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public p051dc.a onLinkClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyledTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        h.g(context, "context");
        setMovementMethod(LinkMovementMethod.getInstance());
        this.onLinkClick = new p051dc.a() { // from class: io.mimi.sdk.ux.widget.StyledTextView$onLinkClick$1
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m703invoke() {
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m703invoke();
                return m.f33901a;
            }
        };
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        h.g(canvas, "canvas");
        super.dispatchDraw(canvas);
        int height = getHeight() / 2;
        Rect rect = new Rect();
        getLineBounds(0, rect);
        int i3 = (((rect.bottom - rect.top) + 1) / 2) - height;
        Drawable[] compoundDrawables = getCompoundDrawables();
        h.f(compoundDrawables, "compoundDrawables");
        Drawable drawable = compoundDrawables[0];
        if (drawable != null) {
            drawable.setBounds(0, i3, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight() + i3);
        }
        Drawable drawable2 = compoundDrawables[2];
        if (drawable2 != null) {
            drawable2.setBounds(0, i3, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight() + i3);
        }
    }

    public final p051dc.a getOnLinkClick() {
        return this.onLinkClick;
    }

    public final void setOnLinkClick(p051dc.a aVar) {
        h.g(aVar, "<set-?>");
        this.onLinkClick = aVar;
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        CharSequence charSequence2;
        if (!(charSequence instanceof Spanned)) {
            if (charSequence != null) {
                Context context = getContext();
                p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.ux.widget.StyledTextView.setText.1
                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m704invoke();
                        return m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m704invoke() {
                        StyledTextView.this.getOnLinkClick().invoke();
                    }
                };
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                StringBuilder sb2 = new StringBuilder();
                int i3 = 0;
                int i10 = 0;
                int i11 = 0;
                while (i3 < charSequence.length()) {
                    char cCharAt = charSequence.charAt(i3);
                    int i12 = i10 + 1;
                    Set setKeySet = e.f32630b.keySet();
                    h.f(setKeySet, "stylingSpecs.keys");
                    Iterator it = setKeySet.iterator();
                    int i13 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i13 = -1;
                            break;
                        }
                        Object next = it.next();
                        if (i13 < 0) {
                            t.g0();
                            throw null;
                        }
                        Pair pair = (Pair) next;
                        char cCharValue = ((Character) pair.component1()).charValue();
                        char cCharValue2 = ((Character) pair.component2()).charValue();
                        if (cCharAt == cCharValue || cCharAt == cCharValue2) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                    boolean z10 = i13 != -1;
                    if (z10) {
                        Integer numValueOf = Integer.valueOf(i13);
                        Object arrayList = linkedHashMap.get(numValueOf);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(numValueOf, arrayList);
                        }
                        ((ArrayList) arrayList).add(Integer.valueOf(i10 - i11));
                        i11++;
                    }
                    if (!z10) {
                        sb2.append(cCharAt);
                    }
                    i3++;
                    i10 = i12;
                }
                int iA = context != null ? f.a(R.attr.mimiPrimaryTintColorNormal, context) : -16776961;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb2);
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    ArrayList arrayList2 = (ArrayList) entry.getValue();
                    Function2 function2 = e.c[iIntValue];
                    h.f(function2, "spanMakers[idx]");
                    ArrayList arrayListW0 = s.w0(arrayList2, 2);
                    ArrayList<List> arrayList3 = new ArrayList();
                    for (Object obj : arrayListW0) {
                        if (((List) obj).size() == 2) {
                            arrayList3.add(obj);
                        }
                    }
                    for (List list : arrayList3) {
                        spannableStringBuilder.setSpan(function2.invoke(Integer.valueOf(iA), aVar), ((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue(), 33);
                    }
                }
                charSequence2 = spannableStringBuilder;
            } else {
                charSequence2 = null;
            }
            super.setText(charSequence2, bufferType);
        }
        charSequence2 = (Spanned) charSequence;
        super.setText(charSequence2, bufferType);
    }
}
