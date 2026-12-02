package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface a31 extends c31 {
    /* JADX INFO: renamed from: a */
    default void m83a(Throwable th) {
        Object oq7Var;
        nn1 nn1VarMo86d = mo86d();
        if (th != null) {
            oq7Var = new oq7(th);
        } else {
            c31.f3600a.getClass();
            oq7Var = dc9.f5870a;
        }
        nn1VarMo86d.mo913k(oq7Var);
    }

    /* JADX INFO: renamed from: b */
    default void m84b() {
        nn1 nn1VarMo86d = mo86d();
        c31.f3600a.getClass();
        nn1VarMo86d.mo913k(dc9.f5870a);
    }

    /* JADX INFO: renamed from: c */
    Throwable mo85c();

    /* JADX INFO: renamed from: d */
    nn1 mo86d();
}
