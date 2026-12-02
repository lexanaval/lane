package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class un0 extends gk9 {

    /* JADX INFO: renamed from: b */
    public sq0 f35911b;

    /* JADX INFO: renamed from: c */
    public C0059bi f35912c;

    /* JADX INFO: renamed from: d */
    public final qn0 f35913d;

    /* JADX INFO: renamed from: e */
    public final se7 f35914e;

    public un0(zt0 zt0Var, id0 id0Var, q12 q12Var) {
        nn1 nn1Var = null;
        int i = 0;
        int i2 = 2;
        Class<zt0> cls = zt0.class;
        qn0 qn0Var = new qn0(r00.m9066R(this), id0Var.f14322p, new sn0(zt0Var, nn1Var, (byte) 0), new C0308i8(i2, zt0Var, cls, "catalogCollection", "catalogCollection(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 12), new tn0(zt0Var, null), new C0308i8(i2, zt0Var, cls, "drop", "drop(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 13), new C0308i8(i2, zt0Var, cls, "manifest", "manifest(Lcom/skiy/lane/data/model/BadgeAssetRef;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 14), new C0308i8(i2, zt0Var, cls, "cachedCatalogPresentation", "cachedCatalogPresentation(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 15), new C0594q(zt0Var, q12Var, nn1Var, (byte) 18), new sn0(zt0Var, nn1Var, (byte) 1), new e60(0, this, un0.class, "releaseModelPreparation", "releaseModelPreparation()V", i, (byte) 8));
        this.f35913d = qn0Var;
        this.f35914e = qn0Var.f29046m;
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        qn0 qn0Var = this.f35913d;
        qn0Var.f29049p = false;
        xf8 xf8Var = qn0Var.f29025F;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        qn0Var.m8784a();
        qn0Var.m8785b();
        qn0Var.f29033N.mo895i(null);
    }

    /* JADX INFO: renamed from: t */
    public final void m10770t(boolean z) {
        Object value;
        qn0 qn0Var = this.f35913d;
        if (qn0Var.f29049p != z) {
            qn0Var.f29049p = z;
            t07 t07Var = (t07) qn0Var.f29035b.f32186i.getValue();
            if (!z14.m12812k(qn0Var.f29047n, t07Var)) {
                qn0Var.m8799p(t07Var);
                return;
            }
            if (qn0Var.f29024E) {
                if (z) {
                    qn0Var.f29024E = false;
                }
            } else {
                if (z) {
                    qn0Var.m8797n();
                    return;
                }
                qn0Var.m8785b();
                mg8 mg8Var = qn0Var.f29045l;
                do {
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, rn0.m9332a((rn0) value, 0L, null, null, null, null, null, null, false, false, false, false, null, null, null, null, 32255)));
            }
        }
    }
}
