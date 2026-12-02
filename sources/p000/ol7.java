package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ol7 {
    public static final nl7 Companion = new nl7();

    /* JADX INFO: renamed from: a */
    public final String f25851a;

    /* JADX INFO: renamed from: b */
    public final String f25852b;

    /* JADX INFO: renamed from: c */
    public final String f25853c;

    /* JADX INFO: renamed from: d */
    public final String f25854d;

    public /* synthetic */ ol7(int i, String str, String str2, String str3, String str4) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, ml7.f22419a.mo24e());
            throw null;
        }
        this.f25851a = str;
        this.f25852b = str2;
        this.f25853c = str3;
        this.f25854d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ol7)) {
            return false;
        }
        ol7 ol7Var = (ol7) obj;
        return z14.m12812k(this.f25851a, ol7Var.f25851a) && z14.m12812k(this.f25852b, ol7Var.f25852b) && z14.m12812k(this.f25853c, ol7Var.f25853c) && z14.m12812k(this.f25854d, ol7Var.f25854d);
    }

    public final int hashCode() {
        return this.f25854d.hashCode() + wv8.m11684c(wv8.m11684c(this.f25851a.hashCode() * 31, this.f25852b, 31), this.f25853c, 31);
    }

    public final String toString() {
        return ml1.m7225m(ml1.m7228p("RelatedAlbum(id=", this.f25851a, ", name=", this.f25852b, ", coverUrl="), this.f25853c, ", year=", this.f25854d, ")");
    }
}
