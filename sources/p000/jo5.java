package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jo5 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final id0 f16514b;

    /* JADX INFO: renamed from: c */
    public final wo6 f16515c;

    /* JADX INFO: renamed from: d */
    public final f11 f16516d;

    /* JADX INFO: renamed from: e */
    public final v71 f16517e;

    /* JADX INFO: renamed from: f */
    public final eo5 f16518f;

    /* JADX INFO: renamed from: g */
    public final se7 f16519g;

    public jo5(rn5 rn5Var, id0 id0Var, ig9 ig9Var, wo6 wo6Var) {
        this.f16514b = id0Var;
        this.f16515c = wo6Var;
        nn1 nn1Var = null;
        f11 f11VarM3814c = fy5.m3814c(-2, 6, null);
        this.f16516d = f11VarM3814c;
        this.f16517e = vv6.m11111B(f11VarM3814c);
        byte b = 0;
        int i = 0;
        Class<rn5> cls = rn5.class;
        eo5 eo5Var = new eo5(r00.m9066R(this), new io5(rn5Var, nn1Var, b), new d54(2, rn5Var, cls, "markRead", "markRead(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 21), new v84(1, rn5Var, cls, "markAllRead", "markAllRead(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 25), new C0056bf(3, rn5Var, cls, "respondToInvitation", "respondToInvitation(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 11), new d54(2, ig9Var, ig9.class, "getTracksForNotifications", "getTracksForNotifications$Lane_shared(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 22), new C0572pe(this, null), new go5(this, b), new go5(this, (byte) 1), new tw3(this, nn1Var, (byte) 24));
        this.f16518f = eo5Var;
        this.f16519g = eo5Var.f8095l;
        e65.m2776G(r00.m9066R(this), null, null, new w05(this, nn1Var, (byte) 4), 3);
        e65.m2776G(r00.m9066R(this), null, null, new tw3(rn5Var, this, nn1Var, (byte) 23), 3);
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        eo5 eo5Var = this.f16518f;
        if (!eo5Var.f8098o) {
            eo5Var.f8098o = true;
            eo5Var.f8097n = false;
            eo5Var.m3048f(null);
        }
        this.f16516d.mo3252c(null);
    }

    /* JADX INFO: renamed from: t */
    public final void m5775t(String str) {
        Object value;
        fo5 fo5VarM3597a;
        nk6 nk6Var;
        str.getClass();
        eo5 eo5Var = this.f16518f;
        eo5Var.getClass();
        mg8 mg8Var = eo5Var.f8094k;
        do {
            value = mg8Var.getValue();
            fo5VarM3597a = (fo5) value;
            ok6 ok6Var = fo5VarM3597a.f9718j;
            if (z14.m12812k((ok6Var == null || (nk6Var = ok6Var.f25714a) == null) ? null : nk6Var.f23997a, str) && !fo5VarM3597a.f9718j.f25716c) {
                fo5VarM3597a = fo5.m3597a(fo5VarM3597a, null, null, false, false, false, null, null, false, null, null, 511);
            }
        } while (!mg8Var.m7179k(value, fo5VarM3597a));
    }

    /* JADX INFO: renamed from: u */
    public final Object m5776u(String str, String str2, long j, zo8 zo8Var) {
        if (str2 != null) {
            id0 id0Var = this.f16514b;
            if (str2.equals(id0Var.m5004m()) && j == id0Var.m5005n()) {
                return this.f16515c.m11657n(str, str2, j, zo8Var);
            }
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: v */
    public final void m5777v(boolean z) {
        Object value;
        fo5 fo5Var;
        eo5 eo5Var = this.f16518f;
        if (eo5Var.f8098o || eo5Var.f8097n == z) {
            return;
        }
        eo5Var.f8097n = z;
        if (z) {
            eo5Var.m3056n();
            return;
        }
        eo5Var.m3046d();
        mg8 mg8Var = eo5Var.f8094k;
        do {
            value = mg8Var.getValue();
            fo5Var = (fo5) value;
        } while (!mg8Var.m7179k(value, fo5.m3597a(fo5Var, null, null, fo5Var.f9710b.isEmpty() && fo5Var.f9714f == null, false, false, null, null, false, null, null, 1011)));
    }
}
