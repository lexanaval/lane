package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class to4 extends uo4 {

    /* JADX INFO: renamed from: a */
    public final String f34441a;

    /* JADX INFO: renamed from: b */
    public final xw8 f34442b;

    public to4(String str, xw8 xw8Var) {
        this.f34441a = str;
        this.f34442b = xw8Var;
    }

    @Override // p000.uo4
    /* JADX INFO: renamed from: a */
    public final xw8 mo9909a() {
        return this.f34442b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof to4)) {
            return false;
        }
        to4 to4Var = (to4) obj;
        return z14.m12812k(this.f34441a, to4Var.f34441a) && z14.m12812k(this.f34442b, to4Var.f34442b);
    }

    public final int hashCode() {
        int iHashCode = this.f34441a.hashCode() * 31;
        xw8 xw8Var = this.f34442b;
        return (iHashCode + (xw8Var != null ? xw8Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return ml1.m7224l("LinkAnnotation.Url(url=", this.f34441a, ")");
    }
}
