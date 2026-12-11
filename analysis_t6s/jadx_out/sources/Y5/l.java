package Y5;

import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import com.bumptech.glide.load.resource.bitmap.y;
import com.google.common.reflect.x;
import java.util.HashSet;
import java.util.LinkedHashSet;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M f6270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f6271b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f6272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f6273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6275g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public y f6281o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public I2.b f6282p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public x f6283q;
    public int c = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashSet f6276h = new LinkedHashSet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashSet f6277i = new LinkedHashSet();
    public final LinkedHashSet j = new LinkedHashSet();
    public final LinkedHashSet k = new LinkedHashSet();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashSet f6278l = new LinkedHashSet();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedHashSet f6279m = new LinkedHashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final LinkedHashSet f6280n = new LinkedHashSet();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Lazy f6284r = kotlin.d.b(new S8.a(this, 3));

    public l(M m2, H h10, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2) {
        if (m2 != null) {
            this.f6270a = m2;
        }
        if (m2 == null && h10 != null) {
            M mRequireActivity = h10.requireActivity();
            kotlin.jvm.internal.h.g(mRequireActivity, "<set-?>");
            this.f6270a = mRequireActivity;
        }
        this.f6271b = h10;
        this.f6272d = linkedHashSet;
        this.f6273e = linkedHashSet2;
    }

    public final M a() {
        M m2 = this.f6270a;
        if (m2 != null) {
            return m2;
        }
        kotlin.jvm.internal.h.n("activity");
        throw null;
    }

    public final AbstractC0924k0 b() {
        AbstractC0924k0 childFragmentManager;
        H h10 = this.f6271b;
        if (h10 != null && (childFragmentManager = h10.getChildFragmentManager()) != null) {
            return childFragmentManager;
        }
        AbstractC0924k0 supportFragmentManager = a().getSupportFragmentManager();
        kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        return supportFragmentManager;
    }

    public final i c() {
        AbstractC0924k0 abstractC0924k0B = b();
        Lazy lazy = this.f6284r;
        H hE = abstractC0924k0B.E((String) lazy.getValue());
        if (hE != null) {
            return (i) hE;
        }
        i iVar = new i();
        C0903a c0903a = new C0903a(b());
        c0903a.d(0, iVar, (String) lazy.getValue(), 1);
        c0903a.k();
        return iVar;
    }

    public final int d() {
        return a().getApplicationInfo().targetSdkVersion;
    }

    public final void e(HashSet permissions, m mVar) {
        kotlin.jvm.internal.h.g(permissions, "permissions");
        i iVarC = c();
        iVarC.c = this;
        iVarC.f6257d = mVar;
        iVarC.f6258e.a(permissions.toArray(new String[0]));
    }
}
