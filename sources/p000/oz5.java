package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oz5 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f26528c;

    /* JADX INFO: renamed from: d */
    public final float f26529d;

    public oz5(float f, float f2) {
        super(3);
        this.f26528c = f;
        this.f26529d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oz5)) {
            return false;
        }
        oz5 oz5Var = (oz5) obj;
        return Float.compare(this.f26528c, oz5Var.f26528c) == 0 && Float.compare(this.f26529d, oz5Var.f26529d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f26529d) + (Float.hashCode(this.f26528c) * 31);
    }

    public final String toString() {
        return "MoveTo(x=" + this.f26528c + ", y=" + this.f26529d + ")";
    }
}
