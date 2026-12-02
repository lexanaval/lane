package p000;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@sj5("navigation")
public class wi5 extends tj5 {

    /* JADX INFO: renamed from: c */
    public final uj5 f38811c;

    public wi5(uj5 uj5Var) {
        uj5Var.getClass();
        this.f38811c = uj5Var;
    }

    @Override // p000.tj5
    /* JADX INFO: renamed from: d */
    public final void mo7448d(List list, ej5 ej5Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bi5 bi5Var = (bi5) it.next();
            qi5 qi5Var = bi5Var.f2691j;
            qi5Var.getClass();
            ti5 ti5Var = (ti5) qi5Var;
            C0628qx c0628qx = ti5Var.f28868j;
            ck7 ck7Var = new ck7();
            ck7Var.f4584i = bi5Var.f2697p.m2931a();
            C0617qm c0617qm = ti5Var.f33996n;
            int i = c0617qm.f28969a;
            String str = (String) c0617qm.f28973e;
            if (i == 0 && str == null) {
                c0628qx.getClass();
                String strValueOf = String.valueOf(c0628qx.f29492a);
                strValueOf.getClass();
                if (((ti5) c0617qm.f28970b).f28868j.f29492a == 0) {
                    strValueOf = "the root navigation";
                }
                b85.m935d("no start destination defined via app:startDestination for ".concat(strValueOf));
                return;
            }
            qi5 qi5VarM8751b = str != null ? c0617qm.m8751b(str, false) : (qi5) j15.m5455k((jf8) c0617qm.f28971c, i);
            if (qi5VarM8751b == null) {
                String strValueOf2 = (String) c0617qm.f28972d;
                if (strValueOf2 == null) {
                    strValueOf2 = (String) c0617qm.f28973e;
                    if (strValueOf2 == null) {
                        strValueOf2 = String.valueOf(c0617qm.f28969a);
                    }
                    c0617qm.f28972d = strValueOf2;
                }
                strValueOf2.getClass();
                fr2.m3618q(ml1.m7224l("navigation destination ", strValueOf2, " is not a direct child of this NavGraph"));
                return;
            }
            C0628qx c0628qx2 = qi5VarM8751b.f28868j;
            if (str != null) {
                if (!str.equals((String) c0628qx2.f29496e)) {
                    pi5 pi5VarM9010c = c0628qx2.m9010c(str);
                    Bundle bundle = pi5VarM9010c != null ? pi5VarM9010c.f27344j : null;
                    if (bundle != null && !bundle.isEmpty()) {
                        Bundle bundleM2493l = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
                        bundleM2493l.putAll(bundle);
                        Bundle bundle2 = (Bundle) ck7Var.f4584i;
                        if (bundle2 != null) {
                            bundleM2493l.putAll(bundle2);
                        }
                        ck7Var.f4584i = bundleM2493l;
                    }
                }
                if (qi5VarM8751b.m8724c().isEmpty()) {
                    continue;
                } else {
                    ArrayList arrayListM9524w = s05.m9524w(qi5VarM8751b.m8724c(), new C0020aj(ck7Var, (byte) 3));
                    if (!arrayListM9524w.isEmpty()) {
                        b85.m940i("Cannot navigate to startDestination ", qi5VarM8751b, ". Missing required arguments [", arrayListM9524w, 93);
                        return;
                    }
                }
            }
            this.f38811c.m10724b(qi5VarM8751b.f28867i).mo7448d(zl5.m13004D(m10322b().m4106b(qi5VarM8751b, qi5VarM8751b.m8723a((Bundle) ck7Var.f4584i))), ej5Var);
        }
    }

    @Override // p000.tj5
    /* JADX INFO: renamed from: g */
    public ti5 mo7447a() {
        return new ti5(this);
    }
}
