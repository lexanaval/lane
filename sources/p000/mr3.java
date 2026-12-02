package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class mr3 {
    public static final lr3 Companion = new lr3();

    /* JADX INFO: renamed from: a */
    public final String f22666a;

    public /* synthetic */ mr3(int i, String str) {
        if (1 == (i & 1)) {
            this.f22666a = str;
        } else {
            s85.m9651F(i, 1, kr3.f18505a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mr3) && z14.m12812k(this.f22666a, ((mr3) obj).f22666a);
    }

    public final int hashCode() {
        return this.f22666a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("ImageUploadResponse(url=", this.f22666a, ")");
    }
}
