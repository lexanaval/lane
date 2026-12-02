package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class km2 {
    public static final jm2 Companion = new jm2();

    /* JADX INFO: renamed from: a */
    public final String f18258a;

    /* JADX INFO: renamed from: b */
    public final String f18259b;

    /* JADX INFO: renamed from: c */
    public final String f18260c;

    /* JADX INFO: renamed from: d */
    public final String f18261d;

    /* JADX INFO: renamed from: e */
    public final String f18262e;

    public /* synthetic */ km2(int i, String str, String str2, String str3, String str4, String str5) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, im2.f14763a.mo24e());
            throw null;
        }
        this.f18258a = str;
        this.f18259b = str2;
        this.f18260c = str3;
        this.f18261d = str4;
        this.f18262e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof km2)) {
            return false;
        }
        km2 km2Var = (km2) obj;
        return z14.m12812k(this.f18258a, km2Var.f18258a) && z14.m12812k(this.f18259b, km2Var.f18259b) && z14.m12812k(this.f18260c, km2Var.f18260c) && z14.m12812k(this.f18261d, km2Var.f18261d) && z14.m12812k(this.f18262e, km2Var.f18262e);
    }

    public final int hashCode() {
        return this.f18262e.hashCode() + wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f18258a.hashCode() * 31, this.f18259b, 31), this.f18260c, 31), this.f18261d, 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("EditProfileData(name=", this.f18258a, ", username=", this.f18259b, ", avatarUrl=");
        ml1.m7235w(sbM7228p, this.f18260c, ", headerUrl=", this.f18261d, ", statusText=");
        return ov6.m8187o(sbM7228p, this.f18262e, ")");
    }

    public km2(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.f18258a = str;
        this.f18259b = str2;
        this.f18260c = str3;
        this.f18261d = str4;
        this.f18262e = str5;
    }
}
