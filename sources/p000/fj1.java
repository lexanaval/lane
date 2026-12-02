package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fj1 implements tu5, oo1 {

    /* JADX INFO: renamed from: j */
    public static final C0958zt f9499j = new C0958zt(7);

    /* JADX INFO: renamed from: i */
    public final k93 f9500i;

    public fj1(k93 k93Var) {
        this.f9500i = k93Var;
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

    @Override // p000.tu5
    /* JADX INFO: renamed from: b */
    public final List mo2692b(Integer num) {
        return this.f9500i.m6044J();
    }

    @Override // p000.tu5
    /* JADX INFO: renamed from: c */
    public final boolean mo2693c() {
        return this.f9500i.f17453C;
    }

    @Override // p000.oo1
    public final po1 getKey() {
        return f9499j;
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: y */
    public final Object mo90y(m83 m83Var, Object obj) {
        return m83Var.mo5o(obj, this);
    }
}
