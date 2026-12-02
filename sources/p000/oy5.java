package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oy5 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final C0643ra f26488i;

    public oy5(C0643ra c0643ra) {
        this.f26488i = c0643ra;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        ny5 ny5Var = new ny5();
        ny5Var.f24565w = this.f26488i;
        return ny5Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ny5 ny5Var = (ny5) nb5Var;
        ny5Var.f24565w = this.f26488i;
        tt4.m10367B(ny5Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof oy5) {
            return this.f26488i == ((oy5) obj).f26488i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f26488i.hashCode();
    }
}
