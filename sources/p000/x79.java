package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x79 implements w79 {

    /* JADX INFO: renamed from: a */
    public final Object f39921a;

    /* JADX INFO: renamed from: b */
    public final Object f39922b;

    public x79(Object obj, Object obj2) {
        this.f39921a = obj;
        this.f39922b = obj2;
    }

    @Override // p000.w79
    /* JADX INFO: renamed from: b */
    public final Object mo6382b() {
        return this.f39921a;
    }

    @Override // p000.w79
    /* JADX INFO: renamed from: d */
    public final Object mo6383d() {
        return this.f39922b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w79)) {
            return false;
        }
        w79 w79Var = (w79) obj;
        return z14.m12812k(this.f39921a, w79Var.mo6382b()) && z14.m12812k(this.f39922b, w79Var.mo6383d());
    }

    public final int hashCode() {
        Object obj = this.f39921a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f39922b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
