package com.baidu.location.indoor;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.quick.qt.analytics.pro.az;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class v {
    private SensorManager c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Sensor f17198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Sensor f17199f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Set<b> f17196b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f17200g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f17201h = new float[3];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float[] f17202i = new float[9];
    private float j = -1.0f;
    private int k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f17203l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f17204m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f17205n = 3000;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ArrayList<Long> f17206o = new ArrayList<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SensorEventListener f17195a = new w(this);

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static v f17207a = new v();
    }

    public interface b {
        void a(double d10, double d11, double d12, long j, String str);
    }

    public v() {
        a(com.baidu.location.f.getServiceContext(), 1);
    }

    private void e() {
        int iIntValue;
        try {
            List<Sensor> sensorList = this.c.getSensorList(-1);
            HashMap map = new HashMap();
            map.put(1, 0);
            map.put(10, 1);
            map.put(9, 2);
            map.put(4, 3);
            map.put(2, 4);
            map.put(11, 5);
            map.put(6, 6);
            map.put(14, 7);
            map.put(16, 8);
            int size = map.size();
            char[] cArr = new char[size];
            for (int i3 = 0; i3 < size; i3++) {
                cArr[i3] = '0';
            }
            Iterator<Sensor> it = sensorList.iterator();
            while (it.hasNext()) {
                int type = it.next().getType();
                if (map.get(Integer.valueOf(type)) != null && (iIntValue = ((Integer) map.get(Integer.valueOf(type))).intValue()) < size) {
                    cArr[iIntValue] = '1';
                }
            }
            this.f17203l = new String(cArr);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public synchronized int b() {
        return this.k;
    }

    public double c() {
        return this.j;
    }

    public static /* synthetic */ int b(v vVar) {
        int i3 = vVar.k;
        vVar.k = i3 + 1;
        return i3;
    }

    public String d() {
        return this.f17203l;
    }

    public static v a() {
        return a.f17207a;
    }

    public void b(b bVar) {
        synchronized (this.f17196b) {
            try {
                if (this.f17196b.contains(bVar)) {
                    this.f17196b.remove(bVar);
                }
                if (this.f17196b.size() == 0) {
                    try {
                        this.c.unregisterListener(this.f17195a);
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    if (com.baidu.location.indoor.mapversion.a.c()) {
                        com.baidu.location.indoor.mapversion.a.b();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(Context context, int i3) {
        try {
            SensorManager sensorManager = (SensorManager) context.getSystemService(az.ac);
            this.c = sensorManager;
            this.f17197d = i3;
            this.f17198e = sensorManager.getDefaultSensor(1);
            this.f17199f = this.c.getDefaultSensor(11);
            e();
        } catch (Exception unused) {
        }
    }

    public void a(b bVar) {
        synchronized (this.f17196b) {
            try {
                if (!this.f17196b.contains(bVar)) {
                    this.f17196b.add(bVar);
                }
                if (this.f17196b.size() == 1) {
                    Sensor sensor = this.f17198e;
                    if (sensor != null) {
                        try {
                            this.c.registerListener(this.f17195a, sensor, this.f17197d);
                        } catch (Exception unused) {
                            this.f17200g = false;
                        }
                        if (com.baidu.location.indoor.mapversion.a.c()) {
                            com.baidu.location.indoor.mapversion.a.a();
                        }
                    }
                    Sensor sensor2 = this.f17199f;
                    if (sensor2 != null) {
                        try {
                            this.c.registerListener(this.f17195a, sensor2, this.f17197d);
                        } catch (Exception unused2) {
                            this.f17200g = false;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
