package S0;

import android.database.Cursor;
import com.alibaba.sdk.android.oss.common.OSSHeaders;
import com.quick.qt.analytics.pro.az;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.E;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f4628b;
    public final Set c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f4629d;

    public e(String str, Map columns, Set foreignKeys, Set set) {
        h.g(columns, "columns");
        h.g(foreignKeys, "foreignKeys");
        this.f4627a = str;
        this.f4628b = columns;
        this.c = foreignKeys;
        this.f4629d = set;
    }

    public static final e a(T0.a database, String str) {
        Map mapBuild;
        h.g(database, "database");
        Cursor cursorS = database.S("PRAGMA table_info(`" + str + "`)");
        try {
            if (cursorS.getColumnCount() <= 0) {
                mapBuild = E.J();
                cursorS.close();
            } else {
                int columnIndex = cursorS.getColumnIndex("name");
                int columnIndex2 = cursorS.getColumnIndex("type");
                int columnIndex3 = cursorS.getColumnIndex("notnull");
                int columnIndex4 = cursorS.getColumnIndex("pk");
                int columnIndex5 = cursorS.getColumnIndex("dflt_value");
                MapBuilder mapBuilder = new MapBuilder();
                while (cursorS.moveToNext()) {
                    String name = cursorS.getString(columnIndex);
                    String type = cursorS.getString(columnIndex2);
                    boolean z10 = cursorS.getInt(columnIndex3) != 0;
                    int i3 = cursorS.getInt(columnIndex4);
                    String string = cursorS.getString(columnIndex5);
                    h.f(name, "name");
                    h.f(type, "type");
                    mapBuilder.put(name, new a(name, type, string, i3, 2, z10));
                }
                mapBuild = mapBuilder.build();
                cursorS.close();
            }
            Cursor cursorS2 = database.S("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int columnIndex6 = cursorS2.getColumnIndex("id");
                int columnIndex7 = cursorS2.getColumnIndex(RtspHeaders.Values.SEQ);
                int columnIndex8 = cursorS2.getColumnIndex("table");
                int columnIndex9 = cursorS2.getColumnIndex("on_delete");
                int columnIndex10 = cursorS2.getColumnIndex("on_update");
                List listV = com.facebook.imagepipeline.nativecode.b.V(cursorS2);
                cursorS2.moveToPosition(-1);
                SetBuilder setBuilder = new SetBuilder();
                while (cursorS2.moveToNext()) {
                    if (cursorS2.getInt(columnIndex7) == 0) {
                        int i10 = cursorS2.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i11 = columnIndex6;
                        ArrayList<c> arrayList3 = new ArrayList();
                        for (Object obj : listV) {
                            int i12 = columnIndex7;
                            List list = listV;
                            if (((c) obj).f4621a == i10) {
                                arrayList3.add(obj);
                            }
                            columnIndex7 = i12;
                            listV = list;
                        }
                        int i13 = columnIndex7;
                        List list2 = listV;
                        for (c cVar : arrayList3) {
                            arrayList.add(cVar.c);
                            arrayList2.add(cVar.f4623d);
                        }
                        String string2 = cursorS2.getString(columnIndex8);
                        h.f(string2, "cursor.getString(tableColumnIndex)");
                        String string3 = cursorS2.getString(columnIndex9);
                        h.f(string3, "cursor.getString(onDeleteColumnIndex)");
                        String string4 = cursorS2.getString(columnIndex10);
                        h.f(string4, "cursor.getString(onUpdateColumnIndex)");
                        setBuilder.add(new b(string2, string3, string4, arrayList, arrayList2));
                        columnIndex6 = i11;
                        columnIndex7 = i13;
                        listV = list2;
                    }
                }
                Set setBuild = setBuilder.build();
                cursorS2.close();
                Cursor cursorS3 = database.S("PRAGMA index_list(`" + str + "`)");
                try {
                    int columnIndex11 = cursorS3.getColumnIndex("name");
                    int columnIndex12 = cursorS3.getColumnIndex(OSSHeaders.ORIGIN);
                    int columnIndex13 = cursorS3.getColumnIndex("unique");
                    Set setBuild2 = null;
                    if (columnIndex11 == -1 || columnIndex12 == -1 || columnIndex13 == -1) {
                        cursorS3.close();
                    } else {
                        SetBuilder setBuilder2 = new SetBuilder();
                        while (cursorS3.moveToNext()) {
                            if (az.aF.equals(cursorS3.getString(columnIndex12))) {
                                String name2 = cursorS3.getString(columnIndex11);
                                boolean z11 = cursorS3.getInt(columnIndex13) == 1;
                                h.f(name2, "name");
                                d dVarW = com.facebook.imagepipeline.nativecode.b.W(database, name2, z11);
                                if (dVarW == null) {
                                    cursorS3.close();
                                } else {
                                    setBuilder2.add(dVarW);
                                }
                            }
                        }
                        setBuild2 = setBuilder2.build();
                        cursorS3.close();
                    }
                    return new e(str, mapBuild, setBuild, setBuild2);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        R5.a.k(cursorS3, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    R5.a.k(cursorS2, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                R5.a.k(cursorS, th5);
                throw th6;
            }
        }
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!h.b(this.f4627a, eVar.f4627a) || !h.b(this.f4628b, eVar.f4628b) || !h.b(this.c, eVar.c)) {
            return false;
        }
        Set set2 = this.f4629d;
        if (set2 == null || (set = eVar.f4629d) == null) {
            return true;
        }
        return h.b(set2, set);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f4628b.hashCode() + (this.f4627a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TableInfo{name='" + this.f4627a + "', columns=" + this.f4628b + ", foreignKeys=" + this.c + ", indices=" + this.f4629d + '}';
    }
}
