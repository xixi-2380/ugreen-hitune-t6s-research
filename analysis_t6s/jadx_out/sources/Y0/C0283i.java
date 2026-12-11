package Y0;

import android.content.DialogInterface;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.facebook.react.views.modal.ReactModalHostView;
import com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener;
import com.jieli.jl_rcsp.interfaces.watch.OnUpdateResourceCallback;
import com.jieli.jl_rcsp.watch.fatfs.FatFsWatch;
import java.util.ArrayList;

/* JADX INFO: renamed from: Y0.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0283i implements ReactModalHostView.OnRequestCloseListener, OnFatFsOpResultListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f5997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5998b;
    public final /* synthetic */ Object c;

    public /* synthetic */ C0283i(Object obj, Object obj2, Object obj3) {
        this.f5997a = obj;
        this.f5998b = obj2;
        this.c = obj3;
    }

    @Override // com.facebook.react.views.modal.ReactModalHostView.OnRequestCloseListener
    public void onRequestClose(DialogInterface dialogInterface) {
        ReactModalHostManager.addEventEmitters$lambda$0((EventDispatcher) this.f5997a, (ThemedReactContext) this.f5998b, (ReactModalHostView) this.c, dialogInterface);
    }

    @Override // com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener
    public void onResult(Object obj) {
        ((FatFsWatch) this.f5997a).a((OnUpdateResourceCallback) this.f5998b, (String) this.c, (ArrayList) obj);
    }

    public /* synthetic */ C0283i(Runnable runnable, x xVar, Runnable runnable2) {
        this.f5997a = runnable;
        this.c = xVar;
        this.f5998b = runnable2;
    }
}
