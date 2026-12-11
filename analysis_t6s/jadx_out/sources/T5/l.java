package T5;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.mixpanel.android.mpmetrics.MPDbAdapter$Table;
import com.quick.qt.analytics.pro.bd;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f4867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f4868b;
    public final Context c;

    public l(Context context, String str, j jVar) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 7);
        this.f4867a = context.getDatabasePath(str);
        this.f4868b = jVar;
        this.c = context;
    }

    public final void a() {
        close();
        this.f4867a.delete();
    }

    public final void c(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(m.f4872f);
        sQLiteDatabase.execSQL(m.j);
        Context context = this.c;
        File file = new File(context.getApplicationInfo().dataDir, "shared_prefs");
        if (file.exists() && file.isDirectory()) {
            for (String str : file.list(new k(0))) {
                SharedPreferences sharedPreferences = context.getSharedPreferences(str.split("\\.xml")[0], 0);
                String string = sharedPreferences.getString("waiting_array", null);
                if (string != null) {
                    try {
                        JSONArray jSONArray = new JSONArray(string);
                        sQLiteDatabase.beginTransaction();
                        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                            try {
                                try {
                                    JSONObject jSONObject = jSONArray.getJSONObject(i3);
                                    String string2 = jSONObject.getString("$token");
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("data", jSONObject.toString());
                                    contentValues.put("created_at", Long.valueOf(System.currentTimeMillis()));
                                    contentValues.put("automatic_data", Boolean.FALSE);
                                    contentValues.put("token", string2);
                                    sQLiteDatabase.insert(MPDbAdapter$Table.ANONYMOUS_PEOPLE.getName(), null, contentValues);
                                } catch (JSONException unused) {
                                }
                            } catch (Throwable th) {
                                sQLiteDatabase.endTransaction();
                                throw th;
                            }
                        }
                        sQLiteDatabase.setTransactionSuccessful();
                        sQLiteDatabase.endTransaction();
                    } catch (JSONException unused2) {
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.remove("waiting_array");
                    editorEdit.apply();
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        com.th3rdwave.safeareacontext.g.c0("MixpanelAPI.Database", "Creating a new Mixpanel events DB");
        sQLiteDatabase.execSQL(m.c);
        sQLiteDatabase.execSQL(m.f4870d);
        sQLiteDatabase.execSQL(m.f4871e);
        sQLiteDatabase.execSQL(m.f4872f);
        sQLiteDatabase.execSQL(m.f4873g);
        sQLiteDatabase.execSQL(m.f4874h);
        sQLiteDatabase.execSQL(m.f4875i);
        sQLiteDatabase.execSQL(m.j);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i10) {
        int i11;
        int i12;
        com.th3rdwave.safeareacontext.g.c0("MixpanelAPI.Database", "Upgrading app, replacing Mixpanel events DB");
        if (i3 < 4 || i10 > 7) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + MPDbAdapter$Table.EVENTS.getName());
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + MPDbAdapter$Table.PEOPLE.getName());
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + MPDbAdapter$Table.GROUPS.getName());
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + MPDbAdapter$Table.ANONYMOUS_PEOPLE.getName());
            sQLiteDatabase.execSQL(m.c);
            sQLiteDatabase.execSQL(m.f4870d);
            sQLiteDatabase.execSQL(m.f4871e);
            sQLiteDatabase.execSQL(m.f4872f);
            sQLiteDatabase.execSQL(m.f4873g);
            sQLiteDatabase.execSQL(m.f4874h);
            sQLiteDatabase.execSQL(m.f4875i);
            sQLiteDatabase.execSQL(m.j);
            return;
        }
        if (i3 == 4) {
            StringBuilder sb2 = new StringBuilder("ALTER TABLE ");
            MPDbAdapter$Table mPDbAdapter$Table = MPDbAdapter$Table.EVENTS;
            sb2.append(mPDbAdapter$Table.getName());
            sb2.append(" ADD COLUMN automatic_data INTEGER DEFAULT 0");
            sQLiteDatabase.execSQL(sb2.toString());
            StringBuilder sb3 = new StringBuilder("ALTER TABLE ");
            MPDbAdapter$Table mPDbAdapter$Table2 = MPDbAdapter$Table.PEOPLE;
            sb3.append(mPDbAdapter$Table2.getName());
            sb3.append(" ADD COLUMN automatic_data INTEGER DEFAULT 0");
            sQLiteDatabase.execSQL(sb3.toString());
            sQLiteDatabase.execSQL("ALTER TABLE " + mPDbAdapter$Table.getName() + " ADD COLUMN token STRING NOT NULL DEFAULT ''");
            sQLiteDatabase.execSQL("ALTER TABLE " + mPDbAdapter$Table2.getName() + " ADD COLUMN token STRING NOT NULL DEFAULT ''");
            StringBuilder sb4 = new StringBuilder("SELECT * FROM ");
            sb4.append(mPDbAdapter$Table.getName());
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(sb4.toString(), null);
            while (cursorRawQuery.moveToNext()) {
                try {
                    String string = new JSONObject(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("data") >= 0 ? cursorRawQuery.getColumnIndex("data") : 1)).getJSONObject(TmpConstant.DEVICE_MODEL_PROPERTIES).getString("token");
                    i12 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(bd.f24126d) >= 0 ? cursorRawQuery.getColumnIndex(bd.f24126d) : 0);
                    try {
                        sQLiteDatabase.execSQL("UPDATE " + MPDbAdapter$Table.EVENTS.getName() + " SET token = '" + string + "' WHERE _id = " + i12);
                    } catch (JSONException unused) {
                        sQLiteDatabase.delete(MPDbAdapter$Table.EVENTS.getName(), "_id = " + i12, null);
                    }
                } catch (JSONException unused2) {
                    i12 = 0;
                }
            }
            Cursor cursorRawQuery2 = sQLiteDatabase.rawQuery("SELECT * FROM " + MPDbAdapter$Table.PEOPLE.getName(), null);
            while (cursorRawQuery2.moveToNext()) {
                try {
                    String string2 = new JSONObject(cursorRawQuery2.getString(cursorRawQuery2.getColumnIndex("data") >= 0 ? cursorRawQuery2.getColumnIndex("data") : 1)).getString("$token");
                    i11 = cursorRawQuery2.getInt(cursorRawQuery2.getColumnIndex(bd.f24126d) >= 0 ? cursorRawQuery2.getColumnIndex(bd.f24126d) : 0);
                    try {
                        sQLiteDatabase.execSQL("UPDATE " + MPDbAdapter$Table.PEOPLE.getName() + " SET token = '" + string2 + "' WHERE _id = " + i11);
                    } catch (JSONException unused3) {
                        sQLiteDatabase.delete(MPDbAdapter$Table.PEOPLE.getName(), "_id = " + i11, null);
                    }
                } catch (JSONException unused4) {
                    i11 = 0;
                }
            }
            sQLiteDatabase.execSQL(m.f4871e);
            sQLiteDatabase.execSQL(m.f4875i);
            c(sQLiteDatabase);
        }
        if (i3 == 5) {
            sQLiteDatabase.execSQL(m.f4871e);
            sQLiteDatabase.execSQL(m.f4875i);
            c(sQLiteDatabase);
        }
        if (i3 == 6) {
            c(sQLiteDatabase);
        }
    }
}
