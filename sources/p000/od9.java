package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class od9 implements oo1 {

    /* JADX INFO: renamed from: i */
    public final od9 f25243i;

    /* JADX INFO: renamed from: j */
    public final sw1 f25244j;

    public od9(od9 od9Var, sw1 sw1Var) {
        this.f25243i = od9Var;
        this.f25244j = sw1Var;
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: A */
    public final /* bridge */ qo1 mo87A(po1 po1Var) {
        return x11.m11769D(this, po1Var);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: J */
    public final /* bridge */ qo1 mo88J(qo1 qo1Var) {
        return x11.m11770E(this, qo1Var);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: O */
    public final /* bridge */ oo1 mo89O(po1 po1Var) {
        return x11.m11801y(this, po1Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m7989a(sw1 sw1Var) {
        if (this.f25244j == sw1Var) {
            fr2.m3619r("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        od9 od9Var = this.f25243i;
        if (od9Var != null) {
            od9Var.m7989a(sw1Var);
        }
    }

    @Override // p000.oo1
    public final po1 getKey() {
        return hf3.f12682M;
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: y */
    public final Object mo90y(m83 m83Var, Object obj) {
        return m83Var.mo5o(obj, this);
    }
}
