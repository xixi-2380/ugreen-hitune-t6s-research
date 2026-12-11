package o0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f36207b;
    public final int c;

    public a(int i3, e eVar, int i10) {
        this.f36206a = i3;
        this.f36207b = eVar;
        this.c = i10;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f36206a);
        this.f36207b.f36228a.performAction(this.c, bundle);
    }
}
