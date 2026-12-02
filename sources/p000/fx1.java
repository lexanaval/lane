package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fx1 {

    /* JADX INFO: renamed from: c */
    public static final fv6 f10181c = new fv6("playback_crossfade_enabled");

    /* JADX INFO: renamed from: d */
    public static final fv6 f10182d = new fv6("playback_crossfade_duration_ms");

    /* JADX INFO: renamed from: e */
    public static final fv6 f10183e = new fv6("playback_mono_enabled");

    /* JADX INFO: renamed from: f */
    public static final fv6 f10184f = new fv6("playback_normalization_enabled");

    /* JADX INFO: renamed from: a */
    public final gv1 f10185a;

    /* JADX INFO: renamed from: b */
    public final tv1 f10186b;

    public fx1(gv1 gv1Var) {
        this.f10185a = gv1Var;
        this.f10186b = new tv1(gv1Var.getData(), (byte) 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m3708a(v56 v56Var, pn1 pn1Var) {
        cx1 cx1Var;
        if (pn1Var instanceof cx1) {
            cx1Var = (cx1) pn1Var;
            int i = cx1Var.f5233n;
            if ((i & Integer.MIN_VALUE) != 0) {
                cx1Var.f5233n = i - Integer.MIN_VALUE;
            } else {
                cx1Var = new cx1(this, pn1Var);
            }
        } else {
            cx1Var = new cx1(this, pn1Var);
        }
        Object obj = cx1Var.f5231l;
        int i2 = cx1Var.f5233n;
        nn1 nn1Var = null;
        if (i2 == 0) {
            yy4.m12769w(obj);
            C0905yd c0905yd = new C0905yd(v56Var, nn1Var, (byte) 14);
            cx1Var.f5233n = 1;
            Object objM3733T = fy4.m3733T(this.f10185a, c0905yd, cx1Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM3733T == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9.f5870a;
    }
}
