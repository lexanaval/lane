package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fh0 {

    /* JADX INFO: renamed from: a */
    public final int f9416a;

    /* JADX INFO: renamed from: b */
    public final String f9417b;

    /* JADX INFO: renamed from: c */
    public final float f9418c;

    /* JADX INFO: renamed from: d */
    public final String f9419d;

    public fh0(float f, int i, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f9416a = i;
        this.f9417b = str;
        this.f9418c = f;
        this.f9419d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fh0)) {
            return false;
        }
        fh0 fh0Var = (fh0) obj;
        return this.f9416a == fh0Var.f9416a && z14.m12812k(this.f9417b, fh0Var.f9417b) && Float.compare(this.f9418c, fh0Var.f9418c) == 0 && z14.m12812k(this.f9419d, fh0Var.f9419d);
    }

    public final int hashCode() {
        return this.f9419d.hashCode() + ml1.m7213a(this.f9418c, wv8.m11684c(Integer.hashCode(this.f9416a) * 31, this.f9417b, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7226n = ml1.m7226n(this.f9416a, "AvatarSlotVisual(slot=", ", url=", this.f9417b, ", rotationDegrees=");
        sbM7226n.append(this.f9418c);
        sbM7226n.append(", title=");
        sbM7226n.append(this.f9419d);
        sbM7226n.append(")");
        return sbM7226n.toString();
    }
}
