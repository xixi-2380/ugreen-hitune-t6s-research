package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.Pair;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.c f34283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.c[] f34284b;
    public static final z c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f34285d;

    static {
        kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c("org.jspecify.nullness");
        kotlin.reflect.jvm.internal.impl.name.c cVar2 = new kotlin.reflect.jvm.internal.impl.name.c("org.jspecify.annotations");
        f34283a = cVar2;
        kotlin.reflect.jvm.internal.impl.name.c cVar3 = new kotlin.reflect.jvm.internal.impl.name.c("io.reactivex.rxjava3.annotations");
        kotlin.reflect.jvm.internal.impl.name.c cVar4 = new kotlin.reflect.jvm.internal.impl.name.c("org.checkerframework.checker.nullness.compatqual");
        String strB = cVar3.b();
        f34284b = new kotlin.reflect.jvm.internal.impl.name.c[]{new kotlin.reflect.jvm.internal.impl.name.c(strB.concat(".Nullable")), new kotlin.reflect.jvm.internal.impl.name.c(strB.concat(".NonNull"))};
        kotlin.reflect.jvm.internal.impl.name.c cVar5 = new kotlin.reflect.jvm.internal.impl.name.c("org.jetbrains.annotations");
        q qVar = q.f34286d;
        Pair pair = new Pair(cVar5, qVar);
        Pair pair2 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("androidx.annotation"), qVar);
        Pair pair3 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("android.support.annotation"), qVar);
        Pair pair4 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("android.annotation"), qVar);
        Pair pair5 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("com.android.annotations"), qVar);
        Pair pair6 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("org.eclipse.jdt.annotation"), qVar);
        Pair pair7 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("org.checkerframework.checker.nullness.qual"), qVar);
        Pair pair8 = new Pair(cVar4, qVar);
        Pair pair9 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("javax.annotation"), qVar);
        Pair pair10 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("edu.umd.cs.findbugs.annotations"), qVar);
        Pair pair11 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("io.reactivex.annotations"), qVar);
        kotlin.reflect.jvm.internal.impl.name.c cVar6 = new kotlin.reflect.jvm.internal.impl.name.c("androidx.annotation.RecentlyNullable");
        ReportLevel reportLevel = ReportLevel.WARN;
        Pair pair12 = new Pair(cVar6, new q(reportLevel, 4));
        Pair pair13 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("androidx.annotation.RecentlyNonNull"), new q(reportLevel, 4));
        Pair pair14 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("lombok"), qVar);
        kotlin.b bVar = new kotlin.b(2, 1, 0);
        ReportLevel reportLevel2 = ReportLevel.STRICT;
        c = new z(E.O(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, new Pair(cVar, new q(reportLevel, bVar, reportLevel2)), new Pair(cVar2, new q(reportLevel, new kotlin.b(2, 1, 0), reportLevel2)), new Pair(cVar3, new q(reportLevel, new kotlin.b(1, 8, 0), reportLevel2))));
        f34285d = new q(reportLevel, 4);
    }
}
