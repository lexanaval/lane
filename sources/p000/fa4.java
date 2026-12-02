package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fa4 {

    /* JADX INFO: renamed from: a */
    public final km3 f9073a;

    public /* synthetic */ fa4(km3 km3Var) {
        this.f9073a = km3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static Object m3366a(km3 km3Var, cl5 cl5Var, m83 m83Var, nn1 nn1Var) throws Throwable {
        ea4 ea4Var;
        Object obj;
        if (nn1Var instanceof ea4) {
            ea4Var = (ea4) nn1Var;
            int i = ea4Var.f7389o;
            if ((i & Integer.MIN_VALUE) != 0) {
                ea4Var.f7389o = i - Integer.MIN_VALUE;
            } else {
                ea4Var = new ea4(nn1Var);
            }
        } else {
            ea4Var = new ea4(nn1Var);
        }
        Object objM11173L = ea4Var.f7388n;
        int i2 = ea4Var.f7389o;
        Object obj2 = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(objM11173L);
            ea4Var.f7386l = (zo8) m83Var;
            ea4Var.f7387m = km3Var;
            ea4Var.f7389o = 1;
            objM11173L = vz4.m11173L(cl5Var, ea4Var);
            obj = m83Var;
            if (objM11173L != obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                yy4.m12769w(objM11173L);
                return objM11173L;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        km3Var = ea4Var.f7387m;
        Object obj3 = (m83) ea4Var.f7386l;
        yy4.m12769w(objM11173L);
        obj = obj3;
        ep3 ep3Var = new ep3((ho3) objM11173L, km3Var);
        C0177ep c0177ep = new C0177ep(obj, null, (byte) 10);
        ea4Var.f7386l = null;
        ea4Var.f7387m = null;
        ea4Var.f7389o = 2;
        Object objM3097K = ep3Var.m3097K(c0177ep, ea4Var);
        return objM3097K == obj2 ? obj2 : objM3097K;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fa4) {
            return this.f9073a == ((fa4) obj).f9073a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9073a.hashCode();
    }

    public final String toString() {
        return "KtorNetworkClient(httpClient=" + this.f9073a + ")";
    }
}
