package J4;

import android.view.View;
import androidx.core.view.AbstractC0872f0;
import androidx.customview.widget.g;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.tencent.bugly.crashreport.biz.UserInfoBean;
import com.tencent.bugly.proguard.al;
import com.tencent.bugly.proguard.r;
import com.ugreen.unisdk.h6magic.utlis.f;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2905b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2906d;

    public /* synthetic */ c(Object obj, int i3, Object obj2, boolean z10) {
        this.f2904a = i3;
        this.f2906d = obj;
        this.c = obj2;
        this.f2905b = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar;
        int i3 = this.f2904a;
        boolean z10 = this.f2905b;
        Object obj = this.f2906d;
        Object obj2 = this.c;
        switch (i3) {
            case 0:
                View view = (View) obj2;
                SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) obj;
                g gVar = swipeDismissBehavior.f21053a;
                if (gVar != null && gVar.h()) {
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    view.postOnAnimation(this);
                    break;
                } else if (z10 && (fVar = swipeDismissBehavior.f21054b) != null) {
                    fVar.o(view);
                    break;
                }
                break;
            default:
                UserInfoBean userInfoBean = (UserInfoBean) obj2;
                r rVar = (r) obj;
                if (rVar.f26743d) {
                    if (userInfoBean != null) {
                        try {
                            r.a(userInfoBean);
                            al.c("[UserInfo] Record user info.", new Object[0]);
                            rVar.a(userInfoBean, false);
                        } catch (Throwable th) {
                            if (al.a(th)) {
                                return;
                            }
                            th.printStackTrace();
                        }
                    }
                    if (z10) {
                        rVar.b();
                    }
                    break;
                }
                break;
        }
    }
}
