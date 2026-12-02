package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ru3 {
    public static final qu3 Companion = new qu3();

    /* JADX INFO: renamed from: a */
    public final String f31151a;

    public /* synthetic */ ru3(int i, String str) {
        if (1 == (i & 1)) {
            this.f31151a = str;
        } else {
            s85.m9651F(i, 1, pu3.f27887a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ru3) && z14.m12812k(this.f31151a, ((ru3) obj).f31151a);
    }

    public final int hashCode() {
        return this.f31151a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("ImportPreviewRoute(importId=", this.f31151a, ")");
    }

    public ru3(String str) {
        str.getClass();
        this.f31151a = str;
    }
}
