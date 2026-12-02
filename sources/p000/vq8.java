package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vq8 {

    /* JADX INFO: renamed from: a */
    public final z3a f37466a = new z3a();

    /* JADX INFO: renamed from: a */
    public final void m11093a(Exception exc) {
        this.f37466a.m12883k(exc);
    }

    /* JADX INFO: renamed from: b */
    public final void m11094b(Object obj) {
        this.f37466a.m12882j(obj);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m11095c(Exception exc) {
        z3a z3aVar = this.f37466a;
        tt4.m10388n(exc, "Exception must not be null");
        synchronized (z3aVar.f42805a) {
            if (z3aVar.f42807c) {
                return false;
            }
            z3aVar.f42807c = true;
            z3aVar.f42810f = exc;
            z3aVar.f42806b.m4352m(z3aVar);
            return true;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11096d(Object obj) {
        z3a z3aVar = this.f37466a;
        synchronized (z3aVar.f42805a) {
            if (z3aVar.f42807c) {
                return;
            }
            z3aVar.f42807c = true;
            z3aVar.f42809e = obj;
            z3aVar.f42806b.m4352m(z3aVar);
        }
    }
}
