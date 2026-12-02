package p000;

/* JADX INFO: renamed from: oz */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class C0556oz {
    public static final C0519nz Companion = new C0519nz();

    /* JADX INFO: renamed from: a */
    public final String f26496a;

    /* JADX INFO: renamed from: b */
    public final boolean f26497b;

    /* JADX INFO: renamed from: c */
    public final Integer f26498c;

    public /* synthetic */ C0556oz(int i, String str, boolean z, Integer num) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, C0482mz.f23022a.mo24e());
            throw null;
        }
        this.f26496a = str;
        if ((i & 2) == 0) {
            this.f26497b = false;
        } else {
            this.f26497b = z;
        }
        if ((i & 4) == 0) {
            this.f26498c = null;
        } else {
            this.f26498c = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0556oz)) {
            return false;
        }
        C0556oz c0556oz = (C0556oz) obj;
        return z14.m12812k(this.f26496a, c0556oz.f26496a) && this.f26497b == c0556oz.f26497b && z14.m12812k(this.f26498c, c0556oz.f26498c);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(this.f26496a.hashCode() * 31, 31, this.f26497b);
        Integer num = this.f26498c;
        return iM11683b + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ApplyPlatformImportRequest(playlistId=" + this.f26496a + ", reverse=" + this.f26497b + ", maxTracks=" + this.f26498c + ")";
    }

    public C0556oz(String str, boolean z, Integer num) {
        str.getClass();
        this.f26496a = str;
        this.f26497b = z;
        this.f26498c = num;
    }
}
