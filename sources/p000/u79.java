package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u79 {

    /* JADX INFO: renamed from: a */
    public final l99 f35261a;

    /* JADX INFO: renamed from: b */
    public final ky5 f35262b = i15.m4847q(null);

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ b89 f35263c;

    public u79(b89 b89Var, l99 l99Var, String str) {
        this.f35263c = b89Var;
        this.f35261a = l99Var;
    }

    /* JADX INFO: renamed from: a */
    public final t79 m10657a(y73 y73Var, Object obj, AbstractC0476mt abstractC0476mt, y73 y73Var2) {
        ky5 ky5Var = this.f35262b;
        t79 t79Var = (t79) ky5Var.getValue();
        b89 b89Var = this.f35263c;
        if (t79Var == null) {
            Object objMo37c = y73Var2.mo37c(b89Var.f2274a.mo5295h1());
            Object objMo37c2 = y73Var2.mo37c(b89Var.f2274a.mo5295h1());
            l99 l99Var = this.f35261a;
            AbstractC0476mt abstractC0476mt2 = (AbstractC0476mt) l99Var.f19430a.mo37c(objMo37c2);
            abstractC0476mt2.mo4704d();
            y79 y79Var = new y79(b89Var, objMo37c, abstractC0476mt2, l99Var);
            t79Var = new t79(this, y79Var, y73Var, y73Var2);
            ky5Var.setValue(t79Var);
            b89Var.f2283j.add(y79Var);
        }
        t79Var.f33498k = y73Var2;
        t79Var.f33497j = y73Var;
        t79Var.m10097a(b89Var.m961f(), obj, abstractC0476mt);
        return t79Var;
    }
}
