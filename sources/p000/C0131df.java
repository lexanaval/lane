package p000;

import java.util.List;

/* JADX INFO: renamed from: df */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0131df extends gk9 {

    /* JADX INFO: renamed from: b */
    public final C0795ve f6027b;

    /* JADX INFO: renamed from: c */
    public final se7 f6028c;

    /* JADX INFO: renamed from: d */
    public final v71 f6029d;

    public C0131df(C0866xb c0866xb, c50 c50Var) {
        int i = 0;
        Class<C0866xb> cls = C0866xb.class;
        C0795ve c0795ve = new C0795ve(r00.m9066R(this), new C0016af(c0866xb, null), new C0308i8(2, c0866xb, cls, "isSaved", "isSaved(Lcom/skiy/lane/data/model/LaneAlbumResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 2), new C0056bf(3, c0866xb, cls, "setSaved", "setSaved(Lcom/skiy/lane/data/model/LaneAlbumResponse;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 0), new C0092cf(c50Var, null, (byte) 0));
        this.f6027b = c0795ve;
        this.f6028c = c0795ve.f36940g;
        this.f6029d = c0795ve.f36942i;
    }

    /* JADX INFO: renamed from: t */
    public final void m2380t(int i, boolean z) {
        Object value;
        C0795ve c0795ve = this.f6027b;
        mg8 mg8Var = c0795ve.f36939f;
        String str = c0795ve.f36943j;
        if (str != null) {
            C0943ze c0943ze = (C0943ze) mg8Var.getValue();
            za4 za4Var = c0943ze.f43203a;
            List list = c0943ze.f43205c;
            if (za4Var == null || c0943ze.f43206d || c0943ze.f43212j) {
                return;
            }
            if (list.isEmpty() || (i >= 0 && i < list.size())) {
                j39 j39Var = (j39) xb1.m12061l0(i, list);
                ox5 ox5VarM7849T = j39Var != null ? o99.m7849T(j39Var) : null;
                long j = c0795ve.f36944k;
                do {
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, C0943ze.m12920a((C0943ze) value, null, null, null, false, false, false, false, null, true, false, false, 3327)));
                c0795ve.f36951r = e65.m2776G(c0795ve.f36934a, null, null, new C0684se(c0795ve, str, j, z, ox5VarM7849T, (nn1) null), 3);
            }
        }
    }
}
