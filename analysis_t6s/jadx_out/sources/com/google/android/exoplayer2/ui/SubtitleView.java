package com.google.android.exoplayer2.ui;

import A4.c;
import A4.d;
import A4.k;
import A4.p;
import C4.G;
import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p182o4.a;
import p182o4.b;
import p182o4.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class SubtitleView extends FrameLayout implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f20882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f20883b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f20884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f20888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f20889i;

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20882a = Collections.EMPTY_LIST;
        this.f20883b = d.f62g;
        this.c = 0.0533f;
        this.f20884d = 0.08f;
        this.f20885e = true;
        this.f20886f = true;
        c cVar = new c(context, 0);
        this.f20888h = cVar;
        this.f20889i = cVar;
        addView(cVar);
        this.f20887g = 1;
    }

    private List<b> getCuesWithStylingPreferencesApplied() {
        if (this.f20885e && this.f20886f) {
            return this.f20882a;
        }
        ArrayList arrayList = new ArrayList(this.f20882a.size());
        for (int i3 = 0; i3 < this.f20882a.size(); i3++) {
            a aVarA = ((b) this.f20882a.get(i3)).a();
            if (!this.f20885e) {
                aVarA.f36244n = false;
                CharSequence charSequence = aVarA.f36234a;
                if (charSequence instanceof Spanned) {
                    if (!(charSequence instanceof Spannable)) {
                        aVarA.f36234a = SpannableString.valueOf(charSequence);
                    }
                    CharSequence charSequence2 = aVarA.f36234a;
                    charSequence2.getClass();
                    Spannable spannable = (Spannable) charSequence2;
                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                        if (!(obj instanceof p243t4.b)) {
                            spannable.removeSpan(obj);
                        }
                    }
                }
                J.c.S(aVarA);
            } else if (!this.f20886f) {
                J.c.S(aVarA);
            }
            arrayList.add(aVarA.a());
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (G.f575a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private d getUserCaptionStyle() {
        CaptioningManager captioningManager;
        int i3 = G.f575a;
        d dVar = d.f62g;
        if (i3 < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return dVar;
        }
        CaptioningManager.CaptionStyle userStyle = captioningManager.getUserStyle();
        if (i3 >= 21) {
            return new d(userStyle.hasForegroundColor() ? userStyle.foregroundColor : -1, userStyle.hasBackgroundColor() ? userStyle.backgroundColor : -16777216, userStyle.hasWindowColor() ? userStyle.windowColor : 0, userStyle.hasEdgeType() ? userStyle.edgeType : 0, userStyle.hasEdgeColor() ? userStyle.edgeColor : -1, userStyle.getTypeface());
        }
        return new d(userStyle.foregroundColor, userStyle.backgroundColor, 0, userStyle.edgeType, userStyle.edgeColor, userStyle.getTypeface());
    }

    private <T extends View & k> void setView(T t3) {
        removeView(this.f20889i);
        View view = this.f20889i;
        if (view instanceof p) {
            ((p) view).f113b.destroy();
        }
        this.f20889i = t3;
        this.f20888h = t3;
        addView(t3);
    }

    @Override // p182o4.j
    public final void a(List list) {
        setCues(list);
    }

    public final void j() {
        this.f20888h.a(getCuesWithStylingPreferencesApplied(), this.f20883b, this.c, this.f20884d);
    }

    public void setApplyEmbeddedFontSizes(boolean z10) {
        this.f20886f = z10;
        j();
    }

    public void setApplyEmbeddedStyles(boolean z10) {
        this.f20885e = z10;
        j();
    }

    public void setBottomPaddingFraction(float f10) {
        this.f20884d = f10;
        j();
    }

    public void setCues(List<b> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.f20882a = list;
        j();
    }

    public void setFractionalTextSize(float f10) {
        this.c = f10;
        j();
    }

    public void setStyle(d dVar) {
        this.f20883b = dVar;
        j();
    }

    public void setViewType(int i3) {
        if (this.f20887g == i3) {
            return;
        }
        if (i3 == 1) {
            setView(new c(getContext(), 0));
        } else {
            if (i3 != 2) {
                throw new IllegalArgumentException();
            }
            setView(new p(getContext()));
        }
        this.f20887g = i3;
    }
}
