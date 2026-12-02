package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class qr6 {
    public static final pr6 Companion = new pr6();

    /* JADX INFO: renamed from: a */
    public final String f29262a;

    /* JADX INFO: renamed from: b */
    public final String f29263b;

    /* JADX INFO: renamed from: c */
    public final String f29264c;

    public /* synthetic */ qr6(int i, String str, String str2, String str3) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, or6.f26130a.mo24e());
            throw null;
        }
        this.f29262a = str;
        this.f29263b = str2;
        if ((i & 4) == 0) {
            this.f29264c = null;
        } else {
            this.f29264c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qr6)) {
            return false;
        }
        qr6 qr6Var = (qr6) obj;
        return z14.m12812k(this.f29262a, qr6Var.f29262a) && z14.m12812k(this.f29263b, qr6Var.f29263b) && z14.m12812k(this.f29264c, qr6Var.f29264c);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f29262a.hashCode() * 31, this.f29263b, 31);
        String str = this.f29264c;
        return iM11684c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("PlaylistTrackEditOperation(type=", this.f29262a, ", trackId=", this.f29263b, ", beforeTrackId="), this.f29264c, ")");
    }

    public qr6(String str, String str2, String str3) {
        this.f29262a = str;
        this.f29263b = str2;
        this.f29264c = str3;
    }

    public /* synthetic */ qr6(String str) {
        this("remove", str, null);
    }
}
