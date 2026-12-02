package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s41 {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ int f31538n = 0;

    /* JADX INFO: renamed from: a */
    public final boolean f31539a;

    /* JADX INFO: renamed from: b */
    public final boolean f31540b;

    /* JADX INFO: renamed from: c */
    public final int f31541c;

    /* JADX INFO: renamed from: d */
    public final int f31542d;

    /* JADX INFO: renamed from: e */
    public final boolean f31543e;

    /* JADX INFO: renamed from: f */
    public final boolean f31544f;

    /* JADX INFO: renamed from: g */
    public final boolean f31545g;

    /* JADX INFO: renamed from: h */
    public final int f31546h;

    /* JADX INFO: renamed from: i */
    public final int f31547i;

    /* JADX INFO: renamed from: j */
    public final boolean f31548j;

    /* JADX INFO: renamed from: k */
    public final boolean f31549k;

    /* JADX INFO: renamed from: l */
    public final boolean f31550l;

    /* JADX INFO: renamed from: m */
    public String f31551m;

    static {
        C0769up c0769up = re2.f30351j;
        ve2 ve2Var = ve2.SECONDS;
        long jM9264j = re2.m9264j(C0823w5.m11359V(Integer.MAX_VALUE, ve2Var), ve2Var);
        if (jM9264j >= 0) {
            return;
        }
        fr2.m3611j(ml1.m7221i(jM9264j, "maxStale < 0: "));
    }

    public s41(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.f31539a = z;
        this.f31540b = z2;
        this.f31541c = i;
        this.f31542d = i2;
        this.f31543e = z3;
        this.f31544f = z4;
        this.f31545g = z5;
        this.f31546h = i3;
        this.f31547i = i4;
        this.f31548j = z6;
        this.f31549k = z7;
        this.f31550l = z8;
        this.f31551m = str;
    }

    public final String toString() {
        String str = this.f31551m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f31539a) {
            sb.append("no-cache, ");
        }
        if (this.f31540b) {
            sb.append("no-store, ");
        }
        int i = this.f31541c;
        if (i != -1) {
            sb.append("max-age=");
            sb.append(i);
            sb.append(", ");
        }
        int i2 = this.f31542d;
        if (i2 != -1) {
            sb.append("s-maxage=");
            sb.append(i2);
            sb.append(", ");
        }
        if (this.f31543e) {
            sb.append("private, ");
        }
        if (this.f31544f) {
            sb.append("public, ");
        }
        if (this.f31545g) {
            sb.append("must-revalidate, ");
        }
        int i3 = this.f31546h;
        if (i3 != -1) {
            sb.append("max-stale=");
            sb.append(i3);
            sb.append(", ");
        }
        int i4 = this.f31547i;
        if (i4 != -1) {
            sb.append("min-fresh=");
            sb.append(i4);
            sb.append(", ");
        }
        if (this.f31548j) {
            sb.append("only-if-cached, ");
        }
        if (this.f31549k) {
            sb.append("no-transform, ");
        }
        if (this.f31550l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length()).getClass();
        String string = sb.toString();
        this.f31551m = string;
        return string;
    }
}
