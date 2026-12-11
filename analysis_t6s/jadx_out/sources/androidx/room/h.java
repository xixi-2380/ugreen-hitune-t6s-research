package androidx.room;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13604b;
    public final p031c5.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f13605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f13606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f13607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RoomDatabase.JournalMode f13608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f13609h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f13610i;
    public final boolean j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Set f13611l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f13612m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List f13613n;

    public h(Context context, String str, p031c5.e eVar, v migrationContainer, ArrayList arrayList, boolean z10, RoomDatabase.JournalMode journalMode, androidx.profileinstaller.b queryExecutor, androidx.profileinstaller.b transactionExecutor, boolean z11, boolean z12, LinkedHashSet linkedHashSet, ArrayList typeConverters, ArrayList autoMigrationSpecs) {
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(migrationContainer, "migrationContainer");
        kotlin.jvm.internal.h.g(journalMode, "journalMode");
        kotlin.jvm.internal.h.g(queryExecutor, "queryExecutor");
        kotlin.jvm.internal.h.g(transactionExecutor, "transactionExecutor");
        kotlin.jvm.internal.h.g(typeConverters, "typeConverters");
        kotlin.jvm.internal.h.g(autoMigrationSpecs, "autoMigrationSpecs");
        this.f13603a = context;
        this.f13604b = str;
        this.c = eVar;
        this.f13605d = migrationContainer;
        this.f13606e = arrayList;
        this.f13607f = z10;
        this.f13608g = journalMode;
        this.f13609h = queryExecutor;
        this.f13610i = transactionExecutor;
        this.j = z11;
        this.k = z12;
        this.f13611l = linkedHashSet;
        this.f13612m = typeConverters;
        this.f13613n = autoMigrationSpecs;
    }
}
