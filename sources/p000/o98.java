package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o98 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0181et f25030a;

    /* JADX INFO: renamed from: b */
    public final List f25031b;

    /* JADX INFO: renamed from: c */
    public final List f25032c;

    /* JADX INFO: renamed from: d */
    public final float f25033d;

    public o98(InterfaceC0181et interfaceC0181et, List list, List list2, float f) {
        this.f25030a = interfaceC0181et;
        this.f25031b = list;
        this.f25032c = list2;
        this.f25033d = f;
    }

    /* JADX INFO: renamed from: a */
    public static o98 m7829a(o98 o98Var, ay3 ay3Var, List list, float f, int i) {
        o98Var.getClass();
        o98Var.getClass();
        if ((i & 8) != 0) {
            list = o98Var.f25031b;
        }
        List list2 = o98Var.f25032c;
        o98Var.getClass();
        return new o98(ay3Var, list, list2, f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o98)) {
            return false;
        }
        o98 o98Var = (o98) obj;
        return this.f25030a.equals(o98Var.f25030a) && this.f25031b.equals(o98Var.f25031b) && this.f25032c.equals(o98Var.f25032c) && gb2.m3991c(this.f25033d, o98Var.f25033d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f25033d) + wv8.m11682a(wv8.m11682a(((((this.f25030a.hashCode() * 31) + 6) * 31) + 1097859072) * 31, 31, this.f25031b), 31, this.f25032c);
    }

    public final String toString() {
        return "ShimmerTheme(animationSpec=" + this.f25030a + ", blendMode=" + ((Object) l14.m6452G(6)) + ", rotation=15.0, shaderColors=" + this.f25031b + ", shaderColorStops=" + this.f25032c + ", shimmerWidth=" + ((Object) gb2.m3992d(this.f25033d)) + ')';
    }
}
