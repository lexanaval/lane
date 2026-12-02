package p000;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tj7 implements jn4 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f34073i;

    /* JADX INFO: renamed from: j */
    public final Object f34074j;

    public /* synthetic */ tj7(Object obj, byte b) {
        this.f34073i = b;
        this.f34074j = obj;
    }

    @Override // p000.jn4
    /* JADX INFO: renamed from: i */
    public final void mo1224i(mn4 mn4Var, dn4 dn4Var) {
        byte b = this.f34073i;
        Object obj = this.f34074j;
        switch (b) {
            case 0:
                nw7 nw7Var = (nw7) obj;
                if (dn4Var != dn4.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                mn4Var.mo1185g().m8805f(this);
                Bundle bundleM3130w = nw7Var.mo1184f().m3130w("androidx.savedstate.Restarter");
                if (bundleM3130w != null) {
                    ArrayList<String> stringArrayList = bundleM3130w.getStringArrayList("classes_to_restore");
                    if (stringArrayList == null) {
                        fr2.m3619r("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    int size = stringArrayList.size();
                    int i = 0;
                    while (i < size) {
                        String str = stringArrayList.get(i);
                        i++;
                        String str2 = str;
                        try {
                            Class<? extends U> clsAsSubclass = Class.forName(str2, false, tj7.class.getClassLoader()).asSubclass(kw7.class);
                            clsAsSubclass.getClass();
                            try {
                                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                                declaredConstructor.setAccessible(true);
                                try {
                                    Object objNewInstance = declaredConstructor.newInstance(null);
                                    objNewInstance.getClass();
                                    if (!(nw7Var instanceof pk9)) {
                                        b85.m938g(nw7Var, "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ");
                                        return;
                                    }
                                    ok9 ok9VarMo1183e = ((pk9) nw7Var).mo1183e();
                                    ep3 ep3VarMo1184f = nw7Var.mo1184f();
                                    LinkedHashMap linkedHashMap = ok9VarMo1183e.f25819a;
                                    LinkedHashMap linkedHashMap2 = ok9VarMo1183e.f25819a;
                                    Iterator it = xb1.m12046Y0(linkedHashMap.keySet()).iterator();
                                    while (it.hasNext()) {
                                        gk9 gk9Var = (gk9) linkedHashMap2.get(it.next());
                                        if (gk9Var != null) {
                                            b04.m772j(gk9Var, ep3VarMo1184f, nw7Var.mo1185g());
                                        }
                                    }
                                    if (!xb1.m12046Y0(linkedHashMap2.keySet()).isEmpty()) {
                                        ep3VarMo1184f.m3111Y();
                                    }
                                } catch (Exception e) {
                                    b85.m943m(wv8.m11686e("Failed to instantiate ", str2), e);
                                    return;
                                }
                            } catch (NoSuchMethodException e2) {
                                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                            }
                        } catch (ClassNotFoundException e3) {
                            b85.m943m(ml1.m7224l("Class ", str2, " wasn't found"), e3);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                kg1 kg1Var = (kg1) obj;
                if (kg1Var.f17805m == null) {
                    fg1 fg1Var = (fg1) kg1Var.getLastNonConfigurationInstance();
                    if (fg1Var != null) {
                        kg1Var.f17805m = fg1Var.f9342a;
                    }
                    if (kg1Var.f17805m == null) {
                        kg1Var.f17805m = new ok9();
                    }
                }
                kg1Var.f16181i.m8805f(this);
                return;
            case 2:
                p93[] p93VarArr = (p93[]) obj;
                if (p93VarArr.length > 0) {
                    p93 p93Var = p93VarArr[0];
                    throw null;
                }
                if (p93VarArr.length <= 0) {
                    return;
                }
                p93 p93Var2 = p93VarArr[0];
                throw null;
            default:
                if (dn4Var != dn4.ON_CREATE) {
                    b85.m938g(dn4Var, "Next event must be ON_CREATE, it was ");
                    return;
                } else {
                    mn4Var.mo1185g().m8805f(this);
                    ((iw7) obj).m5324b();
                    return;
                }
        }
    }
}
