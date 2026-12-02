package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c05 implements u95 {

    /* JADX INFO: renamed from: a */
    public u95[] f3513a;

    @Override // p000.u95
    /* JADX INFO: renamed from: a */
    public final he7 mo1415a(Class cls) {
        for (u95 u95Var : this.f3513a) {
            if (u95Var.mo1416b(cls)) {
                return u95Var.mo1415a(cls);
            }
        }
        px7.m8575l("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // p000.u95
    /* JADX INFO: renamed from: b */
    public final boolean mo1416b(Class cls) {
        for (u95 u95Var : this.f3513a) {
            if (u95Var.mo1416b(cls)) {
                return true;
            }
        }
        return false;
    }
}
