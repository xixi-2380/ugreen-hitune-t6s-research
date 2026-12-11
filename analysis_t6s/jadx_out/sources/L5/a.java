package L5;

import Dc.f;
import G1.d;
import androidx.compose.material3.AbstractC0581j;
import androidx.compose.material3.D2;
import androidx.compose.material3.M;
import androidx.compose.material3.O;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.T;
import java.util.Locale;
import kotlin.reflect.jvm.internal.impl.name.c;
import p119ic.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3199a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3200b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3201d;

    public /* synthetic */ a() {
    }

    public abstract c a();

    public void b(long j) {
        O oF = ((M) this.c).f(j);
        i iVar = (i) this.f3200b;
        int i3 = oF.f9950a;
        if (iVar.contains(i3)) {
            ((C0682i0) this.f3201d).setValue(oF);
            return;
        }
        throw new IllegalArgumentException(("The display month's year (" + i3 + ") is out of the years range of " + iVar + '.').toString());
    }

    public String toString() {
        switch (this.f3199a) {
            case 2:
                return getClass().getSimpleName() + ": " + a();
            default:
                return super.toString();
        }
    }

    public a(f fVar, d dVar, kotlin.reflect.jvm.internal.impl.descriptors.M m2) {
        this.f3200b = fVar;
        this.c = dVar;
        this.f3201d = m2;
    }

    public a(Long l3, i iVar, D2 d10, Locale locale) {
        O oG;
        this.f3200b = iVar;
        M mD = AbstractC0581j.D(locale);
        this.c = mD;
        if (l3 != null) {
            oG = mD.f(l3.longValue());
            int i3 = oG.f9950a;
            if (!iVar.contains(i3)) {
                throw new IllegalArgumentException(("The initial display month's year (" + i3 + ") is out of the years range of " + iVar + '.').toString());
            }
        } else {
            oG = mD.g(mD.h());
        }
        this.f3201d = C0663c.J(oG, T.f10671f);
    }
}
