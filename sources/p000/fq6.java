package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fq6 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ lh6 f9806i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ j39 f9807j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ jk4 f9808k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ kz2 f9809l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ m83 f9810m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int f9811n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ef5 f9812o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f9813p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ boolean f9814q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ me3 f9815r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ sq6 f9816s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ ef5 f9817t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ jg8 f9818u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ ef5 f9819v;

    public fq6(lh6 lh6Var, j39 j39Var, jk4 jk4Var, kz2 kz2Var, m83 m83Var, int i, ef5 ef5Var, boolean z, boolean z2, me3 me3Var, sq6 sq6Var, ef5 ef5Var2, jg8 jg8Var, ef5 ef5Var3) {
        this.f9806i = lh6Var;
        this.f9807j = j39Var;
        this.f9808k = jk4Var;
        this.f9809l = kz2Var;
        this.f9810m = m83Var;
        this.f9811n = i;
        this.f9812o = ef5Var;
        this.f9813p = z;
        this.f9814q = z2;
        this.f9815r = me3Var;
        this.f9816s = sq6Var;
        this.f9817t = ef5Var2;
        this.f9818u = jg8Var;
        this.f9819v = ef5Var3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        k93 k93Var = (k93) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
            j39 j39Var = this.f9807j;
            lh6 lh6Var = this.f9806i;
            boolean z = lh6Var != null && lh6Var.m6821a(j39Var);
            String str = this.f9808k.f16352b;
            float f = hq6.f13223c;
            ef5 ef5Var = this.f9819v;
            boolean z2 = ((rq6) ef5Var.getValue()).f31008a;
            boolean zContains = ((rq6) ef5Var.getValue()).f31009b.contains(j39Var.f15651a);
            kz2 kz2Var = this.f9809l;
            boolean zM6074h = k93Var.m6074h(kz2Var);
            m83 m83Var = this.f9810m;
            boolean zM6070f = zM6074h | k93Var.m6070f(m83Var);
            int i = this.f9811n;
            boolean zM6066d = zM6070f | k93Var.m6066d(i);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6066d || objM6051Q == c0769up) {
                objM6051Q = new n30(kz2Var, m83Var, i);
                k93Var.m6083l0(objM6051Q);
            }
            w73 w73Var = (w73) objM6051Q;
            boolean zM6074h2 = k93Var.m6074h(kz2Var);
            ef5 ef5Var2 = this.f9812o;
            boolean zM6070f2 = zM6074h2 | k93Var.m6070f(ef5Var2) | k93Var.m6074h(j39Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == c0769up) {
                objM6051Q2 = new C0754ua(kz2Var, j39Var, ef5Var2, (byte) 6);
                k93Var.m6083l0(objM6051Q2);
            }
            w73 w73Var2 = (w73) objM6051Q2;
            boolean zM6074h3 = k93Var.m6074h(kz2Var) | k93Var.m6074h(this.f9815r);
            sq6 sq6Var = this.f9816s;
            boolean zM6074h4 = zM6074h3 | k93Var.m6074h(sq6Var) | k93Var.m6074h(j39Var);
            ef5 ef5Var3 = this.f9817t;
            boolean zM6070f3 = zM6074h4 | k93Var.m6070f(ef5Var3);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q3 == c0769up) {
                objM6051Q3 = new eq6(this.f9809l, this.f9815r, sq6Var, j39Var, ef5Var3);
                k93Var.m6083l0(objM6051Q3);
            }
            w73 w73Var3 = (w73) objM6051Q3;
            boolean zM6074h5 = k93Var.m6074h(sq6Var) | k93Var.m6074h(j39Var);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h5 || objM6051Q4 == c0769up) {
                objM6051Q4 = new C0199fa(sq6Var, j39Var, (byte) 17);
                k93Var.m6083l0(objM6051Q4);
            }
            hq6.m4666B(j39Var, z, str, w73Var, w73Var2, null, this.f9813p, this.f9814q, w73Var3, z2, zContains, (w73) objM6051Q4, this.f9818u, k93Var, j39.f15649n);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }
}
