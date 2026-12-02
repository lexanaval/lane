package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cf7 {

    /* JADX INFO: renamed from: a */
    public final hz5 f4203a;

    /* JADX INFO: renamed from: b */
    public final o64 f4204b;

    /* JADX INFO: renamed from: c */
    public final h92 f4205c;

    public cf7(long j, o64 o64Var, hz5 hz5Var) {
        this.f4203a = hz5Var;
        this.f4204b = o64Var;
        this.f4205c = new h92(j, o64Var, hz5Var);
    }

    /* JADX INFO: renamed from: a */
    public final rg2 m1720a(String str) {
        k41 k41Var = k41.f17258l;
        d92 d92VarM4459g = this.f4205c.m4459g(C0769up.m10779s(str).mo1485c("SHA-256").mo1487e());
        if (d92VarM4459g != null) {
            return new rg2(d92VarM4459g, (byte) 18);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final bf7 m1721b(String str) {
        k41 k41Var = k41.f17258l;
        f92 f92VarM4460i = this.f4205c.m4460i(C0769up.m10779s(str).mo1485c("SHA-256").mo1487e());
        if (f92VarM4460i != null) {
            return new bf7(f92VarM4460i);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1722c(String str) {
        h92 h92Var = this.f4205c;
        k41 k41Var = k41.f17258l;
        String strMo1487e = C0769up.m10779s(str).mo1485c("SHA-256").mo1487e();
        synchronized (h92Var.f12389p) {
            if (h92Var.f12395v) {
                throw new IllegalStateException("cache is closed");
            }
            h92.m4455B(strMo1487e);
            h92Var.m4461j();
            e92 e92Var = (e92) h92Var.f12387n.get(strMo1487e);
            if (e92Var == null) {
                return false;
            }
            h92Var.m4467y(e92Var);
            if (h92Var.f12390q <= h92Var.f12383j) {
                h92Var.f12396w = false;
            }
            return true;
        }
    }
}
