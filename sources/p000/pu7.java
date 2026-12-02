package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pu7 implements Closeable {

    /* JADX INFO: renamed from: n */
    public static final ho2 f27891n = new ho2("proto");

    /* JADX INFO: renamed from: i */
    public final nx7 f27892i;

    /* JADX INFO: renamed from: j */
    public final ab1 f27893j;

    /* JADX INFO: renamed from: k */
    public final ab1 f27894k;

    /* JADX INFO: renamed from: l */
    public final kf0 f27895l;

    /* JADX INFO: renamed from: m */
    public final hb7 f27896m;

    public pu7(ab1 ab1Var, ab1 ab1Var2, kf0 kf0Var, nx7 nx7Var, hb7 hb7Var) {
        this.f27892i = nx7Var;
        this.f27893j = ab1Var;
        this.f27894k = ab1Var2;
        this.f27895l = kf0Var;
        this.f27896m = hb7Var;
    }

    /* JADX INFO: renamed from: g */
    public static Long m8501g(SQLiteDatabase sQLiteDatabase, fg0 fg0Var) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(fg0Var.f9339a, String.valueOf(v37.m10943a(fg0Var.f9341c))));
        byte[] bArr = fg0Var.f9340b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m8502t(ArrayList arrayList) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(((xf0) it.next()).f40220a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public static Object m8503u(Cursor cursor, nu7 nu7Var) {
        try {
            return nu7Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f27892i.close();
    }

    /* JADX INFO: renamed from: f */
    public final SQLiteDatabase m8504f() {
        nx7 nx7Var = this.f27892i;
        Objects.requireNonNull(nx7Var);
        ab1 ab1Var = this.f27894k;
        long jMo213b = ab1Var.mo213b();
        while (true) {
            try {
                return nx7Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (ab1Var.mo213b() >= ((long) this.f27895l.f17744c) + jMo213b) {
                    throw new pp8("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final Object m8505i(nu7 nu7Var) {
        SQLiteDatabase sQLiteDatabaseM8504f = m8504f();
        sQLiteDatabaseM8504f.beginTransaction();
        try {
            Object objApply = nu7Var.apply(sQLiteDatabaseM8504f);
            sQLiteDatabaseM8504f.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseM8504f.endTransaction();
        }
    }

    /* JADX INFO: renamed from: j */
    public final ArrayList m8506j(SQLiteDatabase sQLiteDatabase, fg0 fg0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long lM8501g = m8501g(sQLiteDatabase, fg0Var);
        if (lM8501g == null) {
            return arrayList;
        }
        m8503u(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob", "experiment_ids_encrypted_list_blob", "pseudonymous_id_update_receiver_class_name"}, "context_id = ?", new String[]{lM8501g.toString()}, null, null, null, String.valueOf(i)), new e22((Object) this, (Object) arrayList, fg0Var, (byte) 2));
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public final void m8507l(long j, lt4 lt4Var, String str) {
        m8505i(new m35(j, str, lt4Var));
    }

    /* JADX INFO: renamed from: p */
    public final Object m8508p(qp8 qp8Var) {
        SQLiteDatabase sQLiteDatabaseM8504f = m8504f();
        ab1 ab1Var = this.f27894k;
        long jMo213b = ab1Var.mo213b();
        while (true) {
            try {
                sQLiteDatabaseM8504f.beginTransaction();
                try {
                    Object objMo2735i = qp8Var.mo2735i();
                    sQLiteDatabaseM8504f.setTransactionSuccessful();
                    return objMo2735i;
                } finally {
                    sQLiteDatabaseM8504f.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (ab1Var.mo213b() >= ((long) this.f27895l.f17744c) + jMo213b) {
                    throw new pp8("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
