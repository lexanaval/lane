package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class o49 {
    public static final n49 Companion = new n49();

    /* JADX INFO: renamed from: a */
    public final String f24832a;

    /* JADX INFO: renamed from: b */
    public final String f24833b;

    /* JADX INFO: renamed from: c */
    public final String f24834c;

    public /* synthetic */ o49(int i, String str, String str2, String str3) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, m49.f20862a.mo24e());
            throw null;
        }
        this.f24832a = str;
        this.f24833b = str2;
        if ((i & 4) == 0) {
            this.f24834c = null;
        } else {
            this.f24834c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o49)) {
            return false;
        }
        o49 o49Var = (o49) obj;
        return z14.m12812k(this.f24832a, o49Var.f24832a) && z14.m12812k(this.f24833b, o49Var.f24833b) && z14.m12812k(this.f24834c, o49Var.f24834c);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f24832a.hashCode() * 31, this.f24833b, 31);
        String str = this.f24834c;
        return iM11684c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("TrackLyricsWord(startTimeMs=", this.f24832a, ", text=", this.f24833b, ", endTimeMs="), this.f24834c, ")");
    }
}
