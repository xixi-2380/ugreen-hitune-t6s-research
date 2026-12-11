package Y5;

import android.os.SystemClock;
import android.view.View;
import androidx.recyclerview.widget.M0;
import com.ugreen.iot.adapter.C1547k;
import com.ugreen.iot.adapter.C1549m;
import com.ugreen.iot.adapter.C1552p;
import com.ugreen.iot.adapter.J;
import com.ugreen.iot.adapter.P;
import com.ugreen.iot.adapter.U;
import com.ugreen.iot.adapter.Z;
import com.ugreen.iot.ui.dev.K;
import com.ugreen.iot.ui.dev.x;
import com.ugreen.iot.ui.user.r;
import com.youth.banner.adapter.BannerAdapter;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6269b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k(int i3, Object obj, Object obj2) {
        this.f6268a = i3;
        this.f6269b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long jLongValue;
        long jLongValue2;
        switch (this.f6268a) {
            case 0:
                com.ugreen.commonui.dialog.permission.f fVar = (com.ugreen.commonui.dialog.permission.f) this.f6269b;
                a aVar = (a) this.c;
                fVar.dismiss();
                aVar.b();
                break;
            case 1:
                ((C1552p) this.f6269b).c.invoke((C1547k) this.c);
                break;
            case 2:
                ((K) ((J) this.f6269b).f28252d).invoke((p022b9.f) this.c);
                break;
            case 3:
                ((Function1) ((J) this.f6269b).f28253e).invoke((p022b9.g) this.c);
                break;
            case 4:
                ((K) ((J) this.f6269b).f28253e).invoke((p022b9.g) this.c);
                break;
            case 5:
                ((x) ((P) this.f6269b).f28265f).invoke((p008a9.c) this.c);
                break;
            case 6:
                ((x) ((P) this.f6269b).f28265f).invoke((p008a9.c) this.c);
                break;
            case 7:
                ((Function1) this.f6269b).invoke((p022b9.i) this.c);
                break;
            case 8:
                C1549m c1549m = (C1549m) this.f6269b;
                U u3 = (U) this.c;
                int i3 = c1549m.c;
                c1549m.c = u3.getAdapterPosition();
                if (i3 != -1) {
                    c1549m.notifyItemChanged(i3);
                }
                int i10 = c1549m.c;
                if (i10 != -1) {
                    c1549m.notifyItemChanged(i10);
                }
                ((r) c1549m.f28309d).invoke(Integer.valueOf(c1549m.c));
                break;
            case 9:
                ((Z) this.f6269b).f28274e.invoke((p022b9.j) this.c);
                break;
            case 10:
                ((BannerAdapter) this.f6269b).lambda$onCreateViewHolder$1((M0) this.c, view);
                break;
            case 11:
                R3.m mVar = (R3.m) this.f6269b;
                p051dc.a action = (p051dc.a) this.c;
                kotlin.jvm.internal.h.g(action, "$action");
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - mVar.f4469a > 1000) {
                    mVar.f4469a = jElapsedRealtime;
                    action.invoke();
                }
                break;
            default:
                View view2 = (View) this.f6269b;
                Function1 function1 = (Function1) this.c;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (view2.getTag(999999999) != null) {
                    Object tag = view2.getTag(999999999);
                    kotlin.jvm.internal.h.e(tag, "null cannot be cast to non-null type kotlin.Long");
                    jLongValue = ((Long) tag).longValue();
                } else {
                    jLongValue = 0;
                }
                long j = jCurrentTimeMillis - jLongValue;
                if (view2.getTag(999999998) != null) {
                    Object tag2 = view2.getTag(999999998);
                    kotlin.jvm.internal.h.e(tag2, "null cannot be cast to non-null type kotlin.Long");
                    jLongValue2 = ((Long) tag2).longValue();
                } else {
                    jLongValue2 = -1;
                }
                if (j >= jLongValue2) {
                    view2.setTag(999999999, Long.valueOf(jCurrentTimeMillis));
                    kotlin.jvm.internal.h.e(view, "null cannot be cast to non-null type T of com.ugreen.commonui.ext.ViewExtKt.clickWithTrigger");
                    function1.invoke(view);
                }
                break;
        }
    }
}
