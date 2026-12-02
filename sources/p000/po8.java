package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class po8 extends qo8 {

    /* JADX INFO: renamed from: l */
    public int[] f27606l;

    /* JADX INFO: renamed from: m */
    public long[] f27607m;

    /* JADX INFO: renamed from: n */
    public double[] f27608n;

    /* JADX INFO: renamed from: o */
    public String[] f27609o;

    /* JADX INFO: renamed from: p */
    public byte[][] f27610p;

    /* JADX INFO: renamed from: q */
    public Cursor f27611q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public po8(m33 m33Var, String str) {
        super(m33Var, str);
        m33Var.getClass();
        str.getClass();
        this.f27606l = new int[0];
        this.f27607m = new long[0];
        this.f27608n = new double[0];
        this.f27609o = new String[0];
        this.f27610p = new byte[0][];
    }

    /* JADX INFO: renamed from: j */
    public static void m8459j(Cursor cursor, int i) {
        if (i < 0 || i >= cursor.getColumnCount()) {
            rq4.m9407y(25, "column index out of range");
            throw null;
        }
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: G */
    public final String mo2567G(int i) {
        m8822f();
        Cursor cursor = this.f27611q;
        if (cursor == null) {
            rq4.m9407y(21, "no row");
            throw null;
        }
        m8459j(cursor, i);
        String string = cursor.getString(i);
        string.getClass();
        return string;
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: U */
    public final boolean mo2568U() {
        m8822f();
        m8461i();
        Cursor cursor = this.f27611q;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        fr2.m3619r("Required value was null.");
        return false;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.f29160k) {
            mo2570h();
            reset();
        }
        this.f29160k = true;
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: d */
    public final void mo2569d(int i, long j) {
        m8822f();
        m8460g(1, i);
        this.f27606l[i] = 1;
        this.f27607m[i] = j;
    }

    /* JADX INFO: renamed from: g */
    public final void m8460g(int i, int i2) {
        int i3 = i2 + 1;
        int[] iArr = this.f27606l;
        if (iArr.length < i3) {
            this.f27606l = Arrays.copyOf(iArr, i3);
        }
        if (i == 1) {
            long[] jArr = this.f27607m;
            if (jArr.length < i3) {
                this.f27607m = Arrays.copyOf(jArr, i3);
                return;
            }
            return;
        }
        if (i == 2) {
            double[] dArr = this.f27608n;
            if (dArr.length < i3) {
                this.f27608n = Arrays.copyOf(dArr, i3);
                return;
            }
            return;
        }
        if (i == 3) {
            String[] strArr = this.f27609o;
            if (strArr.length < i3) {
                this.f27609o = (String[]) Arrays.copyOf(strArr, i3);
                return;
            }
            return;
        }
        if (i == 4) {
            byte[][] bArr = this.f27610p;
            if (bArr.length < i3) {
                this.f27610p = (byte[][]) Arrays.copyOf(bArr, i3);
            }
        }
    }

    @Override // p000.qu7
    public final int getColumnCount() {
        m8822f();
        m8461i();
        Cursor cursor = this.f27611q;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // p000.qu7
    public final String getColumnName(int i) {
        m8822f();
        m8461i();
        Cursor cursor = this.f27611q;
        if (cursor == null) {
            fr2.m3619r("Required value was null.");
            return null;
        }
        m8459j(cursor, i);
        String columnName = cursor.getColumnName(i);
        columnName.getClass();
        return columnName;
    }

    @Override // p000.qu7
    public final long getLong(int i) {
        m8822f();
        Cursor cursor = this.f27611q;
        if (cursor != null) {
            m8459j(cursor, i);
            return cursor.getLong(i);
        }
        rq4.m9407y(21, "no row");
        throw null;
    }

    @Override // p000.qo8, p000.qu7
    /* JADX INFO: renamed from: h */
    public final void mo2570h() {
        m8822f();
        this.f27606l = new int[0];
        this.f27607m = new long[0];
        this.f27608n = new double[0];
        this.f27609o = new String[0];
        this.f27610p = new byte[0][];
    }

    /* JADX INFO: renamed from: i */
    public final void m8461i() {
        if (this.f27611q == null) {
            rg2 rg2Var = new rg2(this, (byte) 22);
            m33 m33Var = this.f29158i;
            m33Var.getClass();
            final C0803vm c0803vm = new C0803vm(rg2Var, (byte) 2);
            Cursor cursorRawQueryWithFactory = m33Var.f20778i.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: l33
                @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
                public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                    return (Cursor) c0803vm.mo272m(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
                }
            }, ((po8) rg2Var.f30433j).f29159j, m33.f20775j, null);
            cursorRawQueryWithFactory.getClass();
            this.f27611q = cursorRawQueryWithFactory;
        }
    }

    @Override // p000.qu7
    public final boolean isNull(int i) {
        m8822f();
        Cursor cursor = this.f27611q;
        if (cursor != null) {
            m8459j(cursor, i);
            return cursor.isNull(i);
        }
        rq4.m9407y(21, "no row");
        throw null;
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: q */
    public final void mo2571q() {
        m8822f();
        m8460g(5, 6);
        this.f27606l[6] = 5;
    }

    @Override // p000.qo8, p000.qu7
    public final void reset() {
        m8822f();
        Cursor cursor = this.f27611q;
        if (cursor != null) {
            cursor.close();
        }
        this.f27611q = null;
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: x */
    public final void mo2572x(int i, String str) {
        str.getClass();
        m8822f();
        m8460g(3, i);
        this.f27606l[i] = 3;
        this.f27609o[i] = str;
    }
}
