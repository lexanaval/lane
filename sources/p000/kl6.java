package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kl6 {

    /* JADX INFO: renamed from: a */
    public final String f18247a;

    /* JADX INFO: renamed from: b */
    public final String f18248b;

    /* JADX INFO: renamed from: c */
    public final String f18249c;

    public kl6(String str, String str2, String str3) {
        tc5.m10180w(str, str2, str3);
        this.f18247a = str;
        this.f18248b = str2;
        this.f18249c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kl6)) {
            return false;
        }
        kl6 kl6Var = (kl6) obj;
        return z14.m12812k(this.f18247a, kl6Var.f18247a) && z14.m12812k(this.f18248b, kl6Var.f18248b) && z14.m12812k(this.f18249c, kl6Var.f18249c);
    }

    public final int hashCode() {
        return this.f18249c.hashCode() + wv8.m11684c(this.f18247a.hashCode() * 31, this.f18248b, 31);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("PlaylistMetadataEntity(userId=", this.f18247a, ", playlistId=", this.f18248b, ", payload="), this.f18249c, ")");
    }
}
