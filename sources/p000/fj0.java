package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class fj0 {
    public static final ej0 Companion = new ej0();

    /* JADX INFO: renamed from: i */
    public static final kf4[] f9490i = {null, null, null, null, o99.m7840K(hj4.f12910j, new u50((byte) 18)), null, null, null};

    /* JADX INFO: renamed from: a */
    public final int f9491a;

    /* JADX INFO: renamed from: b */
    public final String f9492b;

    /* JADX INFO: renamed from: c */
    public final int f9493c;

    /* JADX INFO: renamed from: d */
    public final String f9494d;

    /* JADX INFO: renamed from: e */
    public final List f9495e;

    /* JADX INFO: renamed from: f */
    public final cj0 f9496f;

    /* JADX INFO: renamed from: g */
    public final cj0 f9497g;

    /* JADX INFO: renamed from: h */
    public final ls0 f9498h;

    public /* synthetic */ fj0(int i, int i2, String str, int i3, String str2, List list, cj0 cj0Var, cj0 cj0Var2, ls0 ls0Var) {
        if (255 != (i & 255)) {
            s85.m9651F(i, 255, dj0.f6237a.mo24e());
            throw null;
        }
        this.f9491a = i2;
        this.f9492b = str;
        this.f9493c = i3;
        this.f9494d = str2;
        this.f9495e = list;
        this.f9496f = cj0Var;
        this.f9497g = cj0Var2;
        this.f9498h = ls0Var;
    }

    /* JADX INFO: renamed from: a */
    public static fj0 m3544a(fj0 fj0Var, ls0 ls0Var) {
        int i = fj0Var.f9491a;
        String str = fj0Var.f9492b;
        int i2 = fj0Var.f9493c;
        String str2 = fj0Var.f9494d;
        List list = fj0Var.f9495e;
        cj0 cj0Var = fj0Var.f9496f;
        cj0 cj0Var2 = fj0Var.f9497g;
        fj0Var.getClass();
        str.getClass();
        str2.getClass();
        list.getClass();
        cj0Var.getClass();
        cj0Var2.getClass();
        return new fj0(i, str, i2, str2, list, cj0Var, cj0Var2, ls0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fj0)) {
            return false;
        }
        fj0 fj0Var = (fj0) obj;
        return this.f9491a == fj0Var.f9491a && z14.m12812k(this.f9492b, fj0Var.f9492b) && this.f9493c == fj0Var.f9493c && z14.m12812k(this.f9494d, fj0Var.f9494d) && z14.m12812k(this.f9495e, fj0Var.f9495e) && z14.m12812k(this.f9496f, fj0Var.f9496f) && z14.m12812k(this.f9497g, fj0Var.f9497g) && z14.m12812k(this.f9498h, fj0Var.f9498h);
    }

    public final int hashCode() {
        return this.f9498h.hashCode() + ((this.f9497g.hashCode() + ((this.f9496f.hashCode() + wv8.m11682a(wv8.m11684c(tc5.m10160c(this.f9493c, wv8.m11684c(Integer.hashCode(this.f9491a) * 31, this.f9492b, 31), 31), this.f9494d, 31), 31, this.f9495e)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM7226n = ml1.m7226n(this.f9491a, "BadgeAssetManifest(schemaVersion=", ", assetId=", this.f9492b, ", version=");
        sbM7226n.append(this.f9493c);
        sbM7226n.append(", rendererProfileVersion=");
        sbM7226n.append(this.f9494d);
        sbM7226n.append(", variants=");
        sbM7226n.append(this.f9495e);
        sbM7226n.append(", thumbnail=");
        sbM7226n.append(this.f9496f);
        sbM7226n.append(", poster=");
        sbM7226n.append(this.f9497g);
        sbM7226n.append(", renderConfig=");
        sbM7226n.append(this.f9498h);
        sbM7226n.append(")");
        return sbM7226n.toString();
    }

    public fj0(int i, String str, int i2, String str2, List list, cj0 cj0Var, cj0 cj0Var2, ls0 ls0Var) {
        this.f9491a = i;
        this.f9492b = str;
        this.f9493c = i2;
        this.f9494d = str2;
        this.f9495e = list;
        this.f9496f = cj0Var;
        this.f9497g = cj0Var2;
        this.f9498h = ls0Var;
    }
}
