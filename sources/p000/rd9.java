package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rd9 {

    /* JADX INFO: renamed from: a */
    public final String f30336a;

    /* JADX INFO: renamed from: b */
    public final String f30337b;

    /* JADX INFO: renamed from: c */
    public final String f30338c;

    /* JADX INFO: renamed from: d */
    public final String f30339d;

    /* JADX INFO: renamed from: e */
    public final String f30340e;

    public rd9(String str, String str2, String str3, String str4, String str5) {
        this.f30336a = str;
        this.f30337b = str2;
        this.f30338c = str3;
        this.f30339d = str4;
        this.f30340e = str5;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof rd9) && ((rd9) obj).f30336a.equals(this.f30336a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f30336a.hashCode();
    }

    public final String toString() {
        return this.f30336a;
    }
}
