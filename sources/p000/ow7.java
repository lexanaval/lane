package p000;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ow7 implements kk9 {

    /* JADX INFO: renamed from: a */
    public final Application f26405a;

    /* JADX INFO: renamed from: b */
    public final jk9 f26406b;

    /* JADX INFO: renamed from: c */
    public final Bundle f26407c;

    /* JADX INFO: renamed from: d */
    public final qn4 f26408d;

    /* JADX INFO: renamed from: e */
    public final ep3 f26409e;

    public ow7(Application application, nw7 nw7Var, Bundle bundle) {
        jk9 jk9Var;
        this.f26409e = nw7Var.mo1184f();
        this.f26408d = nw7Var.mo1185g();
        this.f26407c = bundle;
        this.f26405a = application;
        if (application != null) {
            jk9Var = jk9.f16378c;
            if (jk9Var == null) {
                jk9Var = new jk9(application);
                jk9.f16378c = jk9Var;
            }
        } else {
            jk9Var = new jk9(null);
        }
        this.f26406b = jk9Var;
    }

    @Override // p000.kk9
    /* JADX INFO: renamed from: a */
    public final gk9 mo5724a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return m8203d(cls, canonicalName);
        }
        fr2.m3618q("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // p000.kk9
    /* JADX INFO: renamed from: b */
    public final gk9 mo5725b(Class cls, yd5 yd5Var) {
        gm7 gm7Var = b04.f1926x;
        LinkedHashMap linkedHashMap = yd5Var.f18503a;
        String str = (String) linkedHashMap.get(gm7Var);
        if (str == null) {
            fr2.m3619r("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (linkedHashMap.get(ds7.f6629k) == null || linkedHashMap.get(ds7.f6630l) == null) {
            if (this.f26408d != null) {
                return m8203d(cls, str);
            }
            fr2.m3619r("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) linkedHashMap.get(jk9.f16379d);
        boolean zIsAssignableFrom = AbstractC0253gr.class.isAssignableFrom(cls);
        Constructor constructorM8562a = (!zIsAssignableFrom || application == null) ? pw7.m8562a(cls, pw7.f28030b) : pw7.m8562a(cls, pw7.f28029a);
        if (constructorM8562a == null) {
            return this.f26406b.mo5725b(cls, yd5Var);
        }
        return (!zIsAssignableFrom || application == null) ? pw7.m8563b(cls, constructorM8562a, ds7.m2503v(yd5Var)) : pw7.m8563b(cls, constructorM8562a, application, ds7.m2503v(yd5Var));
    }

    @Override // p000.kk9
    /* JADX INFO: renamed from: c */
    public final gk9 mo4719c(p91 p91Var, yd5 yd5Var) {
        Class clsMo2152b = p91Var.mo2152b();
        clsMo2152b.getClass();
        return mo5725b(clsMo2152b, yd5Var);
    }

    /* JADX INFO: renamed from: d */
    public final gk9 m8203d(Class cls, String str) {
        ew7 ew7Var;
        qn4 qn4Var = this.f26408d;
        if (qn4Var == null) {
            px7.m8575l("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean zIsAssignableFrom = AbstractC0253gr.class.isAssignableFrom(cls);
        Application application = this.f26405a;
        Constructor constructorM8562a = (!zIsAssignableFrom || application == null) ? pw7.m8562a(cls, pw7.f28030b) : pw7.m8562a(cls, pw7.f28029a);
        if (constructorM8562a == null) {
            if (application != null) {
                return this.f26406b.mo5724a(cls);
            }
            lk9 lk9Var = lk9.f19995a;
            if (lk9Var == null) {
                lk9Var = new lk9();
                lk9.f19995a = lk9Var;
            }
            return lk9Var.mo5724a(cls);
        }
        ep3 ep3Var = this.f26409e;
        ep3Var.getClass();
        Bundle bundleM3130w = ep3Var.m3130w(str);
        if (bundleM3130w == null) {
            bundleM3130w = this.f26407c;
        }
        if (bundleM3130w == null) {
            ew7Var = new ew7();
        } else {
            ClassLoader classLoader = ew7.class.getClassLoader();
            classLoader.getClass();
            bundleM3130w.setClassLoader(classLoader);
            g05 g05Var = new g05(bundleM3130w.size());
            for (String str2 : bundleM3130w.keySet()) {
                str2.getClass();
                g05Var.put(str2, bundleM3130w.get(str2));
            }
            ew7Var = new ew7(g05Var.m3887c());
        }
        fw7 fw7Var = new fw7(str, ew7Var);
        fw7Var.m3705p(ep3Var, qn4Var);
        en4 en4Var = qn4Var.f29073h;
        if (en4Var == en4.f8024j || en4Var.compareTo(en4.f8026l) >= 0) {
            ep3Var.m3111Y();
        } else {
            qn4Var.m8800a(new g12(qn4Var, ep3Var, (byte) 1));
        }
        gk9 gk9VarM8563b = (!zIsAssignableFrom || application == null) ? pw7.m8563b(cls, constructorM8562a, ew7Var) : pw7.m8563b(cls, constructorM8562a, application, ew7Var);
        gk9VarM8563b.m4133p("androidx.lifecycle.savedstate.vm.tag", fw7Var);
        return gk9VarM8563b;
    }

    public ow7() {
        this.f26406b = new jk9(null);
    }
}
