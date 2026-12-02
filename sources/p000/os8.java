package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class os8 {

    /* JADX INFO: renamed from: a */
    public final C0699st f26185a;

    /* JADX INFO: renamed from: b */
    public final lx8 f26186b;

    /* JADX INFO: renamed from: c */
    public final boolean f26187c;

    /* JADX INFO: renamed from: d */
    public final e42 f26188d;

    /* JADX INFO: renamed from: e */
    public final j03 f26189e;

    /* JADX INFO: renamed from: f */
    public dc1 f26190f;

    /* JADX INFO: renamed from: g */
    public ce4 f26191g;

    public os8(C0699st c0699st, lx8 lx8Var, boolean z, e42 e42Var, j03 j03Var) {
        this.f26185a = c0699st;
        this.f26186b = lx8Var;
        this.f26187c = z;
        this.f26188d = e42Var;
        this.f26189e = j03Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m8134a(ce4 ce4Var) {
        dc1 dc1Var = this.f26190f;
        if (dc1Var == null || ce4Var != this.f26191g || dc1Var.m2319p()) {
            this.f26191g = ce4Var;
            dc1Var = new dc1(this.f26185a, tt4.m10371F(this.f26186b, ce4Var), wn2.f38991i, this.f26188d, this.f26189e, this.f26187c);
        }
        this.f26190f = dc1Var;
    }
}
