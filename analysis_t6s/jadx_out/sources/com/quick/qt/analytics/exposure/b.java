package com.quick.qt.analytics.exposure;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import com.quick.qt.commonsdk.R;
import com.quick.qt.commonsdk.debug.UMRTLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23862a = "QTExposedPage";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakHashMap<View, d> f23863b = new WeakHashMap<>();
    private final Map<String, d> c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f23864d = new e();

    public int a() {
        return this.f23863b.size();
    }

    public Collection<d> b() {
        return this.f23863b.values();
    }

    public synchronized void c() {
        for (d dVar : this.f23863b.values()) {
            if (dVar != null) {
                dVar.a(false);
            }
        }
    }

    public synchronized void a(View view, d dVar) {
        if (view == null || dVar == null) {
            return;
        }
        this.f23863b.put(view, dVar);
    }

    public synchronized List<d> b(View view) {
        ArrayList arrayList;
        try {
            this.f23864d.a();
            arrayList = new ArrayList();
            if (view != null) {
                arrayList.add(this.f23863b.get(view));
            } else {
                for (View view2 : this.f23863b.keySet()) {
                    if (view2 != null) {
                        d dVar = this.f23863b.get(view2);
                        if (b(dVar)) {
                            arrayList.add(dVar);
                        }
                    }
                }
                this.f23864d.a();
                Collections.sort(arrayList, new Comparator<d>() { // from class: com.quick.qt.analytics.exposure.b.1
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(d dVar2, d dVar3) {
                        return (int) (dVar2.f() - dVar3.f());
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    private boolean c(d dVar) {
        if (dVar == null) {
            return false;
        }
        boolean zC = dVar.c();
        View viewE = dVar.e();
        if (viewE == null) {
            return false;
        }
        Rect rect = new Rect();
        if (!this.f23864d.a(viewE, rect)) {
            dVar.a(false);
            return false;
        }
        if (zC) {
            UMRTLog.d(f23862a, "Already exposed.");
            return false;
        }
        return a(viewE, rect, dVar.b().getExposureConfig().getMinVisibleRatio());
    }

    public synchronized void a(d dVar) {
        if (dVar == null) {
            return;
        }
        View viewE = dVar.e();
        if (viewE != null && dVar.j() != null) {
            String strJ = dVar.j();
            dVar.a(strJ);
            viewE.setTag(R.id.qt_analytics_tag_view_exp_id_key, strJ);
            this.c.put(strJ, dVar);
        }
    }

    public synchronized void a(View view, String str) {
        if (view == null) {
            return;
        }
        try {
            d dVarA = a(view);
            if (dVarA != null && dVarA.a() != null) {
                String strA = dVarA.a();
                if (strA != null && strA.equals(str)) {
                    this.f23863b.remove(view);
                    this.c.remove(str);
                }
            } else if (dVarA != null) {
                this.f23863b.remove(view);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean b(d dVar) {
        QTExposureData qTExposureDataB;
        QTExposureConfig exposureConfig;
        if (dVar != null && (qTExposureDataB = dVar.b()) != null && (exposureConfig = qTExposureDataB.getExposureConfig()) != null && dVar.g()) {
            boolean zIsRepeated = exposureConfig.isRepeated();
            boolean zC = c(dVar);
            if (zIsRepeated) {
                return zC;
            }
            if (zC && (!dVar.d() || dVar.h())) {
                return true;
            }
        }
        return false;
    }

    public synchronized d a(View view) {
        if (view == null) {
            return null;
        }
        return this.f23863b.get(view);
    }

    public synchronized d a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.c.get(str);
    }

    private boolean a(View view, Rect rect, float f10) {
        if (view == null) {
            return false;
        }
        float fHeight = (rect.height() * rect.width()) / (view.getMeasuredWidth() * view.getMeasuredHeight());
        if (fHeight >= f10) {
            return true;
        }
        UMRTLog.d(f23862a, "Visible area does not meet the minimum ratio requirement. Rate: " + fHeight);
        return false;
    }
}
