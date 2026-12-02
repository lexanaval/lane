package p000;

import android.content.res.Configuration;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class go7 {
    /* JADX INFO: renamed from: a */
    public static fo7 m4219a(k93 k93Var) {
        i42 i42Var;
        k93Var.m6065c0(1808039825);
        at4 at4VarM1318a = i46.f13744a.m7926y().m1318a();
        boolean z = (((Configuration) k93Var.m6078j(AbstractC0097ck.f4512a)).uiMode & 48) == 32;
        e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
        boolean zM6070f = k93Var.m6070f(at4VarM1318a) | k93Var.m6072g(z) | k93Var.m6070f(e42Var);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            Locale locale = at4VarM1318a.f1636a;
            rd4 rd4Var = new rd4(locale.getLanguage());
            tx7 tx7Var = new tx7(locale.getScript());
            zk7 zk7Var = new zk7(locale.getCountry());
            wx8.f39432i.getClass();
            wx8 wx8Var = z ? wx8.f39434k : wx8.f39433j;
            float fMo184b = e42Var.mo184b();
            i42.f13707j.getClass();
            double d = fMo184b;
            if (d <= 0.75d) {
                i42Var = i42.f13708k;
            } else if (d <= 1.0d) {
                i42Var = i42.f13709l;
            } else if (d <= 1.5d) {
                i42Var = i42.f13710m;
            } else if (d <= 2.0d) {
                i42Var = i42.f13711n;
            } else {
                i42Var = d <= 3.0d ? i42.f13712o : i42.f13713p;
            }
            Object fo7Var = new fo7(rd4Var, tx7Var, zk7Var, wx8Var, i42Var);
            k93Var.m6083l0(fo7Var);
            objM6051Q = fo7Var;
        }
        fo7 fo7Var2 = (fo7) objM6051Q;
        k93Var.m6090p(false);
        return fo7Var2;
    }
}
