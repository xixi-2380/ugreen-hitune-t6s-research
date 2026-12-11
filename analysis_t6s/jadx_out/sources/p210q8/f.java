package p210q8;

import Nb.B;
import Ne.d;
import Ob.h;
import android.net.Uri;
import com.topstep.fitcloud.sdk.exception.FcDfuException;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuMode;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuState;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuType;
import io.reactivex.rxjava3.internal.operators.single.b;
import java.io.File;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import p021b8.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f37439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FcDfuManager$DfuMode f37440b;
    public final /* synthetic */ FcDfuManager$DfuType c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte f37441d;

    public f(i iVar, FcDfuManager$DfuMode fcDfuManager$DfuMode, FcDfuManager$DfuType fcDfuManager$DfuType, byte b10) {
        this.f37439a = iVar;
        this.f37440b = fcDfuManager$DfuMode;
        this.c = fcDfuManager$DfuType;
        this.f37441d = b10;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        final Uri it = (Uri) obj;
        kotlin.jvm.internal.h.g(it, "it");
        i iVar = this.f37439a;
        iVar.f37451f.onNext(new b(FcDfuManager$DfuState.PREPARE_FILE, -1));
        final z zVar = new z(iVar.f37447a, iVar.f37449d);
        final FcDfuManager$DfuType dfuType = this.c;
        kotlin.jvm.internal.h.g(dfuType, "dfuType");
        final byte b10 = this.f37441d;
        final FcDfuManager$DfuMode fcDfuManager$DfuMode = this.f37440b;
        return new b(new B() { // from class: q8.j
            /* JADX WARN: Code duplicated, block: B:22:0x006c  */
            @Override // Nb.B
            public final void a(Nb.z zVar2) {
                boolean z10;
                File file;
                FcDfuManager$DfuType dfuType2 = dfuType;
                kotlin.jvm.internal.h.g(dfuType2, "$dfuType");
                Uri uri = it;
                kotlin.jvm.internal.h.g(uri, "$uri");
                Ne.b bVar = d.f3853a;
                StringBuilder sb2 = new StringBuilder("file prepare dfuType:");
                sb2.append(dfuType2);
                sb2.append(" uri:");
                sb2.append(uri);
                sb2.append(" binFlag:");
                byte b11 = b10;
                sb2.append((int) b11);
                bVar.e(sb2.toString(), new Object[0]);
                String scheme = uri.getScheme();
                FcDfuManager$DfuMode fcDfuManager$DfuMode2 = fcDfuManager$DfuMode;
                if (b11 != 0) {
                    int i3 = k.f37457a[fcDfuManager$DfuMode2.ordinal()];
                    z10 = true;
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (z.r(dfuType2, b11 & 255) <= 0) {
                                z10 = false;
                            }
                        } else if (dfuType2 != FcDfuManager$DfuType.DIAL) {
                            z10 = false;
                        }
                    } else if (dfuType2 == FcDfuManager$DfuType.FIRMWARE || dfuType2 == FcDfuManager$DfuType.UI) {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                try {
                    boolean zEquals = "content".equals(scheme);
                    z zVar3 = zVar;
                    if (zEquals) {
                        file = zVar3.t(uri);
                        if (z10) {
                            z.v(file, fcDfuManager$DfuMode2, dfuType2, b11);
                        }
                    } else {
                        String path = kotlin.jvm.internal.h.b(scheme, "file") ? uri.getPath() : null;
                        file = (path == null || path.length() == 0) ? new File(uri.toString()) : new File(path);
                        if (z10) {
                            file = zVar3.P(file);
                            z.v(file, fcDfuManager$DfuMode2, dfuType2, b11);
                        }
                    }
                    z.w(file);
                    zVar2.onSuccess(file);
                } catch (Exception e10) {
                    if (e10 instanceof FcDfuException) {
                        zVar2.tryOnError(e10);
                    } else {
                        zVar2.tryOnError(c.b(FcDfuException.Companion, 0, e10, 3));
                    }
                }
            }
        }, 0);
    }
}
