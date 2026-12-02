package p000;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oo8 extends qo8 {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ byte f26018l = 1;

    /* JADX INFO: renamed from: m */
    public final Object f26019m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo8(m33 m33Var, String str) {
        super(m33Var, str);
        m33Var.getClass();
        str.getClass();
        str.getClass();
        SQLiteStatement sQLiteStatementCompileStatement = m33Var.f20778i.compileStatement(str);
        sQLiteStatementCompileStatement.getClass();
        this.f26019m = new t33(sQLiteStatementCompileStatement);
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: G */
    public final String mo2567G(int i) {
        switch (this.f26018l) {
            case 0:
                return ((po8) this.f26019m).mo2567G(i);
            case 1:
                m8822f();
                rq4.m9407y(21, "no row");
                throw null;
            default:
                m8822f();
                rq4.m9407y(21, "no row");
                throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    @Override // p000.qu7
    /* JADX INFO: renamed from: U */
    public final boolean mo2568U() throws IllegalAccessException, InvocationTargetException {
        byte b = this.f26018l;
        m33 m33Var = this.f29158i;
        Object obj = this.f26019m;
        switch (b) {
            case 0:
                po8 po8Var = (po8) obj;
                boolean zMo2568U = po8Var.mo2568U();
                if (po8Var.mo2567G(0).equalsIgnoreCase("wal")) {
                    m33Var.f20778i.enableWriteAheadLogging();
                } else {
                    m33Var.f20778i.disableWriteAheadLogging();
                }
                return zMo2568U;
            case 1:
                m8822f();
                ((t33) obj).f33304j.execute();
                return false;
            default:
                int iOrdinal = ((no8) obj).ordinal();
                if (iOrdinal == 0) {
                    m33Var.f20778i.setTransactionSuccessful();
                    m33Var.m7081g();
                } else if (iOrdinal == 1) {
                    m33Var.m7081g();
                } else if (iOrdinal == 2) {
                    m33Var.m7080f();
                } else if (iOrdinal == 3) {
                    m33Var.f20778i.beginTransactionNonExclusive();
                } else if (iOrdinal == 4) {
                    SQLiteDatabase sQLiteDatabase = m33Var.f20778i;
                    kf4 kf4Var = m33.f20777l;
                    if (((Method) kf4Var.getValue()) != null) {
                        kf4 kf4Var2 = m33.f20776k;
                        if (((Method) kf4Var2.getValue()) != null) {
                            Method method = (Method) kf4Var.getValue();
                            method.getClass();
                            Method method2 = (Method) kf4Var2.getValue();
                            method2.getClass();
                            Object objInvoke = method2.invoke(sQLiteDatabase, null);
                            if (objInvoke != null) {
                                method.invoke(objInvoke, 0, null, 0, null);
                            } else {
                                fr2.m3619r("Required value was null.");
                            }
                        } else {
                            m33Var.m7080f();
                        }
                    } else {
                        m33Var.m7080f();
                    }
                } else {
                    fr2.m3615n();
                }
                return false;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        byte b = this.f26018l;
        Object obj = this.f26019m;
        switch (b) {
            case 0:
                ((po8) obj).close();
                break;
            case 1:
                ((t33) obj).close();
                this.f29160k = true;
                break;
            default:
                this.f29160k = true;
                break;
        }
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: d */
    public final void mo2569d(int i, long j) {
        byte b = this.f26018l;
        Object obj = this.f26019m;
        switch (b) {
            case 0:
                ((po8) obj).mo2569d(i, j);
                return;
            case 1:
                m8822f();
                ((t33) obj).mo7266d(i, j);
                return;
            default:
                m8822f();
                rq4.m9407y(25, "column index out of range");
                throw null;
        }
    }

    @Override // p000.qu7
    public final int getColumnCount() {
        switch (this.f26018l) {
            case 0:
                return ((po8) this.f26019m).getColumnCount();
            case 1:
                m8822f();
                return 0;
            default:
                m8822f();
                return 0;
        }
    }

    @Override // p000.qu7
    public final String getColumnName(int i) {
        switch (this.f26018l) {
            case 0:
                return ((po8) this.f26019m).getColumnName(i);
            case 1:
                m8822f();
                rq4.m9407y(21, "no row");
                throw null;
            default:
                m8822f();
                rq4.m9407y(21, "no row");
                throw null;
        }
    }

    @Override // p000.qu7
    public final long getLong(int i) {
        switch (this.f26018l) {
            case 0:
                return ((po8) this.f26019m).getLong(i);
            case 1:
                m8822f();
                rq4.m9407y(21, "no row");
                throw null;
            default:
                m8822f();
                rq4.m9407y(21, "no row");
                throw null;
        }
    }

    @Override // p000.qo8, p000.qu7
    /* JADX INFO: renamed from: h */
    public final void mo2570h() {
        byte b = this.f26018l;
        Object obj = this.f26019m;
        switch (b) {
            case 0:
                ((po8) obj).mo2570h();
                break;
            case 1:
                m8822f();
                ((t33) obj).mo7267h();
                break;
            default:
                super.mo2570h();
                break;
        }
    }

    @Override // p000.qu7
    public final boolean isNull(int i) {
        switch (this.f26018l) {
            case 0:
                return ((po8) this.f26019m).isNull(i);
            case 1:
                m8822f();
                rq4.m9407y(21, "no row");
                throw null;
            default:
                m8822f();
                rq4.m9407y(21, "no row");
                throw null;
        }
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: q */
    public final void mo2571q() {
        byte b = this.f26018l;
        Object obj = this.f26019m;
        switch (b) {
            case 0:
                ((po8) obj).mo2571q();
                return;
            case 1:
                m8822f();
                ((t33) obj).mo7265I(6);
                return;
            default:
                m8822f();
                rq4.m9407y(25, "column index out of range");
                throw null;
        }
    }

    @Override // p000.qo8, p000.qu7
    public final void reset() {
        switch (this.f26018l) {
            case 0:
                ((po8) this.f26019m).reset();
                break;
            default:
                super.reset();
                break;
        }
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: x */
    public final void mo2572x(int i, String str) {
        byte b = this.f26018l;
        Object obj = this.f26019m;
        switch (b) {
            case 0:
                str.getClass();
                ((po8) obj).mo2572x(i, str);
                return;
            case 1:
                str.getClass();
                m8822f();
                ((t33) obj).mo7268m(i, str);
                return;
            default:
                str.getClass();
                m8822f();
                rq4.m9407y(25, "column index out of range");
                throw null;
        }
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: z */
    public final boolean mo8095z() {
        switch (this.f26018l) {
            case 0:
                return ((po8) this.f26019m).mo8095z();
            default:
                return super.mo8095z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo8(m33 m33Var, String str, no8 no8Var) {
        super(m33Var, str);
        m33Var.getClass();
        str.getClass();
        this.f26019m = no8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo8(m33 m33Var, String str, po8 po8Var) {
        super(m33Var, str);
        m33Var.getClass();
        str.getClass();
        this.f26019m = po8Var;
    }
}
