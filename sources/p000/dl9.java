package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dl9 {

    /* JADX INFO: renamed from: a */
    public final float f6350a;

    /* JADX INFO: renamed from: b */
    public final float f6351b;

    public dl9(float f, float f2) {
        this.f6350a = f;
        this.f6351b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dl9)) {
            return false;
        }
        dl9 dl9Var = (dl9) obj;
        return Float.compare(this.f6350a, dl9Var.f6350a) == 0 && Float.compare(this.f6351b, dl9Var.f6351b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6351b) + (Float.hashCode(this.f6350a) * 31);
    }

    public final String toString() {
        return "WaveArtworkSlot(x=" + this.f6350a + ", y=" + this.f6351b + ")";
    }
}
