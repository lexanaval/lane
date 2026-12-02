package p000;

import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gi5 {

    /* JADX INFO: renamed from: a */
    public final de7 f11173a;

    /* JADX INFO: renamed from: b */
    public final mg8 f11174b;

    /* JADX INFO: renamed from: c */
    public final mg8 f11175c;

    /* JADX INFO: renamed from: d */
    public boolean f11176d;

    /* JADX INFO: renamed from: e */
    public final se7 f11177e;

    /* JADX INFO: renamed from: f */
    public final se7 f11178f;

    /* JADX INFO: renamed from: g */
    public final tj5 f11179g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ xi5 f11180h;

    public gi5(xi5 xi5Var, tj5 tj5Var) {
        tj5Var.getClass();
        this.f11180h = xi5Var;
        this.f11173a = new de7((byte) 6);
        mg8 mg8VarM51e = a25.m51e(wn2.f38991i);
        this.f11174b = mg8VarM51e;
        mg8 mg8VarM51e2 = a25.m51e(co2.f4694i);
        this.f11175c = mg8VarM51e2;
        this.f11177e = ni0.m7572t(mg8VarM51e);
        this.f11178f = ni0.m7572t(mg8VarM51e2);
        this.f11179g = tj5Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m4105a(bi5 bi5Var) {
        bi5Var.getClass();
        synchronized (this.f11173a) {
            mg8 mg8Var = this.f11174b;
            mg8Var.m7181m(null, xb1.m12074y0((Collection) mg8Var.getValue(), bi5Var));
        }
    }

    /* JADX INFO: renamed from: b */
    public final bi5 m4106b(qi5 qi5Var, Bundle bundle) {
        ii5 ii5Var = this.f11180h.f40371b;
        ii5Var.getClass();
        return C0769up.m10775n(ii5Var.f14636a.f40372c, qi5Var, bundle, ii5Var.m5116i(), ii5Var.f14651p);
    }

    /* JADX INFO: renamed from: c */
    public final void m4107c(bi5 bi5Var) {
        ji5 ji5Var;
        ok9 ok9Var;
        bi5Var.getClass();
        ii5 ii5Var = this.f11180h.f40371b;
        mg8 mg8Var = ii5Var.f14644i;
        String str = bi5Var.f2695n;
        LinkedHashMap linkedHashMap = ii5Var.f14659x;
        boolean zM12812k = z14.m12812k(linkedHashMap.get(bi5Var), Boolean.TRUE);
        mg8 mg8Var2 = this.f11175c;
        mg8Var2.m7181m(null, i15.m4845o((Set) mg8Var2.getValue(), bi5Var));
        linkedHashMap.remove(bi5Var);
        g00 g00Var = ii5Var.f14641f;
        if (g00Var.contains(bi5Var)) {
            if (this.f11176d) {
                return;
            }
            ii5Var.m5127u();
            mg8 mg8Var3 = ii5Var.f14642g;
            ArrayList arrayList = new ArrayList(g00Var);
            mg8Var3.getClass();
            mg8Var3.m7181m(null, arrayList);
            ArrayList arrayListM5124r = ii5Var.m5124r();
            mg8Var.getClass();
            mg8Var.m7181m(null, arrayListM5124r);
            return;
        }
        ii5Var.m5126t(bi5Var);
        if (bi5Var.f2697p.f7762j.f29073h.compareTo(en4.f8025k) >= 0) {
            bi5Var.m1181a(en4.f8023i);
        }
        if (!g00Var.isEmpty()) {
            Iterator it = g00Var.iterator();
            while (it.hasNext()) {
                if (((bi5) it.next()).f2695n.equals(str)) {
                }
            }
            if (!zM12812k && (ji5Var = ii5Var.f14651p) != null && (ok9Var = (ok9) ji5Var.f16275b.remove(str)) != null) {
                ok9Var.m8070a();
            }
        } else if (!zM12812k) {
            ok9Var.m8070a();
        }
        ii5Var.m5127u();
        ArrayList arrayListM5124r2 = ii5Var.m5124r();
        mg8Var.getClass();
        mg8Var.m7181m(null, arrayListM5124r2);
    }

    /* JADX INFO: renamed from: d */
    public final void m4108d(bi5 bi5Var, boolean z) {
        ii5 ii5Var = this.f11180h.f40371b;
        qh5 qh5Var = new qh5(this, bi5Var, z);
        ii5Var.getClass();
        tj5 tj5VarM10724b = ii5Var.f14655t.m10724b(bi5Var.f2691j.f28867i);
        ii5Var.f14659x.put(bi5Var, Boolean.valueOf(z));
        if (!tj5VarM10724b.equals(this.f11179g)) {
            Object obj = ii5Var.f14656u.get(tj5VarM10724b);
            obj.getClass();
            ((gi5) obj).m4108d(bi5Var, z);
            return;
        }
        h43 h43Var = ii5Var.f14658w;
        if (h43Var != null) {
            h43Var.mo37c(bi5Var);
            qh5Var.mo240b();
            return;
        }
        g00 g00Var = ii5Var.f14641f;
        int iIndexOf = g00Var.indexOf(bi5Var);
        if (iIndexOf < 0) {
            Log.i("NavController", "Ignoring pop of " + bi5Var + " as it was not found on the current back stack");
            return;
        }
        int i = iIndexOf + 1;
        if (i != g00Var.f10289k) {
            ii5Var.m5122o(((bi5) g00Var.get(i)).f2691j.f28868j.f29492a, true, false);
        }
        ii5.m5108q(ii5Var, bi5Var);
        qh5Var.mo240b();
        ii5Var.f14637b.mo240b();
        ii5Var.m5110b();
    }

    /* JADX INFO: renamed from: e */
    public final void m4109e(bi5 bi5Var, boolean z) {
        Object objPrevious;
        mg8 mg8Var = this.f11177e.f32186i;
        mg8 mg8Var2 = this.f11175c;
        Iterable iterable = (Iterable) mg8Var2.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((bi5) it.next()) == bi5Var) {
                    Iterable iterable2 = (Iterable) mg8Var.getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((bi5) it2.next()) == bi5Var) {
                            break;
                        }
                    }
                    return;
                }
            }
        }
        mg8Var2.m7181m(null, i15.m4849s((Set) mg8Var2.getValue(), bi5Var));
        List list = (List) mg8Var.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            bi5 bi5Var2 = (bi5) objPrevious;
            if (!z14.m12812k(bi5Var2, bi5Var) && ((List) mg8Var.getValue()).lastIndexOf(bi5Var2) < ((List) mg8Var.getValue()).lastIndexOf(bi5Var)) {
                break;
            }
        }
        bi5 bi5Var3 = (bi5) objPrevious;
        if (bi5Var3 != null) {
            mg8Var2.m7181m(null, i15.m4849s((Set) mg8Var2.getValue(), bi5Var3));
        }
        m4108d(bi5Var, z);
    }

    /* JADX INFO: renamed from: f */
    public final void m4110f(bi5 bi5Var) {
        bi5Var.getClass();
        ii5 ii5Var = this.f11180h.f40371b;
        ii5Var.getClass();
        tj5 tj5VarM10724b = ii5Var.f14655t.m10724b(bi5Var.f2691j.f28867i);
        if (!tj5VarM10724b.equals(this.f11179g)) {
            Object obj = ii5Var.f14656u.get(tj5VarM10724b);
            if (obj != null) {
                ((gi5) obj).m4110f(bi5Var);
                return;
            } else {
                b85.m935d(ov6.m8187o(new StringBuilder("NavigatorBackStack for "), bi5Var.f2691j.f28867i, " should already be created"));
                return;
            }
        }
        y73 y73Var = ii5Var.f14657v;
        if (y73Var != null) {
            y73Var.mo37c(bi5Var);
            m4105a(bi5Var);
        } else {
            Log.i("NavController", "Ignoring add of destination " + bi5Var.f2691j + " outside of the call to navigate(). ");
        }
    }
}
