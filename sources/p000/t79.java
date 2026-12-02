package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t79 implements jg8 {

    /* JADX INFO: renamed from: i */
    public final y79 f33496i;

    /* JADX INFO: renamed from: j */
    public y73 f33497j;

    /* JADX INFO: renamed from: k */
    public y73 f33498k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ u79 f33499l;

    public t79(u79 u79Var, y79 y79Var, y73 y73Var, y73 y73Var2) {
        this.f33499l = u79Var;
        this.f33496i = y79Var;
        this.f33497j = y73Var;
        this.f33498k = y73Var2;
    }

    /* JADX INFO: renamed from: a */
    public final void m10097a(w79 w79Var, Object obj, AbstractC0476mt abstractC0476mt) {
        Object objMo37c = this.f33498k.mo37c(w79Var.mo6383d());
        boolean zM963h = this.f33499l.f35263c.m963h();
        y79 y79Var = this.f33496i;
        if (zM963h) {
            y79Var.m12500g(this.f33498k.mo37c(w79Var.mo6382b()), objMo37c, (ev2) this.f33497j.mo37c(w79Var));
        } else {
            y79Var.m12501h(objMo37c, (ev2) this.f33497j.mo37c(w79Var), obj, abstractC0476mt);
        }
    }

    @Override // p000.jg8
    public final Object getValue() {
        m10097a(this.f33499l.f35263c.m961f(), null, null);
        return this.f33496i.f41490r.getValue();
    }
}
