package kotlin.reflect.jvm.internal;

import java.lang.reflect.Method;
import java.util.Comparator;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.text.Regex;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1955e implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33980a;

    public /* synthetic */ C1955e(int i3) {
        this.f33980a = i3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f33980a) {
            case 0:
                return R5.a.l(((Method) obj).getName(), ((Method) obj2).getName());
            case 1:
                return R5.a.l(((U) ((kotlin.reflect.p) obj)).getName(), ((U) ((kotlin.reflect.p) obj2)).getName());
            default:
                Regex regex = D.f33925a;
                Integer numB = AbstractC1973n.b((C1972m) obj, (C1972m) obj2);
                if (numB != null) {
                    return numB.intValue();
                }
                return 0;
        }
    }
}
