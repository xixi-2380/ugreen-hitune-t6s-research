package p055e0;

import java.util.ArrayList;
import java.util.Iterator;
import p107i.AbstractActivityC1757j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f30174a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractActivityC1757j f30175b;

    public r(AbstractActivityC1757j abstractActivityC1757j) {
        this.f30175b = abstractActivityC1757j;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f30174a.iterator();
    }
}
