package p000;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hn7 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static void m4625a(Activity activity, dn4 dn4Var) {
        dn4Var.getClass();
        if (activity instanceof mn4) {
            qn4 qn4VarMo1185g = ((mn4) activity).mo1185g();
            if (qn4VarMo1185g instanceof qn4) {
                qn4VarMo1185g.m8803d(dn4Var);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m4626b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            jn7.C0359a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new jn7.C0359a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new jn7(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
