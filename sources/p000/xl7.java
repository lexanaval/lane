package p000;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xl7 {

    /* JADX INFO: renamed from: a */
    public Set f40557a;

    /* JADX INFO: renamed from: b */
    public fj1 f40558b;

    /* JADX INFO: renamed from: c */
    public final kf5 f40559c;

    /* JADX INFO: renamed from: d */
    public ye5 f40560d;

    /* JADX INFO: renamed from: e */
    public kf5 f40561e;

    /* JADX INFO: renamed from: f */
    public final kf5 f40562f;

    /* JADX INFO: renamed from: g */
    public final kf5 f40563g;

    /* JADX INFO: renamed from: h */
    public ye5 f40564h;

    /* JADX INFO: renamed from: i */
    public xe5 f40565i;

    /* JADX INFO: renamed from: j */
    public ArrayList f40566j;

    /* JADX INFO: renamed from: k */
    public ye5 f40567k;

    public xl7() {
        kf5 kf5Var = new kf5(0, new o93[16]);
        this.f40559c = kf5Var;
        ye5 ye5Var = hx7.f13446a;
        this.f40560d = new ye5();
        this.f40561e = kf5Var;
        this.f40562f = new kf5(0, new Object[16]);
        this.f40563g = new kf5(0, new w73[16]);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m12232f(o93 o93Var, kf5 kf5Var) {
        Object[] objArr = kf5Var.f17776i;
        int i = kf5Var.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            yl7 yl7Var = ((o93) objArr[i2]).f25019a;
            if (yl7Var instanceof f06) {
                kf5 kf5Var2 = ((f06) yl7Var).f8668j;
                if (kf5Var2.m6256j(o93Var) || m12232f(o93Var, kf5Var2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m12233a() {
        this.f40557a = null;
        this.f40558b = null;
        kf5 kf5Var = this.f40559c;
        kf5Var.m6253g();
        this.f40560d.m12611b();
        this.f40561e = kf5Var;
        this.f40562f.m6253g();
        this.f40563g.m6253g();
        this.f40564h = null;
        this.f40565i = null;
        this.f40566j = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m12234b() {
        Set set = this.f40557a;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                yl7 yl7Var = (yl7) it.next();
                it.remove();
                yl7Var.mo1110a();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12235c() {
        Set set = this.f40557a;
        if (set != null) {
            this.f40567k = null;
            kf5 kf5Var = this.f40562f;
            if (kf5Var.f17778k != 0) {
                Trace.beginSection("Compose:onForgotten");
                try {
                    ye5 ye5Var = this.f40564h;
                    int i = kf5Var.f17778k;
                    while (true) {
                        i--;
                        if (-1 >= i) {
                            break;
                        }
                        Object obj = kf5Var.f17776i[i];
                        try {
                            if (obj instanceof o93) {
                                yl7 yl7Var = ((o93) obj).f25019a;
                                set.remove(yl7Var);
                                yl7Var.mo1111b();
                            }
                            if (obj instanceof bi1) {
                                if (ye5Var == null || !ye5Var.m12612c(obj)) {
                                    ((bi1) obj).mo1174c();
                                } else {
                                    ((bi1) obj).mo1173b();
                                }
                            }
                        } catch (Throwable th) {
                            fj1 fj1Var = this.f40558b;
                            if (fj1Var != null) {
                                r00.m9112s0(th, new ee1(fj1Var, obj, (byte) 2));
                            }
                            throw th;
                        }
                    }
                    Trace.endSection();
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            }
            kf5 kf5Var2 = this.f40559c;
            if (kf5Var2.f17778k != 0) {
                Trace.beginSection("Compose:onRemembered");
                try {
                    Set set2 = this.f40557a;
                    if (set2 != null) {
                        Object[] objArr = kf5Var2.f17776i;
                        int i2 = kf5Var2.f17778k;
                        for (int i3 = 0; i3 < i2; i3++) {
                            o93 o93Var = (o93) objArr[i3];
                            yl7 yl7Var2 = o93Var.f25019a;
                            set2.remove(yl7Var2);
                            try {
                                yl7Var2.mo1112c();
                            } catch (Throwable th3) {
                                fj1 fj1Var2 = this.f40558b;
                                if (fj1Var2 != null) {
                                    r00.m9112s0(th3, new ee1(fj1Var2, o93Var, (byte) 2));
                                }
                                throw th3;
                            }
                        }
                    }
                    Trace.endSection();
                } catch (Throwable th4) {
                    Trace.endSection();
                    throw th4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m12236d() {
        kf5 kf5Var = this.f40563g;
        if (kf5Var.f17778k != 0) {
            Trace.beginSection("Compose:sideeffects");
            try {
                Object[] objArr = kf5Var.f17776i;
                int i = kf5Var.f17778k;
                for (int i2 = 0; i2 < i; i2++) {
                    ((w73) objArr[i2]).mo240b();
                }
                kf5Var.m6253g();
            } finally {
                Trace.endSection();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m12237e(o93 o93Var) {
        if (!this.f40560d.m12612c(o93Var)) {
            ye5 ye5Var = this.f40567k;
            if (ye5Var == null || !ye5Var.m12612c(o93Var)) {
                this.f40562f.m6248b(o93Var);
                return;
            }
            return;
        }
        this.f40560d.m12621l(o93Var);
        if (!this.f40561e.m6256j(o93Var)) {
            kf5 kf5Var = this.f40559c;
            if (!kf5Var.m6256j(o93Var)) {
                m12232f(o93Var, kf5Var);
            }
        }
        Set set = this.f40557a;
        if (set != null) {
            set.add(o93Var.f25019a);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12238g(Set set, fj1 fj1Var) {
        m12233a();
        this.f40557a = set;
        this.f40558b = fj1Var;
    }
}
