package com.quick.qt.analytics.process;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.quick.qt.analytics.pro.j;
import com.quick.qt.analytics.pro.w;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMWorkDispatch;
import com.quick.qt.commonsdk.statistics.AnalyticsConstants;
import com.quick.qt.commonsdk.utils.FileLockCallback;
import com.quick.qt.commonsdk.utils.FileLockUtil;
import com.quick.qt.commonsdk.utils.UMUtils;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class UMProcessDBHelper {
    private static UMProcessDBHelper mInstance;
    private String currentSubProcessDbFileName;
    private Context mContext;
    private FileLockUtil mFileLock = new FileLockUtil();
    private InsertEventCallback ekvCallBack = new InsertEventCallback();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class InsertEventCallback implements FileLockCallback {
        private InsertEventCallback() {
        }

        @Override // com.quick.qt.commonsdk.utils.FileLockCallback
        public boolean onFileLock(File file, int i3) {
            return false;
        }

        @Override // com.quick.qt.commonsdk.utils.FileLockCallback
        public boolean onFileLock(String str) {
            return false;
        }

        @Override // com.quick.qt.commonsdk.utils.FileLockCallback
        public boolean onFileLock(String str, Object obj) throws Throwable {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            String str2 = com.quick.qt.analytics.process.a.c;
            if (str.startsWith(str2)) {
                str = str.replaceFirst(str2, "");
            }
            UMProcessDBHelper.this.insertEvents(str.replace(com.quick.qt.analytics.process.a.f24591e, ""), (JSONArray) obj);
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class ProcessToMainCallback implements FileLockCallback {
        private ProcessToMainCallback() {
        }

        @Override // com.quick.qt.commonsdk.utils.FileLockCallback
        public boolean onFileLock(File file, int i3) {
            return false;
        }

        @Override // com.quick.qt.commonsdk.utils.FileLockCallback
        public boolean onFileLock(String str, Object obj) {
            return false;
        }

        @Override // com.quick.qt.commonsdk.utils.FileLockCallback
        public boolean onFileLock(String str) throws Throwable {
            String strReplaceFirst;
            UMProcessDBHelper.this.currentSubProcessDbFileName = str;
            if (TextUtils.isEmpty(str)) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "ProcessToMainCallback: 进程名为空，出错中断处理。");
                return true;
            }
            String prefix4DBPath = UMConfigure.getDBPathAdapter().getPrefix4DBPath();
            if (TextUtils.isEmpty(prefix4DBPath) || !str.startsWith(prefix4DBPath)) {
                strReplaceFirst = str;
            } else {
                int iIndexOf = str.indexOf(com.quick.qt.analytics.process.a.c);
                if (iIndexOf >= 0) {
                    strReplaceFirst = str.substring(iIndexOf);
                } else {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "ProcessToMainCallback: 匹配进程名前缀失败，出错中断处理。");
                    return true;
                }
            }
            String str2 = com.quick.qt.analytics.process.a.c;
            if (strReplaceFirst.startsWith(str2)) {
                strReplaceFirst = strReplaceFirst.replaceFirst(str2, "");
            }
            UMProcessDBHelper.this.processToMain(strReplaceFirst.replace(com.quick.qt.analytics.process.a.f24591e, ""), str);
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f24581b;
        String c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f24582d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f24583e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f24584f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        String f24585g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        String f24586h;

        private a() {
        }
    }

    private UMProcessDBHelper() {
    }

    private List<a> datasAdapter(String str, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            if (jSONArray == null) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "datasAdapter: arr is null, 流程终止。");
            } else {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "datasAdapter: arr.size: " + jSONArray.length());
            }
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i3);
                    a aVar = new a();
                    aVar.c = jSONObject.optString("id");
                    aVar.f24585g = UMUtils.getAppVersionName(this.mContext);
                    aVar.f24586h = UMUtils.getAppVersionCode(this.mContext);
                    aVar.f24581b = jSONObject.optString("__i");
                    aVar.f24583e = jSONObject.optInt("__t");
                    aVar.f24584f = str;
                    if (jSONObject.has(j.aK)) {
                        jSONObject.remove(j.aK);
                    }
                    jSONObject.put(j.aK, getDataSource());
                    jSONObject.remove("__i");
                    jSONObject.remove("__t");
                    aVar.f24582d = com.quick.qt.common.a.a().a(jSONObject.toString());
                    jSONObject.remove(j.aK);
                    arrayList.add(aVar);
                } catch (Throwable th) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "datasAdapter: 子进程事件处理抛出异常。");
                    th.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    private boolean dbIsExists(String str, String str2) {
        try {
            return new File(c.a(this.mContext, str, str2)).exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    private int getDataSource() {
        return 0;
    }

    public static UMProcessDBHelper getInstance(Context context) {
        if (mInstance == null) {
            synchronized (UMProcessDBHelper.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UMProcessDBHelper(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        UMProcessDBHelper uMProcessDBHelper = mInstance;
        uMProcessDBHelper.mContext = context;
        return uMProcessDBHelper;
    }

    private boolean insertEvents_(String str, List<a> list) throws Throwable {
        UMRTLog.e(UMRTLog.RTLOG_TAG, "insertEvents_: enter.");
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            if (TextUtils.isEmpty(str)) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "insertEvents_: 子进程名为空");
            }
            if (list == null) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "insertEvents_: models 为 null");
            } else if (list.isEmpty()) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "insertEvents_: models 数组为空");
            }
            return true;
        }
        String str2 = UMUtils.isMainProgress(this.mContext) ? "同步成功" : "写入成功";
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseA = d.a(this.mContext).a(str);
                try {
                    try {
                        sQLiteDatabaseA.beginTransaction();
                        for (a aVar : list) {
                            try {
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("__i", aVar.f24581b);
                                contentValues.put("__e", aVar.c);
                                contentValues.put("__t", Integer.valueOf(aVar.f24583e));
                                contentValues.put(com.quick.qt.analytics.process.a.InterfaceC0125a.f24600f, aVar.f24584f);
                                contentValues.put("__av", aVar.f24585g);
                                contentValues.put("__vc", aVar.f24586h);
                                contentValues.put("__s", aVar.f24582d);
                                sQLiteDatabaseA.insert(com.quick.qt.analytics.process.a.InterfaceC0125a.f24596a, null, contentValues);
                                UMRTLog.e(UMRTLog.RTLOG_TAG, "子进程事件: " + aVar.c + " " + str2);
                            } catch (Exception unused) {
                            }
                        }
                        sQLiteDatabaseA.setTransactionSuccessful();
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "所有子进程事件 " + str2);
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Throwable unused2) {
                        }
                        d.a(this.mContext).b(str);
                        return true;
                    } catch (Throwable th) {
                        th = th;
                        sQLiteDatabase = sQLiteDatabaseA;
                        if (sQLiteDatabase != null) {
                            try {
                                sQLiteDatabase.endTransaction();
                            } catch (Throwable unused3) {
                            }
                        }
                        d.a(this.mContext).b(str);
                        throw th;
                    }
                } catch (Exception e10) {
                    e = e10;
                    sQLiteDatabase = sQLiteDatabaseA;
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "insertEvents_: 数据库操作抛出异常。");
                    e.printStackTrace();
                    if (sQLiteDatabase != null) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Throwable unused4) {
                        }
                    }
                    d.a(this.mContext).b(str);
                    return false;
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean processIsService(Context context) {
        try {
            return context.getPackageManager().getServiceInfo(new ComponentName(context, this.mContext.getClass()), 0) != null;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processToMain(String str, String str2) throws Throwable {
        if (!dbIsExists(str, str2)) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "processToMain：子进程数据库不存在，中断处理。");
            return;
        }
        List<a> eventByProcess = readEventByProcess(str);
        if (!eventByProcess.isEmpty() && insertEvents_(com.quick.qt.analytics.process.a.j, eventByProcess)) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "子进程数据库内容 成功同步到 主进程数据库。");
            deleteEventDatas(str, null, eventByProcess);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00bf A[Catch: Exception -> 0x00c2, TRY_LEAVE, TryCatch #7 {Exception -> 0x00c2, blocks: (B:33:0x00ba, B:35:0x00bf), top: B:47:0x00ba }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.quick.qt.analytics.process.UMProcessDBHelper$1] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    private List<a> readEventByProcess(String str) throws Throwable {
        SQLiteDatabase sQLiteDatabaseA;
        ArrayList arrayList = new ArrayList();
        ?? r3 = 0;
        r3 = 0;
        r3 = 0;
        r3 = 0;
        r3 = 0;
        r3 = 0;
        try {
            try {
                try {
                    sQLiteDatabaseA = d.a(this.mContext).a(str);
                    try {
                        sQLiteDatabaseA.beginTransaction();
                        Cursor cursorQuery = sQLiteDatabaseA.query(com.quick.qt.analytics.process.a.InterfaceC0125a.f24596a, null, null, null, null, null, null);
                        if (cursorQuery != null) {
                            while (cursorQuery.moveToNext()) {
                                try {
                                    a aVar = new a();
                                    aVar.f24580a = cursorQuery.getInt(0);
                                    aVar.f24581b = cursorQuery.getString(cursorQuery.getColumnIndex("__i"));
                                    aVar.c = cursorQuery.getString(cursorQuery.getColumnIndex("__e"));
                                    aVar.f24582d = cursorQuery.getString(cursorQuery.getColumnIndex("__s"));
                                    aVar.f24583e = cursorQuery.getInt(cursorQuery.getColumnIndex("__t"));
                                    aVar.f24584f = cursorQuery.getString(cursorQuery.getColumnIndex(com.quick.qt.analytics.process.a.InterfaceC0125a.f24600f));
                                    aVar.f24585g = cursorQuery.getString(cursorQuery.getColumnIndex("__av"));
                                    aVar.f24586h = cursorQuery.getString(cursorQuery.getColumnIndex("__vc"));
                                    arrayList.add(aVar);
                                } catch (Exception e10) {
                                    e = e10;
                                    r3 = cursorQuery;
                                    e.printStackTrace();
                                    if (r3 != 0) {
                                        r3.close();
                                    }
                                    if (sQLiteDatabaseA != null) {
                                    }
                                    d.a(this.mContext).b(str);
                                    return arrayList;
                                } catch (Throwable th) {
                                    th = th;
                                    r3 = cursorQuery;
                                    if (r3 != 0) {
                                        try {
                                            r3.close();
                                            if (sQLiteDatabaseA != null) {
                                                sQLiteDatabaseA.endTransaction();
                                            }
                                        } catch (Exception unused) {
                                            d.a(this.mContext).b(str);
                                            throw th;
                                        }
                                    } else if (sQLiteDatabaseA != null) {
                                        sQLiteDatabaseA.endTransaction();
                                    }
                                    d.a(this.mContext).b(str);
                                    throw th;
                                }
                            }
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e12) {
                e = e12;
                sQLiteDatabaseA = null;
            } catch (Throwable th3) {
                th = th3;
                sQLiteDatabaseA = null;
            }
            sQLiteDatabaseA.endTransaction();
        } catch (Exception unused2) {
        }
        d.a(this.mContext).b(str);
        return arrayList;
    }

    public void createDBByProcess(String str) {
        try {
            d.a(this.mContext).a(str);
            d.a(this.mContext).b(str);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void deleteEventDatas(String str, String str2, List<a> list) throws Throwable {
        SQLiteDatabase sQLiteDatabaseA;
        Throwable th;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabaseA = d.a(this.mContext).a(str);
            try {
                sQLiteDatabaseA.beginTransaction();
                int size = list.size();
                if (size > 0) {
                    for (int i3 = 0; i3 < size; i3++) {
                        sQLiteDatabaseA.execSQL("delete from __et_p where rowid=" + list.get(i3).f24580a);
                    }
                } else {
                    sQLiteDatabaseA.delete(com.quick.qt.analytics.process.a.InterfaceC0125a.f24596a, null, null);
                }
                sQLiteDatabaseA.setTransactionSuccessful();
                sQLiteDatabaseA.endTransaction();
            } catch (Exception unused) {
                sQLiteDatabase = sQLiteDatabaseA;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            } catch (Throwable th2) {
                th = th2;
                if (sQLiteDatabaseA != null) {
                    sQLiteDatabaseA.endTransaction();
                }
                d.a(this.mContext).b(str);
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            sQLiteDatabaseA = null;
            th = th3;
        }
        d.a(this.mContext).b(str);
    }

    public void deleteMainProcessEventDatasByIds(List<Integer> list) {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            sQLiteDatabaseA = d.a(this.mContext).a(com.quick.qt.analytics.process.a.j);
            sQLiteDatabaseA.beginTransaction();
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                sQLiteDatabaseA.delete(com.quick.qt.analytics.process.a.InterfaceC0125a.f24596a, "id=?", new String[]{String.valueOf(it.next())});
            }
            sQLiteDatabaseA.setTransactionSuccessful();
        } catch (Exception unused) {
            if (sQLiteDatabaseA != null) {
            }
            d.a(this.mContext).b(com.quick.qt.analytics.process.a.j);
        } catch (Throwable th) {
            if (sQLiteDatabaseA != null) {
                sQLiteDatabaseA.endTransaction();
            }
            d.a(this.mContext).b(com.quick.qt.analytics.process.a.j);
            throw th;
        }
        sQLiteDatabaseA.endTransaction();
        d.a(this.mContext).b(com.quick.qt.analytics.process.a.j);
    }

    public String getCurrentSubProcessDbFileName() {
        return this.currentSubProcessDbFileName;
    }

    public void insertEvents(String str, JSONArray jSONArray) throws Throwable {
        if (AnalyticsConstants.SUB_PROCESS_EVENT && !TextUtils.isEmpty(str)) {
            insertEvents_(str, datasAdapter(str, jSONArray));
        }
    }

    public void insertEventsInSubProcess(String str, JSONArray jSONArray) throws Throwable {
        if (AnalyticsConstants.SUB_PROCESS_EVENT && !TextUtils.isEmpty(str)) {
            String strA = c.a(this.mContext, str, "");
            UMRTLog.e(UMRTLog.RTLOG_TAG, "子进程事件数据库路径：path: " + strA);
            if (jSONArray == null) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "insertEventsInSubProcess：事件JSON数据为null");
            } else {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "子进程事件数据: " + jSONArray.toString());
            }
            File file = new File(strA);
            if (file.exists()) {
                this.mFileLock.doFileOperateion(file, this.ekvCallBack, jSONArray);
            } else {
                insertEvents(str, jSONArray);
            }
        }
    }

    public void processDBToMain() {
        try {
            DBFileTraversalUtil.traverseDBFiles(c.a(this.mContext), new ProcessToMainCallback(), new DBFileTraversalUtil.a() { // from class: com.quick.qt.analytics.process.UMProcessDBHelper.1
                @Override // com.quick.qt.analytics.process.DBFileTraversalUtil.a
                public void a() {
                    if (AnalyticsConstants.SUB_PROCESS_EVENT) {
                        UMWorkDispatch.sendEvent(UMProcessDBHelper.this.mContext, UMProcessDBDatasSender.UM_PROCESS_CONSTRUCTMESSAGE, UMProcessDBDatasSender.getInstance(UMProcessDBHelper.this.mContext), null);
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0184  */
    /* JADX WARN: Code duplicated, block: B:79:0x0189 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public JSONObject readMainEvents(long j, List<Integer> list) throws Throwable {
        SQLiteDatabase sQLiteDatabaseA;
        Cursor cursor;
        JSONObject jSONObject = new JSONObject();
        Cursor cursorQuery = null;
        cursorQuery = null;
        cursorQuery = null;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                sQLiteDatabaseA = d.a(this.mContext).a(com.quick.qt.analytics.process.a.j);
                try {
                    sQLiteDatabaseA.beginTransaction();
                    cursorQuery = sQLiteDatabaseA.query(com.quick.qt.analytics.process.a.InterfaceC0125a.f24596a, null, null, null, null, null, null);
                    if (cursorQuery != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        String str = "";
                        while (cursorQuery.moveToNext()) {
                            int i3 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                            int i10 = cursorQuery.getInt(cursorQuery.getColumnIndex("__t"));
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("__i"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("__s"));
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex(com.quick.qt.analytics.process.a.InterfaceC0125a.f24600f));
                            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("__av"));
                            if (!TextUtils.isEmpty(string)) {
                                if (TextUtils.isEmpty(str)) {
                                    str = string4;
                                }
                                if (!TextUtils.isEmpty(string2) && i10 == 2049) {
                                    JSONObject jSONObject3 = new JSONObject(com.quick.qt.common.a.a().b(string2));
                                    String strOptString = jSONObject3.optString(j.aL);
                                    if (TextUtils.isEmpty(strOptString) || "unknown".equals(strOptString)) {
                                        jSONObject3.put(j.aL, this.mContext.getPackageName() + ":" + string3);
                                    }
                                    JSONArray jSONArrayOptJSONArray = jSONObject2.has(string) ? jSONObject2.optJSONArray(string) : new JSONArray();
                                    if (w.a(jSONObject3) + w.a(jSONArrayOptJSONArray) > j || !str.equalsIgnoreCase(string4)) {
                                        break;
                                        break;
                                    }
                                    list.add(Integer.valueOf(i3));
                                    jSONArrayOptJSONArray.put(jSONObject3);
                                    jSONObject2.put(string, jSONArrayOptJSONArray);
                                }
                            }
                        }
                        if (jSONObject2.length() > 0) {
                            JSONArray jSONArray = new JSONArray();
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                JSONObject jSONObject4 = new JSONObject();
                                String next = itKeys.next();
                                jSONObject4.put(next, new JSONArray(jSONObject2.optString(next)));
                                if (jSONObject4.length() > 0) {
                                    jSONArray.put(jSONObject4);
                                }
                            }
                            if (jSONArray.length() > 0) {
                                jSONObject.put(j.am, jSONArray);
                            }
                        }
                    }
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "主进程中读取子进程事件数据成功！！！");
                    sQLiteDatabaseA.setTransactionSuccessful();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    sQLiteDatabaseA.endTransaction();
                } catch (Exception unused) {
                    cursor = cursorQuery;
                    sQLiteDatabase = sQLiteDatabaseA;
                    try {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 构建子进程事件数据异常，清除数据库数据。");
                        sQLiteDatabase.execSQL("delete from __et_p");
                        sQLiteDatabase.setTransactionSuccessful();
                        if (cursor != null) {
                            cursor.close();
                        }
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable th) {
                        th = th;
                        sQLiteDatabaseA = sQLiteDatabase;
                        cursorQuery = cursor;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (sQLiteDatabaseA != null) {
                            try {
                                sQLiteDatabaseA.endTransaction();
                            } catch (Throwable unused2) {
                            }
                        }
                        d.a(this.mContext).b(com.quick.qt.analytics.process.a.j);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (sQLiteDatabaseA != null) {
                        sQLiteDatabaseA.endTransaction();
                    }
                    d.a(this.mContext).b(com.quick.qt.analytics.process.a.j);
                    throw th;
                }
            } catch (Throwable unused3) {
            }
        } catch (Exception unused4) {
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabaseA = null;
        }
        d.a(this.mContext).b(com.quick.qt.analytics.process.a.j);
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008a A[Catch: Exception -> 0x008d, TRY_LEAVE, TryCatch #1 {Exception -> 0x008d, blocks: (B:36:0x0085, B:38:0x008a), top: B:52:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x009f A[Catch: Exception -> 0x00a2, TRY_LEAVE, TryCatch #7 {Exception -> 0x00a2, blocks: (B:42:0x009a, B:44:0x009f), top: B:59:0x009a }] */
    public JSONObject readVersionInfoFromColumId(Integer num) throws Throwable {
        SQLiteDatabase sQLiteDatabaseA;
        JSONObject jSONObject;
        Cursor cursor = null;
        jSONObject = null;
        JSONObject jSONObject2 = null;
        cursor = null;
        cursor = null;
        cursor = null;
        try {
            sQLiteDatabaseA = d.a(this.mContext).a(com.quick.qt.analytics.process.a.j);
            try {
                try {
                    sQLiteDatabaseA.beginTransaction();
                    Cursor cursorQuery = sQLiteDatabaseA.query(com.quick.qt.analytics.process.a.InterfaceC0125a.f24596a, null, "rowid=?", new String[]{String.valueOf(num)}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            try {
                                if (cursorQuery.moveToNext()) {
                                    jSONObject = new JSONObject();
                                    try {
                                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("__av"));
                                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("__vc"));
                                        if (!TextUtils.isEmpty(string)) {
                                            jSONObject.put("__av", string);
                                        }
                                        if (!TextUtils.isEmpty(string2)) {
                                            jSONObject.put("__vc", string2);
                                        }
                                        jSONObject2 = jSONObject;
                                    } catch (Exception e10) {
                                        e = e10;
                                        cursor = cursorQuery;
                                        e.printStackTrace();
                                        if (cursor != null) {
                                            try {
                                                cursor.close();
                                                if (sQLiteDatabaseA != null) {
                                                    sQLiteDatabaseA.endTransaction();
                                                }
                                            } catch (Exception unused) {
                                                d.a(this.mContext).b(com.quick.qt.analytics.process.a.j);
                                                return jSONObject;
                                            }
                                        } else if (sQLiteDatabaseA != null) {
                                            sQLiteDatabaseA.endTransaction();
                                        }
                                        d.a(this.mContext).b(com.quick.qt.analytics.process.a.j);
                                        return jSONObject;
                                    }
                                }
                            } catch (Exception e11) {
                                e = e11;
                                jSONObject = null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = cursorQuery;
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                    if (sQLiteDatabaseA != null) {
                                        sQLiteDatabaseA.endTransaction();
                                    }
                                } catch (Exception unused2) {
                                    d.a(this.mContext).b(com.quick.qt.analytics.process.a.j);
                                    throw th;
                                }
                            } else if (sQLiteDatabaseA != null) {
                                sQLiteDatabaseA.endTransaction();
                            }
                            d.a(this.mContext).b(com.quick.qt.analytics.process.a.j);
                            throw th;
                        }
                    }
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Exception unused3) {
                        }
                    }
                    sQLiteDatabaseA.endTransaction();
                    d.a(this.mContext).b(com.quick.qt.analytics.process.a.j);
                    return jSONObject2;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e12) {
                e = e12;
                jSONObject = null;
            }
        } catch (Exception e13) {
            e = e13;
            jSONObject = null;
            sQLiteDatabaseA = null;
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabaseA = null;
        }
    }

    private UMProcessDBHelper(Context context) {
        com.quick.qt.common.a.a().a(context);
    }
}
