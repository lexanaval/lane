package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class eq0 {
    public static final dq0 Companion = new dq0();

    /* JADX INFO: renamed from: a */
    public final String f8191a;

    /* JADX INFO: renamed from: b */
    public final String f8192b;

    public /* synthetic */ eq0(int i, String str, String str2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, cq0.f4931a.mo24e());
            throw null;
        }
        this.f8191a = str;
        this.f8192b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eq0)) {
            return false;
        }
        eq0 eq0Var = (eq0) obj;
        return z14.m12812k(this.f8191a, eq0Var.f8191a) && z14.m12812k(this.f8192b, eq0Var.f8192b);
    }

    public final int hashCode() {
        return this.f8192b.hashCode() + (this.f8191a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("BadgeIssuer(kind=", this.f8191a, ", id=", this.f8192b, ")");
    }
}
