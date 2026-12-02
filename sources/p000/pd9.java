package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pd9 implements qp8 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27162i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ pu7 f27163j;

    public /* synthetic */ pd9(pu7 pu7Var, byte b) {
        this.f27162i = b;
        this.f27163j = pu7Var;
    }

    @Override // p000.qp8
    /* JADX INFO: renamed from: i */
    public final Object mo2735i() {
        byte b = this.f27162i;
        pu7 pu7Var = this.f27163j;
        switch (b) {
            case 0:
                pu7Var.getClass();
                int i = ma1.f21093e;
                s58 s58Var = new s58((byte) 7);
                s58Var.f31636k = null;
                s58Var.f31637l = new ArrayList();
                s58Var.f31638m = null;
                s58Var.f31635j = "";
                HashMap map = new HashMap();
                SQLiteDatabase sQLiteDatabaseM8504f = pu7Var.m8504f();
                sQLiteDatabaseM8504f.beginTransaction();
                try {
                    ma1 ma1Var = (ma1) pu7.m8503u(sQLiteDatabaseM8504f.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new e22((Object) pu7Var, (Object) map, (Object) s58Var, (byte) 4));
                    sQLiteDatabaseM8504f.setTransactionSuccessful();
                    return ma1Var;
                } finally {
                    sQLiteDatabaseM8504f.endTransaction();
                }
            default:
                long jMo213b = pu7Var.f27893j.mo213b() - pu7Var.f27895l.f17745d;
                SQLiteDatabase sQLiteDatabaseM8504f2 = pu7Var.m8504f();
                sQLiteDatabaseM8504f2.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(jMo213b)};
                    Cursor cursorRawQuery = sQLiteDatabaseM8504f2.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            pu7Var.m8507l(cursorRawQuery.getInt(0), lt4.f20372k, cursorRawQuery.getString(1));
                        } catch (Throwable th) {
                            cursorRawQuery.close();
                            throw th;
                        }
                    }
                    cursorRawQuery.close();
                    int iDelete = sQLiteDatabaseM8504f2.delete("events", "timestamp_ms < ?", strArr);
                    sQLiteDatabaseM8504f2.setTransactionSuccessful();
                    sQLiteDatabaseM8504f2.endTransaction();
                    return Integer.valueOf(iDelete);
                } catch (Throwable th2) {
                    sQLiteDatabaseM8504f2.endTransaction();
                    throw th2;
                }
        }
    }
}
