package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u82 implements w82 {

    /* JADX INFO: renamed from: a */
    public final int f35270a;

    public /* synthetic */ u82(int i) {
        this.f35270a = i;
    }

    /* JADX INFO: renamed from: a */
    public static void m10658a(int i) {
        if (i > 0) {
            return;
        }
        fr2.m3618q("px must be > 0.");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u82) {
            return this.f35270a == ((u82) obj).f35270a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f35270a);
    }

    public final String toString() {
        return tc5.m10168k(this.f35270a, "Pixels(px=", ")");
    }
}
