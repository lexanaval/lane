package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class eh8 {
    public static final dh8 Companion = new dh8();

    /* JADX INFO: renamed from: a */
    public final String f7700a;

    public /* synthetic */ eh8(int i, String str) {
        if (1 == (i & 1)) {
            this.f7700a = str;
        } else {
            s85.m9651F(i, 1, ch8.f4319a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof eh8) && z14.m12812k(this.f7700a, ((eh8) obj).f7700a);
    }

    public final int hashCode() {
        return this.f7700a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("StatusResponse(status=", this.f7700a, ")");
    }
}
