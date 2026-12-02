package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ai2 implements wh2 {

    /* JADX INFO: renamed from: a */
    public String f831a;

    /* JADX INFO: renamed from: b */
    public final t07 f832b;

    /* JADX INFO: renamed from: c */
    public long f833c;

    /* JADX INFO: renamed from: d */
    public boolean f834d;

    /* JADX INFO: renamed from: e */
    public p86 f835e;

    /* JADX INFO: renamed from: f */
    public String f836f;

    /* JADX INFO: renamed from: g */
    public boolean f837g;

    /* JADX INFO: renamed from: h */
    public xf8 f838h;

    /* JADX INFO: renamed from: i */
    public float f839i = 1.0f;

    /* JADX INFO: renamed from: j */
    public v86 f840j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ bi2 f841k;

    public ai2(bi2 bi2Var, String str) {
        this.f841k = bi2Var;
        this.f831a = str;
        this.f832b = (t07) bi2Var.f2677b.f32186i.getValue();
        this.f833c = ((Number) bi2Var.f2678c.f32186i.getValue()).longValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m309a() {
        bi2 bi2Var = this.f841k;
        if (((Boolean) bi2Var.f2679d.f32186i.getValue()).booleanValue() && m313e() && ((Boolean) bi2Var.f2681f.mo240b()).booleanValue()) {
            this.f831a = (String) bi2Var.f2680e.mo240b();
            this.f833c = ((Number) bi2Var.f2678c.f32186i.getValue()).longValue() + 1;
            w52 w52Var = bi2Var.f2682g;
            bi2Var.f2686k++;
            w52Var.mo37c(new xh2(bi2Var, (byte) 0));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m310b(boolean z) {
        bi2 bi2Var = this.f841k;
        if (!z || !((Boolean) bi2Var.f2679d.f32186i.getValue()).booleanValue()) {
            this.f831a = null;
        }
        if (this.f834d) {
            return;
        }
        this.f834d = true;
        this.f837g = false;
        this.f836f = null;
        xf8 xf8Var = this.f838h;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f840j = null;
        p86 p86Var = this.f835e;
        this.f835e = null;
        if (p86Var == null) {
            if (bi2Var.f2686k == 0) {
                m312d();
                return;
            }
            return;
        }
        bi2Var.f2686k++;
        xh2 xh2Var = new xh2(bi2Var, (byte) 0);
        wh5 wh5Var = (wh5) p86Var;
        f11 f11Var = wh5Var.f38764w;
        mg8 mg8Var = wh5Var.f38753l;
        Boolean bool = Boolean.FALSE;
        if (mg8Var.m7179k(bool, Boolean.TRUE)) {
            mg8 mg8Var2 = wh5Var.f38752k;
            mg8Var2.getClass();
            mg8Var2.m7181m(null, bool);
            mg8 mg8Var3 = wh5Var.f38756o;
            mg8Var3.getClass();
            mg8Var3.m7181m(null, bool);
            wh5Var.f38741J.mo895i(null);
            f11Var.mo3253d(new mh5(wh5Var, (byte) 2));
            f11Var.mo3252c(null);
        }
        e65.m2776G(wh5Var.f38743b, null, null, new th5(wh5Var, xh2Var, null, (byte) 1), 3);
    }

    /* JADX INFO: renamed from: c */
    public final p86 m311c() {
        p86 p86Var = this.f835e;
        if (p86Var != null) {
            return p86Var;
        }
        p86 p86Var2 = (p86) this.f841k.f2684i.mo240b();
        this.f835e = p86Var2;
        wh5 wh5Var = (wh5) p86Var2;
        wh5Var.m11525j(this.f839i);
        td2 td2Var = new td2((byte) 23);
        xh2 xh2Var = new xh2(this, (byte) 1);
        wh5Var.f38767z = td2Var;
        wh5Var.f38732A = xh2Var;
        return p86Var2;
    }

    /* JADX INFO: renamed from: d */
    public final void m312d() {
        v86 v86Var;
        bi2 bi2Var = this.f841k;
        if (bi2Var.f2685j == this) {
            if (!this.f834d) {
                if (!this.f837g || (v86Var = this.f840j) == null) {
                    return;
                }
                m314f(v86Var, 2000L);
                return;
            }
            boolean z = m318j() != null && ((Boolean) bi2Var.f2679d.f32186i.getValue()).booleanValue();
            bi2Var.f2685j = null;
            if (z) {
                bi2Var.f2683h.mo240b();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m313e() {
        t07 t07Var;
        bi2 bi2Var = this.f841k;
        return bi2Var.f2685j == this && (t07Var = this.f832b) != null && t07Var.equals(bi2Var.f2677b.f32186i.getValue()) && this.f833c == ((Number) bi2Var.f2678c.f32186i.getValue()).longValue();
    }

    /* JADX INFO: renamed from: f */
    public final void m314f(v86 v86Var, long j) {
        v86Var.getClass();
        String str = v86Var.f36753b;
        if (this.f834d || !m313e()) {
            return;
        }
        bi2 bi2Var = this.f841k;
        if (((Boolean) bi2Var.f2679d.f32186i.getValue()).booleanValue()) {
            m309a();
            if (bi2Var.f2686k != 0) {
                this.f840j = v86Var;
                this.f837g = true;
                return;
            }
            this.f840j = null;
            p86 p86VarM311c = m311c();
            if (z14.m12812k(this.f836f, str)) {
                if (!this.f837g) {
                    ((wh5) p86VarM311c).m11522g();
                }
            } else if (this.f836f == null || !this.f837g || j <= 0) {
                ((wh5) p86VarM311c).m11519d(m317i(v86Var), true, 0);
            } else {
                ((wh5) p86VarM311c).m11519d(m317i(v86Var), true, (int) nv4.m7754m(nv4.m7754m(j, 0L, 12000L), 0L, 12000L));
            }
            this.f836f = str;
            this.f837g = true;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m315g(List list) {
        if (!this.f834d && m313e() && ((Boolean) this.f841k.f2679d.f32186i.getValue()).booleanValue()) {
            List listM2229J0 = d48.m2229J0(new r79(d48.m2228I0(new fa2(new zu2(new q00(list, (byte) 1), true, new s11(this, (byte) 17)), new yf2((byte) 4), (byte) 0), 2), new w52(1, this, ai2.class, "source", "source(Lcom/skiy/lane/player/PlaybackMedia;)Lcom/skiy/lane/player/PlaybackMedia;", 0, (byte) 3)));
            if (!listM2229J0.isEmpty()) {
                ((wh5) m311c()).m11526k(listM2229J0);
                return;
            }
            p86 p86Var = this.f835e;
            if (p86Var != null) {
                ((wh5) p86Var).m11526k(wn2.f38991i);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m316h(long j) {
        p86 p86Var;
        if (this.f834d || !m313e()) {
            return;
        }
        v86 v86Var = this.f840j;
        if (v86Var != null) {
            u86 u86Var = v86Var.f36768q;
            if (u86Var == null) {
                u86Var = new u86((Long) null, 0L, 7);
            }
            if (j < 0) {
                j = 0;
            }
            this.f840j = v86.m10976a(v86Var, null, null, u86.m10659a(u86Var, j), 65535);
            return;
        }
        if (this.f836f == null || (p86Var = this.f835e) == null) {
            return;
        }
        if (j < 0) {
            j = 0;
        }
        wh5 wh5Var = (wh5) p86Var;
        wh5Var.m11524i(j);
        if (this.f837g && ((q86) wh5Var.f38750i.getValue()).f28512a == vo2.f37352l) {
            wh5Var.m11522g();
        }
    }

    /* JADX INFO: renamed from: i */
    public final v86 m317i(v86 v86Var) {
        u86 u86Var = v86Var.f36768q;
        if (u86Var == null) {
            u86Var = new u86((Long) null, 0L, 7);
        }
        return v86.m10976a(v86Var, null, this.f832b, u86Var, 14335);
    }

    /* JADX INFO: renamed from: j */
    public final String m318j() {
        String str = this.f831a;
        this.f831a = null;
        if (str != null && m313e()) {
            bi2 bi2Var = this.f841k;
            if (z14.m12812k(bi2Var.f2680e.mo240b(), str) && !((Boolean) bi2Var.f2681f.mo240b()).booleanValue()) {
                return str;
            }
        }
        return null;
    }
}
