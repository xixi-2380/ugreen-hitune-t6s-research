package R1;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: R1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0245b implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4387b;
    public final Object c;

    public /* synthetic */ C0245b(int i3, Object obj, Object obj2) {
        this.f4386a = i3;
        this.c = obj;
        this.f4387b = obj2;
    }

    @Override // R1.r
    public final boolean a(Object obj) {
        switch (this.f4386a) {
            case 0:
                Uri uri = (Uri) obj;
                return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
            case 1:
                return true;
            case 2:
                Iterator it = ((ArrayList) this.c).iterator();
                while (it.hasNext()) {
                    if (((r) it.next()).a(obj)) {
                        return true;
                    }
                }
                return false;
            case 3:
                return true;
            default:
                Uri uri2 = (Uri) obj;
                return "android.resource".equals(uri2.getScheme()) && ((Context) this.c).getPackageName().equals(uri2.getAuthority());
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [R1.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [R1.f, java.lang.Object] */
    @Override // R1.r
    public final q b(Object obj, int i3, int i10, N1.g gVar) {
        q qVarB;
        Uri uri;
        switch (this.f4386a) {
            case 0:
                Uri uri2 = (Uri) obj;
                return new q(new p057e2.b(uri2), this.f4387b.j((AssetManager) this.c, uri2.toString().substring(22)));
            case 1:
                Integer num = (Integer) obj;
                Resources.Theme theme = (Resources.Theme) gVar.c(V1.e.f5281b);
                return new q(new p057e2.b(num), new C0248e(theme, theme != null ? theme.getResources() : ((Context) this.c).getResources(), this.f4387b, num.intValue()));
            case 2:
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                N1.d dVar = null;
                for (int i11 = 0; i11 < size; i11++) {
                    r rVar = (r) arrayList.get(i11);
                    if (rVar.a(obj) && (qVarB = rVar.b(obj, i3, i10, gVar)) != null) {
                        dVar = qVarB.f4413a;
                        arrayList2.add(qVarB.c);
                    }
                }
                if (arrayList2.isEmpty() || dVar == null) {
                    return null;
                }
                return new q(dVar, new v(arrayList2, (androidx.core.util.d) this.f4387b));
            case 3:
                Integer num2 = (Integer) obj;
                Resources resources = (Resources) this.f4387b;
                try {
                    uri = Uri.parse("android.resource://" + resources.getResourcePackageName(num2.intValue()) + '/' + resources.getResourceTypeName(num2.intValue()) + '/' + resources.getResourceEntryName(num2.intValue()));
                    break;
                } catch (Resources.NotFoundException e10) {
                    if (Log.isLoggable("ResourceLoader", 5)) {
                        Log.w("ResourceLoader", "Received invalid resource id: " + num2, e10);
                    }
                    uri = null;
                }
                if (uri == null) {
                    return null;
                }
                return ((r) this.c).b(uri, i3, i10, gVar);
            default:
                Uri uri3 = (Uri) obj;
                r rVar2 = (r) this.f4387b;
                List<String> pathSegments = uri3.getPathSegments();
                q qVarB2 = null;
                if (pathSegments.size() == 1) {
                    try {
                        int i12 = Integer.parseInt(uri3.getPathSegments().get(0));
                        if (i12 != 0) {
                            qVarB2 = rVar2.b(Integer.valueOf(i12), i3, i10, gVar);
                        } else if (Log.isLoggable("ResourceUriLoader", 5)) {
                            Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri3);
                        }
                        return qVarB2;
                    } catch (NumberFormatException e11) {
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return qVarB2;
                        }
                        Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri3, e11);
                        return qVarB2;
                    }
                }
                if (pathSegments.size() != 2) {
                    if (!Log.isLoggable("ResourceUriLoader", 5)) {
                        return null;
                    }
                    Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri3);
                    return null;
                }
                List<String> pathSegments2 = uri3.getPathSegments();
                String str = pathSegments2.get(0);
                String str2 = pathSegments2.get(1);
                Context context = (Context) this.c;
                int identifier = context.getResources().getIdentifier(str2, str, context.getPackageName());
                if (identifier != 0) {
                    return rVar2.b(Integer.valueOf(identifier), i3, i10, gVar);
                }
                if (!Log.isLoggable("ResourceUriLoader", 5)) {
                    return null;
                }
                Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri3);
                return null;
        }
    }

    public String toString() {
        switch (this.f4386a) {
            case 2:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.c).toArray()) + '}';
            default:
                return super.toString();
        }
    }

    public C0245b(Resources resources, r rVar) {
        this.f4386a = 3;
        this.f4387b = resources;
        this.c = rVar;
    }

    public C0245b(Context context, InterfaceC0249f interfaceC0249f) {
        this.f4386a = 1;
        this.c = context.getApplicationContext();
        this.f4387b = interfaceC0249f;
    }

    public C0245b(Context context, r rVar) {
        this.f4386a = 4;
        this.c = context.getApplicationContext();
        this.f4387b = rVar;
    }
}
