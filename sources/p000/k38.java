package p000;

import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k38 {

    /* JADX INFO: renamed from: a */
    public final te4 f17234a;

    /* JADX INFO: renamed from: b */
    public final ao2 f17235b;

    /* JADX INFO: renamed from: c */
    public final ce5 f17236c;

    /* JADX INFO: renamed from: d */
    public final pe5 f17237d = new pe5(2);

    public k38(te4 te4Var, ao2 ao2Var, ce5 ce5Var) {
        this.f17234a = te4Var;
        this.f17235b = ao2Var;
        this.f17236c = ce5Var;
    }

    /* JADX INFO: renamed from: a */
    public final h38 m6008a() {
        return new h38(this.f17235b, false, this.f17234a, new c38());
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x008f  */
    /* JADX INFO: renamed from: b */
    public final void m6009b(te4 te4Var, c38 c38Var) {
        C0319ik c0319ik;
        C0319ik c0319ik2;
        String str;
        String str2;
        vz8 vz8Var;
        vz8 vz8Var2;
        C0210fl c0210fl;
        C0210fl c0210fl2;
        pe5 pe5Var = this.f17237d;
        Object[] objArr = pe5Var.f27193a;
        int i = pe5Var.f27194b;
        for (int i2 = 0; i2 < i; i2++) {
            C0538oh c0538oh = (C0538oh) objArr[i2];
            c0538oh.getClass();
            c38 c38VarM10254w = te4Var.m10254w();
            int i3 = te4Var.f33841j;
            d65 d65Var = c0538oh.f25373i;
            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = c0538oh.f25375k;
            if (c38Var != null) {
                Object objM12116g = c38Var.f3627i.m12116g(l38.f19089s);
                if (objM12116g == null) {
                    objM12116g = null;
                }
                c0319ik = (C0319ik) objM12116g;
            } else {
                c0319ik = null;
            }
            if (c38VarM10254w != null) {
                Object objM12116g2 = c38VarM10254w.f3627i.m12116g(l38.f19089s);
                if (objM12116g2 == null) {
                    objM12116g2 = null;
                }
                c0319ik2 = (C0319ik) objM12116g2;
            } else {
                c0319ik2 = null;
            }
            C0319ik c0319ik3 = ko3.f18357m;
            if (!z14.m12812k(c0319ik2, c0319ik3)) {
                if (z14.m12812k(c0319ik, c0319ik3) && !z14.m12812k(c0319ik2, c0319ik3)) {
                    d65Var.m2263s(viewTreeObserverOnGlobalLayoutListenerC0429lj, i3, true);
                }
                if (c38Var != null) {
                    Object objM12116g3 = c38Var.f3627i.m12116g(l38.f19057F);
                    if (objM12116g3 == null) {
                        objM12116g3 = null;
                    }
                    C0699st c0699st = (C0699st) objM12116g3;
                    if (c0699st != null) {
                        str = c0699st.f32825j;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                if (c38VarM10254w != null) {
                    Object objM12116g4 = c38VarM10254w.f3627i.m12116g(l38.f19057F);
                    if (objM12116g4 == null) {
                        objM12116g4 = null;
                    }
                    C0699st c0699st2 = (C0699st) objM12116g4;
                    if (c0699st2 != null) {
                        str2 = c0699st2.f32825j;
                    } else {
                        str2 = null;
                    }
                } else {
                    str2 = null;
                }
                if (str != str2) {
                    if (str == null) {
                        d65Var.m2263s(viewTreeObserverOnGlobalLayoutListenerC0429lj, i3, true);
                    } else if (str2 == null) {
                        d65Var.m2263s(viewTreeObserverOnGlobalLayoutListenerC0429lj, i3, false);
                    } else if (z14.m12812k(c0319ik2, ko3.f18358n)) {
                        d65Var.m2257m().notifyValueChanged(viewTreeObserverOnGlobalLayoutListenerC0429lj, i3, AutofillValue.forText(kg3.m6279P(str2)));
                    }
                }
                if (c38Var != null) {
                    Object objM12116g5 = c38Var.f3627i.m12116g(l38.f19063L);
                    if (objM12116g5 == null) {
                        objM12116g5 = null;
                    }
                    vz8Var = (vz8) objM12116g5;
                } else {
                    vz8Var = null;
                }
                if (c38VarM10254w != null) {
                    Object objM12116g6 = c38VarM10254w.f3627i.m12116g(l38.f19063L);
                    if (objM12116g6 == null) {
                        objM12116g6 = null;
                    }
                    vz8Var2 = (vz8) objM12116g6;
                } else {
                    vz8Var2 = null;
                }
                if (vz8Var != vz8Var2) {
                    if (vz8Var == null) {
                        d65Var.m2263s(viewTreeObserverOnGlobalLayoutListenerC0429lj, i3, true);
                    } else if (vz8Var2 == null) {
                        d65Var.m2263s(viewTreeObserverOnGlobalLayoutListenerC0429lj, i3, false);
                    } else if (z14.m12812k(c0319ik2, ko3.f18359o)) {
                        int iOrdinal = vz8Var2.ordinal();
                        Boolean bool = iOrdinal != 0 ? iOrdinal != 1 ? null : Boolean.FALSE : Boolean.TRUE;
                        if (bool != null) {
                            d65Var.m2257m().notifyValueChanged(viewTreeObserverOnGlobalLayoutListenerC0429lj, i3, AutofillValue.forToggle(bool.booleanValue()));
                        }
                    }
                }
                if (c38Var != null) {
                    Object objM12116g7 = c38Var.f3627i.m12116g(l38.f19090t);
                    if (objM12116g7 == null) {
                        objM12116g7 = null;
                    }
                    c0210fl = (C0210fl) objM12116g7;
                } else {
                    c0210fl = null;
                }
                if (c38VarM10254w != null) {
                    Object objM12116g8 = c38VarM10254w.f3627i.m12116g(l38.f19090t);
                    if (objM12116g8 == null) {
                        objM12116g8 = null;
                    }
                    c0210fl2 = (C0210fl) objM12116g8;
                } else {
                    c0210fl2 = null;
                }
                if (!z14.m12812k(c0210fl, c0210fl2)) {
                    if (c0210fl == null) {
                        d65Var.m2263s(viewTreeObserverOnGlobalLayoutListenerC0429lj, i3, true);
                    } else if (c0210fl2 == null) {
                        d65Var.m2263s(viewTreeObserverOnGlobalLayoutListenerC0429lj, i3, false);
                    } else {
                        d65Var.m2257m().notifyValueChanged(viewTreeObserverOnGlobalLayoutListenerC0429lj, i3, c0210fl2.f9544a);
                    }
                }
            } else if (!z14.m12812k(c0319ik, c0319ik3)) {
                d65Var.m2263s(viewTreeObserverOnGlobalLayoutListenerC0429lj, i3, false);
            }
            boolean z = c38Var != null && c38Var.f3627i.m12111b(l38.f19088r);
            boolean z2 = c38VarM10254w != null && c38VarM10254w.f3627i.m12111b(l38.f19088r);
            if (z != z2) {
                de5 de5Var = c0538oh.f25380p;
                if (z2) {
                    de5Var.m2345a(i3);
                } else {
                    de5Var.m2350f(i3);
                }
            }
        }
    }
}
