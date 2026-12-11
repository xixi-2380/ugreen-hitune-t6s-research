package p245t7;

import android.view.View;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.ugreen.unisdk.h6magic.utlis.g;
import p255u7.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface a {
    void a(d dVar, int i3, int i10);

    void b(SmartRefreshLayout smartRefreshLayout, int i3, int i10);

    int d(d dVar, boolean z10);

    void e(g gVar, int i3, int i10);

    void f(SmartRefreshLayout smartRefreshLayout, RefreshState refreshState, RefreshState refreshState2);

    b getSpinnerStyle();

    View getView();

    void setPrimaryColors(int... iArr);
}
