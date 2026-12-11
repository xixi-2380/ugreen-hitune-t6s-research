package p026c0;

import D0.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.text.o;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import p014b0.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f13951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13952b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13956g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13957h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13958i;
    public int j;
    public View k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f13959l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f13960m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f13961n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f13962o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f13963p;

    public e(int i3, int i10) {
        super(i3, i10);
        this.f13952b = false;
        this.c = 0;
        this.f13953d = 0;
        this.f13954e = -1;
        this.f13955f = -1;
        this.f13956g = 0;
        this.f13957h = 0;
        this.f13963p = new Rect();
    }

    public final boolean a(int i3) {
        if (i3 == 0) {
            return this.f13960m;
        }
        if (i3 != 1) {
            return false;
        }
        return this.f13961n;
    }

    public final void b(b bVar) {
        b bVar2 = this.f13951a;
        if (bVar2 != bVar) {
            if (bVar2 != null) {
                bVar2.j();
            }
            this.f13951a = bVar;
            this.f13952b = true;
            if (bVar != null) {
                bVar.g(this);
            }
        }
    }

    public e(Context context, AttributeSet attributeSet) {
        b bVar;
        super(context, attributeSet);
        this.f13952b = false;
        this.c = 0;
        this.f13953d = 0;
        this.f13954e = -1;
        this.f13955f = -1;
        this.f13956g = 0;
        this.f13957h = 0;
        this.f13963p = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f13788b);
        this.c = typedArrayObtainStyledAttributes.getInteger(0, 0);
        this.f13955f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.f13953d = typedArrayObtainStyledAttributes.getInteger(2, 0);
        this.f13954e = typedArrayObtainStyledAttributes.getInteger(6, -1);
        this.f13956g = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.f13957h = typedArrayObtainStyledAttributes.getInt(4, 0);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
        this.f13952b = zHasValue;
        if (zHasValue) {
            String string = typedArrayObtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f12643s;
            if (TextUtils.isEmpty(string)) {
                bVar = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f12643s;
                    if (!TextUtils.isEmpty(str2)) {
                        string = o.g('.', str2, string);
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f12645u;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f12644t);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    bVar = (b) constructor.newInstance(context, attributeSet);
                } catch (Exception e10) {
                    throw new RuntimeException(c.k("Could not inflate Behavior subclass ", string), e10);
                }
            }
            this.f13951a = bVar;
        }
        typedArrayObtainStyledAttributes.recycle();
        b bVar2 = this.f13951a;
        if (bVar2 != null) {
            bVar2.g(this);
        }
    }

    public e(e eVar) {
        super((ViewGroup.MarginLayoutParams) eVar);
        this.f13952b = false;
        this.c = 0;
        this.f13953d = 0;
        this.f13954e = -1;
        this.f13955f = -1;
        this.f13956g = 0;
        this.f13957h = 0;
        this.f13963p = new Rect();
    }

    public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f13952b = false;
        this.c = 0;
        this.f13953d = 0;
        this.f13954e = -1;
        this.f13955f = -1;
        this.f13956g = 0;
        this.f13957h = 0;
        this.f13963p = new Rect();
    }

    public e(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f13952b = false;
        this.c = 0;
        this.f13953d = 0;
        this.f13954e = -1;
        this.f13955f = -1;
        this.f13956g = 0;
        this.f13957h = 0;
        this.f13963p = new Rect();
    }
}
