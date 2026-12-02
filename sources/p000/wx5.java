package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wx5 {

    /* JADX INFO: renamed from: a */
    public String f39411a;

    /* JADX INFO: renamed from: b */
    public lx8 f39412b;

    /* JADX INFO: renamed from: c */
    public j03 f39413c;

    /* JADX INFO: renamed from: d */
    public int f39414d;

    /* JADX INFO: renamed from: e */
    public boolean f39415e;

    /* JADX INFO: renamed from: f */
    public int f39416f;

    /* JADX INFO: renamed from: g */
    public int f39417g;

    /* JADX INFO: renamed from: h */
    public long f39418h;

    /* JADX INFO: renamed from: i */
    public u15 f39419i;

    /* JADX INFO: renamed from: j */
    public C0692sm f39420j;

    /* JADX INFO: renamed from: k */
    public boolean f39421k;

    /* JADX INFO: renamed from: l */
    public long f39422l;

    /* JADX INFO: renamed from: m */
    public pa5 f39423m;

    /* JADX INFO: renamed from: n */
    public C0840wm f39424n;

    /* JADX INFO: renamed from: o */
    public ce4 f39425o;

    /* JADX INFO: renamed from: p */
    public long f39426p;

    /* JADX INFO: renamed from: q */
    public int f39427q;

    /* JADX INFO: renamed from: r */
    public int f39428r;

    /* JADX INFO: renamed from: s */
    public long f39429s;

    public wx5(String str, lx8 lx8Var, j03 j03Var, int i, boolean z, int i2, int i3) {
        this.f39411a = str;
        this.f39412b = lx8Var;
        this.f39413c = j03Var;
        this.f39414d = i;
        this.f39415e = z;
        this.f39416f = i2;
        this.f39417g = i3;
        int i4 = wy3.f39445b;
        this.f39418h = wy3.f39444a;
        this.f39422l = 0L;
        this.f39426p = ol1.m8078h(0, 0, 0, 0);
        this.f39427q = -1;
        this.f39428r = -1;
    }

    /* JADX INFO: renamed from: e */
    public static long m11708e(wx5 wx5Var, long j, ce4 ce4Var) {
        lx8 lx8Var = wx5Var.f39412b;
        pa5 pa5Var = wx5Var.f39423m;
        u15 u15Var = wx5Var.f39419i;
        u15Var.getClass();
        pa5 pa5VarM2042y = cp4.m2042y(pa5Var, ce4Var, lx8Var, u15Var, wx5Var.f39413c);
        wx5Var.f39423m = pa5VarM2042y;
        return pa5VarM2042y.m8342a(wx5Var.f39417g, j);
    }

    /* JADX INFO: renamed from: a */
    public final int m11709a(int i, ce4 ce4Var) {
        int i2 = this.f39427q;
        int i3 = this.f39428r;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long jM8071a = ol1.m8071a(0, i, 0, Integer.MAX_VALUE);
        if (this.f39417g > 1) {
            jM8071a = m11708e(this, jM8071a, ce4Var);
        }
        C0840wm c0840wm = (C0840wm) m11712d(ce4Var);
        long jM2801z = e65.m2801z(jM8071a, this.f39415e, this.f39414d, c0840wm.f38951q.m4483c());
        boolean z = this.f39415e;
        int i4 = this.f39414d;
        int i5 = this.f39416f;
        int iM7746e = nv4.m7746e(new C0692sm(c0840wm, ((z || !(i4 == 2 || i4 == 4 || i4 == 5)) && i5 >= 1) ? i5 : 1, i4, jM2801z).f32534f);
        int iM7604i = nl1.m7604i(jM8071a);
        if (iM7746e < iM7604i) {
            iM7746e = iM7604i;
        }
        this.f39427q = i;
        this.f39428r = iM7746e;
        return iM7746e;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11710b(long j, ce4 ce4Var) {
        C0840wm c0840wm;
        this.f39429s = (this.f39429s << 2) | 3;
        boolean z = true;
        long jM11708e = this.f39417g > 1 ? m11708e(this, j, ce4Var) : j;
        C0692sm c0692sm = this.f39420j;
        boolean z2 = false;
        if (c0692sm != null && (c0840wm = this.f39424n) != null && !c0840wm.m11587a() && ce4Var == this.f39425o && (nl1.m7597b(jM11708e, this.f39426p) || (nl1.m7603h(jM11708e) == nl1.m7603h(this.f39426p) && nl1.m7605j(jM11708e) == nl1.m7605j(this.f39426p) && nl1.m7602g(jM11708e) >= c0692sm.f32534f && !c0692sm.f32532d.f29476d))) {
            if (!nl1.m7597b(jM11708e, this.f39426p)) {
                C0692sm c0692sm2 = this.f39420j;
                c0692sm2.getClass();
                long jM8074d = ol1.m8074d(jM11708e, (((long) nv4.m7746e(Math.min(c0692sm2.f32529a.f38951q.m4483c(), c0692sm2.m9898c()))) << 32) | (((long) nv4.m7746e(c0692sm2.f32534f)) & 4294967295L));
                this.f39422l = jM8074d;
                if (this.f39414d == 3 || (((int) (jM8074d >> 32)) >= c0692sm2.m9898c() && ((int) (jM8074d & 4294967295L)) >= c0692sm2.f32534f)) {
                    z = false;
                }
                this.f39421k = z;
                this.f39426p = jM11708e;
            }
            return false;
        }
        C0840wm c0840wm2 = (C0840wm) m11712d(ce4Var);
        long jM2801z = e65.m2801z(jM11708e, this.f39415e, this.f39414d, c0840wm2.f38951q.m4483c());
        boolean z3 = this.f39415e;
        int i = this.f39414d;
        int i2 = this.f39416f;
        C0692sm c0692sm3 = new C0692sm(c0840wm2, ((z3 || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i, jM2801z);
        this.f39426p = jM11708e;
        int iM7746e = nv4.m7746e(c0692sm3.m9898c());
        float f = c0692sm3.f32534f;
        long jM8074d2 = ol1.m8074d(jM11708e, (((long) iM7746e) << 32) | (((long) nv4.m7746e(f)) & 4294967295L));
        this.f39422l = jM8074d2;
        if (this.f39414d != 3 && (((int) (jM8074d2 >> 32)) < c0692sm3.m9898c() || ((int) (jM8074d2 & 4294967295L)) < f)) {
            z2 = true;
        }
        this.f39421k = z2;
        this.f39420j = c0692sm3;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m11711c(u15 u15Var) {
        long jM11725a;
        u15 u15Var2 = this.f39419i;
        if (u15Var != null) {
            int i = wy3.f39445b;
            jM11725a = wy3.m11725a(u15Var.mo184b(), u15Var.mo188k0());
        } else {
            jM11725a = wy3.f39444a;
        }
        if (u15Var2 == null) {
            this.f39419i = u15Var;
            this.f39418h = jM11725a;
            return;
        }
        if (u15Var == null || this.f39418h != jM11725a) {
            this.f39419i = u15Var;
            this.f39418h = jM11725a;
            this.f39429s = (this.f39429s << 2) | 1;
            this.f39420j = null;
            this.f39424n = null;
            this.f39425o = null;
            this.f39427q = -1;
            this.f39428r = -1;
            this.f39426p = ol1.m8078h(0, 0, 0, 0);
            this.f39422l = 0L;
            this.f39421k = false;
        }
    }

    /* JADX INFO: renamed from: d */
    public final vx5 m11712d(ce4 ce4Var) {
        C0840wm c0840wm = this.f39424n;
        if (c0840wm == null || ce4Var != this.f39425o || c0840wm.m11587a()) {
            this.f39425o = ce4Var;
            String str = this.f39411a;
            lx8 lx8VarM10371F = tt4.m10371F(this.f39412b, ce4Var);
            u15 u15Var = this.f39419i;
            u15Var.getClass();
            j03 j03Var = this.f39413c;
            boolean z = this.f39415e;
            wn2 wn2Var = wn2.f38991i;
            c0840wm = new C0840wm(str, lx8VarM10371F, wn2Var, wn2Var, j03Var, u15Var, z);
        }
        this.f39424n = c0840wm;
        return c0840wm;
    }

    public final String toString() {
        return ml1.m7223k(this.f39429s, ", constraints=$)", ml1.m7228p("ParagraphLayoutCache(paragraph=", this.f39420j != null ? "<paragraph>" : "null", ", lastDensity=", wy3.m11726b(this.f39418h), ", history="));
    }
}
