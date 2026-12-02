package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class c97 {
    public static final b97 Companion = new b97();

    /* JADX INFO: renamed from: a */
    public final String f3932a;

    public /* synthetic */ c97(int i, String str) {
        if ((i & 1) == 0) {
            this.f3932a = null;
        } else {
            this.f3932a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c97) && z14.m12812k(this.f3932a, ((c97) obj).f3932a);
    }

    public final int hashCode() {
        String str = this.f3932a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("ProfileRoute(laneId=", this.f3932a, ")");
    }

    public c97(String str) {
        this.f3932a = str;
    }
}
