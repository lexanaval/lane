package p000;

import android.view.View;
import com.skiy.lane.R;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ps4 {

    /* JADX INFO: renamed from: a */
    public static final we2 f27773a = new we2(new xr4(5), (byte) 0);

    /* JADX INFO: renamed from: a */
    public static lj5 m8492a(k93 k93Var) {
        lj5 lj5Var;
        lj5 lj5Var2 = (lj5) k93Var.m6078j(f27773a);
        if (lj5Var2 != null) {
            k93Var.m6065c0(950834231);
            k93Var.m6090p(false);
            return lj5Var2;
        }
        k93Var.m6065c0(950836184);
        View view = (View) k93Var.m6078j(AbstractC0097ck.f4517f);
        view.getClass();
        while (true) {
            lj5Var = null;
            if (view == null) {
                break;
            }
            Object tag = view.getTag(R.id.view_tree_navigation_event_dispatcher_owner);
            lj5 lj5Var3 = tag instanceof lj5 ? (lj5) tag : null;
            if (lj5Var3 != null) {
                lj5Var = lj5Var3;
                break;
            }
            Object objM5864l = jt4.m5864l(view);
            view = objM5864l instanceof View ? (View) objM5864l : null;
        }
        k93Var.m6090p(false);
        return lj5Var;
    }
}
