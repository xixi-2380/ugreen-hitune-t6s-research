package com.gyf.immersionbar;

import B4.z;
import android.app.Fragment;
import android.content.res.Configuration;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z f22290a;

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        z zVar = this.f22290a;
        if (zVar != null) {
            getResources().getConfiguration();
            zVar.a();
        }
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        z zVar = this.f22290a;
        if (zVar != null) {
            zVar.c();
        }
    }

    @Override // android.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        z zVar = this.f22290a;
        if (zVar != null) {
            zVar.d();
            this.f22290a = null;
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        z zVar = this.f22290a;
        if (zVar != null) {
            zVar.e();
        }
    }
}
