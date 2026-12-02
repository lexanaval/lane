package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class tl2 {
    public static final sl2 Companion = new sl2();

    /* JADX INFO: renamed from: a */
    public final String f34338a;

    /* JADX INFO: renamed from: b */
    public final String f34339b;

    /* JADX INFO: renamed from: c */
    public final String f34340c;

    public /* synthetic */ tl2(int i, String str, String str2, String str3) {
        if ((i & 1) == 0) {
            this.f34338a = "";
        } else {
            this.f34338a = str;
        }
        if ((i & 2) == 0) {
            this.f34339b = "";
        } else {
            this.f34339b = str2;
        }
        if ((i & 4) == 0) {
            this.f34340c = "";
        } else {
            this.f34340c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tl2)) {
            return false;
        }
        tl2 tl2Var = (tl2) obj;
        return z14.m12812k(this.f34338a, tl2Var.f34338a) && z14.m12812k(this.f34339b, tl2Var.f34339b) && z14.m12812k(this.f34340c, tl2Var.f34340c);
    }

    public final int hashCode() {
        return this.f34340c.hashCode() + wv8.m11684c(this.f34338a.hashCode() * 31, this.f34339b, 31);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("EditPlaylist(playlistImageUrl=", this.f34338a, ", playlistName=", this.f34339b, ", playlistDescription="), this.f34340c, ")");
    }

    public tl2(String str, String str2, String str3) {
        tc5.m10180w(str, str2, str3);
        this.f34338a = str;
        this.f34339b = str2;
        this.f34340c = str3;
    }
}
