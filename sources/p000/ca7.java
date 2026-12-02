package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ca7 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final l57 f3982b;

    /* JADX INFO: renamed from: c */
    public final se7 f3983c;

    /* JADX INFO: renamed from: d */
    public xf8 f3984d;

    /* JADX INFO: renamed from: e */
    public final qw3 f3985e;

    /* JADX INFO: renamed from: f */
    public final mg8 f3986f;

    /* JADX INFO: renamed from: g */
    public final se7 f3987g;

    /* JADX INFO: renamed from: h */
    public final u67 f3988h;

    /* JADX INFO: renamed from: i */
    public final se7 f3989i;

    public ca7(ig9 ig9Var, t17 t17Var, id0 id0Var, zt0 zt0Var, l57 l57Var) {
        this.f3982b = l57Var;
        this.f3983c = l57Var.f19164j;
        int i = 0;
        Class<ig9> cls = ig9.class;
        nn1 nn1Var = null;
        qw3 qw3Var = new qw3(r00.m9066R(this), new tz6(1, ig9Var, cls, "getCachedCurrentUser", "getCachedCurrentUser(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 10), new C0887xw(ig9Var, nn1Var, (byte) 9), new zh6(2, ig9Var, cls, "getCachedUserProfile", "getCachedUserProfile(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 21), new C0868xd(ig9Var, nn1Var, (byte) 8), t17Var, new C0056bf(3, ig9Var, cls, "setUserFollowing", "setUserFollowing$Lane_shared(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 20));
        this.f3985e = qw3Var;
        this.f3986f = qw3Var.f29441b;
        this.f3987g = t17Var.f33241n;
        db1 db1VarM9066R = r00.m9066R(this);
        se7 se7Var = id0Var.f14322p;
        ba7 ba7Var = new ba7(zt0Var, nn1Var, (byte) 0);
        ba7 ba7Var2 = new ba7(zt0Var, nn1Var, (byte) 1);
        zh6 zh6Var = new zh6(2, zt0Var, zt0.class, "manifest", "manifest(Lcom/skiy/lane/data/model/BadgeAssetRef;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 20);
        byte b = 18;
        u67 u67Var = new u67(db1VarM9066R, se7Var, ba7Var, ba7Var2, zh6Var, new C0092cf(zt0Var, nn1Var, b));
        this.f3988h = u67Var;
        this.f3989i = u67Var.f35199h;
        e65.m2776G(r00.m9066R(this), null, null, new h86((Object) ig9Var, (Object) this, nn1Var, (byte) 22), 3);
        e65.m2776G(r00.m9066R(this), null, null, new w05(this, nn1Var, b), 3);
        e65.m2776G(r00.m9066R(this), null, null, new h86((Object) t17Var, (Object) this, nn1Var, (byte) 23), 3);
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        qw3 qw3Var = this.f3985e;
        qw3Var.f29445f++;
        qw3Var.m8974c();
        xf8 xf8Var = qw3Var.f29447h;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        xf8 xf8Var2 = qw3Var.f29449j;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        ((xf8) qw3Var.f29464y).mo895i(null);
        qw3Var.m8991t();
        u67 u67Var = this.f3988h;
        u67Var.m10631b();
        u67Var.f35217z.mo895i(null);
    }

    /* JADX INFO: renamed from: t */
    public final void m1650t(boolean z) {
        String str;
        xf8 xf8Var;
        qw3 qw3Var = this.f3985e;
        if (qw3Var.f29444e != z) {
            qw3Var.f29444e = z;
            if (!z) {
                qw3Var.m8974c();
                qw3Var.m8991t();
            } else if ((((r97) qw3Var.f29462w) != null || ((xf8Var = qw3Var.f29447h) != null && xf8Var.mo892g())) && (str = (String) qw3Var.f29461v) != null) {
                qw3Var.m8994w(str);
            }
        }
        u67 u67Var = this.f3988h;
        if (u67Var.f35203l != z) {
            u67Var.f35203l = z;
            if (z) {
                if (u67Var.f35204m) {
                    u67Var.m10641l();
                }
                u67Var.m10636g();
            }
            if (z) {
                return;
            }
            u67Var.m10630a();
            u67Var.m10633d();
            u67Var.m10632c();
        }
    }
}
