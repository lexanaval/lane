package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u56 {

    /* JADX INFO: renamed from: a */
    public final C0715t8 f35133a;

    /* JADX INFO: renamed from: b */
    public final w73 f35134b;

    /* JADX INFO: renamed from: c */
    public final w73 f35135c;

    /* JADX INFO: renamed from: d */
    public final w73 f35136d;

    /* JADX INFO: renamed from: e */
    public s56 f35137e;

    /* JADX INFO: renamed from: f */
    public q56 f35138f;

    /* JADX INFO: renamed from: g */
    public Long f35139g;

    /* JADX INFO: renamed from: h */
    public long f35140h;

    /* JADX INFO: renamed from: i */
    public long f35141i;

    /* JADX INFO: renamed from: j */
    public long f35142j;

    /* JADX INFO: renamed from: k */
    public r56 f35143k;

    /* JADX INFO: renamed from: l */
    public boolean f35144l;

    public u56(C0715t8 c0715t8, w73 w73Var, w73 w73Var2, int i) {
        w73Var = (i & 2) != 0 ? new ci5((byte) 20) : w73Var;
        w73Var2 = (i & 4) != 0 ? new C0589pv((byte) 1, vb5.m10982b()) : w73Var2;
        ci5 ci5Var = new ci5((byte) 21);
        c0715t8.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        this.f35133a = c0715t8;
        this.f35134b = w73Var;
        this.f35135c = w73Var2;
        this.f35136d = ci5Var;
        this.f35144l = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m10618a(long j) {
        Long l = this.f35139g;
        if (l != null) {
            long jM7754m = this.f35142j + nv4.m7754m(j - l.longValue(), 0L, 86400000L);
            if (jM7754m > 86400000) {
                jM7754m = 86400000;
            }
            this.f35142j = jM7754m;
            this.f35139g = Long.valueOf(j);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10619b() {
        if (this.f35138f == null || this.f35143k != null) {
            return;
        }
        long jLongValue = ((Number) this.f35135c.mo240b()).longValue();
        m10618a(jLongValue);
        long jLongValue2 = ((Number) this.f35134b.mo240b()).longValue();
        q56 q56Var = this.f35138f;
        if (q56Var == null || (jLongValue - this.f35140h < 86400000 && jLongValue2 - q56Var.f28387f < 86400000)) {
            m10625h(jLongValue);
        } else {
            n86 n86Var = o86.Companion;
            m10621d();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10620c() {
        q56 q56Var = this.f35138f;
        m10627j();
        if (q56Var == null || nl8.m7654p0(q56Var.f28391j)) {
            return;
        }
        String str = q56Var.f28382a;
        String str2 = q56Var.f28384c;
        C0715t8 c0715t8 = this.f35133a;
        c0715t8.getClass();
        str.getClass();
        str2.getClass();
        C0197f8 c0197f8 = c0715t8.f33521v;
        c0197f8.getClass();
        c0197f8.m3322c(new C0751u7(str, str2));
    }

    /* JADX INFO: renamed from: d */
    public final void m10621d() {
        m10623f(o86.f24996n);
        r56 r56Var = this.f35143k;
        if (r56Var != null) {
            q56 q56Var = r56Var.f30028a;
            o86 o86Var = r56Var.f30029b;
            long j = q56Var.f28389h;
            C0715t8 c0715t8 = this.f35133a;
            c0715t8.getClass();
            o86Var.getClass();
            c0715t8.f33521v.m3325f(q56Var, o86Var, j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: e */
    public final Object m10622e(o86 o86Var, pn1 pn1Var) {
        t56 t56Var;
        r56 r56Var;
        if (pn1Var instanceof t56) {
            t56Var = (t56) pn1Var;
            int i = t56Var.f33397o;
            if ((i & Integer.MIN_VALUE) != 0) {
                t56Var.f33397o = i - Integer.MIN_VALUE;
            } else {
                t56Var = new t56(this, pn1Var);
            }
        } else {
            t56Var = new t56(this, pn1Var);
        }
        t56 t56Var2 = t56Var;
        Object objM3321b = t56Var2.f33395m;
        int i2 = t56Var2.f33397o;
        C0715t8 c0715t8 = this.f35133a;
        if (i2 == 0) {
            yy4.m12769w(objM3321b);
            m10623f(o86Var);
            r56Var = this.f35143k;
            if (r56Var == null) {
                return Boolean.TRUE;
            }
            q56 q56Var = r56Var.f30028a;
            if (!z14.m12812k(q56Var.f28382a, c0715t8.m10105h())) {
                m10620c();
                return Boolean.TRUE;
            }
            o86 o86Var2 = r56Var.f30029b;
            long j = q56Var.f28389h;
            t56Var2.f33394l = r56Var;
            t56Var2.f33397o = 1;
            objM3321b = c0715t8.f33521v.m3321b(q56Var, o86Var2, j, t56Var2);
            ap1 ap1Var = ap1.f1423i;
            if (objM3321b == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r56Var = t56Var2.f33394l;
            yy4.m12769w(objM3321b);
        }
        Boolean bool = (Boolean) objM3321b;
        boolean zBooleanValue = bool.booleanValue();
        if (!z14.m12812k(r56Var.f30028a.f28382a, c0715t8.m10105h())) {
            m10620c();
            return Boolean.TRUE;
        }
        if (zBooleanValue && this.f35143k == r56Var) {
            m10627j();
        }
        return bool;
    }

    /* JADX INFO: renamed from: f */
    public final void m10623f(o86 o86Var) {
        o86Var.getClass();
        if (this.f35143k != null) {
            return;
        }
        q56 q56Var = this.f35138f;
        if (q56Var == null || nl8.m7654p0(q56Var.f28391j)) {
            m10627j();
            return;
        }
        if (!z14.m12812k(q56Var.f28382a, this.f35133a.m10105h())) {
            m10620c();
            return;
        }
        long jLongValue = ((Number) this.f35135c.mo240b()).longValue();
        long jLongValue2 = ((Number) this.f35134b.mo240b()).longValue();
        m10618a(jLongValue);
        q56 q56VarM10628k = m10628k(jLongValue2);
        if (jLongValue - this.f35140h >= 86400000 || jLongValue2 - q56Var.f28387f >= 86400000) {
            o86Var = o86.f24996n;
        }
        this.f35138f = q56VarM10628k;
        this.f35139g = null;
        this.f35143k = new r56(q56VarM10628k, o86Var);
    }

    /* JADX INFO: renamed from: g */
    public final void m10624g(boolean z) {
        long jLongValue = ((Number) this.f35135c.mo240b()).longValue();
        q56 q56Var = this.f35138f;
        if (this.f35143k == null) {
            if (q56Var == null) {
                if (z) {
                    m10629l(jLongValue);
                    return;
                }
                return;
            }
            if (!z14.m12812k(q56Var.f28382a, this.f35133a.m10105h())) {
                m10620c();
                return;
            }
            m10618a(jLongValue);
            long jLongValue2 = ((Number) this.f35134b.mo240b()).longValue();
            q56 q56Var2 = this.f35138f;
            if (q56Var2 != null && (jLongValue - this.f35140h >= 86400000 || jLongValue2 - q56Var2.f28387f >= 86400000)) {
                n86 n86Var = o86.Companion;
                m10621d();
                return;
            }
            boolean z2 = (this.f35139g != null) != z;
            Long lValueOf = Long.valueOf(jLongValue);
            if (!z) {
                lValueOf = null;
            }
            this.f35139g = lValueOf;
            if (!this.f35144l || z2 || jLongValue - this.f35141i >= 15000) {
                m10625h(jLongValue);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m10625h(long j) {
        this.f35141i = j;
        q56 q56Var = this.f35138f;
        String str = q56Var != null ? q56Var.f28391j : null;
        if (str == null || str.length() == 0) {
            return;
        }
        q56 q56VarM10628k = m10628k(((Number) this.f35134b.mo240b()).longValue());
        this.f35138f = q56VarM10628k;
        C0197f8 c0197f8 = this.f35133a.f33521v;
        c0197f8.getClass();
        boolean z = false;
        if (!AbstractC0454m7.m7110e(new m06(AbstractC0454m7.m7108c(q56VarM10628k, o86.f24996n, q56VarM10628k.f28389h)), ((Number) c0197f8.f8958h.mo240b()).longValue())) {
            c0197f8.f8956f.mo37c("ACTIVITY_CHECKPOINT_REJECTED_LOCAL");
        } else if (c0197f8.m3322c(new C0714t7(q56VarM10628k)) != null) {
            z = true;
        }
        this.f35144l = z;
    }

    /* JADX INFO: renamed from: i */
    public final mw4 m10626i(String str, String str2, ra6 ra6Var, C0563p5 c0563p5, String str3) {
        str.getClass();
        ra6Var.getClass();
        n86 n86Var = o86.Companion;
        m10621d();
        if (this.f35143k != null) {
            return null;
        }
        s56 s56Var = new s56(this.f35133a.m10105h(), str, str2, ra6Var, c0563p5, str3);
        this.f35137e = s56Var;
        if (str2 == null) {
            return new mw4(this, s56Var, (byte) 24);
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final void m10627j() {
        this.f35137e = null;
        this.f35138f = null;
        this.f35139g = null;
        this.f35142j = 0L;
        this.f35143k = null;
        this.f35144l = true;
    }

    /* JADX INFO: renamed from: k */
    public final q56 m10628k(long j) {
        q56 q56Var = this.f35138f;
        if (q56Var == null) {
            fr2.m3619r("Required value was null.");
            return null;
        }
        long j2 = q56Var.f28387f;
        long jM7754m = nv4.m7754m(j, j2, j2 + 86400000);
        long j3 = (jM7754m - q56Var.f28387f) + 5000;
        return q56.m8659a(q56Var, nv4.m7754m(this.f35142j, 0L, j3 > 86400000 ? 86400000L : j3), jM7754m, null, 3903);
    }

    /* JADX INFO: renamed from: l */
    public final void m10629l(long j) {
        s56 s56Var = this.f35137e;
        if (s56Var != null) {
            String str = s56Var.f31620c;
            String str2 = s56Var.f31618a;
            if (str2 != null) {
                C0715t8 c0715t8 = this.f35133a;
                if (str2.equals(c0715t8.m10105h())) {
                    if (nl8.m7654p0(s56Var.f31619b)) {
                        return;
                    }
                    if ((str == null || !nl8.m7654p0(str)) && !nl8.m7654p0(c0715t8.m10110m())) {
                        long jLongValue = ((Number) this.f35134b.mo240b()).longValue();
                        w73 w73Var = this.f35136d;
                        String str3 = (String) w73Var.mo240b();
                        String str4 = (String) w73Var.mo240b();
                        String strM10110m = c0715t8.m10110m();
                        String str5 = s56Var.f31619b;
                        ra6 ra6Var = s56Var.f31621d;
                        if (str == null) {
                            str = "";
                        }
                        this.f35138f = new q56(str2, str3, str4, strM10110m, str5, jLongValue, 0L, jLongValue, ra6Var, str, s56Var.f31622e, s56Var.f31623f);
                        this.f35142j = 0L;
                        this.f35140h = j;
                        this.f35139g = Long.valueOf(j);
                        m10625h(j);
                        return;
                    }
                    return;
                }
            }
            m10627j();
        }
    }
}
