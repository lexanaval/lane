package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48(with = e46.class)
public final class d46 {
    public static final c46 Companion = new c46();

    /* JADX INFO: renamed from: a */
    public final String f5503a;

    /* JADX INFO: renamed from: b */
    public final String f5504b;

    /* JADX INFO: renamed from: c */
    public final String f5505c;

    /* JADX INFO: renamed from: d */
    public final String f5506d;

    /* JADX INFO: renamed from: e */
    public final String f5507e;

    public d46(int i, String str, String str2, String str3, String str4, String str5) {
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        str4 = (i & 8) != 0 ? null : str4;
        str5 = (i & 16) != 0 ? null : str5;
        this.f5503a = str;
        this.f5504b = str2;
        this.f5505c = str3;
        this.f5506d = str4;
        this.f5507e = str5;
    }

    public final String toString() {
        return ml1.m7224l("PlatformImportSource(type=", this.f5503a, ", credentials=[REDACTED])");
    }
}
