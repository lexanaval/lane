package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class tk0 {
    public static final sk0 Companion = new sk0();

    /* JADX INFO: renamed from: a */
    public final String f34180a;

    /* JADX INFO: renamed from: b */
    public final String f34181b;

    public /* synthetic */ tk0(int i, String str, String str2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, rk0.f30663a.mo24e());
            throw null;
        }
        this.f34180a = str;
        this.f34181b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tk0)) {
            return false;
        }
        tk0 tk0Var = (tk0) obj;
        return z14.m12812k(this.f34180a, tk0Var.f34180a) && z14.m12812k(this.f34181b, tk0Var.f34181b);
    }

    public final int hashCode() {
        return this.f34181b.hashCode() + (this.f34180a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("BadgeBackground(kind=", this.f34180a, ", colorSrgb=", this.f34181b, ")");
    }
}
