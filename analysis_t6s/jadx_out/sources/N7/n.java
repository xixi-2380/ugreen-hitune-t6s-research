package N7;

import android.util.TypedValue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p154m.d f3801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L4.e f3802b;

    public n(p154m.d dVar, L4.e eVar) {
        this.f3801a = dVar;
        this.f3802b = eVar;
    }

    public final int a(int i3) {
        TypedValue typedValue = new TypedValue();
        this.f3801a.getTheme().resolveAttribute(i3, typedValue, true);
        return typedValue.data;
    }
}
