package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z07 implements b17 {

    /* JADX INFO: renamed from: i */
    public final uk5 f42575i;

    public z07(uk5 uk5Var) {
        this.f42575i = uk5Var;
    }

    @Override // p000.b17
    /* JADX INFO: renamed from: c */
    public final boolean mo825c() {
        uk5 uk5Var = this.f42575i;
        if ((uk5Var instanceof qk5) || (uk5Var instanceof tk5)) {
            return true;
        }
        if (!(uk5Var instanceof pk5)) {
            return false;
        }
        int i = ((pk5) uk5Var).f27406i;
        return i == 408 || i == 429 || i >= 500;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof z07) && this.f42575i.equals(((z07) obj).f42575i);
        }
        return true;
    }

    public final int hashCode() {
        return this.f42575i.hashCode();
    }

    public final String toString() {
        return "Network(error=" + this.f42575i + ")";
    }
}
