package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nj3 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final fh3 f23902b;

    /* JADX INFO: renamed from: c */
    public final ek3 f23903c;

    /* JADX INFO: renamed from: d */
    public final se7 f23904d;

    /* JADX INFO: renamed from: e */
    public mj3 f23905e;

    /* JADX INFO: renamed from: f */
    public boolean f23906f;

    /* JADX INFO: renamed from: g */
    public final ej3 f23907g;

    /* JADX INFO: renamed from: h */
    public final mg8 f23908h;

    /* JADX INFO: renamed from: i */
    public xf8 f23909i;

    /* JADX INFO: renamed from: j */
    public boolean f23910j;

    public nj3(fh3 fh3Var, C0715t8 c0715t8, xh7 xh7Var, id0 id0Var, C0133dh c0133dh) {
        this.f23902b = fh3Var;
        Class<xh7> cls = xh7.class;
        ek3 ek3Var = new ek3(r00.m9066R(this), id0Var.f14322p, new w52(1, xh7Var, cls, "getSettings", "getSettings(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 13), new C0308i8(2, xh7Var, cls, "updateSettings", "updateSettings(Lcom/skiy/lane/data/model/UpdateRecommendationSettingsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 26));
        this.f23903c = ek3Var;
        this.f23904d = (se7) ek3Var.f7871d;
        this.f23906f = true;
        db1 db1VarM9066R = r00.m9066R(this);
        int i = 0;
        int i2 = 2;
        Class<fh3> cls2 = fh3.class;
        C0308i8 c0308i8 = new C0308i8(i2, fh3Var, cls2, "load", "load(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 24);
        C0308i8 c0308i9 = new C0308i8(i2, fh3Var, cls2, "loadPage", "loadPage(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 25);
        int i3 = 0;
        vi3 vi3Var = new vi3(i3, fh3Var, cls2, "cachedSnapshot", "cachedSnapshot()Lcom/skiy/lane/data/repository/HomeFeedCacheSnapshot;", i, (byte) 1);
        vi3 vi3Var2 = new vi3(i3, fh3Var, cls2, "nowMs", "nowMs()J", i, (byte) 2);
        w52 w52Var = new w52(1, fh3Var, cls2, "loadPersonalWave", "loadPersonalWave(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 11);
        int i4 = 0;
        vi3 vi3Var3 = new vi3(i4, fh3Var, cls2, "epochNowMs", "epochNowMs()J", i, (byte) 3);
        vi3 vi3Var4 = new vi3(i4, fh3Var, cls2, "currentTimezone", "currentTimezone()Ljava/lang/String;", i, (byte) 4);
        byte b = 4;
        nn1 nn1Var = null;
        byte b2 = 23;
        ej3 ej3Var = new ej3(db1VarM9066R, c0308i8, new vi3(0, c0715t8, C0715t8.class, "currentOwnerKey", "currentOwnerKey()Ljava/lang/String;", i, (byte) 5), new C0234g8(c0715t8, (byte) 1), new C0234g8(c0715t8, (byte) 2), new C0234g8(c0715t8, (byte) 3), new C0234g8(c0715t8, b), c0308i9, new C0934z5(this, nn1Var, b), vi3Var2, vi3Var, new ee1(this, c0715t8, b2), new w52(1, fh3Var, cls2, "saveScrollPosition", "saveScrollPosition(Lcom/skiy/lane/data/repository/HomeFeedScrollPosition;)V", i, (byte) 12), w52Var, vi3Var3, vi3Var4, new ni3(this, (byte) 2));
        this.f23907g = ej3Var;
        this.f23908h = ej3Var.f7829t;
        e65.m2776G(r00.m9066R(this), null, null, new lj3(this, nn1Var, (byte) 0), 3);
        e65.m2776G(r00.m9066R(this), null, null, new eo1(c0133dh, this, nn1Var, b2), 3);
    }

    /* JADX INFO: renamed from: t */
    public final void m7587t(boolean z) {
        this.f23902b.m3510e();
        ej3 ej3Var = this.f23907g;
        ej3Var.m2957q((String) ej3Var.f7812c.mo240b());
        ej3.m2941d(ej3Var, true, false, z, 2);
        ej3Var.m2951j(true);
    }

    /* JADX INFO: renamed from: u */
    public final void m7588u() {
        ek3 ek3Var = this.f23903c;
        mg8 mg8Var = (mg8) ek3Var.f7868a;
        t07 t07Var = (t07) ((se7) ek3Var.f7869b).f32186i.getValue();
        ek3Var.m2977o(t07Var);
        nn1 nn1Var = null;
        if (t07Var == null) {
            dk3 dk3Var = new dk3(null, 21);
            mg8Var.getClass();
            mg8Var.m7181m(null, dk3Var);
        } else {
            xf8 xf8Var = (xf8) ek3Var.f7875h;
            if (xf8Var == null || !xf8Var.mo892g()) {
                mg8Var.m7181m(null, dk3.m2413a((dk3) mg8Var.getValue(), false, 5));
                ek3Var.f7875h = e65.m2776G((db1) ek3Var.f7870c, null, null, new eo1(ek3Var, t07Var, nn1Var, (byte) 24), 3);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m7589v(boolean z) {
        this.f23910j = z;
        xf8 xf8Var = this.f23909i;
        nn1 nn1Var = null;
        if (!z) {
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            this.f23909i = null;
            this.f23907g.m2956p(false);
            return;
        }
        byte b = 1;
        if (xf8Var == null || !xf8Var.mo892g()) {
            this.f23909i = e65.m2776G(r00.m9066R(this), null, null, new lj3(this, nn1Var, b), 3);
        }
    }
}
