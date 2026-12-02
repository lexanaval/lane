package p000;

/* JADX INFO: renamed from: pa */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class C0568pa {
    public static final C0531oa Companion = new C0531oa();

    /* JADX INFO: renamed from: a */
    public final String f26978a;

    /* JADX INFO: renamed from: b */
    public final String f26979b;

    /* JADX INFO: renamed from: c */
    public final String f26980c;

    /* JADX INFO: renamed from: d */
    public final String f26981d;

    public /* synthetic */ C0568pa(int i, String str, String str2, String str3, String str4) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, C0494na.f23465a.mo24e());
            throw null;
        }
        this.f26978a = str;
        this.f26979b = str2;
        this.f26980c = str3;
        this.f26981d = str4;
    }

    /* JADX INFO: renamed from: a */
    public static C0568pa m8340a(C0568pa c0568pa, String str, String str2, String str3, int i) {
        String str4 = c0568pa.f26978a;
        if ((i & 8) != 0) {
            str3 = c0568pa.f26981d;
        }
        str4.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new C0568pa(str4, str, str2, str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0568pa)) {
            return false;
        }
        C0568pa c0568pa = (C0568pa) obj;
        return z14.m12812k(this.f26978a, c0568pa.f26978a) && z14.m12812k(this.f26979b, c0568pa.f26979b) && z14.m12812k(this.f26980c, c0568pa.f26980c) && z14.m12812k(this.f26981d, c0568pa.f26981d);
    }

    public final int hashCode() {
        return this.f26981d.hashCode() + wv8.m11684c(wv8.m11684c(this.f26978a.hashCode() * 31, this.f26979b, 31), this.f26980c, 31);
    }

    public final String toString() {
        return ml1.m7225m(ml1.m7228p("AlbumArtist(id=", this.f26978a, ", name=", this.f26979b, ", avatarUrl="), this.f26980c, ", platform=", this.f26981d, ")");
    }

    public C0568pa(String str, String str2, String str3, String str4) {
        tc5.m10180w(str, str2, str4);
        this.f26978a = str;
        this.f26979b = str2;
        this.f26980c = str3;
        this.f26981d = str4;
    }
}
