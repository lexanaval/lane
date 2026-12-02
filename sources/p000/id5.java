package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class id5 {

    /* JADX INFO: renamed from: a */
    public C0699st f14374a;

    /* JADX INFO: renamed from: b */
    public j03 f14375b;

    /* JADX INFO: renamed from: c */
    public int f14376c;

    /* JADX INFO: renamed from: d */
    public boolean f14377d;

    /* JADX INFO: renamed from: e */
    public int f14378e;

    /* JADX INFO: renamed from: f */
    public int f14379f;

    /* JADX INFO: renamed from: g */
    public List f14380g;

    /* JADX INFO: renamed from: h */
    public bf0 f14381h;

    /* JADX INFO: renamed from: i */
    public pa5 f14382i;

    /* JADX INFO: renamed from: j */
    public long f14383j;

    /* JADX INFO: renamed from: k */
    public e42 f14384k;

    /* JADX INFO: renamed from: l */
    public lx8 f14385l;

    /* JADX INFO: renamed from: m */
    public dc1 f14386m;

    /* JADX INFO: renamed from: n */
    public ce4 f14387n;

    /* JADX INFO: renamed from: o */
    public sw8 f14388o;

    /* JADX INFO: renamed from: p */
    public int f14389p;

    /* JADX INFO: renamed from: q */
    public int f14390q;

    /* JADX INFO: renamed from: r */
    public hd5 f14391r;

    /* JADX INFO: renamed from: s */
    public long f14392s;

    public id5(C0699st c0699st, lx8 lx8Var, j03 j03Var, int i, boolean z, int i2, int i3, List list, bf0 bf0Var) {
        this.f14374a = c0699st;
        this.f14375b = j03Var;
        this.f14376c = i;
        this.f14377d = z;
        this.f14378e = i2;
        this.f14379f = i3;
        this.f14380g = list;
        this.f14381h = bf0Var;
        int i4 = wy3.f39445b;
        this.f14383j = wy3.f39444a;
        this.f14385l = lx8Var;
        this.f14389p = -1;
        this.f14390q = -1;
    }

    /* JADX INFO: renamed from: a */
    public final int m5025a(int i, ce4 ce4Var) {
        int i2 = this.f14389p;
        int i3 = this.f14390q;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long jM8071a = ol1.m8071a(0, i, 0, Integer.MAX_VALUE);
        if (this.f14379f > 1) {
            jM8071a = m5032h(jM8071a, ce4Var);
        }
        int iM7746e = nv4.m7746e(m5026b(jM8071a, ce4Var).f9235e);
        int iM7604i = nl1.m7604i(jM8071a);
        if (iM7746e < iM7604i) {
            iM7746e = iM7604i;
        }
        this.f14389p = i;
        this.f14390q = iM7746e;
        return iM7746e;
    }

    /* JADX INFO: renamed from: b */
    public final fd5 m5026b(long j, ce4 ce4Var) {
        dc1 dc1VarM5029e = m5029e(ce4Var);
        long jM2801z = e65.m2801z(j, this.f14377d, this.f14376c, dc1VarM5029e.m2321r());
        boolean z = this.f14377d;
        int i = this.f14376c;
        int i2 = this.f14378e;
        return new fd5(dc1VarM5029e, jM2801z, ((z || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5027c(long j, ce4 ce4Var) {
        this.f14392s = (this.f14392s << 2) | 3;
        long jM5032h = this.f14379f > 1 ? m5032h(j, ce4Var) : j;
        sw8 sw8Var = this.f14388o;
        if (sw8Var != null) {
            fd5 fd5Var = sw8Var.f32983b;
            rw8 rw8Var = sw8Var.f32982a;
            if (!fd5Var.f9231a.m2319p()) {
                ce4 ce4Var2 = rw8Var.f31258h;
                long j2 = rw8Var.f31260j;
                if (ce4Var == ce4Var2 && (nl1.m7597b(jM5032h, j2) || (nl1.m7603h(jM5032h) == nl1.m7603h(j2) && nl1.m7605j(jM5032h) == nl1.m7605j(j2) && nl1.m7602g(jM5032h) >= fd5Var.f9235e && !fd5Var.f9233c))) {
                    sw8 sw8Var2 = this.f14388o;
                    sw8Var2.getClass();
                    if (nl1.m7597b(jM5032h, sw8Var2.f32982a.f31260j)) {
                        return false;
                    }
                    sw8 sw8Var3 = this.f14388o;
                    sw8Var3.getClass();
                    this.f14388o = m5031g(ce4Var, jM5032h, sw8Var3.f32983b);
                    return true;
                }
            }
        }
        bf0 bf0Var = this.f14381h;
        if (bf0Var != null) {
            this.f14387n = ce4Var;
            long j3 = this.f14385l.f20533a.f9317b;
            hd5 hd5Var = this.f14391r;
            if (hd5Var == null) {
                hd5Var = new hd5(this);
                this.f14391r = hd5Var;
            }
            float fMo851S0 = hd5Var.mo851S0(bf0Var.f2572c);
            float fMo851S1 = hd5Var.mo851S0(bf0Var.f2570a);
            float fMo851S2 = hd5Var.mo851S0(bf0Var.f2571b);
            float f = 2.0f;
            float f2 = (fMo851S1 + fMo851S2) / 2.0f;
            float f3 = fMo851S2;
            float f4 = fMo851S1;
            while (f3 - f4 >= fMo851S0) {
                float f5 = f;
                float f6 = f3;
                if (bf0.m1135a(hd5Var.m4474a(j, hd5Var.mo852U(f2)))) {
                    f3 = f2;
                } else {
                    f4 = f2;
                    f3 = f6;
                }
                f2 = (f4 + f3) / f5;
                f = f5;
            }
            float fFloor = (((float) Math.floor((f4 - fMo851S1) / fMo851S0)) * fMo851S0) + fMo851S1;
            float f7 = fMo851S0 + fFloor;
            if (f7 <= fMo851S2 && !bf0.m1135a(hd5Var.m4474a(j, hd5Var.mo852U(f7)))) {
                fFloor = f7;
            }
            long jMo852U = hd5Var.mo852U(fFloor);
            if (rx8.m9447d(jMo852U)) {
                jMo852U = jd5.m5646a(j3, jMo852U);
            }
            long j4 = jMo852U;
            hd5 hd5Var2 = this.f14391r;
            if (hd5Var2 == null) {
                hd5Var2 = new hd5(this);
                this.f14391r = hd5Var2;
            }
            sw8 sw8Var4 = hd5Var2.f12572i;
            if (sw8Var4 != null) {
                rw8 rw8Var2 = sw8Var4.f32982a;
                if (rx8.m9444a(j4, rw8Var2.f31252b.f20533a.f9317b) && rw8Var2.f31256f == this.f14376c) {
                    this.f14388o = sw8Var4;
                    return true;
                }
            }
            m5030f(lx8.m7011a(this.f14385l, 0L, j4, null, null, 0L, 0L, null, 16777213));
        }
        this.f14388o = m5031g(ce4Var, jM5032h, m5026b(jM5032h, ce4Var));
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m5028d(e42 e42Var) {
        long jM11725a;
        e42 e42Var2 = this.f14384k;
        if (e42Var != null) {
            int i = wy3.f39445b;
            jM11725a = wy3.m11725a(e42Var.mo184b(), e42Var.mo188k0());
        } else {
            jM11725a = wy3.f39444a;
        }
        if (e42Var2 == null) {
            this.f14384k = e42Var;
            this.f14383j = jM11725a;
            return;
        }
        if (e42Var == null || this.f14383j != jM11725a) {
            this.f14384k = e42Var;
            this.f14383j = jM11725a;
            this.f14392s = (this.f14392s << 2) | 1;
            this.f14386m = null;
            this.f14388o = null;
            this.f14390q = -1;
            this.f14389p = -1;
            this.f14391r = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final dc1 m5029e(ce4 ce4Var) {
        dc1 dc1Var = this.f14386m;
        if (dc1Var == null || ce4Var != this.f14387n || dc1Var.m2319p()) {
            this.f14387n = ce4Var;
            C0699st c0699st = this.f14374a;
            lx8 lx8VarM10371F = tt4.m10371F(this.f14385l, ce4Var);
            e42 e42Var = this.f14384k;
            e42Var.getClass();
            j03 j03Var = this.f14375b;
            List list = this.f14380g;
            if (list == null) {
                list = wn2.f38991i;
            }
            dc1Var = new dc1(c0699st, lx8VarM10371F, list, e42Var, j03Var, this.f14377d);
        }
        this.f14386m = dc1Var;
        return dc1Var;
    }

    /* JADX INFO: renamed from: f */
    public final void m5030f(lx8 lx8Var) {
        boolean zM7015d = lx8Var.m7015d(this.f14385l);
        this.f14385l = lx8Var;
        if (zM7015d) {
            return;
        }
        this.f14392s <<= 2;
        this.f14386m = null;
        this.f14388o = null;
        this.f14390q = -1;
        this.f14389p = -1;
    }

    /* JADX INFO: renamed from: g */
    public final sw8 m5031g(ce4 ce4Var, long j, fd5 fd5Var) {
        float fMin = Math.min(fd5Var.f9231a.m2321r(), fd5Var.f9234d);
        C0699st c0699st = this.f14374a;
        lx8 lx8Var = this.f14385l;
        List list = this.f14380g;
        if (list == null) {
            list = wn2.f38991i;
        }
        int i = this.f14378e;
        boolean z = this.f14377d;
        int i2 = this.f14376c;
        e42 e42Var = this.f14384k;
        e42Var.getClass();
        return new sw8(new rw8(c0699st, lx8Var, list, i, z, i2, e42Var, ce4Var, this.f14375b, j), fd5Var, ol1.m8074d(j, (((long) nv4.m7746e(fMin)) << 32) | (((long) nv4.m7746e(fd5Var.f9235e)) & 4294967295L)));
    }

    /* JADX INFO: renamed from: h */
    public final long m5032h(long j, ce4 ce4Var) {
        pa5 pa5Var = this.f14382i;
        lx8 lx8Var = this.f14385l;
        e42 e42Var = this.f14384k;
        e42Var.getClass();
        pa5 pa5VarM2042y = cp4.m2042y(pa5Var, ce4Var, lx8Var, e42Var, this.f14375b);
        this.f14382i = pa5VarM2042y;
        return pa5VarM2042y.m8342a(this.f14379f, j);
    }

    public final String toString() {
        String str = this.f14388o != null ? "<TextLayoutResult>" : "null";
        String strM11726b = wy3.m11726b(this.f14383j);
        long j = this.f14392s;
        sw8 sw8Var = this.f14388o;
        Object nl1Var = sw8Var != null ? new nl1(sw8Var.f32982a.f31260j) : "null";
        StringBuilder sbM7228p = ml1.m7228p("MultiParagraphLayoutCache(textLayoutResult=", str, ", lastDensity=", strM11726b, ", history=");
        sbM7228p.append(j);
        sbM7228p.append(", constraints=");
        sbM7228p.append(nl1Var);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
