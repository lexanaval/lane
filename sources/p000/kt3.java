package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kt3 implements InterfaceC0518ny {

    /* JADX INFO: renamed from: i */
    public final lt3 f18567i;

    /* JADX INFO: renamed from: j */
    public final String f18568j;

    /* JADX INFO: renamed from: k */
    public final Integer f18569k;

    /* JADX INFO: renamed from: l */
    public final Long f18570l;

    /* JADX INFO: renamed from: m */
    public final boolean f18571m;

    /* JADX INFO: renamed from: n */
    public final boolean f18572n;

    public /* synthetic */ kt3(lt3 lt3Var, int i) {
        this(lt3Var, null, null, null, (i & 16) == 0, (i & 32) == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kt3)) {
            return false;
        }
        kt3 kt3Var = (kt3) obj;
        return this.f18567i == kt3Var.f18567i && z14.m12812k(this.f18568j, kt3Var.f18568j) && z14.m12812k(this.f18569k, kt3Var.f18569k) && z14.m12812k(this.f18570l, kt3Var.f18570l) && this.f18571m == kt3Var.f18571m && this.f18572n == kt3Var.f18572n;
    }

    public final int hashCode() {
        int iHashCode = this.f18567i.hashCode() * 31;
        String str = this.f18568j;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f18569k;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.f18570l;
        return Boolean.hashCode(this.f18572n) + wv8.m11683b((iHashCode3 + (l != null ? l.hashCode() : 0)) * 31, 31, this.f18571m);
    }

    public final String toString() {
        return "ImportError(kind=" + this.f18567i + ", code=" + this.f18568j + ", status=" + this.f18569k + ", retryAfterMs=" + this.f18570l + ", retryable=" + this.f18571m + ", uncertain=" + this.f18572n + ")";
    }

    public kt3(lt3 lt3Var, String str, Integer num, Long l, boolean z, boolean z2) {
        this.f18567i = lt3Var;
        this.f18568j = str;
        this.f18569k = num;
        this.f18570l = l;
        this.f18571m = z;
        this.f18572n = z2;
    }
}
