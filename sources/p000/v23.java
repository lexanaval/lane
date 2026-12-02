package p000;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v23 implements t23 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ w23 f36449a;

    public v23(w23 w23Var) {
        this.f36449a = w23Var;
    }

    @Override // p000.t23
    /* JADX INFO: renamed from: a */
    public final boolean mo2907a(ArrayList arrayList, ArrayList arrayList2) {
        boolean zM11277R;
        w23 w23Var = this.f36449a;
        ArrayList arrayList3 = w23Var.f38016n;
        if (w23.m11260J(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + w23Var.f38003a);
        }
        if (w23Var.f38006d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            zM11277R = false;
        } else {
            ArrayList arrayList4 = w23Var.f38006d;
            ei0 ei0Var = (ei0) arrayList4.get(arrayList4.size() - 1);
            w23Var.f38010h = ei0Var;
            ArrayList arrayList5 = ei0Var.f7707a;
            int size = arrayList5.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList5.get(i);
                i++;
                j23 j23Var = ((g33) obj).f10434b;
                if (j23Var != null) {
                    j23Var.f15601u = true;
                }
            }
            zM11277R = w23Var.m11277R(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(w23.m11259E((ei0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 != null) {
                    px7.m8567c();
                    return false;
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw null;
                }
            }
        }
        return zM11277R;
    }
}
