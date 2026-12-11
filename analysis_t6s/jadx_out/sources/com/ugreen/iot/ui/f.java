package com.ugreen.iot.ui;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f28674b;
    public final int c;

    public /* synthetic */ f(p051dc.a aVar, int i3, int i10) {
        this.f28673a = i10;
        this.f28674b = aVar;
        this.c = i3;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        switch (this.f28673a) {
            case 0:
                kotlin.jvm.internal.h.g(widget, "widget");
                this.f28674b.invoke();
                break;
            case 1:
                kotlin.jvm.internal.h.g(widget, "widget");
                this.f28674b.invoke();
                break;
            case 2:
                kotlin.jvm.internal.h.g(widget, "widget");
                this.f28674b.invoke();
                break;
            case 3:
                kotlin.jvm.internal.h.g(widget, "widget");
                this.f28674b.invoke();
                break;
            case 4:
                kotlin.jvm.internal.h.g(widget, "widget");
                this.f28674b.invoke();
                break;
            default:
                kotlin.jvm.internal.h.g(widget, "widget");
                p051dc.a aVar = this.f28674b;
                if (aVar != null) {
                    aVar.invoke();
                }
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        switch (this.f28673a) {
            case 0:
                kotlin.jvm.internal.h.g(ds, "ds");
                ds.setColor(this.c);
                ds.setUnderlineText(false);
                break;
            case 1:
                kotlin.jvm.internal.h.g(ds, "ds");
                ds.setColor(this.c);
                ds.setUnderlineText(false);
                break;
            case 2:
                kotlin.jvm.internal.h.g(ds, "ds");
                ds.setColor(this.c);
                ds.setUnderlineText(false);
                break;
            case 3:
                kotlin.jvm.internal.h.g(ds, "ds");
                ds.setColor(this.c);
                ds.setUnderlineText(false);
                break;
            case 4:
                kotlin.jvm.internal.h.g(ds, "ds");
                ds.setColor(this.c);
                ds.setUnderlineText(false);
                break;
            default:
                kotlin.jvm.internal.h.g(ds, "ds");
                ds.setColor(this.c);
                break;
        }
    }

    public f(int i3, p051dc.a aVar) {
        this.f28673a = 5;
        this.c = i3;
        this.f28674b = aVar;
    }
}
