package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ls0 {
    public static final ks0 Companion = new ks0();

    /* JADX INFO: renamed from: o */
    public static final kf4[] f20303o;

    /* JADX INFO: renamed from: a */
    public final int f20304a;

    /* JADX INFO: renamed from: b */
    public final String f20305b;

    /* JADX INFO: renamed from: c */
    public final String f20306c;

    /* JADX INFO: renamed from: d */
    public final double f20307d;

    /* JADX INFO: renamed from: e */
    public final List f20308e;

    /* JADX INFO: renamed from: f */
    public final List f20309f;

    /* JADX INFO: renamed from: g */
    public final wk0 f20310g;

    /* JADX INFO: renamed from: h */
    public final tk0 f20311h;

    /* JADX INFO: renamed from: i */
    public final double f20312i;

    /* JADX INFO: renamed from: j */
    public final bq0 f20313j;

    /* JADX INFO: renamed from: k */
    public final xi0 f20314k;

    /* JADX INFO: renamed from: l */
    public final cu0 f20315l;

    /* JADX INFO: renamed from: m */
    public final String f20316m;

    /* JADX INFO: renamed from: n */
    public final boolean f20317n;

    static {
        gp0 gp0Var = new gp0((byte) 7);
        hj4 hj4Var = hj4.f12910j;
        f20303o = new kf4[]{null, null, null, null, o99.m7840K(hj4Var, gp0Var), o99.m7840K(hj4Var, new gp0((byte) 8)), null, null, null, null, null, null, null};
    }

    public /* synthetic */ ls0(int i, int i2, String str, String str2, double d, List list, List list2, wk0 wk0Var, tk0 tk0Var, double d2, bq0 bq0Var, xi0 xi0Var, cu0 cu0Var, String str3) {
        if (4095 != (i & 4095)) {
            s85.m9651F(i, 4095, js0.f16728a.mo24e());
            throw null;
        }
        this.f20304a = i2;
        this.f20305b = str;
        this.f20306c = str2;
        this.f20307d = d;
        this.f20308e = list;
        this.f20309f = list2;
        this.f20310g = wk0Var;
        this.f20311h = tk0Var;
        this.f20312i = d2;
        this.f20313j = bq0Var;
        this.f20314k = xi0Var;
        this.f20315l = cu0Var;
        if ((i & 4096) == 0) {
            this.f20316m = null;
        } else {
            this.f20316m = str3;
        }
        this.f20317n = false;
    }

    /* JADX INFO: renamed from: a */
    public static ls0 m6988a(ls0 ls0Var, double d, int i) {
        int i2 = ls0Var.f20304a;
        String str = ls0Var.f20305b;
        String str2 = ls0Var.f20306c;
        double d2 = ls0Var.f20307d;
        List list = ls0Var.f20308e;
        List list2 = ls0Var.f20309f;
        wk0 wk0Var = ls0Var.f20310g;
        tk0 tk0Var = ls0Var.f20311h;
        double d3 = (i & 256) != 0 ? ls0Var.f20312i : d;
        bq0 bq0Var = ls0Var.f20313j;
        double d4 = d3;
        xi0 xi0Var = ls0Var.f20314k;
        cu0 cu0Var = ls0Var.f20315l;
        String str3 = (i & 4096) != 0 ? ls0Var.f20316m : null;
        boolean z = (i & 8192) != 0 ? ls0Var.f20317n : true;
        ls0Var.getClass();
        str.getClass();
        str2.getClass();
        list.getClass();
        list2.getClass();
        wk0Var.getClass();
        tk0Var.getClass();
        bq0Var.getClass();
        xi0Var.getClass();
        cu0Var.getClass();
        return new ls0(i2, str, str2, d2, list, list2, wk0Var, tk0Var, d4, bq0Var, xi0Var, cu0Var, str3, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ls0)) {
            return false;
        }
        ls0 ls0Var = (ls0) obj;
        return this.f20304a == ls0Var.f20304a && z14.m12812k(this.f20305b, ls0Var.f20305b) && z14.m12812k(this.f20306c, ls0Var.f20306c) && Double.compare(this.f20307d, ls0Var.f20307d) == 0 && z14.m12812k(this.f20308e, ls0Var.f20308e) && z14.m12812k(this.f20309f, ls0Var.f20309f) && z14.m12812k(this.f20310g, ls0Var.f20310g) && z14.m12812k(this.f20311h, ls0Var.f20311h) && Double.compare(this.f20312i, ls0Var.f20312i) == 0 && z14.m12812k(this.f20313j, ls0Var.f20313j) && z14.m12812k(this.f20314k, ls0Var.f20314k) && z14.m12812k(this.f20315l, ls0Var.f20315l) && z14.m12812k(this.f20316m, ls0Var.f20316m) && this.f20317n == ls0Var.f20317n;
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c((this.f20313j.hashCode() + ((Double.hashCode(this.f20312i) + ((this.f20311h.hashCode() + ((this.f20310g.hashCode() + wv8.m11682a(wv8.m11682a((Double.hashCode(this.f20307d) + wv8.m11684c(wv8.m11684c(Integer.hashCode(this.f20304a) * 31, this.f20305b, 31), this.f20306c, 31)) * 31, 31, this.f20308e), 31, this.f20309f)) * 31)) * 31)) * 31)) * 31, this.f20314k.f40341a, 31), this.f20315l.f5098a, 31);
        String str = this.f20316m;
        return Boolean.hashCode(this.f20317n) + ((iM11684c + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbM7226n = ml1.m7226n(this.f20304a, "BadgeRenderConfig(schemaVersion=", ", renderPresetId=", this.f20305b, ", coordinateSystem=");
        sbM7226n.append(this.f20306c);
        sbM7226n.append(", normalizedMaxDimension=");
        sbM7226n.append(this.f20307d);
        sbM7226n.append(", pivot=");
        sbM7226n.append(this.f20308e);
        sbM7226n.append(", initialRotationQuaternion=");
        sbM7226n.append(this.f20309f);
        sbM7226n.append(", camera=");
        sbM7226n.append(this.f20310g);
        sbM7226n.append(", background=");
        sbM7226n.append(this.f20311h);
        sbM7226n.append(", exposure=");
        sbM7226n.append(this.f20312i);
        sbM7226n.append(", interaction=");
        sbM7226n.append(this.f20313j);
        sbM7226n.append(", animation=");
        sbM7226n.append(this.f20314k);
        sbM7226n.append(", serialPresentation=");
        sbM7226n.append(this.f20315l);
        sbM7226n.append(", accentColorSrgb=");
        sbM7226n.append(this.f20316m);
        sbM7226n.append(", neutralStudioLighting=");
        return tc5.m10174q(sbM7226n, this.f20317n, ")");
    }

    public ls0(int i, String str, String str2, double d, List list, List list2, wk0 wk0Var, tk0 tk0Var, double d2, bq0 bq0Var, xi0 xi0Var, cu0 cu0Var, String str3, boolean z) {
        this.f20304a = i;
        this.f20305b = str;
        this.f20306c = str2;
        this.f20307d = d;
        this.f20308e = list;
        this.f20309f = list2;
        this.f20310g = wk0Var;
        this.f20311h = tk0Var;
        this.f20312i = d2;
        this.f20313j = bq0Var;
        this.f20314k = xi0Var;
        this.f20315l = cu0Var;
        this.f20316m = str3;
        this.f20317n = z;
    }
}
