package p000;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bi5 implements mn4, pk9, qe3, nw7 {

    /* JADX INFO: renamed from: i */
    public final uu1 f2690i;

    /* JADX INFO: renamed from: j */
    public qi5 f2691j;

    /* JADX INFO: renamed from: k */
    public final Bundle f2692k;

    /* JADX INFO: renamed from: l */
    public en4 f2693l;

    /* JADX INFO: renamed from: m */
    public final ji5 f2694m;

    /* JADX INFO: renamed from: n */
    public final String f2695n;

    /* JADX INFO: renamed from: o */
    public final Bundle f2696o;

    /* JADX INFO: renamed from: p */
    public final ei5 f2697p = new ei5(this);

    public bi5(uu1 uu1Var, qi5 qi5Var, Bundle bundle, en4 en4Var, ji5 ji5Var, String str, Bundle bundle2) {
        this.f2690i = uu1Var;
        this.f2691j = qi5Var;
        this.f2692k = bundle;
        this.f2693l = en4Var;
        this.f2694m = ji5Var;
        this.f2695n = str;
        this.f2696o = bundle2;
        new rp8(new xh2(this, (byte) 28));
    }

    /* JADX INFO: renamed from: a */
    public final void m1181a(en4 en4Var) {
        ei5 ei5Var = this.f2697p;
        ei5Var.getClass();
        ei5Var.f7763k = en4Var;
        ei5Var.m2932b();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    @Override // p000.qe3
    /* JADX INFO: renamed from: c */
    public final yd5 mo1182c() {
        Application application;
        ei5 ei5Var = this.f2697p;
        ei5Var.getClass();
        yd5 yd5Var = new yd5(0);
        kj7 kj7Var = ds7.f6629k;
        bi5 bi5Var = ei5Var.f7753a;
        LinkedHashMap linkedHashMap = yd5Var.f18503a;
        linkedHashMap.put(kj7Var, bi5Var);
        linkedHashMap.put(ds7.f6630l, bi5Var);
        Bundle bundleM2931a = ei5Var.m2931a();
        if (bundleM2931a != null) {
            linkedHashMap.put(ds7.f6631m, bundleM2931a);
        }
        uu1 uu1Var = this.f2690i;
        if (uu1Var == null) {
            application = null;
        } else {
            Context context = uu1Var.f36134a;
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
            } else {
                application = null;
            }
        }
        Application application2 = application != null ? application : null;
        if (application2 != null) {
            linkedHashMap.put(jk9.f16379d, application2);
        }
        return yd5Var;
    }

    @Override // p000.pk9
    /* JADX INFO: renamed from: e */
    public final ok9 mo1183e() {
        ei5 ei5Var = this.f2697p;
        if (!ei5Var.f7761i) {
            fr2.m3619r("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
            return null;
        }
        if (ei5Var.f7762j.f29073h == en4.f8023i) {
            fr2.m3619r("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
            return null;
        }
        ji5 ji5Var = ei5Var.f7757e;
        if (ji5Var == null) {
            fr2.m3619r("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
            return null;
        }
        String str = ei5Var.f7758f;
        LinkedHashMap linkedHashMap = ji5Var.f16275b;
        ok9 ok9Var = (ok9) linkedHashMap.get(str);
        if (ok9Var != null) {
            return ok9Var;
        }
        ok9 ok9Var2 = new ok9();
        linkedHashMap.put(str, ok9Var2);
        return ok9Var2;
    }

    public final boolean equals(Object obj) {
        Set<String> setKeySet;
        if (obj != null && (obj instanceof bi5)) {
            bi5 bi5Var = (bi5) obj;
            Bundle bundle = bi5Var.f2692k;
            if (!this.f2695n.equals(bi5Var.f2695n) || !z14.m12812k(this.f2691j, bi5Var.f2691j) || this.f2697p.f7762j != bi5Var.f2697p.f7762j || mo1184f() != bi5Var.mo1184f()) {
                return false;
            }
            Bundle bundle2 = this.f2692k;
            if (z14.m12812k(bundle2, bundle)) {
                return true;
            }
            if (bundle2 != null && (setKeySet = bundle2.keySet()) != null) {
                Set<String> set = setKeySet;
                if ((set instanceof Collection) && set.isEmpty()) {
                    return true;
                }
                for (String str : set) {
                    if (!z14.m12812k(bundle2.get(str), bundle != null ? bundle.get(str) : null)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // p000.nw7
    /* JADX INFO: renamed from: f */
    public final ep3 mo1184f() {
        return (ep3) this.f2697p.f7760h.f6938k;
    }

    @Override // p000.mn4
    /* JADX INFO: renamed from: g */
    public final qn4 mo1185g() {
        return this.f2697p.f7762j;
    }

    public final int hashCode() {
        Set<String> setKeySet;
        int iHashCode = this.f2691j.hashCode() + (this.f2695n.hashCode() * 31);
        Bundle bundle = this.f2692k;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i = iHashCode * 31;
                Object obj = bundle.get((String) it.next());
                iHashCode = i + (obj != null ? obj.hashCode() : 0);
            }
        }
        return mo1184f().hashCode() + ((this.f2697p.f7762j.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return this.f2697p.toString();
    }
}
