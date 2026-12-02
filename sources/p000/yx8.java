package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yx8 implements oo1 {

    /* JADX INFO: renamed from: i */
    public final Object f42503i;

    /* JADX INFO: renamed from: j */
    public final ThreadLocal f42504j;

    /* JADX INFO: renamed from: k */
    public final ay8 f42505k;

    public yx8(Object obj, ThreadLocal threadLocal) {
        this.f42503i = obj;
        this.f42504j = threadLocal;
        this.f42505k = new ay8(threadLocal);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: A */
    public final qo1 mo87A(po1 po1Var) {
        return this.f42505k.equals(po1Var) ? tn2.f34412i : this;
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: J */
    public final qo1 mo88J(qo1 qo1Var) {
        return x11.m11770E(this, qo1Var);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: O */
    public final oo1 mo89O(po1 po1Var) {
        if (this.f42505k.equals(po1Var)) {
            return this;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m12744a(Object obj) {
        this.f42504j.set(obj);
    }

    /* JADX INFO: renamed from: b */
    public final Object m12745b() {
        ThreadLocal threadLocal = this.f42504j;
        Object obj = threadLocal.get();
        threadLocal.set(this.f42503i);
        return obj;
    }

    @Override // p000.oo1
    public final po1 getKey() {
        return this.f42505k;
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.f42503i + ", threadLocal = " + this.f42504j + ')';
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: y */
    public final Object mo90y(m83 m83Var, Object obj) {
        return m83Var.mo5o(obj, this);
    }
}
