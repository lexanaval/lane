package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mu3 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22785i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y73 f22786j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f22787k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Serializable f22788l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f22789m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f22790n;

    public /* synthetic */ mu3(zj7 zj7Var, rt6 rt6Var, y73 y73Var, boolean z, w73 w73Var) {
        this.f22788l = zj7Var;
        this.f22789m = rt6Var;
        this.f22786j = y73Var;
        this.f22787k = z;
        this.f22790n = w73Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f22785i;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f22790n;
        boolean z = this.f22787k;
        y73 y73Var = this.f22786j;
        Object obj2 = this.f22789m;
        Serializable serializable = this.f22788l;
        switch (b) {
            case 0:
                String str = (String) serializable;
                kz2 kz2Var = (kz2) obj2;
                qe8 qe8Var = (qe8) obj;
                if (z) {
                    kz2.m6429a(kz2Var);
                    if (qe8Var != null) {
                        ((u32) qe8Var).m10600a();
                    }
                    y73Var.mo37c(str);
                }
                break;
            default:
                zj7 zj7Var = (zj7) serializable;
                w73 w73Var = (w73) obj;
                fp8 fp8Var = (fp8) ((rt6) obj2);
                if (zj7Var.f43474i < (-(fp8Var.mo184b() * 24.0f))) {
                    y73Var.mo37c(Boolean.TRUE);
                } else if (zj7Var.f43474i > fp8Var.mo184b() * 48.0f) {
                    if (z) {
                        y73Var.mo37c(Boolean.FALSE);
                    } else if (w73Var != null) {
                        w73Var.mo240b();
                    }
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ mu3(boolean z, y73 y73Var, String str, kz2 kz2Var, qe8 qe8Var) {
        this.f22787k = z;
        this.f22786j = y73Var;
        this.f22788l = str;
        this.f22789m = kz2Var;
        this.f22790n = qe8Var;
    }
}
