package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oy2 {

    /* JADX INFO: renamed from: a */
    public boolean f26483a;

    /* JADX INFO: renamed from: b */
    public boolean f26484b;

    public oy2(boolean z, boolean z2) {
        this.f26483a = z;
        this.f26484b = z2;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m8235a(u54 u54Var, String str) {
        Object obj = u54Var.get(str);
        y54 y54Var = obj instanceof y54 ? (y54) obj : null;
        if (y54Var != null) {
            return z14.m12812k(c54.m1589e(y54Var), Boolean.TRUE);
        }
        return false;
    }
}
