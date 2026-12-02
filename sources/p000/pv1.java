package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pv1 {

    /* JADX INFO: renamed from: c */
    public static final fv6 f27906c = new fv6("audio_quality_auto_enabled");

    /* JADX INFO: renamed from: d */
    public static final fv6 f27907d = new fv6("audio_quality_manual_choice");

    /* JADX INFO: renamed from: e */
    public static final fv6 f27908e = new fv6("audio_quality_mobile");

    /* JADX INFO: renamed from: f */
    public static final fv6 f27909f = new fv6("audio_quality_wifi");

    /* JADX INFO: renamed from: g */
    public static final fv6 f27910g = new fv6("audio_quality_download");

    /* JADX INFO: renamed from: h */
    public static final fv6 f27911h = new fv6("audio_quality_download_wifi");

    /* JADX INFO: renamed from: i */
    public static final fv6 f27912i = new fv6("audio_quality_motion");

    /* JADX INFO: renamed from: a */
    public final gv1 f27913a;

    /* JADX INFO: renamed from: b */
    public final ov1 f27914b;

    public pv1(gv1 gv1Var) {
        this.f27913a = gv1Var;
        this.f27914b = new ov1(gv1Var.getData(), this, (byte) 0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static r90 m8509a(String str, r90 r90Var) {
        if (str == null) {
            return r90Var;
        }
        switch (str.hashCode()) {
            case -1919475908:
                if (str.equals("lossless")) {
                    return r90.f30162l;
                }
                return null;
            case 3202466:
                if (str.equals("high")) {
                    return r90.f30161k;
                }
                return null;
            case 93508654:
                if (str.equals("basic")) {
                    return r90.f30159i;
                }
                return null;
            case 1312628413:
                if (str.equals("standard")) {
                    return r90.f30160j;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m8510b(r90 r90Var) {
        int i = r90Var == null ? -1 : kv1.f18613a[r90Var.ordinal()];
        if (i == -1) {
            return "auto";
        }
        if (i == 1) {
            return "basic";
        }
        if (i == 2) {
            return "standard";
        }
        if (i == 3) {
            return "high";
        }
        if (i == 4) {
            return "lossless";
        }
        fr2.m3615n();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m8511c(s90 s90Var, pn1 pn1Var) {
        lv1 lv1Var;
        if (pn1Var instanceof lv1) {
            lv1Var = (lv1) pn1Var;
            int i = lv1Var.f20415n;
            if ((i & Integer.MIN_VALUE) != 0) {
                lv1Var.f20415n = i - Integer.MIN_VALUE;
            } else {
                lv1Var = new lv1(this, pn1Var);
            }
        } else {
            lv1Var = new lv1(this, pn1Var);
        }
        Object obj = lv1Var.f20413l;
        int i2 = lv1Var.f20415n;
        nn1 nn1Var = null;
        if (i2 == 0) {
            yy4.m12769w(obj);
            C0872xh c0872xh = new C0872xh((Object) this, (Object) s90Var, nn1Var, (byte) 6);
            lv1Var.f20415n = 1;
            Object objM3733T = fy4.m3733T(this.f27913a, c0872xh, lv1Var);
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
