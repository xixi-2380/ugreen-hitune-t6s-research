package androidx.core.view;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends T {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12726e;

    public Q(int i3, Class cls, int i10, int i11, int i12) {
        this.f12726e = i12;
        this.f12729a = i3;
        this.f12731d = cls;
        this.c = i10;
        this.f12730b = i11;
    }

    @Override // androidx.core.view.T
    public final Object d(View view) {
        switch (this.f12726e) {
            case 0:
                return Boolean.valueOf(AbstractC0862a0.c(view));
            case 1:
                return AbstractC0862a0.a(view);
            case 2:
                return AbstractC0866c0.b(view);
            default:
                return Boolean.valueOf(AbstractC0862a0.b(view));
        }
    }

    @Override // androidx.core.view.T
    public final void e(View view, Object obj) {
        switch (this.f12726e) {
            case 0:
                AbstractC0862a0.f(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                AbstractC0862a0.e(view, (CharSequence) obj);
                break;
            case 2:
                AbstractC0866c0.c(view, (CharSequence) obj);
                break;
            default:
                AbstractC0862a0.d(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // androidx.core.view.T
    public final boolean h(Object obj, Object obj2) {
        boolean zEquals;
        switch (this.f12726e) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            case 2:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
        return !zEquals;
    }
}
