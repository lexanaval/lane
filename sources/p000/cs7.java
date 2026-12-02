package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cs7 {

    /* JADX INFO: renamed from: a */
    public q41 f5047a;

    /* JADX INFO: renamed from: b */
    public qo1 f5048b;

    /* JADX INFO: renamed from: c */
    public Executor f5049c;

    /* JADX INFO: renamed from: d */
    public f79 f5050d;

    /* JADX INFO: renamed from: e */
    public au2 f5051e;

    /* JADX INFO: renamed from: f */
    public p24 f5052f;

    /* JADX INFO: renamed from: g */
    public final oa1 f5053g = new oa1(new bs7(0, this, cs7.class, "onClosed", "onClosed()V", 0, (byte) 0));

    /* JADX INFO: renamed from: h */
    public final ThreadLocal f5054h = new ThreadLocal();

    /* JADX INFO: renamed from: i */
    public final LinkedHashMap f5055i = new LinkedHashMap();

    /* JADX INFO: renamed from: j */
    public boolean f5056j = true;

    /* JADX INFO: renamed from: a */
    public List mo1975a(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(s05.m9521t(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(a25.m59m((p91) entry.getKey()), entry.getValue());
        }
        return wn2.f38991i;
    }

    /* JADX INFO: renamed from: b */
    public abstract p24 mo1976b();

    /* JADX INFO: renamed from: c */
    public ks7 mo1977c() {
        throw new ym5(0);
    }

    /* JADX INFO: renamed from: d */
    public final p24 m2103d() {
        p24 p24Var = this.f5052f;
        if (p24Var != null) {
            return p24Var;
        }
        z14.m12800N("internalTracker");
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public Set mo1978e() {
        return xb1.m12046Y0(new ArrayList(yb1.m12566V(co2.f4694i, 10)));
    }

    /* JADX INFO: renamed from: f */
    public LinkedHashMap mo1979f() {
        int iM9521t = s05.m9521t(yb1.m12566V(co2.f4694i, 10));
        if (iM9521t < 16) {
            iM9521t = 16;
        }
        return new LinkedHashMap(iM9521t);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m2104g() {
        au2 au2Var = this.f5051e;
        if (au2Var != null) {
            return ((lo8) au2Var.f1685h) != null;
        }
        z14.m12800N("connectionManager");
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m2105h() {
        if (m2107j()) {
            au2 au2Var = this.f5051e;
            if (au2Var == null) {
                z14.m12800N("connectionManager");
                throw null;
            }
            lo8 lo8Var = (lo8) au2Var.f1685h;
            if (lo8Var == null) {
                fr2.m3619r("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
                return false;
            }
            if (lo8Var.mo6924E().m7079M()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m2106i(ku7 ku7Var) {
        ku7Var.getClass();
        p24 p24VarM2103d = m2103d();
        c99 c99Var = p24VarM2103d.f26679b;
        c99Var.getClass();
        qu7 qu7VarMo2194W = ku7Var.mo2194W("PRAGMA query_only");
        try {
            qu7VarMo2194W.mo2568U();
            boolean zMo8095z = qu7VarMo2194W.mo8095z();
            kf2.m6232l(qu7VarMo2194W, null);
            if (!zMo8095z) {
                cr4.m2073i(ku7Var, "PRAGMA temp_store = MEMORY");
                cr4.m2073i(ku7Var, "PRAGMA recursive_triggers = 1");
                cr4.m2073i(ku7Var, "DROP TABLE IF EXISTS room_table_modification_log");
                if (c99Var.f3941a) {
                    cr4.m2073i(ku7Var, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                } else {
                    cr4.m2073i(ku7Var, ul8.m10759W("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", ""));
                }
                gp5 gp5Var = (gp5) c99Var.f3947g;
                ReentrantLock reentrantLock = gp5Var.f11598a;
                reentrantLock.lock();
                try {
                    gp5Var.f11601d = true;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            synchronized (p24VarM2103d.f26684g) {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                kf2.m6232l(qu7VarMo2194W, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m2107j() {
        au2 au2Var = this.f5051e;
        if (au2Var == null) {
            z14.m12800N("connectionManager");
            throw null;
        }
        m33 m33Var = (m33) au2Var.f1686i;
        if (m33Var != null) {
            return m33Var.isOpen();
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final Object m2108k(boolean z, m83 m83Var, nn1 nn1Var) {
        if (((AtomicBoolean) this.f5053g.f25078l).get()) {
            fr2.m3619r("Database is closed");
            return null;
        }
        au2 au2Var = this.f5051e;
        if (au2Var != null) {
            return ((jk1) au2Var.f1684g).mo4332F(z, m83Var, nn1Var);
        }
        z14.m12800N("connectionManager");
        throw null;
    }
}
