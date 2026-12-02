package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bw8 {

    /* JADX INFO: renamed from: a */
    public final C0699st f3361a;

    /* JADX INFO: renamed from: b */
    public final long f3362b;

    /* JADX INFO: renamed from: c */
    public final dx8 f3363c;

    public bw8(C0699st c0699st, long j, dx8 dx8Var) {
        dx8 dx8Var2;
        this.f3361a = c0699st;
        this.f3362b = qr4.m8903f(c0699st.f32825j.length(), j);
        if (dx8Var != null) {
            dx8Var2 = new dx8(qr4.m8903f(c0699st.f32825j.length(), dx8Var.f6870a));
        } else {
            dx8Var2 = null;
        }
        this.f3363c = dx8Var2;
    }

    /* JADX INFO: renamed from: a */
    public static bw8 m1360a(bw8 bw8Var, C0699st c0699st, long j, int i) {
        if ((i & 1) != 0) {
            c0699st = bw8Var.f3361a;
        }
        if ((i & 2) != 0) {
            j = bw8Var.f3362b;
        }
        dx8 dx8Var = (i & 4) != 0 ? bw8Var.f3363c : null;
        bw8Var.getClass();
        return new bw8(c0699st, j, dx8Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bw8)) {
            return false;
        }
        bw8 bw8Var = (bw8) obj;
        return dx8.m2610c(this.f3362b, bw8Var.f3362b) && z14.m12812k(this.f3363c, bw8Var.f3363c) && z14.m12812k(this.f3361a, bw8Var.f3361a);
    }

    public final int hashCode() {
        int iHashCode = this.f3361a.hashCode() * 31;
        int i = dx8.f6869c;
        int iM10161d = tc5.m10161d(iHashCode, 31, this.f3362b);
        dx8 dx8Var = this.f3363c;
        return iM10161d + (dx8Var != null ? Long.hashCode(dx8Var.f6870a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f3361a) + "', selection=" + dx8.m2616i(this.f3362b) + ", composition=" + this.f3363c + ")";
    }

    public bw8(long j, int i, String str) {
        this(new C0699st((i & 1) != 0 ? "" : str), (i & 2) != 0 ? dx8.f6868b : j, (dx8) null);
    }
}
