package androidx.room;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import kotlin.collections.builders.SetBuilder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String[] f13620n = {"UPDATE", OkHttpUtils.METHOD.DELETE, "INSERT"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f13621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f13622b;
    public final HashMap c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f13623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f13624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f13625f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f13626g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile T0.e f13627h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final E4.c f13628i;
    public final p189p.f j;
    public final Object k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f13629l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final B4.z f13630m;

    public p(RoomDatabase roomDatabase, HashMap map, HashMap map2, String... strArr) {
        String lowerCase;
        this.f13621a = roomDatabase;
        this.f13622b = map;
        this.c = map2;
        this.f13628i = new E4.c(strArr.length);
        kotlin.jvm.internal.h.f(Collections.newSetFromMap(new IdentityHashMap()), "newSetFromMap(IdentityHashMap())");
        this.j = new p189p.f();
        this.k = new Object();
        this.f13629l = new Object();
        this.f13623d = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i3 = 0; i3 < length; i3++) {
            String str = strArr[i3];
            Locale US = Locale.US;
            kotlin.jvm.internal.h.f(US, "US");
            String lowerCase2 = str.toLowerCase(US);
            kotlin.jvm.internal.h.f(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            this.f13623d.put(lowerCase2, Integer.valueOf(i3));
            String str2 = (String) this.f13622b.get(strArr[i3]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(US);
                kotlin.jvm.internal.h.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i3] = lowerCase2;
        }
        this.f13624e = strArr2;
        for (Map.Entry entry : this.f13622b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale US2 = Locale.US;
            kotlin.jvm.internal.h.f(US2, "US");
            String lowerCase3 = str3.toLowerCase(US2);
            kotlin.jvm.internal.h.f(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
            if (this.f13623d.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(US2);
                kotlin.jvm.internal.h.f(lowerCase4, "this as java.lang.String).toLowerCase(locale)");
                LinkedHashMap linkedHashMap = this.f13623d;
                linkedHashMap.put(lowerCase4, kotlin.collections.E.K(lowerCase3, linkedHashMap));
            }
        }
        this.f13630m = new B4.z(this, 19);
    }

    public final void a(Ac.c observer) {
        o oVar;
        boolean z10;
        kotlin.jvm.internal.h.g(observer, "observer");
        String[] strArr = (String[]) observer.f158b;
        HashMap map = this.c;
        SetBuilder setBuilder = new SetBuilder();
        for (String str : strArr) {
            Locale US = Locale.US;
            kotlin.jvm.internal.h.f(US, "US");
            String lowerCase = str.toLowerCase(US);
            kotlin.jvm.internal.h.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (map.containsKey(lowerCase)) {
                String lowerCase2 = str.toLowerCase(US);
                kotlin.jvm.internal.h.f(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                Object obj = map.get(lowerCase2);
                kotlin.jvm.internal.h.d(obj);
                setBuilder.addAll((Collection) obj);
            } else {
                setBuilder.add(str);
            }
        }
        String[] strArr2 = (String[]) setBuilder.build().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(strArr2.length);
        for (String str2 : strArr2) {
            LinkedHashMap linkedHashMap = this.f13623d;
            Locale US2 = Locale.US;
            kotlin.jvm.internal.h.f(US2, "US");
            String lowerCase3 = str2.toLowerCase(US2);
            kotlin.jvm.internal.h.f(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
            Integer num = (Integer) linkedHashMap.get(lowerCase3);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name ".concat(str2));
            }
            arrayList.add(num);
        }
        int[] iArrD1 = kotlin.collections.s.d1(arrayList);
        o oVar2 = new o(observer, iArrD1, strArr2);
        synchronized (this.j) {
            oVar = (o) this.j.b(observer, oVar2);
        }
        if (oVar == null) {
            E4.c cVar = this.f13628i;
            int[] tableIds = Arrays.copyOf(iArrD1, iArrD1.length);
            cVar.getClass();
            kotlin.jvm.internal.h.g(tableIds, "tableIds");
            synchronized (cVar) {
                z10 = false;
                for (int i3 : tableIds) {
                    long[] jArr = (long[]) cVar.f1246b;
                    long j = jArr[i3];
                    jArr[i3] = 1 + j;
                    if (j == 0) {
                        z10 = true;
                        cVar.f1245a = true;
                    }
                }
            }
            if (z10) {
                RoomDatabase roomDatabase = this.f13621a;
                if (roomDatabase.isOpenInternal()) {
                    e(roomDatabase.getOpenHelper().Q());
                }
            }
        }
    }

    public final boolean b() {
        if (!this.f13621a.isOpenInternal()) {
            return false;
        }
        if (!this.f13626g) {
            this.f13621a.getOpenHelper().Q();
        }
        if (this.f13626g) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public final void c(Ac.c observer) {
        o oVar;
        boolean z10;
        kotlin.jvm.internal.h.g(observer, "observer");
        synchronized (this.j) {
            oVar = (o) this.j.d(observer);
        }
        if (oVar != null) {
            E4.c cVar = this.f13628i;
            int[] iArr = oVar.f13618b;
            int[] tableIds = Arrays.copyOf(iArr, iArr.length);
            cVar.getClass();
            kotlin.jvm.internal.h.g(tableIds, "tableIds");
            synchronized (cVar) {
                z10 = false;
                for (int i3 : tableIds) {
                    long[] jArr = (long[]) cVar.f1246b;
                    long j = jArr[i3];
                    jArr[i3] = j - 1;
                    if (j == 1) {
                        z10 = true;
                        cVar.f1245a = true;
                    }
                }
            }
            if (z10) {
                RoomDatabase roomDatabase = this.f13621a;
                if (roomDatabase.isOpenInternal()) {
                    e(roomDatabase.getOpenHelper().Q());
                }
            }
        }
    }

    public final void d(T0.a aVar, int i3) {
        aVar.h("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i3 + ", 0)");
        String str = this.f13624e[i3];
        for (int i10 = 0; i10 < 3; i10++) {
            String str2 = f13620n[i10];
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + g.g(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i3 + " AND invalidated = 0; END";
            kotlin.jvm.internal.h.f(str3, "StringBuilder().apply(builderAction).toString()");
            aVar.h(str3);
        }
    }

    public final void e(T0.a database) {
        kotlin.jvm.internal.h.g(database, "database");
        if (database.X()) {
            return;
        }
        try {
            Lock closeLock$room_runtime_release = this.f13621a.getCloseLock$room_runtime_release();
            closeLock$room_runtime_release.lock();
            try {
                synchronized (this.k) {
                    try {
                        int[] iArrG = this.f13628i.g();
                        if (iArrG != null) {
                            if (database.Y()) {
                                database.t();
                            } else {
                                database.f();
                            }
                            try {
                                int length = iArrG.length;
                                int i3 = 0;
                                int i10 = 0;
                                while (i3 < length) {
                                    int i11 = iArrG[i3];
                                    int i12 = i10 + 1;
                                    if (i11 == 1) {
                                        d(database, i10);
                                    } else if (i11 == 2) {
                                        String str = this.f13624e[i10];
                                        String[] strArr = f13620n;
                                        for (int i13 = 0; i13 < 3; i13++) {
                                            String str2 = "DROP TRIGGER IF EXISTS " + g.g(str, strArr[i13]);
                                            kotlin.jvm.internal.h.f(str2, "StringBuilder().apply(builderAction).toString()");
                                            database.h(str2);
                                        }
                                    }
                                    i3++;
                                    i10 = i12;
                                }
                                database.q();
                                database.z();
                            } catch (Throwable th) {
                                database.z();
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                closeLock$room_runtime_release.unlock();
            } catch (Throwable th3) {
                closeLock$room_runtime_release.unlock();
                throw th3;
            }
        } catch (SQLiteException e10) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
        } catch (IllegalStateException e11) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e11);
        }
    }
}
