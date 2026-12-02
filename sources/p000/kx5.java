package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class kx5<T> {
    public static final jx5 Companion = new jx5();

    /* JADX INFO: renamed from: f */
    public static final ps6 f18779f;

    /* JADX INFO: renamed from: a */
    public final List f18780a;

    /* JADX INFO: renamed from: b */
    public final long f18781b;

    /* JADX INFO: renamed from: c */
    public final int f18782c;

    /* JADX INFO: renamed from: d */
    public final int f18783d;

    /* JADX INFO: renamed from: e */
    public final int f18784e;

    static {
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.PaginatedResult", null, 5);
        ps6Var.m8493l("items", false);
        ps6Var.m8493l("totalItems", false);
        ps6Var.m8493l("page", false);
        ps6Var.m8493l("pageSize", false);
        ps6Var.m8493l("totalPages", false);
        f18779f = ps6Var;
    }

    public /* synthetic */ kx5(int i, List list, long j, int i2, int i3, int i4) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, f18779f);
            throw null;
        }
        this.f18780a = list;
        this.f18781b = j;
        this.f18782c = i2;
        this.f18783d = i3;
        this.f18784e = i4;
    }

    /* JADX INFO: renamed from: a */
    public static kx5 m6416a(kx5 kx5Var, List list) {
        long j = kx5Var.f18781b;
        int i = kx5Var.f18782c;
        int i2 = kx5Var.f18783d;
        int i3 = kx5Var.f18784e;
        kx5Var.getClass();
        list.getClass();
        return new kx5(list, j, i, i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kx5)) {
            return false;
        }
        kx5 kx5Var = (kx5) obj;
        return z14.m12812k(this.f18780a, kx5Var.f18780a) && this.f18781b == kx5Var.f18781b && this.f18782c == kx5Var.f18782c && this.f18783d == kx5Var.f18783d && this.f18784e == kx5Var.f18784e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f18784e) + tc5.m10160c(this.f18783d, tc5.m10160c(this.f18782c, tc5.m10161d(this.f18780a.hashCode() * 31, 31, this.f18781b), 31), 31);
    }

    public final String toString() {
        return "PaginatedResult(items=" + this.f18780a + ", totalItems=" + this.f18781b + ", page=" + this.f18782c + ", pageSize=" + this.f18783d + ", totalPages=" + this.f18784e + ")";
    }

    public kx5(List list, long j, int i, int i2, int i3) {
        this.f18780a = list;
        this.f18781b = j;
        this.f18782c = i;
        this.f18783d = i2;
        this.f18784e = i3;
    }
}
