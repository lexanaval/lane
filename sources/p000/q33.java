package p000;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q33 extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ int f28298o = 0;

    /* JADX INFO: renamed from: i */
    public final Context f28299i;

    /* JADX INFO: renamed from: j */
    public final jl9 f28300j;

    /* JADX INFO: renamed from: k */
    public final tf1 f28301k;

    /* JADX INFO: renamed from: l */
    public boolean f28302l;

    /* JADX INFO: renamed from: m */
    public final t47 f28303m;

    /* JADX INFO: renamed from: n */
    public boolean f28304n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q33(Context context, String str, final jl9 jl9Var, final tf1 tf1Var) {
        String string;
        super(context, str, null, tf1Var.f33880j, new DatabaseErrorHandler() { // from class: n33
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                int i = q33.f28298o;
                sQLiteDatabase.getClass();
                jl9 jl9Var2 = jl9Var;
                m33 m33Var = (m33) jl9Var2.f16407j;
                if (m33Var == null || !m33Var.f20778i.equals(sQLiteDatabase)) {
                    m33Var = new m33(sQLiteDatabase);
                    jl9Var2.f16407j = m33Var;
                }
                SQLiteDatabase sQLiteDatabase2 = m33Var.f20778i;
                tf1Var.getClass();
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + m33Var + ".path");
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        tf1.m10274j(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } catch (SQLiteException unused) {
                    }
                    try {
                        m33Var.close();
                    } catch (IOException unused2) {
                    }
                    if (attachedDbs != null) {
                        return;
                    }
                } finally {
                    if (attachedDbs != null) {
                        Iterator<T> it = attachedDbs.iterator();
                        while (it.hasNext()) {
                            Object obj = ((Pair) it.next()).second;
                            obj.getClass();
                            tf1.m10274j((String) obj);
                        }
                    } else {
                        String path2 = sQLiteDatabase2.getPath();
                        if (path2 != null) {
                            tf1.m10274j(path2);
                        }
                    }
                }
            }
        });
        tf1Var.getClass();
        this.f28299i = context;
        this.f28300j = jl9Var;
        this.f28301k = tf1Var;
        if (str == null) {
            string = UUID.randomUUID().toString();
            string.getClass();
        } else {
            string = str;
        }
        this.f28303m = new t47(string, context.getCacheDir(), false);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        t47 t47Var = this.f28303m;
        try {
            t47Var.m10070a(t47Var.f33354a);
            super.close();
            this.f28300j.f16407j = null;
            this.f28304n = false;
        } finally {
            t47Var.m10071b();
        }
    }

    /* JADX INFO: renamed from: f */
    public final m33 m8636f(boolean z) {
        m33 m33VarM8637g;
        t47 t47Var = this.f28303m;
        try {
            t47Var.m10070a((this.f28304n || getDatabaseName() == null) ? false : true);
            this.f28302l = false;
            SQLiteDatabase sQLiteDatabaseM8638i = m8638i(z);
            if (this.f28302l) {
                close();
                m33VarM8637g = m8636f(z);
            } else {
                m33VarM8637g = m8637g(sQLiteDatabaseM8638i);
            }
            return m33VarM8637g;
        } finally {
            t47Var.m10071b();
        }
    }

    /* JADX INFO: renamed from: g */
    public final m33 m8637g(SQLiteDatabase sQLiteDatabase) {
        jl9 jl9Var = this.f28300j;
        jl9Var.getClass();
        m33 m33Var = (m33) jl9Var.f16407j;
        if (m33Var != null && m33Var.f20778i.equals(sQLiteDatabase)) {
            return m33Var;
        }
        m33 m33Var2 = new m33(sQLiteDatabase);
        jl9Var.f16407j = m33Var2;
        return m33Var2;
    }

    /* JADX INFO: renamed from: i */
    public final SQLiteDatabase m8638i(boolean z) throws Throwable {
        SQLiteDatabase readableDatabase;
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z2 = this.f28304n;
        if (databaseName != null && !z2 && (parentFile = this.f28299i.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            if (z) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                writableDatabase.getClass();
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase2 = getReadableDatabase();
            readableDatabase2.getClass();
            return readableDatabase2;
        } catch (Throwable unused) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                if (z) {
                    readableDatabase = getWritableDatabase();
                    readableDatabase.getClass();
                } else {
                    readableDatabase = getReadableDatabase();
                    readableDatabase.getClass();
                }
                return readableDatabase;
            } catch (Throwable th) {
                th = th;
                if (th instanceof o33) {
                    o33 o33Var = (o33) th;
                    int iOrdinal = o33Var.f24774i.ordinal();
                    th = o33Var.f24775j;
                    if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                        throw th;
                    }
                    if (iOrdinal != 4) {
                        fr2.m3615n();
                        return null;
                    }
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                }
                throw th;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        boolean z = this.f28302l;
        tf1 tf1Var = this.f28301k;
        if (!z && tf1Var.f33880j != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            m8637g(sQLiteDatabase);
            tf1Var.getClass();
        } catch (Throwable th) {
            throw new o33(p33.f26741i, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        try {
            ((au2) this.f28301k.f33881k).m612q(new ko8(m8637g(sQLiteDatabase)));
        } catch (Throwable th) {
            throw new o33(p33.f26742j, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.f28302l = true;
        try {
            this.f28301k.m10287r(m8637g(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new o33(p33.f26744l, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        if (!this.f28302l) {
            try {
                tf1 tf1Var = this.f28301k;
                m33 m33VarM8637g = m8637g(sQLiteDatabase);
                au2 au2Var = (au2) tf1Var.f33881k;
                au2Var.m614s(new ko8(m33VarM8637g));
                au2Var.f1686i = m33VarM8637g;
            } catch (Throwable th) {
                throw new o33(p33.f26745m, th);
            }
        }
        this.f28304n = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.f28302l = true;
        try {
            this.f28301k.m10287r(m8637g(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new o33(p33.f26743k, th);
        }
    }
}
