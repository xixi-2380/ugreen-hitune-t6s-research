package androidx.compose.foundation.text2.input.internal;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t extends androidx.compose.runtime.snapshots.A {
    public CharSequence c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.ui.text.B f9681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9683f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LayoutDirection f9686i;
    public androidx.compose.ui.text.font.j j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.compose.ui.text.z f9687l;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9684g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9685h = Float.NaN;
    public long k = kotlin.reflect.full.a.b(0, 0, 15);

    @Override // androidx.compose.runtime.snapshots.A
    public final void a(androidx.compose.runtime.snapshots.A a2) {
        kotlin.jvm.internal.h.e(a2, "null cannot be cast to non-null type androidx.compose.foundation.text2.input.internal.TextFieldLayoutStateCache.CacheRecord");
        t tVar = (t) a2;
        this.c = tVar.c;
        this.f9681d = tVar.f9681d;
        this.f9682e = tVar.f9682e;
        this.f9683f = tVar.f9683f;
        this.f9684g = tVar.f9684g;
        this.f9685h = tVar.f9685h;
        this.f9686i = tVar.f9686i;
        this.j = tVar.j;
        this.k = tVar.k;
        this.f9687l = tVar.f9687l;
    }

    @Override // androidx.compose.runtime.snapshots.A
    public final androidx.compose.runtime.snapshots.A b() {
        return new t();
    }

    public final String toString() {
        return "CacheRecord(visualText=" + ((Object) this.c) + ", textStyle=" + this.f9681d + ", singleLine=" + this.f9682e + ", softWrap=" + this.f9683f + ", densityValue=" + this.f9684g + ", fontScale=" + this.f9685h + ", layoutDirection=" + this.f9686i + ", fontFamilyResolver=" + this.j + ", constraints=" + ((Object) T.a.l(this.k)) + ", layoutResult=" + this.f9687l + ')';
    }
}
