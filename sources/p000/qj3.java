package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class qj3 {
    public static final pj3 Companion = new pj3();

    /* JADX INFO: renamed from: a */
    public final String f28891a;

    /* JADX INFO: renamed from: b */
    public final String f28892b;

    /* JADX INFO: renamed from: c */
    public final String f28893c;

    /* JADX INFO: renamed from: d */
    public final String f28894d;

    public /* synthetic */ qj3(int i, String str, String str2, String str3, String str4) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, oj3.f25555a.mo24e());
            throw null;
        }
        this.f28891a = str;
        this.f28892b = str2;
        this.f28893c = str3;
        if ((i & 8) == 0) {
            this.f28894d = null;
        } else {
            this.f28894d = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qj3)) {
            return false;
        }
        qj3 qj3Var = (qj3) obj;
        return z14.m12812k(this.f28891a, qj3Var.f28891a) && z14.m12812k(this.f28892b, qj3Var.f28892b) && z14.m12812k(this.f28893c, qj3Var.f28893c) && z14.m12812k(this.f28894d, qj3Var.f28894d);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(this.f28891a.hashCode() * 31, this.f28892b, 31), this.f28893c, 31);
        String str = this.f28894d;
        return iM11684c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return ml1.m7225m(ml1.m7228p("HomeWaveArtwork(id=", this.f28891a, ", kind=", this.f28892b, ", imageUrl="), this.f28893c, ", platform=", this.f28894d, ")");
    }
}
