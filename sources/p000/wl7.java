package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wl7 {

    /* JADX INFO: renamed from: a */
    public final int f38936a;

    /* JADX INFO: renamed from: b */
    public final Integer f38937b;

    /* JADX INFO: renamed from: c */
    public final Integer f38938c;

    public /* synthetic */ wl7(int i, Integer num, int i2) {
        this(i, (i2 & 2) != 0 ? null : num, (Integer) null);
    }

    /* JADX INFO: renamed from: a */
    public final int m11586a() {
        int i = this.f38936a * 10000;
        Integer num = this.f38937b;
        int iIntValue = ((num != null ? num.intValue() : 0) * 100) + i;
        Integer num2 = this.f38938c;
        return iIntValue + (num2 != null ? num2.intValue() : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wl7)) {
            return false;
        }
        wl7 wl7Var = (wl7) obj;
        return this.f38936a == wl7Var.f38936a && z14.m12812k(this.f38937b, wl7Var.f38937b) && z14.m12812k(this.f38938c, wl7Var.f38938c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f38936a) * 31;
        Integer num = this.f38937b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f38938c;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "ReleaseDate(year=" + this.f38936a + ", month=" + this.f38937b + ", day=" + this.f38938c + ")";
    }

    public wl7(int i, Integer num, Integer num2) {
        this.f38936a = i;
        this.f38937b = num;
        this.f38938c = num2;
    }
}
