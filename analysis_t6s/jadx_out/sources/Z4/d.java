package Z4;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends p058e3.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f6548b;
    public final /* synthetic */ TextPaint c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p058e3.a f6549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f6550e;

    public d(e eVar, Context context, TextPaint textPaint, p058e3.a aVar) {
        this.f6550e = eVar;
        this.f6548b = context;
        this.c = textPaint;
        this.f6549d = aVar;
    }

    @Override // p058e3.a
    public final void u(int i3) {
        this.f6549d.u(i3);
    }

    @Override // p058e3.a
    public final void v(Typeface typeface, boolean z10) {
        this.f6550e.g(this.f6548b, this.c, typeface);
        this.f6549d.v(typeface, z10);
    }
}
