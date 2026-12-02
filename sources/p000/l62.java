package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class l62 {
    public static final k62 Companion = new k62();

    /* JADX INFO: renamed from: a */
    public final boolean f19198a;

    /* JADX INFO: renamed from: b */
    public final Long f19199b;

    /* JADX INFO: renamed from: c */
    public final int f19200c;

    /* JADX INFO: renamed from: d */
    public final int f19201d;

    /* JADX INFO: renamed from: e */
    public final int f19202e;

    public /* synthetic */ l62(int i, boolean z, Long l, int i2, int i3, int i4) {
        if ((i & 1) == 0) {
            this.f19198a = false;
        } else {
            this.f19198a = z;
        }
        if ((i & 2) == 0) {
            this.f19199b = null;
        } else {
            this.f19199b = l;
        }
        if ((i & 4) == 0) {
            this.f19200c = 50;
        } else {
            this.f19200c = i2;
        }
        if ((i & 8) == 0) {
            this.f19201d = 60;
        } else {
            this.f19201d = i3;
        }
        if ((i & 16) == 0) {
            this.f19202e = 0;
        } else {
            this.f19202e = i4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static l62 m6573a(l62 l62Var, boolean z, Long l, int i, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            z = l62Var.f19198a;
        }
        boolean z2 = z;
        if ((i4 & 2) != 0) {
            l = l62Var.f19199b;
        }
        Long l2 = l;
        if ((i4 & 4) != 0) {
            i = l62Var.f19200c;
        }
        int i5 = i;
        if ((i4 & 8) != 0) {
            i2 = l62Var.f19201d;
        }
        int i6 = i2;
        if ((i4 & 16) != 0) {
            i3 = l62Var.f19202e;
        }
        l62Var.getClass();
        return new l62(z2, l2, i5, i6, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l62)) {
            return false;
        }
        l62 l62Var = (l62) obj;
        return this.f19198a == l62Var.f19198a && z14.m12812k(this.f19199b, l62Var.f19199b) && this.f19200c == l62Var.f19200c && this.f19201d == l62Var.f19201d && this.f19202e == l62Var.f19202e;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f19198a) * 31;
        Long l = this.f19199b;
        return Integer.hashCode(this.f19202e) + tc5.m10160c(this.f19201d, tc5.m10160c(this.f19200c, (iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiagnosticConfig(enabled=");
        sb.append(this.f19198a);
        sb.append(", detailedUntil=");
        sb.append(this.f19199b);
        sb.append(", maxBatchSize=");
        sb.append(this.f19200c);
        sb.append(", uploadIntervalSeconds=");
        sb.append(this.f19201d);
        sb.append(", tlsDetailsVersion=");
        return tc5.m10171n(sb, this.f19202e, ")");
    }

    public l62(boolean z, Long l, int i, int i2, int i3) {
        this.f19198a = z;
        this.f19199b = l;
        this.f19200c = i;
        this.f19201d = i2;
        this.f19202e = i3;
    }

    public /* synthetic */ l62() {
        this(false, null, 50, 60, 0);
    }
}
