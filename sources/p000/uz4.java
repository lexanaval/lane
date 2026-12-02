package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uz4 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final ig9 f36310b;

    /* JADX INFO: renamed from: c */
    public final id0 f36311c;

    /* JADX INFO: renamed from: d */
    public final l86 f36312d;

    /* JADX INFO: renamed from: e */
    public final fh3 f36313e;

    /* JADX INFO: renamed from: f */
    public final rn5 f36314f;

    /* JADX INFO: renamed from: g */
    public final dw6 f36315g;

    /* JADX INFO: renamed from: h */
    public final se7 f36316h;

    /* JADX INFO: renamed from: i */
    public final se7 f36317i;

    /* JADX INFO: renamed from: j */
    public final se7 f36318j;

    /* JADX INFO: renamed from: k */
    public final vk1 f36319k;

    /* JADX INFO: renamed from: l */
    public final b0a f36320l;

    /* JADX INFO: renamed from: m */
    public xf8 f36321m;

    /* JADX INFO: renamed from: n */
    public long f36322n;

    /* JADX INFO: renamed from: o */
    public final mg8 f36323o;

    public uz4(ig9 ig9Var, id0 id0Var, l86 l86Var, t17 t17Var, fh3 fh3Var, rn5 rn5Var, r69 r69Var, kg8 kg8Var, dw6 dw6Var, l57 l57Var) {
        this.f36310b = ig9Var;
        this.f36311c = id0Var;
        this.f36312d = l86Var;
        this.f36313e = fh3Var;
        this.f36314f = rn5Var;
        this.f36315g = dw6Var;
        this.f36316h = t17Var.f33235h;
        se7 se7Var = l86Var.f19399y;
        this.f36317i = se7Var;
        this.f36318j = ni0.m7553i0(iz1.m5373w(new z90(se7Var, (byte) 11)), r00.m9066R(this), new gg8(5000L), new yj3());
        d54 d54Var = new d54(2, ig9Var, ig9.class, "getTrackForPlayback", "getTrackForPlayback$Lane_shared(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 19);
        vk1 vk1Var = new vk1();
        vk1Var.f37208i = new b0a(d54Var);
        this.f36319k = vk1Var;
        this.f36320l = new b0a(new d54(2, ig9Var, ig9.class, "getTrackForPlayback", "getTrackForPlayback$Lane_shared(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 20));
        this.f36323o = a25.m51e(new cz4(q97.f28543a, false, null, 0L, null));
        e65.m2776G(r00.m9066R(this), null, null, new tw3(new ep3(id0Var.f14322p, ig9Var.f14559i, l57Var.f19164j, new gz4(l57Var, null, (byte) 0), r00.m9066R(this)), this, null, (byte) 15), 3);
        e65.m2776G(r00.m9066R(this), null, null, new x42(this, kg8Var, r69Var, (nn1) null, (byte) 16), 3);
        e65.m2776G(r00.m9066R(this), null, null, new iz4(t17Var, rn5Var, null, (byte) 0), 3);
        e65.m2776G(r00.m9066R(this), null, null, new iz4(t17Var, rn5Var, null, (byte) 1), 3);
        e65.m2776G(r00.m9066R(this), null, null, new tw3(this, rn5Var, null, (byte) 17), 3);
        e65.m2776G(r00.m9066R(this), null, null, new jz4(this, null, (byte) 0), 3);
        e65.m2776G(r00.m9066R(this), null, null, new jz4(this, null, (byte) 1), 3);
        e65.m2776G(r00.m9066R(this), null, null, new jz4(this, null, (byte) 2), 3);
    }

    /* JADX INFO: renamed from: v */
    public static final boolean m10837v(long j, long j2, uz4 uz4Var, String str) {
        long j3 = uz4Var.f36322n;
        id0 id0Var = uz4Var.f36311c;
        return j == j3 && j2 == id0Var.m5005n() && str.equals(id0Var.m5004m());
    }

    /* JADX INFO: renamed from: w */
    public static final void m10838w(uz4 uz4Var, long j, long j2, String str, y73 y73Var, qh3 qh3Var, boolean z) {
        f76 f76Var;
        r26 r26Var;
        xf8 xf8Var;
        if (m10837v(j, j2, uz4Var, str)) {
            l86 l86Var = uz4Var.f36312d;
            String str2 = qh3Var.f28814g.f43446b;
            String str3 = qh3Var.f28810c;
            ob6 ob6Var = new ob6(str2, str3);
            ti7 ti7Var = qh3Var.f28815h;
            ez4 ez4Var = new ez4(z, uz4Var, y73Var, j, j2, str);
            C0715t8 c0715t8 = l86Var.f19359e;
            ti7Var.getClass();
            l86Var.m6656r0(l86Var.m6665w() + 1);
            l86Var.m6637i();
            se7 se7Var = l86Var.f19399y;
            sa6 sa6Var = (sa6) se7Var.f32186i.getValue();
            if (z14.m12812k(l86Var.f19346X, new ox5(ob6Var, ti7Var)) && (xf8Var = l86Var.f19344W) != null && xf8Var.mo892g()) {
                return;
            }
            if (z14.m12812k(sa6Var.f32019m, str2) && sa6Var.m9709c() != null) {
                kb6 kb6Var = l86Var.f19370j0;
                if (z14.m12812k(kb6Var != null ? kb6Var.f17567b : null, ob6Var)) {
                    f76 f76Var2 = l86Var.f19393v;
                    if (z14.m12812k(f76Var2 != null ? f76Var2.f8935a : null, c0715t8.m10105h()) && (((f76Var = l86Var.f19393v) != null && (r26Var = f76Var.f8936b) != null && y95.m12510G(r26Var, ((Number) l86Var.f19367i.mo240b()).longValue())) || c0715t8.m10105h() == null)) {
                        l86Var.m6635h();
                        l86Var.m6667x0();
                        return;
                    }
                }
            }
            if (nl8.m7654p0(str2) || nl8.m7654p0(str3)) {
                ez4Var.mo37c(new rk5("Invalid personal wave source"));
                return;
            }
            l86Var.m6635h();
            l86Var.m6643l(true);
            f76 f76Var3 = l86Var.f19393v;
            if (f76Var3 != null) {
                r26 r26Var2 = f76Var3.f8936b;
                if (z14.m12812k(r26Var2.f29805a, str2) && z14.m12812k(r26Var2.f29806b, str3) && r26Var2.f29807c == ti7Var) {
                    l86Var.f19393v = null;
                }
            }
            xf8 xf8Var2 = l86Var.f19340U;
            if (xf8Var2 != null) {
                xf8Var2.mo895i(null);
            }
            l86Var.f19340U = null;
            long j3 = l86Var.f19352a0;
            String str4 = (String) l86Var.f19355c.getValue();
            String strM10105h = c0715t8.m10105h();
            String strM6649o = l86Var.m6649o();
            mg8 mg8Var = l86Var.f19397x;
            sa6 sa6VarM9707a = sa6.m9707a((sa6) se7Var.f32186i.getValue(), null, 0, null, false, false, 0L, 0L, null, null, false, null, str2, null, null, null, null, null, null, null, null, false, 2095103);
            mg8Var.getClass();
            mg8Var.m7181m(null, sa6VarM9707a);
            xf8 xf8VarM2776G = e65.m2776G(l86Var.f19357d, null, cp1.f4895j, new v76(strM10105h, l86Var, strM6649o, ob6Var, ti7Var, ez4Var, j3, str4, null), 1);
            l86Var.f19344W = xf8VarM2776G;
            l86Var.f19346X = new ox5(ob6Var, ti7Var);
            xf8VarM2776G.start();
        }
    }

    /* JADX INFO: renamed from: x */
    public static final boolean m10839x(long j, long j2, uz4 uz4Var, String str) {
        long j3 = uz4Var.f36322n;
        id0 id0Var = uz4Var.f36311c;
        return j == j3 && str.equals(id0Var.m5004m()) && j2 == id0Var.m5005n();
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m10840z(long j, uz4 uz4Var, String str, long j2, long j3) {
        long j4 = uz4Var.f36322n;
        id0 id0Var = uz4Var.f36311c;
        return j == j4 && str.equals(id0Var.m5004m()) && j2 == id0Var.m5005n() && j3 == uz4Var.f36312d.m6665w();
    }

    /* JADX INFO: renamed from: A */
    public final void m10841A(j39 j39Var) {
        String str = j39Var.f15652b;
        String str2 = j39Var.f15651a;
        if (this.f36311c.m5004m() == null || nl8.m7654p0(str2) || nl8.m7654p0(str)) {
            return;
        }
        m10843t();
        if (m10842B(str2, str)) {
            return;
        }
        l86.m6592G(this.f36312d, j39Var, new C0563p5(EnumC0309i9.f14085q), null, 10);
    }

    /* JADX INFO: renamed from: B */
    public final boolean m10842B(String str, String str2) {
        sa6 sa6Var = (sa6) this.f36317i.f32186i.getValue();
        j39 j39VarM9709c = sa6Var.m9709c();
        if (j39VarM9709c == null || !z14.m12812k(j39VarM9709c.f15651a, str)) {
            return false;
        }
        if (str2 != null && !ul8.m10755S(nl8.m7639L0(j39VarM9709c.f15652b).toString(), nl8.m7639L0(str2).toString(), true)) {
            return false;
        }
        if (!sa6Var.f32011e) {
            this.f36312d.m6642k0();
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public final void m10843t() {
        this.f36322n++;
        xf8 xf8Var = this.f36321m;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f36321m = null;
    }

    /* JADX INFO: renamed from: u */
    public final kg8 m10844u() {
        return this.f36323o;
    }

    /* JADX INFO: renamed from: y */
    public final void m10845y(w73 w73Var) {
        m10843t();
        w73Var.mo240b();
    }
}
