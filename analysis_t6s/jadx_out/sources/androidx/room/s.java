package androidx.room;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f13634b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f13635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f13636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f13637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.profileinstaller.b f13638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.profileinstaller.b f13639h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13640i;
    public final RoomDatabase.JournalMode j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13641l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f13642m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final v f13643n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final LinkedHashSet f13644o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public HashSet f13645p;

    public s(Context context, Class cls, String str) {
        kotlin.jvm.internal.h.g(context, "context");
        this.f13633a = context;
        this.f13634b = cls;
        this.c = str;
        this.f13635d = new ArrayList();
        this.f13636e = new ArrayList();
        this.f13637f = new ArrayList();
        this.j = RoomDatabase.JournalMode.AUTOMATIC;
        this.k = true;
        this.f13642m = -1L;
        this.f13643n = new v(0);
        this.f13644o = new LinkedHashSet();
    }

    public final void a(R0.a... migrations) {
        kotlin.jvm.internal.h.g(migrations, "migrations");
        if (this.f13645p == null) {
            this.f13645p = new HashSet();
        }
        for (R0.a aVar : migrations) {
            HashSet hashSet = this.f13645p;
            kotlin.jvm.internal.h.d(hashSet);
            hashSet.add(Integer.valueOf(aVar.startVersion));
            HashSet hashSet2 = this.f13645p;
            kotlin.jvm.internal.h.d(hashSet2);
            hashSet2.add(Integer.valueOf(aVar.endVersion));
        }
        this.f13643n.a((R0.a[]) Arrays.copyOf(migrations, migrations.length));
    }

    public final RoomDatabase b() {
        String str;
        androidx.profileinstaller.b bVar = this.f13638g;
        if (bVar == null && this.f13639h == null) {
            androidx.profileinstaller.b bVar2 = p179o.a.f36200f;
            this.f13639h = bVar2;
            this.f13638g = bVar2;
        } else if (bVar != null && this.f13639h == null) {
            this.f13639h = bVar;
        } else if (bVar == null) {
            this.f13638g = this.f13639h;
        }
        HashSet hashSet = this.f13645p;
        LinkedHashSet linkedHashSet = this.f13644o;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (linkedHashSet.contains(Integer.valueOf(iIntValue))) {
                    throw new IllegalArgumentException(p167n.B.b(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ").toString());
                }
            }
        }
        p031c5.e eVar = new p031c5.e();
        if (this.f13642m > 0) {
            if (this.c != null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
        }
        boolean z10 = this.f13640i;
        RoomDatabase.JournalMode journalMode = this.j;
        Context context = this.f13633a;
        RoomDatabase.JournalMode journalModeResolve$room_runtime_release = journalMode.resolve$room_runtime_release(context);
        androidx.profileinstaller.b bVar3 = this.f13638g;
        if (bVar3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        androidx.profileinstaller.b bVar4 = this.f13639h;
        if (bVar4 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        h hVar = new h(context, this.c, eVar, this.f13643n, this.f13635d, z10, journalModeResolve$room_runtime_release, bVar3, bVar4, this.k, this.f13641l, linkedHashSet, this.f13636e, this.f13637f);
        Class cls = this.f13634b;
        Package r3 = cls.getPackage();
        kotlin.jvm.internal.h.d(r3);
        String fullPackage = r3.getName();
        String canonicalName = cls.getCanonicalName();
        kotlin.jvm.internal.h.d(canonicalName);
        kotlin.jvm.internal.h.f(fullPackage, "fullPackage");
        if (fullPackage.length() != 0) {
            canonicalName = canonicalName.substring(fullPackage.length() + 1);
            kotlin.jvm.internal.h.f(canonicalName, "this as java.lang.String).substring(startIndex)");
        }
        String strConcat = kotlin.text.x.r0('.', canonicalName, '_').concat("_Impl");
        try {
            if (fullPackage.length() == 0) {
                str = strConcat;
            } else {
                str = fullPackage + '.' + strConcat;
            }
            Class<?> cls2 = Class.forName(str, true, cls.getClassLoader());
            kotlin.jvm.internal.h.e(cls2, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>");
            RoomDatabase roomDatabase = (RoomDatabase) cls2.getDeclaredConstructor(null).newInstance(null);
            roomDatabase.init(hVar);
            return roomDatabase;
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + strConcat + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + cls.getCanonicalName());
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + cls.getCanonicalName());
        }
    }
}
