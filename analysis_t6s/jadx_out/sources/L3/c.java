package L3;

import androidx.recyclerview.widget.A0;
import androidx.recyclerview.widget.I0;
import androidx.recyclerview.widget.LinearLayoutManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends LinearLayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f3175a;

    public c(i iVar) {
        this.f3175a = iVar;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1004s0
    public final int scrollVerticallyBy(int i3, A0 a2, I0 i10) {
        try {
            float[] fArr = new float[9];
            this.f3175a.c.getValues(fArr);
            return super.scrollVerticallyBy(Math.round(i3 / fArr[4]), a2, i10);
        } catch (Exception unused) {
            return super.scrollVerticallyBy(i3, a2, i10);
        }
    }
}
