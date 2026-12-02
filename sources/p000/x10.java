package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x10 {

    /* JADX INFO: renamed from: a */
    public final db1 f39537a;

    /* JADX INFO: renamed from: b */
    public final c02 f39538b;

    /* JADX INFO: renamed from: c */
    public final o50 f39539c;

    /* JADX INFO: renamed from: d */
    public final o50 f39540d;

    /* JADX INFO: renamed from: e */
    public final mg8 f39541e;

    /* JADX INFO: renamed from: f */
    public final se7 f39542f;

    /* JADX INFO: renamed from: g */
    public long f39543g;

    /* JADX INFO: renamed from: h */
    public long f39544h;

    /* JADX INFO: renamed from: i */
    public String f39545i;

    /* JADX INFO: renamed from: j */
    public long f39546j;

    /* JADX INFO: renamed from: k */
    public xf8 f39547k;

    /* JADX INFO: renamed from: l */
    public xf8 f39548l;

    /* JADX INFO: renamed from: m */
    public xf8 f39549m;

    /* JADX INFO: renamed from: n */
    public boolean f39550n;

    /* JADX INFO: renamed from: o */
    public Integer f39551o;

    public x10(db1 db1Var, c02 c02Var, o50 o50Var, o50 o50Var2) {
        this.f39537a = db1Var;
        this.f39538b = c02Var;
        this.f39539c = o50Var;
        this.f39540d = o50Var2;
        mg8 mg8VarM51e = a25.m51e(new o20(65535, null));
        this.f39541e = mg8VarM51e;
        this.f39542f = ni0.m7572t(mg8VarM51e);
        this.f39546j = -1L;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11759a(long j) {
        return j == this.f39543g && m11762d();
    }

    /* JADX INFO: renamed from: b */
    public final void m11760b(String str) {
        if (str == null || nl8.m7654p0(str)) {
            str = null;
        }
        String str2 = (String) this.f39539c.mo240b();
        long jLongValue = ((Number) this.f39540d.mo240b()).longValue();
        if (z14.m12812k(str, ((o20) this.f39542f.f32186i.getValue()).f24707a) && z14.m12812k(str2, this.f39545i) && jLongValue == this.f39546j) {
            return;
        }
        this.f39543g++;
        m11761c();
        xf8 xf8Var = this.f39549m;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f39549m = null;
        this.f39545i = str2;
        this.f39546j = jLongValue;
        this.f39550n = false;
        this.f39541e.m7181m(null, new o20(65534, str));
        if (str == null || str2 == null) {
            return;
        }
        m11765g();
    }

    /* JADX INFO: renamed from: c */
    public final void m11761c() {
        this.f39544h++;
        this.f39551o = null;
        xf8 xf8Var = this.f39547k;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f39547k = null;
        xf8 xf8Var2 = this.f39548l;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        this.f39548l = null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m11762d() {
        if (z14.m12812k(this.f39545i, this.f39539c.mo240b()) && this.f39546j == ((Number) this.f39540d.mo240b()).longValue()) {
            return this.f39545i != null;
        }
        m11760b(null);
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final void m11763e() {
        mg8 mg8Var;
        Object value;
        m11765g();
        do {
            mg8Var = this.f39541e;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, o20.m7795a((o20) value, false, null, null, null, false, false, null, false, null, false, false, null, null, null, 65151)));
        if (this.f39550n) {
            Integer num = this.f39551o;
            m11764f(num != null ? num.intValue() : 1);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11764f(int i) {
        mg8 mg8Var;
        Object value;
        mg8 mg8Var2 = this.f39542f.f32186i;
        String str = ((o20) mg8Var2.getValue()).f24707a;
        if (str == null || !m11762d() || ((o20) mg8Var2.getValue()).f24713g || ((o20) mg8Var2.getValue()).f24718l || ((o20) mg8Var2.getValue()).f24719m) {
            return;
        }
        long j = this.f39543g;
        long j2 = this.f39544h;
        do {
            mg8Var = this.f39541e;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, o20.m7795a((o20) value, false, null, null, null, true, false, null, false, null, false, false, null, null, null, 49087)));
        this.f39548l = e65.m2776G(this.f39537a, null, null, new w10(this, str, i, j, j2, null, (byte) 0), 3);
    }

    /* JADX INFO: renamed from: g */
    public final void m11765g() {
        mg8 mg8Var;
        Object value;
        mg8 mg8Var2 = this.f39542f.f32186i;
        String str = ((o20) mg8Var2.getValue()).f24707a;
        if (str == null || !m11762d() || ((o20) mg8Var2.getValue()).f24708b || ((o20) mg8Var2.getValue()).f24718l || ((o20) mg8Var2.getValue()).f24719m) {
            return;
        }
        long j = this.f39543g;
        long j2 = this.f39544h;
        do {
            mg8Var = this.f39541e;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, o20.m7795a((o20) value, true, null, null, null, false, false, null, false, null, false, false, null, null, null, 57341)));
        this.f39547k = e65.m2776G(this.f39537a, null, null, new C0081c4(this, str, j, j2, (nn1) null, (byte) 1), 3);
    }
}
