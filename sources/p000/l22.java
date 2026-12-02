package p000;

import android.util.Log;
import android.view.ViewGroup;
import com.skiy.lane.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l22 {

    /* JADX INFO: renamed from: a */
    public final ViewGroup f18984a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f18985b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f18986c;

    /* JADX INFO: renamed from: d */
    public boolean f18987d;

    /* JADX INFO: renamed from: e */
    public boolean f18988e;

    public l22(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.f18984a = viewGroup;
        this.f18985b = new ArrayList();
        this.f18986c = new ArrayList();
    }

    /* JADX INFO: renamed from: c */
    public static final l22 m6499c(ViewGroup viewGroup, w23 w23Var) {
        viewGroup.getClass();
        w23Var.getClass();
        w23Var.m11271H().getClass();
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof l22) {
            return (l22) tag;
        }
        l22 l22Var = new l22(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, l22Var);
        return l22Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m6500a(ArrayList arrayList, boolean z) {
        if (w23.m11260J(2)) {
            Log.v("FragmentManager", "Collecting Effects");
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        if (listIterator.hasPrevious()) {
            throw null;
        }
        if (w23.m11260J(2)) {
            Log.v("FragmentManager", "Executing operations from null to null");
        }
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final void m6501b() {
        String str;
        String str2;
        if (w23.m11260J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zIsAttachedToWindow = this.f18984a.isAttachedToWindow();
        synchronized (this.f18985b) {
            m6503e();
            m6502d(this.f18985b);
            ArrayList arrayList = new ArrayList(this.f18986c);
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((mf8) obj).getClass();
            }
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList.get(i3);
                i3++;
                mf8 mf8Var = (mf8) obj2;
                if (w23.m11260J(2)) {
                    if (zIsAttachedToWindow) {
                        str2 = "";
                    } else {
                        str2 = "Container " + this.f18984a + " is not attached to window. ";
                    }
                    Log.v("FragmentManager", "SpecialEffectsController: " + str2 + "Cancelling running operation " + mf8Var);
                }
                mf8Var.m7171a(this.f18984a);
            }
            ArrayList arrayList2 = new ArrayList(this.f18985b);
            int size3 = arrayList2.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList2.get(i4);
                i4++;
                ((mf8) obj3).getClass();
            }
            int size4 = arrayList2.size();
            while (i < size4) {
                Object obj4 = arrayList2.get(i);
                i++;
                mf8 mf8Var2 = (mf8) obj4;
                if (w23.m11260J(2)) {
                    if (zIsAttachedToWindow) {
                        str = "";
                    } else {
                        str = "Container " + this.f18984a + " is not attached to window. ";
                    }
                    Log.v("FragmentManager", "SpecialEffectsController: " + str + "Cancelling pending operation " + mf8Var2);
                }
                mf8Var2.m7171a(this.f18984a);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6502d(ArrayList arrayList) {
        if (arrayList.size() > 0) {
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mf8) obj).getClass();
            xb1.m12045Y(arrayList2, null);
        }
        List listM12040T0 = xb1.m12040T0(xb1.m12046Y0(arrayList2));
        int size2 = listM12040T0.size();
        for (int i2 = 0; i2 < size2; i2++) {
            lf8 lf8Var = (lf8) listM12040T0.get(i2);
            lf8Var.getClass();
            ViewGroup viewGroup = this.f18984a;
            viewGroup.getClass();
            if (!lf8Var.f19701a) {
                lf8Var.m6814c(viewGroup);
            }
            lf8Var.f19701a = true;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m6503e() {
        ArrayList arrayList = this.f18985b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mf8) obj).getClass();
        }
    }
}
