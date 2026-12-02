package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b80 {

    /* JADX INFO: renamed from: a */
    public static final b80 f2236a = new b80();

    /* JADX INFO: renamed from: a */
    public final boolean m930a(Object obj, Object obj2) {
        if (this == obj2) {
            return true;
        }
        if (!(obj instanceof br3) || !(obj2 instanceof br3)) {
            return z14.m12812k(obj, obj2);
        }
        br3 br3Var = (br3) obj;
        br3 br3Var2 = (br3) obj2;
        return z14.m12812k(br3Var.f3157a, br3Var2.f3157a) && z14.m12812k(br3Var.f3158b, br3Var2.f3158b) && br3Var.f3160d.equals(br3Var2.f3160d) && z14.m12812k(br3Var.f3161e, br3Var2.f3161e) && z14.m12812k(br3Var.f3170n, br3Var2.f3170n) && br3Var.f3171o == br3Var2.f3171o && br3Var.f3172p == br3Var2.f3172p;
    }

    /* JADX INFO: renamed from: b */
    public final int m931b(Object obj) {
        if (!(obj instanceof br3)) {
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }
        br3 br3Var = (br3) obj;
        int iM10162e = tc5.m10162e(br3Var.f3160d, (br3Var.f3158b.hashCode() + (br3Var.f3157a.hashCode() * 31)) * 961, 31);
        String str = br3Var.f3161e;
        return br3Var.f3172p.hashCode() + ((br3Var.f3171o.hashCode() + ((br3Var.f3170n.hashCode() + ((iM10162e + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AsyncImageModelEqualityDelegate.Default";
    }
}
