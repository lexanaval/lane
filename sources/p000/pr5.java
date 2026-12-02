package p000;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pr5 extends mj5 {

    /* JADX INFO: renamed from: d */
    public final wh0 f27737d;

    /* JADX INFO: renamed from: e */
    public boolean f27738e;

    public pr5(wh0 wh0Var, qr5 qr5Var) {
        boolean z = wh0Var.f38723b;
        this.f22316a = qr5Var;
        this.f22317b = z;
        this.f27737d = wh0Var;
        this.f27738e = true;
    }

    @Override // p000.mj5
    /* JADX INFO: renamed from: a */
    public final void mo7204a() {
        wh0 wh0Var = this.f27737d;
        switch (wh0Var.f38725d) {
            case 0:
                ((AbstractC0375k2) wh0Var.f38726e).mo2914U0();
                break;
            case 1:
                w23 w23Var = (w23) wh0Var.f38726e;
                if (w23.m11260J(3)) {
                    Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + w23Var);
                }
                if (w23.m11260J(3)) {
                    Log.d("FragmentManager", "cancelBackStackTransition for transition " + w23Var.f38010h);
                }
                ei0 ei0Var = w23Var.f38010h;
                if (ei0Var != null) {
                    ei0Var.f7724r = false;
                    ei0Var.m2910d();
                    ei0 ei0Var2 = w23Var.f38010h;
                    RunnableC0001a0 runnableC0001a0 = new RunnableC0001a0(w23Var, (byte) 14);
                    ArrayList arrayList = ei0Var2.f7722p;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        ei0Var2.f7722p = arrayList;
                    }
                    arrayList.add(runnableC0001a0);
                    w23Var.f38010h.m2911e(false, true);
                    w23Var.f38011i = true;
                    w23Var.m11265A(true);
                    w23Var.m11268D();
                    w23Var.f38011i = false;
                    w23Var.f38010h = null;
                }
                break;
        }
    }

    @Override // p000.mj5
    /* JADX INFO: renamed from: b */
    public final void mo7205b() {
        wh0 wh0Var = this.f27737d;
        switch (wh0Var.f38725d) {
            case 0:
                ((AbstractC0375k2) wh0Var.f38726e).mo2915V0();
                return;
            case 1:
                w23 w23Var = (w23) wh0Var.f38726e;
                if (w23.m11260J(3)) {
                    Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + w23Var);
                }
                wh0 wh0Var2 = w23Var.f38012j;
                ArrayList arrayList = w23Var.f38016n;
                w23Var.f38011i = true;
                w23Var.m11265A(true);
                int i = 0;
                w23Var.f38011i = false;
                if (w23Var.f38010h == null) {
                    if (wh0Var2.f38723b) {
                        if (w23.m11260J(3)) {
                            Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                        }
                        w23Var.m11276Q();
                        return;
                    } else {
                        if (w23.m11260J(3)) {
                            Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                        }
                        w23Var.f38009g.m10791b().m8044a();
                        return;
                    }
                }
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(w23.m11259E(w23Var.f38010h));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj != null) {
                            px7.m8567c();
                            return;
                        }
                        Iterator it = linkedHashSet.iterator();
                        if (it.hasNext()) {
                            throw null;
                        }
                    }
                }
                ArrayList arrayList2 = w23Var.f38010h.f7707a;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    j23 j23Var = ((g33) obj2).f10434b;
                    if (j23Var != null) {
                        j23Var.f15601u = false;
                    }
                }
                for (l22 l22Var : w23Var.m11295f(new ArrayList(Collections.singletonList(w23Var.f38010h)), 0, 1)) {
                    ArrayList arrayList3 = l22Var.f18986c;
                    if (w23.m11260J(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    l22Var.m6502d(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList3.get(i4);
                        i4++;
                        ((mf8) obj3).getClass();
                        xb1.m12045Y(arrayList4, null);
                    }
                    List listM12040T0 = xb1.m12040T0(xb1.m12046Y0(arrayList4));
                    int size4 = listM12040T0.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        ((lf8) listM12040T0.get(i5)).m6812a(l22Var.f18984a);
                    }
                    int size5 = arrayList3.size();
                    for (int i6 = 0; i6 < size5; i6++) {
                        ((mf8) arrayList3.get(i6)).getClass();
                    }
                    List listM12040T1 = xb1.m12040T0(arrayList3);
                    if (listM12040T1.size() > 0) {
                        ((mf8) listM12040T1.get(0)).getClass();
                        throw null;
                    }
                }
                ArrayList arrayList5 = w23Var.f38010h.f7707a;
                int size6 = arrayList5.size();
                while (i < size6) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    j23 j23Var2 = ((g33) obj4).f10434b;
                    if (j23Var2 != null && j23Var2.f15576N == null) {
                        w23Var.m11296g(j23Var2).m2207j();
                    }
                }
                w23Var.f38010h = null;
                w23Var.m11294e0();
                if (w23.m11260J(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + wh0Var2.f38723b + " for  FragmentManager " + w23Var);
                    return;
                }
                return;
            case 2:
                ((xi5) wh0Var.f38726e).m12195d();
                return;
            default:
                ((C0690sk) wh0Var.f38726e).mo37c(wh0Var);
                return;
        }
    }

    @Override // p000.mj5
    /* JADX INFO: renamed from: c */
    public final void mo7206c(kj5 kj5Var) {
        uh0 uh0Var = new uh0(kj5Var);
        wh0 wh0Var = this.f27737d;
        switch (wh0Var.f38725d) {
            case 0:
                ((AbstractC0375k2) wh0Var.f38726e).mo2916W0(uh0Var);
                break;
            case 1:
                w23 w23Var = (w23) wh0Var.f38726e;
                if (w23.m11260J(2)) {
                    Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + w23Var);
                }
                if (w23Var.f38010h != null) {
                    for (l22 l22Var : w23Var.m11295f(new ArrayList(Collections.singletonList(w23Var.f38010h)), 0, 1)) {
                        l22Var.getClass();
                        if (w23.m11260J(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + uh0Var.f35658c);
                        }
                        ArrayList arrayList = l22Var.f18986c;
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
                            ((lf8) listM12040T0.get(i2)).m6813b(uh0Var, l22Var.f18984a);
                        }
                    }
                    Iterator it = w23Var.f38016n.iterator();
                    if (it.hasNext()) {
                        it.next().getClass();
                        px7.m8567c();
                    }
                }
                break;
        }
    }

    @Override // p000.mj5
    /* JADX INFO: renamed from: d */
    public final void mo7207d(kj5 kj5Var) {
        kj5Var.getClass();
        new uh0(kj5Var);
        wh0 wh0Var = this.f27737d;
        switch (wh0Var.f38725d) {
            case 0:
                ((AbstractC0375k2) wh0Var.f38726e).mo2917X0();
                break;
            case 1:
                w23 w23Var = (w23) wh0Var.f38726e;
                if (w23.m11260J(3)) {
                    Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + w23Var);
                }
                w23Var.m11313x();
                w23Var.m11314y(new v23(w23Var), false);
                break;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m8483g(boolean z) {
        this.f27738e = z;
        m7209f(z && this.f27737d.f38723b);
    }
}
