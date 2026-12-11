package androidx.appcompat.widget;

import android.text.StaticLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: androidx.appcompat.widget.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0325f0 extends C0323e0 {
    @Override // androidx.appcompat.widget.C0323e0, androidx.appcompat.widget.AbstractC0327g0
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // androidx.appcompat.widget.AbstractC0327g0
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
