package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: xm */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0877xm extends by5 {

    /* JADX INFO: renamed from: c */
    public final yd5 f40584c;

    public C0877xm(w73 w73Var, yd5 yd5Var) {
        by5 by5Var;
        super(2, (w73Var == null || (by5Var = (by5) w73Var.mo240b()) == null) ? new ArrayList() : new ArrayList(by5Var.f3444a));
        this.f40584c = yd5Var;
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: a */
    public final Object mo1371a(p91 p91Var) {
        if (!p91Var.equals(fk7.m3566a(ew7.class))) {
            return super.mo1371a(p91Var);
        }
        try {
            return ds7.m2503v(this.f40584c);
        } catch (IllegalArgumentException e) {
            throw new IllegalStateException("Koin could not create a SavedStateHandle: the ViewModel's CreationExtras has no SavedStateRegistryOwner. Resolve the ViewModel via koinViewModel()/koinNavViewModel() with a proper owner (e.g. a NavBackStackEntry), and inject SavedStateHandle directly in the ViewModel constructor (not lazily/outside construction).", e);
        }
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: b */
    public final Object mo1372b(p91 p91Var) {
        p91Var.getClass();
        if (!p91Var.equals(fk7.m3566a(ew7.class))) {
            return super.mo1372b(p91Var);
        }
        try {
            return ds7.m2503v(this.f40584c);
        } catch (IllegalArgumentException e) {
            throw new IllegalStateException("Koin could not create a SavedStateHandle: the ViewModel's CreationExtras has no SavedStateRegistryOwner. Resolve the ViewModel via koinViewModel()/koinNavViewModel() with a proper owner (e.g. a NavBackStackEntry), and inject SavedStateHandle directly in the ViewModel constructor (not lazily/outside construction).", e);
        }
    }
}
