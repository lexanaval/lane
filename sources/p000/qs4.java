package p000;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import com.skiy.lane.R;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qs4 {

    /* JADX INFO: renamed from: a */
    public static final we2 f29288a = new we2(new xr4(6), (byte) 0);

    /* JADX INFO: renamed from: a */
    public static vr5 m8926a(k93 k93Var) {
        vr5 vr5Var = (vr5) k93Var.m6078j(f29288a);
        Object obj = null;
        if (vr5Var == null) {
            k93Var.m6065c0(1208426157);
            View view = (View) k93Var.m6078j(AbstractC0097ck.f4517f);
            view.getClass();
            while (true) {
                if (view == null) {
                    vr5Var = null;
                    break;
                }
                Object tag = view.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                vr5 vr5Var2 = tag instanceof vr5 ? (vr5) tag : null;
                if (vr5Var2 != null) {
                    vr5Var = vr5Var2;
                    break;
                }
                Object objM5864l = jt4.m5864l(view);
                view = objM5864l instanceof View ? (View) objM5864l : null;
            }
        } else {
            k93Var.m6065c0(1208423708);
        }
        k93Var.m6090p(false);
        if (vr5Var != null) {
            k93Var.m6065c0(1208423789);
            k93Var.m6090p(false);
            return vr5Var;
        }
        k93Var.m6065c0(1208428160);
        for (Context baseContext = (Context) k93Var.m6078j(AbstractC0097ck.f4513b); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof vr5) {
                obj = baseContext;
                break;
            }
        }
        vr5 vr5Var3 = (vr5) obj;
        k93Var.m6090p(false);
        return vr5Var3;
    }
}
