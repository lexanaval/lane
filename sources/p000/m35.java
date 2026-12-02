package p000;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m35 implements p35, nu7, qp8 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ long f20781i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f20782j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f20783k;

    public /* synthetic */ m35(long j, Object obj, Object obj2) {
        this.f20782j = obj;
        this.f20783k = obj2;
        this.f20781i = j;
    }

    @Override // p000.nu7
    public final Object apply(Object obj) {
        String str = (String) this.f20782j;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((lt4) this.f20783k).f20379i;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(b)});
        try {
            boolean z = cursorRawQuery.getCount() > 0;
            cursorRawQuery.close();
            long j = this.f20781i;
            if (z) {
                sQLiteDatabase.execSQL(ml1.m7222j(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(b));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    @Override // p000.p35
    /* JADX INFO: renamed from: b */
    public final void mo92b(dq3 dq3Var, int i) {
        r35 r35Var = (r35) this.f20782j;
        dq3Var.mo1278j(r35Var.f29894c, i, ((s45) this.f20783k).m9584b(r35Var.m9177o(), true), this.f20781i);
    }

    @Override // p000.qp8
    /* JADX INFO: renamed from: i */
    public final Object mo2735i() {
        sf0 sf0Var = (sf0) this.f20782j;
        fg0 fg0Var = (fg0) this.f20783k;
        pu7 pu7Var = (pu7) sf0Var.f32192c;
        long jMo213b = ((ab1) sf0Var.f32196g).mo213b() + this.f20781i;
        pu7Var.getClass();
        pu7Var.m8505i(new l35(jMo213b, fg0Var));
        return null;
    }
}
