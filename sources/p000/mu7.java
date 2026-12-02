package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mu7 implements nu7 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22795i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ pu7 f22796j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ fg0 f22797k;

    public /* synthetic */ mu7(pu7 pu7Var, fg0 fg0Var, byte b) {
        this.f22795i = b;
        this.f22796j = pu7Var;
        this.f22797k = fg0Var;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    /* JADX WARN: Code duplicated, block: B:20:0x0079  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a4 A[Catch: all -> 0x0129, TryCatch #0 {all -> 0x0129, blocks: (B:23:0x009e, B:25:0x00a4, B:27:0x00b4, B:28:0x00c0), top: B:54:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b4 A[Catch: all -> 0x0129, TryCatch #0 {all -> 0x0129, blocks: (B:23:0x009e, B:25:0x00a4, B:27:0x00b4, B:28:0x00c0), top: B:54:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00df  */
    /* JADX WARN: Code duplicated, block: B:38:0x010b A[LOOP:4: B:36:0x0105->B:38:0x010b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d9 A[SYNTHETIC] */
    @Override // p000.nu7
    public final Object apply(Object obj) {
        HashMap map;
        StringBuilder sb;
        int i;
        Cursor cursorQuery;
        ListIterator listIterator;
        xf0 xf0Var;
        long j;
        C0194f5 c0194f5M5685c;
        long j2;
        Set hashSet;
        byte b = this.f22795i;
        fg0 fg0Var = this.f22797k;
        pu7 pu7Var = this.f22796j;
        switch (b) {
            case 0:
                pu7Var.getClass();
                Long lM8501g = pu7.m8501g((SQLiteDatabase) obj, fg0Var);
                if (lM8501g == null) {
                    return Boolean.FALSE;
                }
                Cursor cursorRawQuery = pu7Var.m8504f().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM8501g.toString()});
                try {
                    return Boolean.valueOf(cursorRawQuery.moveToNext());
                } finally {
                    cursorRawQuery.close();
                }
            default:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                kf0 kf0Var = pu7Var.f27895l;
                ArrayList arrayListM8506j = pu7Var.m8506j(sQLiteDatabase, fg0Var, kf0Var.f17743b);
                for (u37 u37Var : u37.values()) {
                    if (u37Var != fg0Var.f9341c) {
                        int size = kf0Var.f17743b - arrayListM8506j.size();
                        if (size <= 0) {
                            map = new HashMap();
                            sb = new StringBuilder("event_id IN (");
                            for (i = 0; i < arrayListM8506j.size(); i++) {
                                sb.append(((xf0) arrayListM8506j.get(i)).f40220a);
                                if (i < arrayListM8506j.size() - 1) {
                                    sb.append(',');
                                }
                            }
                            sb.append(')');
                            cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
                            while (cursorQuery.moveToNext()) {
                                try {
                                    j2 = cursorQuery.getLong(0);
                                    hashSet = (Set) map.get(Long.valueOf(j2));
                                    if (hashSet == null) {
                                        hashSet = new HashSet();
                                        map.put(Long.valueOf(j2), hashSet);
                                    }
                                    hashSet.add(new ou7(cursorQuery.getString(1), cursorQuery.getString(2)));
                                } catch (Throwable th) {
                                    cursorQuery.close();
                                    throw th;
                                }
                                break;
                            }
                            cursorQuery.close();
                            listIterator = arrayListM8506j.listIterator();
                            while (listIterator.hasNext()) {
                                xf0Var = (xf0) listIterator.next();
                                j = xf0Var.f40220a;
                                if (map.containsKey(Long.valueOf(j))) {
                                    c0194f5M5685c = xf0Var.f40222c.m5685c();
                                    for (ou7 ou7Var : (Set) map.get(Long.valueOf(j))) {
                                        c0194f5M5685c.m3303a(ou7Var.f26288a, ou7Var.f26289b);
                                    }
                                    listIterator.set(new xf0(j, xf0Var.f40221b, c0194f5M5685c.m3304b()));
                                }
                            }
                            return arrayListM8506j;
                        }
                        oa1 oa1VarM3501a = fg0.m3501a();
                        oa1VarM3501a.m7903U(fg0Var.f9339a);
                        if (u37Var == null) {
                            fr2.m3614m("Null priority");
                            return null;
                        }
                        oa1VarM3501a.f25078l = u37Var;
                        oa1VarM3501a.f25077k = fg0Var.f9340b;
                        arrayListM8506j.addAll(pu7Var.m8506j(sQLiteDatabase, oa1VarM3501a.m7916l(), size));
                    }
                }
                map = new HashMap();
                sb = new StringBuilder("event_id IN (");
                while (i < arrayListM8506j.size()) {
                    sb.append(((xf0) arrayListM8506j.get(i)).f40220a);
                    if (i < arrayListM8506j.size() - 1) {
                        sb.append(',');
                    }
                }
                sb.append(')');
                cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
                while (cursorQuery.moveToNext()) {
                    j2 = cursorQuery.getLong(0);
                    hashSet = (Set) map.get(Long.valueOf(j2));
                    if (hashSet == null) {
                        hashSet = new HashSet();
                        map.put(Long.valueOf(j2), hashSet);
                    }
                    hashSet.add(new ou7(cursorQuery.getString(1), cursorQuery.getString(2)));
                    break;
                }
                cursorQuery.close();
                listIterator = arrayListM8506j.listIterator();
                while (listIterator.hasNext()) {
                    xf0Var = (xf0) listIterator.next();
                    j = xf0Var.f40220a;
                    if (map.containsKey(Long.valueOf(j))) {
                        c0194f5M5685c = xf0Var.f40222c.m5685c();
                        while (r5.hasNext()) {
                            c0194f5M5685c.m3303a(ou7Var.f26288a, ou7Var.f26289b);
                        }
                        listIterator.set(new xf0(j, xf0Var.f40221b, c0194f5M5685c.m3304b()));
                    }
                }
                return arrayListM8506j;
        }
    }
}
