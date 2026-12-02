package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cp5 {

    /* JADX INFO: renamed from: a */
    public final int f4907a;

    /* JADX INFO: renamed from: b */
    public final Integer f4908b;

    public cp5(int i, Integer num) {
        this.f4907a = i;
        this.f4908b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cp5)) {
            return false;
        }
        cp5 cp5Var = (cp5) obj;
        return this.f4907a == cp5Var.f4907a && z14.m12812k(this.f4908b, cp5Var.f4908b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f4907a) * 31;
        Integer num = this.f4908b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ObjectLocation(group=" + this.f4907a + ", dataOffset=" + this.f4908b + ")";
    }
}
