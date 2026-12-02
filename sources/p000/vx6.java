package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vx6 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final se7 f37783b;

    /* JADX INFO: renamed from: c */
    public final bt5 f37784c;

    /* JADX INFO: renamed from: d */
    public final u11 f37785d;

    /* JADX INFO: renamed from: e */
    public final y73 f37786e;

    /* JADX INFO: renamed from: f */
    public final m83 f37787f;

    /* JADX INFO: renamed from: g */
    public final m83 f37788g;

    /* JADX INFO: renamed from: h */
    public final String f37789h;

    /* JADX INFO: renamed from: i */
    public final m83 f37790i;

    /* JADX INFO: renamed from: j */
    public final mg8 f37791j;

    /* JADX INFO: renamed from: k */
    public final se7 f37792k;

    /* JADX INFO: renamed from: l */
    public sx6 f37793l;

    /* JADX INFO: renamed from: m */
    public long f37794m;

    /* JADX INFO: renamed from: n */
    public xf8 f37795n;

    /* JADX INFO: renamed from: o */
    public xf8 f37796o;

    /* JADX INFO: renamed from: p */
    public boolean f37797p;

    /* JADX INFO: renamed from: q */
    public long f37798q;

    /* JADX INFO: renamed from: r */
    public xf8 f37799r;

    /* JADX INFO: renamed from: s */
    public final xf8 f37800s;

    public vx6(id0 id0Var, ig9 ig9Var, wo6 wo6Var, zt0 zt0Var, q12 q12Var) {
        se7 se7Var = id0Var.f14322p;
        bt5 bt5Var = new bt5(1, ig9Var, ig9.class, "getCachedCurrentUser", "getCachedCurrentUser(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 28);
        nn1 nn1Var = null;
        byte b = 3;
        u11 u11Var = new u11(wo6Var, nn1Var, b);
        sn0 sn0Var = new sn0(zt0Var, nn1Var, b);
        zh6 zh6Var = new zh6(2, zt0Var, zt0.class, "manifest", "manifest(Lcom/skiy/lane/data/model/BadgeAssetRef;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 14);
        zh6 zh6Var2 = new zh6(2, q12Var, q12.class, "resources", "resources(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 15);
        mu6 mu6Var = new mu6((byte) 15);
        this.f37783b = se7Var;
        this.f37784c = bt5Var;
        this.f37785d = u11Var;
        this.f37786e = mu6Var;
        this.f37787f = sn0Var;
        this.f37788g = zh6Var;
        this.f37789h = "happy-rage-face";
        this.f37790i = zh6Var2;
        mg8 mg8VarM51e = a25.m51e(new rx6());
        this.f37791j = mg8VarM51e;
        this.f37792k = ni0.m7572t(mg8VarM51e);
        this.f37800s = e65.m2776G(r00.m9066R(this), null, null, new tx6(this, null, (byte) 0), 3);
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        xf8 xf8Var = this.f37795n;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        xf8 xf8Var2 = this.f37796o;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        this.f37798q++;
        xf8 xf8Var3 = this.f37799r;
        if (xf8Var3 != null) {
            xf8Var3.mo895i(null);
        }
        this.f37799r = null;
        this.f37800s.mo895i(null);
    }

    /* JADX INFO: renamed from: t */
    public final boolean m11152t(sx6 sx6Var) {
        return z14.m12812k(this.f37793l, sx6Var) && z14.m12812k(this.f37783b.f32186i.getValue(), sx6Var.f33064a);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m11153u(sx6 sx6Var, long j) {
        return m11152t(sx6Var) && this.f37798q == j;
    }

    /* JADX INFO: renamed from: v */
    public final void m11154v() {
        this.f37794m++;
        xf8 xf8Var = this.f37795n;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f37795n = null;
        xf8 xf8Var2 = this.f37796o;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        this.f37796o = null;
        this.f37797p = false;
        this.f37798q++;
        xf8 xf8Var3 = this.f37799r;
        if (xf8Var3 != null) {
            xf8Var3.mo895i(null);
        }
        this.f37799r = null;
        this.f37793l = null;
        rx6 rx6Var = new rx6();
        mg8 mg8Var = this.f37791j;
        mg8Var.getClass();
        mg8Var.m7181m(null, rx6Var);
    }

    /* JADX INFO: renamed from: w */
    public final void m11155w() {
        Object value;
        sx6 sx6Var = this.f37793l;
        if (sx6Var == null || !m11152t(sx6Var)) {
            return;
        }
        mg8 mg8Var = this.f37791j;
        if (((rx6) mg8Var.getValue()).f31286b.f10193a || ((rx6) mg8Var.getValue()).f31286b.f10194b != null) {
            return;
        }
        long j = this.f37798q + 1;
        this.f37798q = j;
        do {
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, rx6.m9442a((rx6) value, null, new fx6(null, null, 14), null, 5)));
        this.f37799r = e65.m2776G(r00.m9066R(this), null, null, new C0082c5((Object) this, (Object) sx6Var, j, (nn1) null, (byte) 21), 3);
    }
}
