package Q5;

import Y4.c;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.linecorp.apng.decoder.Apng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends Drawable implements Animatable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f4270o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f4271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4272b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f4273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f4275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f4276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f4277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f4278i;
    public final int j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4279l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f4280m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Long f4281n;

    public b(a aVar) {
        this.f4271a = aVar;
        this.f4272b = aVar.f4266a.getDuration();
        int frameCount = this.f4271a.f4266a.getFrameCount();
        this.c = frameCount;
        this.f4273d = p.P0(this.f4271a.f4266a.getFrameDurations());
        this.f4271a.f4266a.getByteCount();
        this.f4271a.f4266a.getAllFrameByteCount();
        this.f4274e = this.f4271a.f4266a.getLoopCount();
        this.f4271a.f4266a.isRecycled();
        this.f4275f = new Paint(6);
        this.f4276g = new ArrayList();
        this.f4277h = new ArrayList();
        this.f4278i = new int[frameCount];
        a aVar2 = this.f4271a;
        this.j = aVar2.f4267b;
        this.k = aVar2.c;
        for (int i3 = 1; i3 < frameCount; i3++) {
            int[] iArr = this.f4278i;
            int i10 = i3 - 1;
            iArr[i3] = iArr[i10] + this.f4271a.f4266a.getFrameDurations()[i10];
        }
        Rect bounds = getBounds();
        a aVar3 = this.f4271a;
        bounds.set(0, 0, aVar3.f4267b, aVar3.c);
    }

    public final int a() {
        int i3;
        int i10 = this.f4272b;
        long j = i10 == 0 ? 0L : this.f4280m % ((long) i10);
        int i11 = 0;
        int i12 = this.f4274e;
        if (i12 == 0 || b() <= i12 - 1) {
            i10 = 0;
        }
        long j2 = j + ((long) i10);
        int i13 = this.c - 1;
        while (true) {
            i3 = (i11 + i13) / 2;
            int[] iArr = this.f4278i;
            int i14 = i3 + 1;
            if (iArr.length > i14 && j2 >= iArr[i14]) {
                i11 = i14;
            } else {
                if (i11 == i13 || j2 >= iArr[i3]) {
                    break;
                }
                i13 = i3;
            }
        }
        return i3;
    }

    public final int b() {
        int i3 = this.f4272b;
        if (i3 == 0) {
            return 0;
        }
        return (int) (this.f4280m / ((long) i3));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        h.g(canvas, "canvas");
        if (this.f4279l) {
            int iA = a();
            long jLongValue = ((Number) this.f4271a.f4269e.invoke()).longValue();
            Long l3 = this.f4281n;
            this.f4280m = l3 == null ? this.f4280m : (this.f4280m + jLongValue) - l3.longValue();
            this.f4281n = Long.valueOf(jLongValue);
            boolean z10 = a() != iA;
            boolean z11 = this.f4279l;
            int i3 = this.f4274e;
            ArrayList arrayList = this.f4276g;
            if (z11) {
                if (a() == 0 && b() == 0 && l3 == null) {
                    Iterator it = s.e1(arrayList).iterator();
                    while (it.hasNext()) {
                        ((c) it.next()).b(this);
                    }
                } else if (a() == this.c - 1 && ((i3 == 0 || b() < i3 - 1) && z10)) {
                    Iterator it2 = s.e1(this.f4277h).iterator();
                    if (it2.hasNext()) {
                        if (it2.next() != null) {
                            throw new ClassCastException();
                        }
                        b();
                        throw null;
                    }
                }
            }
            if (i3 != 0 && b() > i3 - 1) {
                this.f4279l = false;
                Iterator it3 = s.e1(arrayList).iterator();
                while (it3.hasNext()) {
                    ((c) it3.next()).a(this);
                }
            }
        }
        Apng apng = this.f4271a.f4266a;
        int iA2 = a();
        Rect bounds = getBounds();
        h.f(bounds, "getBounds(...)");
        apng.drawWithIndex(iA2, canvas, null, bounds, this.f4275f);
        if (this.f4279l) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f4271a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.k;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.j;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f4279l;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f4271a = new a(this.f4271a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        this.f4275f.setAlpha(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f4275f.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f4279l = true;
        this.f4281n = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f4279l = false;
        invalidateSelf();
    }
}
