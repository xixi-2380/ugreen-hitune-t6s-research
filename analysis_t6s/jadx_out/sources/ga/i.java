package ga;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends View.BaseSavedState {
    public static final Parcelable.Creator<i> CREATOR = new g(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f30651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30652b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f30654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30655f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f30656g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f30657h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f30658i;
    public String j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f30659l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f30660m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Integer f30661n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f30662o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f30663p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f30664q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f30665r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f30666s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f30667t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f30668u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f30669v;
    public int w;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel out, int i3) {
        kotlin.jvm.internal.h.g(out, "out");
        super.writeToParcel(out, i3);
        out.writeString(this.f30651a);
        out.writeInt(this.f30652b);
        out.writeInt(this.c);
        out.writeInt(this.f30653d);
        out.writeInt(this.f30654e ? 1 : 0);
        out.writeInt(this.f30655f ? 1 : 0);
        out.writeInt(this.f30656g);
        Integer num = this.f30657h;
        out.writeInt(num != null ? num.intValue() : 0);
        out.writeInt(num != null ? 1 : 0);
        out.writeInt(this.f30658i ? 1 : 0);
        out.writeString(this.j);
        out.writeInt(this.k ? 1 : 0);
        out.writeInt(this.f30659l ? 1 : 0);
        out.writeInt(this.f30660m);
        Integer num2 = this.f30661n;
        out.writeInt(num2 != null ? num2.intValue() : 0);
        out.writeInt(num2 != null ? 1 : 0);
        out.writeInt(this.f30662o ? 1 : 0);
        out.writeString(this.f30663p);
        out.writeString(this.f30664q);
        out.writeInt(this.f30665r ? 1 : 0);
        out.writeString(this.f30666s);
        out.writeInt(this.f30667t);
        out.writeInt(this.f30668u ? 1 : 0);
        out.writeInt(this.f30669v);
        out.writeInt(this.w);
    }
}
