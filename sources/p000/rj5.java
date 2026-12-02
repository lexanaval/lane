package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rj5 extends qr4 {

    /* JADX INFO: renamed from: b */
    public final kj5 f30645b;

    public rj5(kj5 kj5Var) {
        kj5Var.getClass();
        this.f30645b = kj5Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return obj != null && rj5.class == obj.getClass() && z14.m12812k(this.f30645b, ((rj5) obj).f30645b);
        }
        return true;
    }

    public final int hashCode() {
        return this.f30645b.hashCode() - 31;
    }

    public final String toString() {
        return "InProgress(latestEvent=" + this.f30645b + ", direction=-1)";
    }
}
