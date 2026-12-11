package M2;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import com.facebook.drawee.drawable.q;
import com.facebook.drawee.drawable.r;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final r f3320q = r.f20017d;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final r f3321r = r.c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f3322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3323b = 300;
    public float c = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f3324d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q f3325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f3326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q f3327g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f3328h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public q f3329i;
    public Drawable j;
    public q k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public q f3330l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f3331m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f3332n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public StateListDrawable f3333o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public d f3334p;

    public b(Resources resources) {
        this.f3322a = resources;
        r rVar = f3320q;
        this.f3325e = rVar;
        this.f3326f = null;
        this.f3327g = rVar;
        this.f3328h = null;
        this.f3329i = rVar;
        this.j = null;
        this.k = rVar;
        this.f3330l = f3321r;
        this.f3331m = null;
        this.f3332n = null;
        this.f3333o = null;
        this.f3334p = null;
    }

    public final a a() {
        List list = this.f3332n;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Drawable) it.next()).getClass();
            }
        }
        return new a(this);
    }
}
