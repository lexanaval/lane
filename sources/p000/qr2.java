package p000;

import java.io.IOException;
import java.net.SocketException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qr2 {

    /* JADX INFO: renamed from: a */
    public final ye7 f29252a;

    /* JADX INFO: renamed from: b */
    public final tr2 f29253b;

    /* JADX INFO: renamed from: c */
    public final sr2 f29254c;

    /* JADX INFO: renamed from: d */
    public boolean f29255d;

    /* JADX INFO: renamed from: e */
    public boolean f29256e;

    public qr2(ye7 ye7Var, tr2 tr2Var, sr2 sr2Var) {
        tr2Var.getClass();
        this.f29252a = ye7Var;
        this.f29253b = tr2Var;
        this.f29254c = sr2Var;
    }

    /* JADX INFO: renamed from: a */
    public static IOException m8879a(qr2 qr2Var, boolean z, IOException iOException, int i) {
        boolean z2 = (i & 4) == 0;
        boolean z3 = (i & 8) == 0;
        if (iOException != null) {
            qr2Var.m8883e(iOException);
        }
        return qr2Var.f29252a.m12628f(qr2Var, z3 && !z, z2 && !z, z2 && z, z3 && z, iOException);
    }

    /* JADX INFO: renamed from: b */
    public final or2 m8880b(C0953zo c0953zo, boolean z) {
        c0953zo.getClass();
        this.f29255d = z;
        rn7 rn7Var = (rn7) c0953zo.f43664e;
        rn7Var.getClass();
        long jMo8808a = rn7Var.mo8808a();
        return new or2(this, this.f29254c.mo4600b(c0953zo, jMo8808a), jMo8808a, false);
    }

    /* JADX INFO: renamed from: c */
    public final ze7 m8881c() {
        rr2 rr2VarMo4607i = this.f29254c.mo4607i();
        ze7 ze7Var = rr2VarMo4607i instanceof ze7 ? (ze7) rr2VarMo4607i : null;
        if (ze7Var != null) {
            return ze7Var;
        }
        fr2.m3619r("no connection for CONNECT tunnels");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final cq7 m8882d(boolean z) throws IOException {
        try {
            cq7 cq7VarMo4604f = this.f29254c.mo4604f(z);
            if (cq7VarMo4604f != null) {
                cq7VarMo4604f.f4969n = this;
            }
            return cq7VarMo4604f;
        } catch (IOException e) {
            m8883e(e);
            throw e;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m8883e(IOException iOException) {
        this.f29256e = true;
        this.f29254c.mo4607i().mo1786f(this.f29252a, iOException);
    }

    /* JADX INFO: renamed from: f */
    public final oa1 m8884f() throws SocketException {
        ye7 ye7Var = this.f29252a;
        if (ye7Var.f41772r) {
            fr2.m3619r("Check failed.");
            return null;
        }
        ye7Var.f41772r = true;
        ye7Var.f41767m.m8335i();
        synchronized (ye7Var) {
            if (ye7Var.f41780z == null) {
                throw new IllegalStateException("Check failed.");
            }
            if (ye7Var.f41776v || ye7Var.f41777w) {
                throw new IllegalStateException("Check failed.");
            }
            if (ye7Var.f41774t) {
                throw new IllegalStateException("Check failed.");
            }
            if (!ye7Var.f41775u) {
                throw new IllegalStateException("Check failed.");
            }
            ye7Var.f41775u = false;
            ye7Var.f41776v = true;
            ye7Var.f41777w = true;
        }
        rr2 rr2VarMo4607i = this.f29254c.mo4607i();
        rr2VarMo4607i.getClass();
        ze7 ze7Var = (ze7) rr2VarMo4607i;
        ze7Var.f43253e.setSoTimeout(0);
        ze7Var.mo1785e();
        return new oa1(this);
    }
}
