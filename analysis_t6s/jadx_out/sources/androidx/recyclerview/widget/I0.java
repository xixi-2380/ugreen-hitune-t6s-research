package androidx.recyclerview.widget;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13314b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f13319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13320i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f13321l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f13322m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f13323n;

    public final void a(int i3) {
        if ((this.f13315d & i3) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i3) + " but it is " + Integer.toBinaryString(this.f13315d));
    }

    public final int b() {
        return this.f13318g ? this.f13314b - this.c : this.f13316e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("State{mTargetPosition=");
        sb2.append(this.f13313a);
        sb2.append(", mData=null, mItemCount=");
        sb2.append(this.f13316e);
        sb2.append(", mIsMeasuring=");
        sb2.append(this.f13320i);
        sb2.append(", mPreviousLayoutItemCount=");
        sb2.append(this.f13314b);
        sb2.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
        sb2.append(this.c);
        sb2.append(", mStructureChanged=");
        sb2.append(this.f13317f);
        sb2.append(", mInPreLayout=");
        sb2.append(this.f13318g);
        sb2.append(", mRunSimpleAnimations=");
        sb2.append(this.j);
        sb2.append(", mRunPredictiveAnimations=");
        return d1.u(sb2, this.k, '}');
    }
}
