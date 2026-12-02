package p000;

/* JADX INFO: renamed from: ve */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0795ve {

    /* JADX INFO: renamed from: a */
    public final db1 f36934a;

    /* JADX INFO: renamed from: b */
    public final C0016af f36935b;

    /* JADX INFO: renamed from: c */
    public final C0308i8 f36936c;

    /* JADX INFO: renamed from: d */
    public final C0056bf f36937d;

    /* JADX INFO: renamed from: e */
    public final C0092cf f36938e;

    /* JADX INFO: renamed from: f */
    public final mg8 f36939f;

    /* JADX INFO: renamed from: g */
    public final se7 f36940g;

    /* JADX INFO: renamed from: h */
    public final f11 f36941h;

    /* JADX INFO: renamed from: i */
    public final v71 f36942i;

    /* JADX INFO: renamed from: j */
    public String f36943j;

    /* JADX INFO: renamed from: k */
    public long f36944k;

    /* JADX INFO: renamed from: l */
    public long f36945l;

    /* JADX INFO: renamed from: m */
    public int f36946m;

    /* JADX INFO: renamed from: n */
    public xf8 f36947n;

    /* JADX INFO: renamed from: o */
    public xf8 f36948o;

    /* JADX INFO: renamed from: p */
    public xf8 f36949p;

    /* JADX INFO: renamed from: q */
    public xf8 f36950q;

    /* JADX INFO: renamed from: r */
    public xf8 f36951r;

    /* JADX INFO: renamed from: s */
    public xf8 f36952s;

    /* JADX INFO: renamed from: t */
    public y22 f36953t;

    public C0795ve(db1 db1Var, C0016af c0016af, C0308i8 c0308i8, C0056bf c0056bf, C0092cf c0092cf) {
        this.f36934a = db1Var;
        this.f36935b = c0016af;
        this.f36936c = c0308i8;
        this.f36937d = c0056bf;
        this.f36938e = c0092cf;
        mg8 mg8VarM51e = a25.m51e(new C0943ze());
        this.f36939f = mg8VarM51e;
        this.f36940g = ni0.m7572t(mg8VarM51e);
        f11 f11VarM3814c = fy5.m3814c(-2, 6, null);
        this.f36941h = f11VarM3814c;
        this.f36942i = vv6.m11111B(f11VarM3814c);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11003a(long j, String str) {
        return z14.m12812k(this.f36943j, str) && this.f36944k == j;
    }

    /* JADX INFO: renamed from: b */
    public final void m11004b(String str, boolean z) {
        xf8 xf8Var;
        str.getClass();
        mg8 mg8Var = this.f36939f;
        if (z || !z14.m12812k(this.f36943j, str) || (((xf8Var = this.f36947n) == null || !xf8Var.mo892g()) && ((C0943ze) mg8Var.getValue()).f43203a == null)) {
            long j = this.f36944k + 1;
            this.f36944k = j;
            this.f36945l++;
            this.f36943j = str;
            this.f36946m = 0;
            xf8 xf8Var2 = this.f36947n;
            if (xf8Var2 != null) {
                xf8Var2.mo895i(null);
            }
            xf8 xf8Var3 = this.f36948o;
            if (xf8Var3 != null) {
                xf8Var3.mo895i(null);
            }
            xf8 xf8Var4 = this.f36949p;
            if (xf8Var4 != null) {
                xf8Var4.mo895i(null);
            }
            xf8 xf8Var5 = this.f36950q;
            if (xf8Var5 != null) {
                xf8Var5.mo895i(null);
            }
            xf8 xf8Var6 = this.f36951r;
            if (xf8Var6 != null) {
                xf8Var6.mo895i(null);
            }
            xf8 xf8Var7 = this.f36952s;
            if (xf8Var7 != null) {
                xf8Var7.mo895i(null);
            }
            p34 p34Var = this.f36953t;
            if (p34Var != null) {
                ((b44) p34Var).mo895i(null);
            }
            this.f36953t = null;
            mg8Var.m7181m(null, new C0943ze());
            this.f36947n = e65.m2776G(this.f36934a, null, null, new C0609qe((byte) 0, j, null, this, str, z), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0057 -> B:24:0x005a). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: c */
    public final Object m11005c(String str, long j, pn1 pn1Var) {
        C0647re c0647re;
        y22 y22VarM11006d;
        ap1 ap1Var;
        if (pn1Var instanceof C0647re) {
            c0647re = (C0647re) pn1Var;
            int i = c0647re.f30345p;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0647re.f30345p = i - Integer.MIN_VALUE;
            } else {
                c0647re = new C0647re(this, pn1Var);
            }
        } else {
            c0647re = new C0647re(this, pn1Var);
        }
        Object objMo3488P = c0647re.f30343n;
        int i2 = c0647re.f30345p;
        if (i2 == 0) {
            yy4.m12769w(objMo3488P);
            if (!((C0943ze) this.f36939f.getValue()).f43209g) {
                return Boolean.valueOf(m11003a(j, str));
            }
            y22VarM11006d = m11006d();
            if (y22VarM11006d == null) {
                return Boolean.FALSE;
            }
            c0647re.f30341l = str;
            c0647re.f30342m = j;
            c0647re.f30345p = 1;
            objMo3488P = y22VarM11006d.mo3488P(c0647re);
            ap1Var = ap1.f1423i;
            if (objMo3488P == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j2 = c0647re.f30342m;
            String str2 = c0647re.f30341l;
            yy4.m12769w(objMo3488P);
            str = str2;
            j = j2;
        }
        qq7 qq7Var = (qq7) objMo3488P;
        qo1 qo1Var = c0647re.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (m11003a(j, str) || (qq7Var instanceof nq7)) {
            return Boolean.FALSE;
        }
        if (!((C0943ze) this.f36939f.getValue()).f43209g) {
            return Boolean.valueOf(m11003a(j, str));
        }
        y22VarM11006d = m11006d();
        if (y22VarM11006d == null) {
            return Boolean.FALSE;
        }
        c0647re.f30341l = str;
        c0647re.f30342m = j;
        c0647re.f30345p = 1;
        objMo3488P = y22VarM11006d.mo3488P(c0647re);
        ap1Var = ap1.f1423i;
        if (objMo3488P == ap1Var) {
            return ap1Var;
        }
        qq7 qq7Var2 = (qq7) objMo3488P;
        qo1 qo1Var2 = c0647re.f27540j;
        qo1Var2.getClass();
        b04.m782t(qo1Var2);
        if (m11003a(j, str)) {
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: renamed from: d */
    public final y22 m11006d() {
        Object value;
        y22 y22Var = this.f36953t;
        if (y22Var != null) {
            return y22Var;
        }
        String str = this.f36943j;
        if (str != null) {
            mg8 mg8Var = this.f36939f;
            if (!((C0943ze) mg8Var.getValue()).f43206d && ((C0943ze) mg8Var.getValue()).f43209g) {
                long j = this.f36944k;
                int i = this.f36946m + 1;
                do {
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, C0943ze.m12920a((C0943ze) value, null, null, null, true, false, false, false, null, false, false, false, 3695)));
                ck7 ck7Var = new ck7();
                z22 z22VarM2788l = e65.m2788l(this.f36934a, null, cp1.f4895j, new C0721te(this, str, i, j, ck7Var, null), 1);
                ck7Var.f4584i = z22VarM2788l;
                this.f36953t = z22VarM2788l;
                z22VarM2788l.start();
                Object obj = ck7Var.f4584i;
                if (obj != null) {
                    return (y22) obj;
                }
                z14.m12800N("request");
                throw null;
            }
        }
        return null;
    }
}
