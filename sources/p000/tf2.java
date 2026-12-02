package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class tf2 {
    public static final sf2 Companion = new sf2();

    /* JADX INFO: renamed from: a */
    public final int f33882a;

    /* JADX INFO: renamed from: b */
    public final int f33883b;

    /* JADX INFO: renamed from: c */
    public final boolean f33884c;

    public /* synthetic */ tf2(int i, int i2, int i3, boolean z) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, rf2.f30402a.mo24e());
            throw null;
        }
        this.f33882a = i2;
        this.f33883b = i3;
        this.f33884c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tf2)) {
            return false;
        }
        tf2 tf2Var = (tf2) obj;
        return this.f33882a == tf2Var.f33882a && this.f33883b == tf2Var.f33883b && this.f33884c == tf2Var.f33884c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f33884c) + tc5.m10160c(this.f33883b, Integer.hashCode(this.f33882a) * 31, 31);
    }

    public final String toString() {
        return tc5.m10174q(tc5.m10178u("EchoCoverage(firstMonth=", this.f33882a, ", lastMonth=", this.f33883b, ", completeYear="), this.f33884c, ")");
    }
}
