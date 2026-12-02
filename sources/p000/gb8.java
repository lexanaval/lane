package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gb8 {

    /* JADX INFO: renamed from: c */
    public static final gb8 f10830c = new gb8(-1, -1);

    /* JADX INFO: renamed from: a */
    public final int f10831a;

    /* JADX INFO: renamed from: b */
    public final int f10832b;

    static {
        new gb8(0, 0);
        String str = fh9.f9454a;
    }

    public gb8(int i, int i2) {
        du4.m2555o((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
        this.f10831a = i;
        this.f10832b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof gb8) {
            gb8 gb8Var = (gb8) obj;
            if (this.f10831a == gb8Var.f10831a && this.f10832b == gb8Var.f10832b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f10831a;
        return this.f10832b ^ ((i << 16) | (i >>> 16));
    }

    public final String toString() {
        return this.f10831a + "x" + this.f10832b;
    }
}
