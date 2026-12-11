package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.compose.foundation.text.o;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import p071f2.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Bitmap.Config[] f19383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Bitmap.Config[] f19384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Bitmap.Config[] f19385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Bitmap.Config[] f19386g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Bitmap.Config[] f19387h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f19388a = new e(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X1.b f19389b = new X1.b(28);
    public final HashMap c = new HashMap();

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f19383d = configArr;
        f19384e = configArr;
        f19385f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f19386g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f19387h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String c(int i3, Bitmap.Config config) {
        return "[" + i3 + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapD.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapD.remove(num);
                return;
            } else {
                navigableMapD.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + c(n.c(bitmap), bitmap.getConfig()) + ", this: " + this);
    }

    public final Bitmap b(int i3, int i10, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int iD = n.d(config) * i3 * i10;
        e eVar = this.f19388a;
        h hVarE1 = (h) ((ArrayDeque) eVar.f158b).poll();
        if (hVarE1 == null) {
            hVarE1 = eVar.E1();
        }
        j jVar = (j) hVarE1;
        jVar.f19382b = iD;
        jVar.c = config;
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(config)) {
            int i11 = i.f19380a[config.ordinal()];
            if (i11 == 1) {
                configArr = f19383d;
            } else if (i11 == 2) {
                configArr = f19385f;
            } else if (i11 != 3) {
                configArr = i11 != 4 ? new Bitmap.Config[]{config} : f19387h;
            } else {
                configArr = f19386g;
            }
        } else {
            configArr = f19384e;
        }
        for (Bitmap.Config config2 : configArr) {
            Integer num = (Integer) d(config2).ceilingKey(Integer.valueOf(iD));
            if (num != null && num.intValue() <= iD * 8) {
                if (num.intValue() == iD && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                eVar.v1(jVar);
                int iIntValue = num.intValue();
                h hVarE2 = (h) ((ArrayDeque) eVar.f158b).poll();
                if (hVarE2 == null) {
                    hVarE2 = eVar.E1();
                }
                jVar = (j) hVarE2;
                jVar.f19382b = iIntValue;
                jVar.c = config2;
                break;
            }
        }
        Bitmap bitmap = (Bitmap) this.f19389b.y(jVar);
        if (bitmap != null) {
            a(Integer.valueOf(jVar.f19382b), bitmap);
            bitmap.reconfigure(i3, i10, config);
        }
        return bitmap;
    }

    public final NavigableMap d(Bitmap.Config config) {
        HashMap map = this.c;
        NavigableMap navigableMap = (NavigableMap) map.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(config, treeMap);
        return treeMap;
    }

    public final void e(Bitmap bitmap) {
        int iC = n.c(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        e eVar = this.f19388a;
        h hVarE1 = (h) ((ArrayDeque) eVar.f158b).poll();
        if (hVarE1 == null) {
            hVarE1 = eVar.E1();
        }
        j jVar = (j) hVarE1;
        jVar.f19382b = iC;
        jVar.c = config;
        this.f19389b.H(jVar, bitmap);
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num = (Integer) navigableMapD.get(Integer.valueOf(jVar.f19382b));
        navigableMapD.put(Integer.valueOf(jVar.f19382b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public final String toString() {
        StringBuilder sbW = o.w("SizeConfigStrategy{groupedMap=");
        sbW.append(this.f19389b);
        sbW.append(", sortedSizes=(");
        HashMap map = this.c;
        for (Map.Entry entry : map.entrySet()) {
            sbW.append(entry.getKey());
            sbW.append('[');
            sbW.append(entry.getValue());
            sbW.append("], ");
        }
        if (!map.isEmpty()) {
            sbW.replace(sbW.length() - 2, sbW.length(), "");
        }
        sbW.append(")}");
        return sbW.toString();
    }
}
