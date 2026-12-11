package com.baidu.mapapi.map;

import android.graphics.Point;
import com.baidu.mapapi.map.v.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class v<T extends a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f17896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17897b;
    private List<T> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<v<T>> f17898d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static abstract class a {
        public abstract Point getPoint();
    }

    public v(m mVar) {
        this(mVar, 0);
    }

    public void a(T t3) {
        Point point = t3.getPoint();
        if (this.f17896a.a(point.x, point.y)) {
            a(point.x, point.y, t3);
        }
    }

    private v(double d10, double d11, double d12, double d13, int i3) {
        this(new m(d10, d11, d12, d13), i3);
    }

    private v(m mVar, int i3) {
        this.f17898d = null;
        this.f17896a = mVar;
        this.f17897b = i3;
    }

    private void a(double d10, double d11, T t3) {
        List<v<T>> list = this.f17898d;
        if (list != null) {
            m mVar = this.f17896a;
            if (d11 < mVar.f17865f) {
                if (d10 < mVar.f17864e) {
                    list.get(0).a(d10, d11, t3);
                    return;
                } else {
                    list.get(1).a(d10, d11, t3);
                    return;
                }
            }
            if (d10 < mVar.f17864e) {
                list.get(2).a(d10, d11, t3);
                return;
            } else {
                list.get(3).a(d10, d11, t3);
                return;
            }
        }
        if (this.c == null) {
            this.c = new ArrayList();
        }
        this.c.add(t3);
        if (this.c.size() <= 40 || this.f17897b >= 40) {
            return;
        }
        a();
    }

    private void a() {
        ArrayList arrayList = new ArrayList(4);
        this.f17898d = arrayList;
        m mVar = this.f17896a;
        arrayList.add(new v(mVar.f17861a, mVar.f17864e, mVar.f17862b, mVar.f17865f, this.f17897b + 1));
        List<v<T>> list = this.f17898d;
        m mVar2 = this.f17896a;
        list.add(new v<>(mVar2.f17864e, mVar2.c, mVar2.f17862b, mVar2.f17865f, this.f17897b + 1));
        List<v<T>> list2 = this.f17898d;
        m mVar3 = this.f17896a;
        list2.add(new v<>(mVar3.f17861a, mVar3.f17864e, mVar3.f17865f, mVar3.f17863d, this.f17897b + 1));
        List<v<T>> list3 = this.f17898d;
        m mVar4 = this.f17896a;
        list3.add(new v<>(mVar4.f17864e, mVar4.c, mVar4.f17865f, mVar4.f17863d, this.f17897b + 1));
        List<T> list4 = this.c;
        this.c = null;
        for (T t3 : list4) {
            a(t3.getPoint().x, t3.getPoint().y, t3);
        }
    }

    public Collection<T> a(m mVar) {
        ArrayList arrayList = new ArrayList();
        a(mVar, arrayList);
        return arrayList;
    }

    private void a(m mVar, Collection<T> collection) {
        if (this.f17896a.a(mVar)) {
            List<v<T>> list = this.f17898d;
            if (list != null) {
                Iterator<v<T>> it = list.iterator();
                while (it.hasNext()) {
                    it.next().a(mVar, collection);
                }
            } else if (this.c != null) {
                if (mVar.b(this.f17896a)) {
                    collection.addAll(this.c);
                    return;
                }
                for (T t3 : this.c) {
                    if (mVar.a(t3.getPoint())) {
                        collection.add(t3);
                    }
                }
            }
        }
    }
}
