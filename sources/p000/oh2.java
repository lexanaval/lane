package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class oh2 {
    public static final nh2 Companion = new nh2();

    /* JADX INFO: renamed from: a */
    public final String f25385a;

    /* JADX INFO: renamed from: b */
    public final boolean f25386b;

    /* JADX INFO: renamed from: c */
    public final boolean f25387c;

    public /* synthetic */ oh2(int i, String str, boolean z, boolean z2) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, mh2.f22232a.mo24e());
            throw null;
        }
        this.f25385a = str;
        if ((i & 2) == 0) {
            this.f25386b = false;
        } else {
            this.f25386b = z;
        }
        if ((i & 4) == 0) {
            this.f25387c = false;
        } else {
            this.f25387c = z2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static oh2 m8014a(oh2 oh2Var, boolean z, int i) {
        String str = oh2Var.f25385a;
        boolean z2 = (i & 4) != 0 ? oh2Var.f25387c : true;
        str.getClass();
        return new oh2(str, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oh2)) {
            return false;
        }
        oh2 oh2Var = (oh2) obj;
        return z14.m12812k(this.f25385a, oh2Var.f25385a) && this.f25386b == oh2Var.f25386b && this.f25387c == oh2Var.f25387c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f25387c) + wv8.m11683b(this.f25385a.hashCode() * 31, 31, this.f25386b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EchoRoute(sessionKeyHash=");
        sb.append(this.f25385a);
        sb.append(", summary=");
        sb.append(this.f25386b);
        sb.append(", fromStart=");
        return tc5.m10174q(sb, this.f25387c, ")");
    }

    public oh2(String str, boolean z, boolean z2) {
        str.getClass();
        this.f25385a = str;
        this.f25386b = z;
        this.f25387c = z2;
    }
}
