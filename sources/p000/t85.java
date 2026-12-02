package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t85 {

    /* JADX INFO: renamed from: b */
    public static final xk7 f33531b = new xk7("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: c */
    public static final xk7 f33532c = new xk7(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: a */
    public final String f33533a;

    public t85(String str, String str2, String str3, String[] strArr) {
        str.getClass();
        strArr.getClass();
        this.f33533a = str;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof t85) && z14.m12812k(((t85) obj).f33533a, this.f33533a);
    }

    public final int hashCode() {
        return this.f33533a.hashCode();
    }

    public final String toString() {
        return this.f33533a;
    }
}
