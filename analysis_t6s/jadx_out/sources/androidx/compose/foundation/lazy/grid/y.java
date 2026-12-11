package androidx.compose.foundation.lazy.grid;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f8887b;

    public y(int i3, List list) {
        this.f8886a = i3;
        this.f8887b = list;
    }

    public y() {
        this.f8886a = 1;
        this.f8887b = Collections.singletonList(null);
    }

    public y(ArrayList arrayList) {
        this.f8886a = 0;
        this.f8887b = arrayList;
    }
}
