package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u62 {

    /* JADX INFO: renamed from: a */
    public final String f35179a;

    /* JADX INFO: renamed from: b */
    public final String f35180b;

    /* JADX INFO: renamed from: c */
    public final long f35181c;

    public u62(long j, String str, String str2) {
        this.f35179a = str;
        this.f35180b = str2;
        this.f35181c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u62)) {
            return false;
        }
        u62 u62Var = (u62) obj;
        return this.f35179a.equals(u62Var.f35179a) && this.f35180b.equals(u62Var.f35180b) && this.f35181c == u62Var.f35181c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f35181c) + wv8.m11684c(this.f35179a.hashCode() * 31, this.f35180b, 31);
    }

    public final String toString() {
        return ml1.m7223k(this.f35181c, ")", ml1.m7228p("DiagnosticOwner(storageKey=", this.f35179a, ", sessionId=", this.f35180b, ", revision="));
    }
}
