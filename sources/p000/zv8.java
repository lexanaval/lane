package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zv8 {

    /* JADX INFO: renamed from: a */
    public final mx8 f43993a;

    /* JADX INFO: renamed from: b */
    public final int f43994b;

    public zv8(mx8 mx8Var, int i) {
        this.f43993a = mx8Var;
        this.f43994b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zv8)) {
            return false;
        }
        zv8 zv8Var = (zv8) obj;
        return this.f43994b == zv8Var.f43994b && this.f43993a.equals(zv8Var.f43993a);
    }

    public final int hashCode() {
        return (this.f43993a.hashCode() * 31) + this.f43994b;
    }
}
