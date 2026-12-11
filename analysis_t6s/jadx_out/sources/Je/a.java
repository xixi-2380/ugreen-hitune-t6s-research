package Je;

import R1.C0245b;
import R1.InterfaceC0249f;
import R1.r;
import R1.s;
import R1.x;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements s, InterfaceC0249f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f2999a;

    @Override // R1.s
    public r C(x xVar) {
        return new C0245b(this.f2999a, this);
    }

    @Override // R1.InterfaceC0249f
    public Object F(int i3, Resources.Theme theme, Resources resources) {
        Context context = this.f2999a;
        return p289y3.a.B(context, context, i3, theme);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0078 A[Catch: all -> 0x0089, Exception -> 0x009c, TRY_ENTER, TryCatch #0 {Exception -> 0x009c, blocks: (B:26:0x0078, B:28:0x007e, B:31:0x008d), top: B:46:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x007e A[Catch: all -> 0x0089, Exception -> 0x009c, TryCatch #0 {Exception -> 0x009c, blocks: (B:26:0x0078, B:28:0x007e, B:31:0x008d), top: B:46:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x008d A[Catch: all -> 0x0089, Exception -> 0x009c, TRY_LEAVE, TryCatch #0 {Exception -> 0x009c, blocks: (B:26:0x0078, B:28:0x007e, B:31:0x008d), top: B:46:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v9, types: [android.database.Cursor] */
    public String a(int i3, String str) throws Throwable {
        Uri uri;
        Uri uri2;
        ?? Query;
        Throwable th;
        ?? r3 = 0;
        string = null;
        string = null;
        string = null;
        String string = null;
        try {
            if (i3 == 0) {
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID");
            } else if (i3 == 1) {
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/VAID_" + str);
            } else if (i3 == 2) {
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/AAID_" + str);
            } else if (i3 == 3) {
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/UDID");
            } else if (i3 != 4) {
                if (i3 != 5) {
                    uri2 = null;
                    Query = i3;
                } else {
                    uri = Uri.parse("content://com.vivo.abe.exidentifier/guid");
                }
                if (uri2 == null) {
                    return null;
                }
                try {
                    Query = this.f2999a.getContentResolver().query(uri2, null, null, null, null);
                    try {
                        if (Query != 0) {
                            Log.d("VMS_SDK_DB", "return cursor is null,return");
                        } else if (Query.moveToNext()) {
                            string = Query.getString(Query.getColumnIndex(TmpConstant.PROPERTY_VALUE));
                        }
                        if (Query != 0) {
                            Query.close();
                        }
                        return string;
                    } catch (Exception unused) {
                        Log.e("VMS_SDK_DB", "return cursor is error");
                        if (Query != 0) {
                            Query.close();
                        }
                        return string;
                    }
                } catch (Exception unused2) {
                    Query = 0;
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAIDSTATUS_" + str);
            }
            if (uri2 == null) {
                return null;
            }
            Query = this.f2999a.getContentResolver().query(uri2, null, null, null, null);
            if (Query != 0) {
                Log.d("VMS_SDK_DB", "return cursor is null,return");
            } else if (Query.moveToNext()) {
                string = Query.getString(Query.getColumnIndex(TmpConstant.PROPERTY_VALUE));
            }
            if (Query != 0) {
                Query.close();
            }
            return string;
        } catch (Throwable th3) {
            th = th3;
            r3 = Query;
        }
        uri2 = uri;
        Query = uri;
        if (r3 == 0) {
            throw th;
        }
        r3.close();
        throw th;
    }

    @Override // R1.InterfaceC0249f
    public Class b() {
        return Drawable.class;
    }

    @Override // R1.InterfaceC0249f
    public /* bridge */ /* synthetic */ void close(Object obj) {
    }
}
