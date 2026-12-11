package X4;

import android.content.Context;
import android.view.SubMenu;
import androidx.appcompat.widget.d1;
import p167n.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends p167n.j {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f5701A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Class f5702z;

    public d(Context context, Class cls, int i3) {
        super(context);
        this.f5702z = cls;
        this.f5701A = i3;
    }

    @Override // p167n.j
    public final l a(int i3, int i10, int i11, CharSequence charSequence) {
        int size = this.f36032f.size() + 1;
        int i12 = this.f5701A;
        if (size > i12) {
            String simpleName = this.f5702z.getSimpleName();
            throw new IllegalArgumentException(d1.p(simpleName, "#getMaxItemCount()", D0.c.q("Maximum number of items supported by ", i12, simpleName, " is ", ". Limit can be checked with ")));
        }
        w();
        l lVarA = super.a(i3, i10, i11, charSequence);
        lVarA.f(true);
        v();
        return lVarA;
    }

    @Override // p167n.j, android.view.Menu
    public final SubMenu addSubMenu(int i3, int i10, int i11, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f5702z.getSimpleName().concat(" does not support submenus"));
    }
}
