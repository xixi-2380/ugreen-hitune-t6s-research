package A3;

import R1.C0245b;
import R1.n;
import R1.r;
import R1.s;
import R1.x;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.util.Log;
import com.facebook.soloader.SoLoaderULError;
import com.facebook.soloader.u;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements d, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f51b;

    public /* synthetic */ b(Context context, int i3) {
        this.f50a = i3;
        this.f51b = context;
    }

    @Override // R1.s
    public r C(x xVar) {
        switch (this.f50a) {
            case 1:
                return new n(this.f51b, 0);
            default:
                return new C0245b(this.f51b, xVar.a(Integer.class, AssetFileDescriptor.class));
        }
    }

    @Override // A3.d
    public boolean o(UnsatisfiedLinkError unsatisfiedLinkError, u[] uVarArr) {
        if (!(unsatisfiedLinkError instanceof SoLoaderULError)) {
            return false;
        }
        Log.e("SoLoader", "Checking /data/app missing libraries.");
        File file = new File(this.f51b.getApplicationInfo().nativeLibraryDir);
        if (!file.exists()) {
            Log.e("SoLoader", "Native library directory " + file + " does not exist, exiting /data/app recovery.");
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (u uVar : uVarArr) {
            if (uVar instanceof com.facebook.soloader.b) {
                com.facebook.soloader.b bVar = (com.facebook.soloader.b) uVar;
                try {
                    for (com.facebook.soloader.x xVar : bVar.f()) {
                        if (!new File(file, xVar.f20443a).exists()) {
                            arrayList.add(xVar.f20443a);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Log.e("SoLoader", "Missing libraries from " + file + ": " + arrayList.toString() + ", will run prepare on tbe backup so source");
                        bVar.d(0);
                        break;
                    }
                    Log.e("SoLoader", "No libraries missing from " + file);
                    return false;
                } catch (Exception e10) {
                    Log.e("SoLoader", "Encountered an exception while recovering from /data/app failure ", e10);
                    return false;
                }
            }
        }
        for (u uVar2 : uVarArr) {
            if ((uVar2 instanceof com.facebook.soloader.e) && !(uVar2 instanceof com.facebook.soloader.b)) {
                com.facebook.soloader.e eVar = (com.facebook.soloader.e) uVar2;
                eVar.f20424b = 1 | eVar.f20424b;
            }
        }
        Log.e("SoLoader", "Successfully recovered from /data/app disk failure.");
        return true;
    }
}
