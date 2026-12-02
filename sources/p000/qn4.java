package p000;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qn4 {

    /* JADX INFO: renamed from: a */
    public final boolean f29066a;

    /* JADX INFO: renamed from: b */
    public oa1 f29067b;

    /* JADX INFO: renamed from: c */
    public final b0a f29068c;

    /* JADX INFO: renamed from: d */
    public int f29069d;

    /* JADX INFO: renamed from: e */
    public boolean f29070e;

    /* JADX INFO: renamed from: f */
    public boolean f29071f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f29072g;

    /* JADX INFO: renamed from: h */
    public en4 f29073h;

    /* JADX INFO: renamed from: i */
    public final mg8 f29074i;

    public qn4(mn4 mn4Var, boolean z) {
        new AtomicReference(null);
        this.f29066a = z;
        this.f29067b = new oa1((byte) 25);
        mn4Var.getClass();
        b0a b0aVar = new b0a();
        b0aVar.f1944i = new WeakReference(mn4Var);
        this.f29068c = b0aVar;
        this.f29072g = new ArrayList();
        en4 en4Var = en4.f8024j;
        this.f29073h = en4Var;
        this.f29074i = a25.m51e(en4Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m8800a(ln4 ln4Var) {
        jn4 g12Var;
        pn4 pn4Var;
        mn4 mn4Var;
        dn4 dn4Var;
        ln4Var.getClass();
        m8802c("addObserver");
        en4 en4Var = this.f29073h;
        en4 en4Var2 = en4.f8023i;
        if (en4Var != en4Var2) {
            en4Var2 = en4.f8024j;
        }
        pn4 pn4Var2 = new pn4();
        pn4Var2.f27545a = en4Var2;
        HashMap map = zn4.f43638a;
        boolean z = ln4Var instanceof jn4;
        boolean z2 = ln4Var instanceof e12;
        if (z && z2) {
            g12Var = new g12((e12) ln4Var, (jn4) ln4Var, (byte) 0);
        } else if (z2) {
            g12Var = new g12((e12) ln4Var, (Object) null, (byte) 0);
        } else if (z) {
            g12Var = (jn4) ln4Var;
        } else {
            Class<?> cls = ln4Var.getClass();
            if (zn4.m13065b(cls) == 2) {
                Object obj = zn4.f43639b.get(cls);
                obj.getClass();
                List list = (List) obj;
                if (list.size() == 1) {
                    zn4.m13064a((Constructor) list.get(0), ln4Var);
                    throw null;
                }
                int size = list.size();
                p93[] p93VarArr = new p93[size];
                if (size > 0) {
                    zn4.m13064a((Constructor) list.get(0), ln4Var);
                    throw null;
                }
                g12Var = new tj7(p93VarArr, (byte) 2);
            } else {
                g12Var = new g12(ln4Var);
            }
        }
        pn4Var2.f27546b = g12Var;
        oa1 oa1Var = this.f29067b;
        oa1Var.getClass();
        xe5 xe5Var = (xe5) oa1Var.f25076j;
        ft2 ft2Var = (ft2) xe5Var.m12116g(ln4Var);
        if (ft2Var != null) {
            pn4Var = ft2Var.f9972j;
        } else {
            ft2 ft2Var2 = new ft2(ln4Var, pn4Var2);
            xe5Var.m12122m(ln4Var, ft2Var2);
            ft2 ft2Var3 = (ft2) oa1Var.f25078l;
            if (ft2Var3 == null) {
                oa1Var.f25077k = ft2Var2;
                oa1Var.f25078l = ft2Var2;
            } else {
                ft2Var3.f9973k = ft2Var2;
                ft2Var2.f9974l = ft2Var3;
                oa1Var.f25078l = ft2Var2;
            }
            pn4Var = null;
        }
        if (pn4Var != null || (mn4Var = (mn4) ((WeakReference) this.f29068c.f1944i).get()) == null) {
            return;
        }
        boolean z3 = this.f29069d != 0 || this.f29070e;
        en4 en4VarM8801b = m8801b(ln4Var);
        this.f29069d++;
        while (pn4Var2.f27545a.compareTo(en4VarM8801b) < 0) {
            oa1 oa1Var2 = this.f29067b;
            oa1Var2.getClass();
            if (!((xe5) oa1Var2.f25076j).m12112c(ln4Var)) {
                break;
            }
            en4 en4Var3 = pn4Var2.f27545a;
            ArrayList arrayList = this.f29072g;
            arrayList.add(en4Var3);
            bn4 bn4Var = dn4.Companion;
            en4 en4Var4 = pn4Var2.f27545a;
            bn4Var.getClass();
            en4Var4.getClass();
            int iOrdinal = en4Var4.ordinal();
            if (iOrdinal == 1) {
                dn4Var = dn4.ON_CREATE;
            } else if (iOrdinal != 2) {
                dn4Var = iOrdinal != 3 ? null : dn4.ON_RESUME;
            } else {
                dn4Var = dn4.ON_START;
            }
            if (dn4Var == null) {
                bf2.m1145p(pn4Var2.f27545a, "no event up from ");
                return;
            } else {
                pn4Var2.m8454a(mn4Var, dn4Var);
                xb1.m12025E0(arrayList);
                en4VarM8801b = m8801b(ln4Var);
            }
        }
        if (!z3) {
            m8807h();
        }
        this.f29069d--;
    }

    /* JADX INFO: renamed from: b */
    public final en4 m8801b(ln4 ln4Var) {
        oa1 oa1Var = this.f29067b;
        oa1Var.getClass();
        ln4Var.getClass();
        ft2 ft2Var = (ft2) ((xe5) oa1Var.f25076j).m12116g(ln4Var);
        ft2 ft2Var2 = ft2Var != null ? ft2Var.f9974l : null;
        en4 en4Var = ft2Var2 != null ? ft2Var2.f9972j.f27545a : null;
        ArrayList arrayList = this.f29072g;
        en4 en4Var2 = arrayList.isEmpty() ? null : (en4) arrayList.get(arrayList.size() - 1);
        en4 en4Var3 = this.f29073h;
        if (en4Var == null || en4Var.compareTo(en4Var3) >= 0) {
            en4Var = en4Var3;
        }
        return (en4Var2 == null || en4Var2.compareTo(en4Var) >= 0) ? en4Var : en4Var2;
    }

    /* JADX INFO: renamed from: c */
    public final void m8802c(String str) {
        if (this.f29066a) {
            C0816vz.m11162N().getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            b85.m935d(ml1.m7224l("Method ", str, " must be called on the main thread"));
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m8803d(dn4 dn4Var) {
        dn4Var.getClass();
        m8802c("handleLifecycleEvent");
        m8804e(dn4Var.m2430a());
    }

    /* JADX INFO: renamed from: e */
    public final void m8804e(en4 en4Var) {
        if (this.f29073h != en4Var) {
            mn4 mn4Var = (mn4) ((WeakReference) this.f29068c.f1944i).get();
            en4 en4Var2 = this.f29073h;
            en4 en4Var3 = en4.f8024j;
            en4 en4Var4 = en4.f8023i;
            if (en4Var2 == en4Var3 && en4Var == en4Var4) {
                throw new IllegalStateException(("State must be at least '" + en4.f8025k + "' to be moved to '" + en4Var + "' in component " + mn4Var).toString());
            }
            if (en4Var2 == en4Var4 && en4Var2 != en4Var) {
                throw new IllegalStateException(("State is '" + en4Var4 + "' and cannot be moved to `" + en4Var + "` in component " + mn4Var).toString());
            }
            this.f29073h = en4Var;
            if (this.f29070e || this.f29069d != 0) {
                this.f29071f = true;
                return;
            }
            this.f29070e = true;
            m8807h();
            this.f29070e = false;
            if (this.f29073h == en4Var4) {
                this.f29067b = new oa1((byte) 25);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m8805f(ln4 ln4Var) {
        ln4Var.getClass();
        m8802c("removeObserver");
        oa1 oa1Var = this.f29067b;
        oa1Var.getClass();
        ft2 ft2Var = (ft2) ((xe5) oa1Var.f25076j).m12120k(ln4Var);
        if (ft2Var == null) {
            return;
        }
        ft2 ft2Var2 = ft2Var.f9974l;
        ft2 ft2Var3 = ft2Var.f9973k;
        if (ft2Var2 == null) {
            oa1Var.f25077k = ft2Var3;
        } else {
            ft2Var2.f9973k = ft2Var3;
        }
        ft2 ft2Var4 = ft2Var.f9973k;
        if (ft2Var4 == null) {
            oa1Var.f25078l = ft2Var2;
        } else {
            ft2Var4.f9974l = ft2Var2;
        }
        ft2Var.f9975m = true;
    }

    /* JADX INFO: renamed from: g */
    public final void m8806g(en4 en4Var) {
        en4Var.getClass();
        m8802c("setCurrentState");
        m8804e(en4Var);
    }

    /* JADX INFO: renamed from: h */
    public final void m8807h() {
        Object obj = ((WeakReference) this.f29068c.f1944i).get();
        if (obj == null) {
            fr2.m3619r("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        final mn4 mn4Var = (mn4) obj;
        while (true) {
            oa1 oa1Var = this.f29067b;
            final byte b = 0;
            if (((xe5) oa1Var.f25076j).f40204e == 0) {
                break;
            }
            ft2 ft2Var = (ft2) oa1Var.f25077k;
            if (ft2Var == null) {
                px7.m8571h("Collection is empty.");
                return;
            }
            en4 en4Var = ft2Var.f9972j.f27545a;
            ft2 ft2Var2 = (ft2) oa1Var.f25078l;
            if (ft2Var2 == null) {
                px7.m8571h("Collection is empty.");
                return;
            }
            en4 en4Var2 = ft2Var2.f9972j.f27545a;
            if (en4Var == en4Var2 && this.f29073h == en4Var2) {
                break;
            }
            this.f29071f = false;
            en4 en4Var3 = this.f29073h;
            if (ft2Var == null) {
                px7.m8571h("Collection is empty.");
                return;
            }
            if (en4Var3.compareTo(en4Var) < 0) {
                oa1 oa1Var2 = this.f29067b;
                y73 y73Var = new y73(this) { // from class: on4

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ qn4 f25938j;

                    {
                        this.f25938j = this;
                    }

                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj2) {
                        dn4 dn4Var;
                        dn4 dn4Var2;
                        byte b2 = b;
                        dc9 dc9Var = dc9.f5870a;
                        mn4 mn4Var2 = mn4Var;
                        qn4 qn4Var = this.f25938j;
                        Map.Entry entry = (Map.Entry) obj2;
                        switch (b2) {
                            case 0:
                                entry.getClass();
                                ln4 ln4Var = (ln4) entry.getKey();
                                pn4 pn4Var = (pn4) entry.getValue();
                                while (true) {
                                    en4 en4Var4 = pn4Var.f27545a;
                                    en4 en4Var5 = qn4Var.f29073h;
                                    ArrayList arrayList = qn4Var.f29072g;
                                    if (en4Var4.compareTo(en4Var5) <= 0 || qn4Var.f29071f) {
                                        return dc9Var;
                                    }
                                    oa1 oa1Var3 = qn4Var.f29067b;
                                    oa1Var3.getClass();
                                    ln4Var.getClass();
                                    if (!((xe5) oa1Var3.f25076j).m12112c(ln4Var)) {
                                        return dc9Var;
                                    }
                                    bn4 bn4Var = dn4.Companion;
                                    en4 en4Var6 = pn4Var.f27545a;
                                    bn4Var.getClass();
                                    en4Var6.getClass();
                                    int iOrdinal = en4Var6.ordinal();
                                    if (iOrdinal == 2) {
                                        dn4Var = dn4.ON_DESTROY;
                                    } else if (iOrdinal != 3) {
                                        dn4Var = iOrdinal != 4 ? null : dn4.ON_PAUSE;
                                    } else {
                                        dn4Var = dn4.ON_STOP;
                                    }
                                    if (dn4Var == null) {
                                        b85.m938g(pn4Var.f27545a, "no event down from ");
                                        return null;
                                    }
                                    arrayList.add(dn4Var.m2430a());
                                    pn4Var.m8454a(mn4Var2, dn4Var);
                                    xb1.m12025E0(arrayList);
                                }
                                break;
                            default:
                                entry.getClass();
                                ln4 ln4Var2 = (ln4) entry.getKey();
                                pn4 pn4Var2 = (pn4) entry.getValue();
                                while (true) {
                                    en4 en4Var7 = pn4Var2.f27545a;
                                    en4 en4Var8 = qn4Var.f29073h;
                                    ArrayList arrayList2 = qn4Var.f29072g;
                                    if (en4Var7.compareTo(en4Var8) >= 0 || qn4Var.f29071f) {
                                        return dc9Var;
                                    }
                                    oa1 oa1Var4 = qn4Var.f29067b;
                                    oa1Var4.getClass();
                                    ln4Var2.getClass();
                                    if (!((xe5) oa1Var4.f25076j).m12112c(ln4Var2)) {
                                        return dc9Var;
                                    }
                                    arrayList2.add(pn4Var2.f27545a);
                                    bn4 bn4Var2 = dn4.Companion;
                                    en4 en4Var9 = pn4Var2.f27545a;
                                    bn4Var2.getClass();
                                    en4Var9.getClass();
                                    int iOrdinal2 = en4Var9.ordinal();
                                    if (iOrdinal2 == 1) {
                                        dn4Var2 = dn4.ON_CREATE;
                                    } else if (iOrdinal2 != 2) {
                                        dn4Var2 = iOrdinal2 != 3 ? null : dn4.ON_RESUME;
                                    } else {
                                        dn4Var2 = dn4.ON_START;
                                    }
                                    if (dn4Var2 == null) {
                                        b85.m938g(pn4Var2.f27545a, "no event up from ");
                                        return null;
                                    }
                                    pn4Var2.m8454a(mn4Var2, dn4Var2);
                                    xb1.m12025E0(arrayList2);
                                }
                                break;
                        }
                    }
                };
                oa1Var2.getClass();
                for (ft2 ft2Var3 = (ft2) oa1Var2.f25078l; ft2Var3 != null; ft2Var3 = ft2Var3.f9974l) {
                    if (!ft2Var3.f9975m) {
                        y73Var.mo37c(ft2Var3);
                    }
                }
            }
            ft2 ft2Var4 = (ft2) this.f29067b.f25078l;
            if (!this.f29071f && ft2Var4 != null && this.f29073h.compareTo(ft2Var4.f9972j.f27545a) > 0) {
                oa1 oa1Var3 = this.f29067b;
                final byte b2 = 1;
                y73 y73Var2 = new y73(this) { // from class: on4

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ qn4 f25938j;

                    {
                        this.f25938j = this;
                    }

                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj2) {
                        dn4 dn4Var;
                        dn4 dn4Var2;
                        byte b3 = b2;
                        dc9 dc9Var = dc9.f5870a;
                        mn4 mn4Var2 = mn4Var;
                        qn4 qn4Var = this.f25938j;
                        Map.Entry entry = (Map.Entry) obj2;
                        switch (b3) {
                            case 0:
                                entry.getClass();
                                ln4 ln4Var = (ln4) entry.getKey();
                                pn4 pn4Var = (pn4) entry.getValue();
                                while (true) {
                                    en4 en4Var4 = pn4Var.f27545a;
                                    en4 en4Var5 = qn4Var.f29073h;
                                    ArrayList arrayList = qn4Var.f29072g;
                                    if (en4Var4.compareTo(en4Var5) <= 0 || qn4Var.f29071f) {
                                        return dc9Var;
                                    }
                                    oa1 oa1Var4 = qn4Var.f29067b;
                                    oa1Var4.getClass();
                                    ln4Var.getClass();
                                    if (!((xe5) oa1Var4.f25076j).m12112c(ln4Var)) {
                                        return dc9Var;
                                    }
                                    bn4 bn4Var = dn4.Companion;
                                    en4 en4Var6 = pn4Var.f27545a;
                                    bn4Var.getClass();
                                    en4Var6.getClass();
                                    int iOrdinal = en4Var6.ordinal();
                                    if (iOrdinal == 2) {
                                        dn4Var = dn4.ON_DESTROY;
                                    } else if (iOrdinal != 3) {
                                        dn4Var = iOrdinal != 4 ? null : dn4.ON_PAUSE;
                                    } else {
                                        dn4Var = dn4.ON_STOP;
                                    }
                                    if (dn4Var == null) {
                                        b85.m938g(pn4Var.f27545a, "no event down from ");
                                        return null;
                                    }
                                    arrayList.add(dn4Var.m2430a());
                                    pn4Var.m8454a(mn4Var2, dn4Var);
                                    xb1.m12025E0(arrayList);
                                }
                                break;
                            default:
                                entry.getClass();
                                ln4 ln4Var2 = (ln4) entry.getKey();
                                pn4 pn4Var2 = (pn4) entry.getValue();
                                while (true) {
                                    en4 en4Var7 = pn4Var2.f27545a;
                                    en4 en4Var8 = qn4Var.f29073h;
                                    ArrayList arrayList2 = qn4Var.f29072g;
                                    if (en4Var7.compareTo(en4Var8) >= 0 || qn4Var.f29071f) {
                                        return dc9Var;
                                    }
                                    oa1 oa1Var5 = qn4Var.f29067b;
                                    oa1Var5.getClass();
                                    ln4Var2.getClass();
                                    if (!((xe5) oa1Var5.f25076j).m12112c(ln4Var2)) {
                                        return dc9Var;
                                    }
                                    arrayList2.add(pn4Var2.f27545a);
                                    bn4 bn4Var2 = dn4.Companion;
                                    en4 en4Var9 = pn4Var2.f27545a;
                                    bn4Var2.getClass();
                                    en4Var9.getClass();
                                    int iOrdinal2 = en4Var9.ordinal();
                                    if (iOrdinal2 == 1) {
                                        dn4Var2 = dn4.ON_CREATE;
                                    } else if (iOrdinal2 != 2) {
                                        dn4Var2 = iOrdinal2 != 3 ? null : dn4.ON_RESUME;
                                    } else {
                                        dn4Var2 = dn4.ON_START;
                                    }
                                    if (dn4Var2 == null) {
                                        b85.m938g(pn4Var2.f27545a, "no event up from ");
                                        return null;
                                    }
                                    pn4Var2.m8454a(mn4Var2, dn4Var2);
                                    xb1.m12025E0(arrayList2);
                                }
                                break;
                        }
                    }
                };
                oa1Var3.getClass();
                for (ft2 ft2Var5 = (ft2) oa1Var3.f25077k; ft2Var5 != null; ft2Var5 = ft2Var5.f9973k) {
                    if (!ft2Var5.f9975m) {
                        y73Var2.mo37c(ft2Var5);
                    }
                }
            }
        }
        this.f29071f = false;
        this.f29074i.m7180l(this.f29073h);
    }
}
