package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class cu0 {
    public static final bu0 Companion = new bu0();

    /* JADX INFO: renamed from: a */
    public final String f5098a;

    public /* synthetic */ cu0(int i, String str) {
        if (1 == (i & 1)) {
            this.f5098a = str;
        } else {
            s85.m9651F(i, 1, au0.f1669a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cu0) && z14.m12812k(this.f5098a, ((cu0) obj).f5098a);
    }

    public final int hashCode() {
        return this.f5098a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("BadgeSerialPresentation(kind=", this.f5098a, ")");
    }
}
