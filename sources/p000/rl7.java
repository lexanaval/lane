package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class rl7 {
    public static final ql7 Companion = new ql7();

    /* JADX INFO: renamed from: a */
    public final String f30707a;

    /* JADX INFO: renamed from: b */
    public final String f30708b;

    /* JADX INFO: renamed from: c */
    public final String f30709c;

    /* JADX INFO: renamed from: d */
    public final String f30710d;

    public /* synthetic */ rl7(int i, String str, String str2, String str3, String str4) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, pl7.f27481a.mo24e());
            throw null;
        }
        this.f30707a = str;
        this.f30708b = str2;
        this.f30709c = str3;
        if ((i & 8) == 0) {
            this.f30710d = "spotify";
        } else {
            this.f30710d = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rl7)) {
            return false;
        }
        rl7 rl7Var = (rl7) obj;
        return z14.m12812k(this.f30707a, rl7Var.f30707a) && z14.m12812k(this.f30708b, rl7Var.f30708b) && z14.m12812k(this.f30709c, rl7Var.f30709c) && z14.m12812k(this.f30710d, rl7Var.f30710d);
    }

    public final int hashCode() {
        return this.f30710d.hashCode() + wv8.m11684c(wv8.m11684c(this.f30707a.hashCode() * 31, this.f30708b, 31), this.f30709c, 31);
    }

    public final String toString() {
        return ml1.m7225m(ml1.m7228p("RelatedArtistInfo(id=", this.f30707a, ", name=", this.f30708b, ", avatarUrl="), this.f30709c, ", platform=", this.f30710d, ")");
    }
}
