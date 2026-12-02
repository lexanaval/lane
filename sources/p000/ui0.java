package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ui0 {
    public static final ti0 Companion = new ti0();

    /* JADX INFO: renamed from: a */
    public final String f35682a;

    /* JADX INFO: renamed from: b */
    public final String f35683b;

    /* JADX INFO: renamed from: c */
    public final String f35684c;

    public /* synthetic */ ui0(int i, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, si0.f32333a.mo24e());
            throw null;
        }
        this.f35682a = str;
        this.f35683b = str2;
        this.f35684c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ui0)) {
            return false;
        }
        ui0 ui0Var = (ui0) obj;
        return z14.m12812k(this.f35682a, ui0Var.f35682a) && z14.m12812k(this.f35683b, ui0Var.f35683b) && z14.m12812k(this.f35684c, ui0Var.f35684c);
    }

    public final int hashCode() {
        return this.f35684c.hashCode() + wv8.m11684c(this.f35682a.hashCode() * 31, this.f35683b, 31);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("BadgeAccess(freeOpensAt=", this.f35682a, ", premiumOpensAt=", this.f35683b, ", premiumPlusOpensAt="), this.f35684c, ")");
    }
}
