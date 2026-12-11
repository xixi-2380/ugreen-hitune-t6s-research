package com.quick.qt.analytics.exposure;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.view.View;
import com.quick.qt.analytics.autotrack.u;
import com.quick.qt.analytics.pro.bg;
import com.quick.qt.commonsdk.R;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.statistics.common.MLog;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23887a = "QTExposureHelper";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f23888b = 500;
    private final QTExposureConfig c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WeakHashMap<Activity, com.quick.qt.analytics.exposure.b> f23889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f23890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f23891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f23892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f23893h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f23894i;
    private boolean j;
    private WeakHashMap<d, i> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private g f23895l;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface a {
        void a(Activity activity);

        void b(Activity activity);

        void c(Activity activity);

        int d(Activity activity);

        Collection<d> e(Activity activity);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.quick.qt.analytics.exposure.b f23898b;
        private final View c;

        public b(com.quick.qt.analytics.exposure.b bVar, View view) {
            this.f23898b = bVar;
            this.c = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                for (d dVar : this.f23898b.b(this.c)) {
                    if (dVar.e() != null && dVar.i()) {
                        synchronized (h.class) {
                            try {
                                i iVar = (i) h.this.k.get(dVar);
                                if (iVar != null) {
                                    h.this.f23891f.removeCallbacks(iVar);
                                    h.this.k.remove(dVar);
                                }
                                UMRTLog.i(h.f23887a, "ExposureRunnable->exposureView:" + dVar);
                                QTExposureData qTExposureDataB = dVar.b();
                                if (qTExposureDataB != null) {
                                    long minDuration = qTExposureDataB.getExposureConfig().getMinDuration();
                                    i iVar2 = new i(dVar);
                                    h.this.k.put(dVar, iVar2);
                                    h.this.f23891f.postDelayed(iVar2, minDuration);
                                    dVar.e(true);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
            } catch (Exception e10) {
                MLog.e(e10);
            }
        }
    }

    public h(QTExposureConfig qTExposureConfig) {
        this.c = qTExposureConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        synchronized (h.class) {
            try {
                WeakHashMap<d, i> weakHashMap = this.k;
                if (weakHashMap == null) {
                    return;
                }
                Iterator<d> it = weakHashMap.keySet().iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    if (next != null && next.i()) {
                        UMRTLog.i(f23887a, "remove ExposureView = " + next);
                        this.f23891f.removeCallbacks(this.k.get(next));
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized void a() {
        try {
            if (this.f23889d == null) {
                this.f23889d = new WeakHashMap<>();
                this.k = new WeakHashMap<>();
                HandlerThread handlerThread = new HandlerThread("QTExposureThread");
                handlerThread.start();
                this.f23891f = new Handler(handlerThread.getLooper());
                a aVar = new a() { // from class: com.quick.qt.analytics.exposure.h.1
                    @Override // com.quick.qt.analytics.exposure.h.a
                    public void a(Activity activity) {
                        if (h.this.f23892g != null) {
                            h.this.f23891f.removeCallbacks(h.this.f23892g);
                        }
                        h.this.b();
                        com.quick.qt.analytics.exposure.b bVar = (com.quick.qt.analytics.exposure.b) h.this.f23889d.get(activity);
                        if (bVar != null) {
                            h hVar = h.this;
                            hVar.f23892g = hVar.new b(bVar, null);
                            if (h.this.c == null) {
                                MLog.i("delayTime->500ms");
                                h.this.f23891f.postDelayed(h.this.f23892g, h.f23888b);
                            } else {
                                MLog.i("delayTime:" + h.this.c.getDelayTime());
                                h.this.f23891f.postDelayed(h.this.f23892g, h.this.c.getDelayTime());
                            }
                        }
                    }

                    @Override // com.quick.qt.analytics.exposure.h.a
                    public void b(Activity activity) {
                        com.quick.qt.analytics.exposure.b bVar;
                        try {
                            String canonicalName = activity.getClass().getCanonicalName();
                            h hVar = h.this;
                            hVar.f23894i = !hVar.f23893h.equals(canonicalName);
                            h.this.f23893h = canonicalName;
                            if (h.this.f23894i && (bVar = (com.quick.qt.analytics.exposure.b) h.this.f23889d.get(activity)) != null) {
                                for (d dVar : bVar.b()) {
                                    if (dVar != null) {
                                        dVar.d(true);
                                    }
                                }
                            }
                            a(activity);
                        } catch (Exception e10) {
                            MLog.e(e10);
                        }
                    }

                    @Override // com.quick.qt.analytics.exposure.h.a
                    public void c(Activity activity) {
                        try {
                            if (h.this.f23889d == null) {
                                return;
                            }
                            com.quick.qt.analytics.exposure.b bVar = (com.quick.qt.analytics.exposure.b) h.this.f23889d.get(activity);
                            if (bVar != null) {
                                bVar.c();
                            }
                            h.this.b();
                        } catch (Exception e10) {
                            MLog.e(e10);
                        }
                    }

                    @Override // com.quick.qt.analytics.exposure.h.a
                    public int d(Activity activity) {
                        com.quick.qt.analytics.exposure.b bVar;
                        try {
                            if (h.this.f23889d == null || (bVar = (com.quick.qt.analytics.exposure.b) h.this.f23889d.get(activity)) == null) {
                                return 0;
                            }
                            return bVar.a();
                        } catch (Exception e10) {
                            MLog.e(e10);
                            return 0;
                        }
                    }

                    @Override // com.quick.qt.analytics.exposure.h.a
                    public Collection<d> e(Activity activity) {
                        com.quick.qt.analytics.exposure.b bVar;
                        try {
                            if (h.this.f23889d == null || (bVar = (com.quick.qt.analytics.exposure.b) h.this.f23889d.get(activity)) == null) {
                                return null;
                            }
                            return bVar.b();
                        } catch (Exception e10) {
                            MLog.e(e10);
                            return null;
                        }
                    }
                };
                this.f23890e = aVar;
                this.f23895l = new g(aVar);
                bg.a().a(this.f23895l);
            }
        } catch (Exception e10) {
            MLog.e(e10);
        }
    }

    private Activity b(View view, QTExposureData qTExposureData) throws Exception {
        d dVarA = null;
        if (view == null || qTExposureData == null) {
            return null;
        }
        Activity activityA = u.a(view.getContext(), view);
        if (activityA == null) {
            activityA = com.quick.qt.analytics.autotrack.d.a().b();
        }
        if (activityA == null) {
            return null;
        }
        a();
        com.quick.qt.analytics.exposure.b bVar = this.f23889d.get(activityA);
        if (bVar == null) {
            bVar = new com.quick.qt.analytics.exposure.b();
            this.f23889d.put(activityA, bVar);
        }
        if (qTExposureData.getExposureConfig() == null) {
            qTExposureData.setExposureConfig(this.c);
        }
        MLog.i(f23887a, "view.tag = " + view.getTag(R.id.qt_analytics_tag_view_exp_id_key));
        String viewMultipleId = qTExposureData.getViewMultipleId();
        if (!TextUtils.isEmpty(viewMultipleId)) {
            d dVarA2 = bVar.a(viewMultipleId);
            d dVarA3 = bVar.a(view);
            if (dVarA3 != null && dVarA3.b() != null && dVarA3.j() != null && !dVarA3.j().equals(qTExposureData.getViewMultipleId())) {
                dVarA3.a(false);
            }
            if (dVarA2 != null) {
                dVarA = dVarA2.clone();
                dVarA.a(view);
                dVarA.a(qTExposureData);
            }
        } else if (bVar.a(view) != null) {
            dVarA = bVar.a(view);
            dVarA.a(qTExposureData);
        }
        if (dVarA == null) {
            dVarA = new d(qTExposureData, false, false, view);
        }
        dVarA.c(true);
        MLog.i(f23887a, "addExposureView:" + dVarA);
        bVar.a(view, dVarA);
        bVar.a(dVarA);
        return activityA;
    }

    public void a(View view, QTExposureData qTExposureData) {
        Activity activityB;
        try {
            if (a(qTExposureData) && (activityB = b(view, qTExposureData)) != null) {
                this.f23890e.a(activityB);
                g gVar = this.f23895l;
                if (gVar != null) {
                    gVar.a(activityB);
                }
            }
        } catch (Exception e10) {
            MLog.e(e10);
        }
    }

    public synchronized void a(View view, Map<String, Object> map) {
        d dVarA;
        if (view == null) {
            return;
        }
        com.quick.qt.analytics.exposure.b bVar = this.f23889d.get(u.a(view.getContext(), view));
        if (bVar != null && (dVarA = bVar.a(view)) != null && dVarA.b() != null) {
            a(map, dVarA.b().getProperties());
        }
    }

    public void a(Map<String, Object> map, Map<String, Object> map2) {
        if (map == null || map2 == null || map.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            try {
                map2.put(key, map.get(key));
            } catch (Throwable unused) {
            }
        }
    }

    private boolean a(QTExposureData qTExposureData) {
        if (qTExposureData == null) {
            MLog.i("QTExposureData is null");
            return false;
        }
        if (TextUtils.isEmpty(qTExposureData.getEvent())) {
            MLog.i("EventName is empty or null");
            return false;
        }
        QTExposureConfig exposureConfig = qTExposureData.getExposureConfig();
        if (exposureConfig == null) {
            QTExposureConfig qTExposureConfig = this.c;
            if (qTExposureConfig != null && (qTExposureConfig.getMinVisibleRatio() > 1.0f || this.c.getMinVisibleRatio() < CropImageView.DEFAULT_ASPECT_RATIO)) {
                MLog.i("Global QTExposureConfig areaRate must be 0~1");
                qTExposureData.setExposureConfig(new QTExposureConfig.Builder().setMinDuration(this.c.getMinDuration()).setMinVisibleRatio(CropImageView.DEFAULT_ASPECT_RATIO).setRepeated(this.c.isRepeated()).build());
            }
        } else if (exposureConfig.getMinVisibleRatio() > 1.0f || exposureConfig.getMinVisibleRatio() < CropImageView.DEFAULT_ASPECT_RATIO) {
            MLog.e("QTExposureConfig areaRate must be 0~1");
            exposureConfig.setMinVisibleRatio(CropImageView.DEFAULT_ASPECT_RATIO);
            return true;
        }
        return true;
    }

    public void a(View view, String str) {
        if (view == null) {
            return;
        }
        Activity activityA = u.a(view.getContext(), view);
        if (activityA == null) {
            activityA = com.quick.qt.analytics.autotrack.d.a().b();
        }
        if (activityA == null) {
            return;
        }
        WeakHashMap<Activity, com.quick.qt.analytics.exposure.b> weakHashMap = this.f23889d;
        com.quick.qt.analytics.exposure.b bVar = weakHashMap != null ? weakHashMap.get(activityA) : null;
        if (bVar != null) {
            bVar.a(view, str);
        }
    }
}
