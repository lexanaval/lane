package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qi9 {

    /* JADX INFO: renamed from: a */
    public final AbstractC0476mt f28874a;

    /* JADX INFO: renamed from: b */
    public final ze2 f28875b;

    public qi9(AbstractC0476mt abstractC0476mt, ze2 ze2Var) {
        this.f28874a = abstractC0476mt;
        this.f28875b = ze2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qi9)) {
            return false;
        }
        qi9 qi9Var = (qi9) obj;
        return z14.m12812k(this.f28874a, qi9Var.f28874a) && z14.m12812k(this.f28875b, qi9Var.f28875b);
    }

    public final int hashCode() {
        return (this.f28875b.hashCode() + (this.f28874a.hashCode() * 31)) * 31;
    }

    public final String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.f28874a + ", easing=" + this.f28875b + ", arcMode=ArcMode(value=0))";
    }
}
