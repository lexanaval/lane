package p000;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x77 {

    /* JADX INFO: renamed from: a */
    public final db1 f39898a;

    /* JADX INFO: renamed from: b */
    public final C0887xw f39899b;

    /* JADX INFO: renamed from: c */
    public final zh6 f39900c;

    /* JADX INFO: renamed from: d */
    public final C0868xd f39901d;

    /* JADX INFO: renamed from: e */
    public final zh6 f39902e;

    /* JADX INFO: renamed from: f */
    public final k77 f39903f;

    /* JADX INFO: renamed from: g */
    public final k77 f39904g;

    /* JADX INFO: renamed from: h */
    public final w73 f39905h;

    /* JADX INFO: renamed from: i */
    public final y73 f39906i;

    /* JADX INFO: renamed from: j */
    public final mg8 f39907j;

    /* JADX INFO: renamed from: k */
    public v77 f39908k;

    /* JADX INFO: renamed from: l */
    public long f39909l;

    /* JADX INFO: renamed from: m */
    public long f39910m;

    /* JADX INFO: renamed from: n */
    public long f39911n;

    /* JADX INFO: renamed from: o */
    public long f39912o;

    /* JADX INFO: renamed from: p */
    public xf8 f39913p;

    /* JADX INFO: renamed from: q */
    public xf8 f39914q;

    /* JADX INFO: renamed from: r */
    public xf8 f39915r;

    /* JADX INFO: renamed from: s */
    public xf8 f39916s;

    /* JADX INFO: renamed from: t */
    public xf8 f39917t;

    /* JADX INFO: renamed from: u */
    public boolean f39918u;

    /* JADX INFO: renamed from: v */
    public boolean f39919v;

    public x77(db1 db1Var, C0887xw c0887xw, zh6 zh6Var, C0868xd c0868xd, zh6 zh6Var2, k77 k77Var, k77 k77Var2) {
        ct6 ct6Var = new ct6((byte) 22);
        yl3 yl3Var = new yl3(1, null, (byte) 1);
        this.f39898a = db1Var;
        this.f39899b = c0887xw;
        this.f39900c = zh6Var;
        this.f39901d = c0868xd;
        this.f39902e = zh6Var2;
        this.f39903f = k77Var;
        this.f39904g = k77Var2;
        this.f39905h = ct6Var;
        this.f39906i = yl3Var;
        this.f39907j = a25.m51e(new y77(null, null, null, null, null, null, ((Number) k77Var2.mo240b()).longValue(), false, 1835007));
        this.f39908k = m11917e();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11913a() {
        if (this.f39919v) {
            return false;
        }
        m11924l();
        if (this.f39908k.f36731a == null) {
            return false;
        }
        mg8 mg8Var = this.f39907j;
        return (((y77) mg8Var.getValue()).f41459a == null || ((y77) mg8Var.getValue()).f41467i || ((y77) mg8Var.getValue()).f41468j || ((y77) mg8Var.getValue()).f41475q) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final void m11914b() {
        this.f39910m++;
        xf8 xf8Var = this.f39914q;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f39914q = null;
    }

    /* JADX INFO: renamed from: c */
    public final void m11915c() {
        this.f39909l++;
        m11914b();
        this.f39911n++;
        this.f39912o++;
        for (p34 p34Var : zl5.m13005E(this.f39913p, this.f39915r, this.f39916s, this.f39917t)) {
            if (p34Var != null) {
                p34Var.mo895i(null);
            }
        }
        this.f39913p = null;
        this.f39915r = null;
        this.f39916s = null;
        this.f39917t = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m11916d() {
        mg8 mg8Var = this.f39907j;
        mg8Var.m7181m(null, y77.m12491a((y77) mg8Var.getValue(), null, null, null, null, null, null, null, false, false, false, false, null, null, null, null, false, false, null, 1048575));
    }

    /* JADX INFO: renamed from: e */
    public final v77 m11917e() {
        return new v77(((Number) this.f39904g.mo240b()).longValue(), this.f39903f.f17399j.m5004m());
    }

    /* JADX INFO: renamed from: f */
    public final y77 m11918f(C0561p3 c0561p3) {
        String str = c0561p3.f26706a;
        String strM7661w0 = nl8.m7661w0(c0561p3.f26707b, "@");
        String str2 = c0561p3.f26722q;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = c0561p3.f26709d;
        String str4 = c0561p3.f26716k;
        if (str4 == null) {
            str4 = "";
        }
        return new y77(c0561p3, str, strM7661w0, str2, str3, str4, ((Number) this.f39904g.mo240b()).longValue(), c0561p3.f26715j > ((Number) this.f39905h.mo240b()).longValue(), 1310656);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m11919g(long j) {
        return !this.f39919v && this.f39909l == j && z14.m12812k(this.f39908k, m11917e());
    }

    /* JADX INFO: renamed from: h */
    public final void m11920h() {
        m11914b();
        long j = this.f39909l;
        long j2 = this.f39910m;
        mg8 mg8Var = this.f39907j;
        String str = ((y77) mg8Var.getValue()).f41461c;
        mg8Var.m7181m(null, y77.m12491a((y77) mg8Var.getValue(), null, null, null, null, null, null, null, false, false, false, false, null, null, a87.f363j, null, false, false, null, 2080767));
        xf8 xf8VarM2776G = e65.m2776G(this.f39898a, null, cp1.f4895j, new C0111cw(this, j, j2, str, (nn1) null), 1);
        this.f39914q = xf8VarM2776G;
        xf8VarM2776G.start();
    }

    /* JADX INFO: renamed from: i */
    public final void m11921i(b45 b45Var, boolean z) {
        mg8 mg8Var = this.f39907j;
        y77 y77Var = (y77) mg8Var.getValue();
        mg8Var.m7181m(null, y77.m12491a(y77Var, null, null, null, null, null, null, null, false, false, false, false, null, null, null, null, false, false, new ua3(z ? ab3.f458l : ab3.f457k, b45Var, null, y77Var.f41460b, y77Var.f41463e, y77Var.f41464f, 4), 1015807));
    }

    /* JADX INFO: renamed from: j */
    public final void m11922j() {
        if (m11913a()) {
            mg8 mg8Var = this.f39907j;
            mg8Var.m7181m(null, y77.m12491a((y77) mg8Var.getValue(), null, null, null, null, null, null, null, false, false, false, false, null, null, null, jd4.m5641b(mc4.f21384M0, new Object[0]), false, false, null, 2064383));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m11923k() {
        if (this.f39919v) {
            return;
        }
        m11924l();
        this.f39918u = true;
        if (this.f39908k.f36731a != null) {
            mg8 mg8Var = this.f39907j;
            if (((y77) mg8Var.getValue()).f41467i || ((y77) mg8Var.getValue()).f41459a != null) {
                return;
            }
            long j = this.f39909l;
            mg8Var.m7181m(null, y77.m12491a((y77) mg8Var.getValue(), null, null, null, null, null, null, null, true, false, false, false, null, null, null, null, false, false, null, 2064127));
            xf8 xf8VarM2776G = e65.m2776G(this.f39898a, null, cp1.f4895j, new C0121d5(this, j, null, (byte) 7), 1);
            this.f39913p = xf8VarM2776G;
            xf8VarM2776G.start();
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m11924l() {
        v77 v77VarM11917e = m11917e();
        if (z14.m12812k(this.f39908k, v77VarM11917e)) {
            return false;
        }
        m11915c();
        this.f39908k = v77VarM11917e;
        y77 y77Var = new y77(null, null, null, null, null, null, v77VarM11917e.f36732b, false, 1835007);
        mg8 mg8Var = this.f39907j;
        mg8Var.getClass();
        mg8Var.m7181m(null, y77Var);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
    /* JADX INFO: renamed from: m */
    public final void m11925m(b45 b45Var, boolean z) {
        String lowerCase;
        b45 b45Var2;
        long j;
        y77 y77VarM12491a;
        b45 b45Var3;
        if (m11913a()) {
            boolean zM11384u = C0823w5.m11384u(b45Var);
            byte[] bArr = b45Var.f2059a;
            if (zM11384u) {
                lowerCase = "image/gif";
            } else {
                lowerCase = nl8.m7639L0(nl8.m7634G0(b45Var.f2060b, ';')).toString().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            }
            if (bArr.length == 0 || bArr.length > 5242880 || !r00.m9108q0(new String[]{"image/jpeg", "image/png", "image/gif"}).contains(lowerCase)) {
                m11922j();
                return;
            }
            b45 b45Var4 = new b45(Arrays.copyOf(bArr, bArr.length), lowerCase);
            mg8 mg8Var = this.f39907j;
            C0561p3 c0561p3 = ((y77) mg8Var.getValue()).f41459a;
            boolean z2 = c0561p3 != null && c0561p3.f26715j > ((Number) this.f39905h.mo240b()).longValue();
            if ((z || zM11384u) && !z2) {
                if (z) {
                    mg8Var.m7181m(null, y77.m12491a((y77) mg8Var.getValue(), null, null, null, null, null, null, null, false, false, false, false, null, null, null, null, false, false, null, 1572863));
                }
                m11921i(b45Var4, z);
                return;
            }
            y77 y77Var = (y77) mg8Var.getValue();
            if (z) {
                b45Var2 = y77Var.f41466h;
                if (y77Var.f41470l || y77Var.f41472n != null) {
                    b45Var2 = null;
                }
            } else {
                b45Var2 = y77Var.f41465g;
                if (y77Var.f41469k || y77Var.f41471m != null) {
                    b45Var2 = null;
                }
            }
            long j2 = this.f39909l;
            if (z) {
                xf8 xf8Var = this.f39916s;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                j = this.f39912o + 1;
                this.f39912o = j;
            } else {
                xf8 xf8Var2 = this.f39915r;
                if (xf8Var2 != null) {
                    xf8Var2.mo895i(null);
                }
                j = this.f39911n + 1;
                this.f39911n = j;
            }
            long j3 = j;
            if (z) {
                b45Var3 = b45Var4;
                y77VarM12491a = y77.m12491a((y77) mg8Var.getValue(), null, null, null, null, null, null, b45Var3, false, false, false, true, null, null, null, null, false, z2, null, 481151);
            } else {
                y77VarM12491a = y77.m12491a((y77) mg8Var.getValue(), null, null, null, null, null, b45Var4, null, false, false, true, false, null, null, null, null, false, false, null, 1010623);
                b45Var3 = b45Var4;
            }
            mg8Var.m7181m(null, y77VarM12491a);
            xf8 xf8VarM2776G = e65.m2776G(this.f39898a, null, cp1.f4895j, new w77(this, b45Var3, j2, j3, z, zM11384u, b45Var2, null), 1);
            if (z) {
                this.f39916s = xf8VarM2776G;
            } else {
                this.f39915r = xf8VarM2776G;
            }
            xf8VarM2776G.start();
        }
    }
}
