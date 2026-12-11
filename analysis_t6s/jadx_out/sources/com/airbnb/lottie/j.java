package com.airbnb.lottie;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public HashMap c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f14606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f14607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f14608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f14609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.collection.E f14610h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.collection.k f14611i;
    public ArrayList j;
    public Rect k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f14612l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f14613m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f14614n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f14615o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f14604a = new D();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f14605b = new HashSet();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f14616p = 0;

    public final void a(String str) {
        I1.d.b(str);
        this.f14605b.add(str);
    }

    public final float b() {
        return (long) (((this.f14613m - this.f14612l) / this.f14614n) * 1000.0f);
    }

    public final Map c() {
        float fC = I1.l.c();
        if (fC != this.f14607e) {
            for (Map.Entry entry : this.f14606d.entrySet()) {
                HashMap map = this.f14606d;
                String str = (String) entry.getKey();
                x xVar = (x) entry.getValue();
                float f10 = this.f14607e / fC;
                int i3 = (int) (xVar.f14713a * f10);
                int i10 = (int) (xVar.f14714b * f10);
                x xVar2 = new x(i3, i10, xVar.c, xVar.f14715d, xVar.f14716e);
                Bitmap bitmap = xVar.f14717f;
                if (bitmap != null) {
                    xVar2.f14717f = Bitmap.createScaledBitmap(bitmap, i3, i10, true);
                }
                map.put(str, xVar2);
            }
        }
        this.f14607e = fC;
        return this.f14606d;
    }

    public final C1.h d(String str) {
        int size = this.f14609g.size();
        for (int i3 = 0; i3 < size; i3++) {
            C1.h hVar = (C1.h) this.f14609g.get(i3);
            String str2 = hVar.f550a;
            if (str2.equalsIgnoreCase(str) || (str2.endsWith("\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                return hVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            sb2.append(((F1.f) it.next()).a("\t"));
        }
        return sb2.toString();
    }
}
