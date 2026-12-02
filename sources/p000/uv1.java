package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uv1 {

    /* JADX INFO: renamed from: c */
    public static final fv6 f36174c = new fv6("audio_storage_limit_bytes");

    /* JADX INFO: renamed from: a */
    public final gv1 f36175a;

    /* JADX INFO: renamed from: b */
    public final tv1 f36176b;

    public uv1(gv1 gv1Var) {
        this.f36175a = gv1Var;
        this.f36176b = new tv1(gv1Var.getData(), (byte) 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m10810a(Long l, pn1 pn1Var) {
        qv1 qv1Var;
        if (pn1Var instanceof qv1) {
            qv1Var = (qv1) pn1Var;
            int i = qv1Var.f29384n;
            if ((i & Integer.MIN_VALUE) != 0) {
                qv1Var.f29384n = i - Integer.MIN_VALUE;
            } else {
                qv1Var = new qv1(this, pn1Var);
            }
        } else {
            qv1Var = new qv1(this, pn1Var);
        }
        Object obj = qv1Var.f29382l;
        int i2 = qv1Var.f29384n;
        nn1 nn1Var = null;
        if (i2 == 0) {
            yy4.m12769w(obj);
            if (l != null && l.longValue() <= 0) {
                fr2.m3618q("Failed requirement.");
                return null;
            }
            C0905yd c0905yd = new C0905yd(l, nn1Var, (byte) 10);
            qv1Var.f29384n = 1;
            Object objM3733T = fy4.m3733T(this.f36175a, c0905yd, qv1Var);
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
