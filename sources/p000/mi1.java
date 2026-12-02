package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mi1 {

    /* JADX INFO: renamed from: a */
    public final int f22259a;

    /* JADX INFO: renamed from: b */
    public final Integer f22260b;

    public mi1(int i, f95 f95Var, Integer num) {
        this.f22259a = i;
        this.f22260b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mi1)) {
            return false;
        }
        mi1 mi1Var = (mi1) obj;
        return this.f22259a == mi1Var.f22259a && z14.m12812k(null, null) && z14.m12812k(this.f22260b, mi1Var.f22260b);
    }

    public final int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f22259a) * 31) + 0) * 31;
        Integer num = this.f22260b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "ComposeStackTraceFrame(groupKey=" + this.f22259a + ", sourceInfo=" + ((Object) null) + ", groupOffset=" + this.f22260b + ")";
    }
}
