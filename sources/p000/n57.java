package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n57 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ y57 f23295a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ef5 f23296b;

    public n57(y57 y57Var, ef5 ef5Var) {
        this.f23295a = y57Var;
        this.f23296b = ef5Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m7414a() {
        if (this.f23295a.m12436a()) {
            return;
        }
        ((w73) this.f23296b.getValue()).mo240b();
    }

    /* JADX INFO: renamed from: b */
    public final void m7415b(int i, int i2) {
        y57 y57Var = this.f23295a;
        mg8 mg8Var = y57Var.f41359h;
        if (!y57Var.m12439d() || 1 > i || i >= 3 || 1 > i2 || i2 >= 3 || i == i2) {
            return;
        }
        if (!y57Var.m12440e()) {
            y57Var.m12445j();
            return;
        }
        List list = ((z57) mg8Var.getValue()).f42938h;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((wg0) it.next()).f38650a == i) {
                    z57 z57Var = (z57) mg8Var.getValue();
                    List<wg0> list2 = ((z57) mg8Var.getValue()).f42938h;
                    ArrayList arrayList = new ArrayList(yb1.m12566V(list2, 10));
                    for (wg0 wg0VarM11493a : list2) {
                        int i3 = wg0VarM11493a.f38650a;
                        if (i3 == i) {
                            wg0VarM11493a = wg0.m11493a(wg0VarM11493a, i2, 0.0f, 30);
                        } else if (i3 == i2) {
                            wg0VarM11493a = wg0.m11493a(wg0VarM11493a, i, 0.0f, 30);
                        }
                        arrayList.add(wg0VarM11493a);
                    }
                    y57Var.m12437b(z57.m12890a(z57Var, false, false, null, null, null, false, null, xb1.m12032L0(arrayList, new vk4((byte) 10)), null, 0, null, null, false, false, null, null, false, false, false, false, 1048447));
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m7416c(int i) {
        y57 y57Var = this.f23295a;
        y57Var.getClass();
        if (1 > i || i >= 3 || !y57Var.m12439d()) {
            return;
        }
        if (!y57Var.m12440e()) {
            y57Var.m12445j();
            return;
        }
        mg8 mg8Var = y57Var.f41359h;
        mg8Var.m7181m(null, z57.m12890a((z57) mg8Var.getValue(), false, false, null, null, null, false, null, null, f57.f8852k, i, "", null, false, false, null, null, false, false, false, false, 1046783));
        if (y57Var.f41366o) {
            return;
        }
        y57Var.m12442g();
    }

    /* JADX INFO: renamed from: d */
    public final void m7417d() {
        y57 y57Var = this.f23295a;
        if (((z57) y57Var.f41359h.getValue()).f42932b) {
            return;
        }
        xf8 xf8Var = y57Var.f41367p;
        if (xf8Var == null || !xf8Var.mo892g()) {
            if (!y57Var.f41371t || y57Var.f41372u) {
                y57Var.m12441f(true);
            } else {
                y57Var.m12444i();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7418e(ch0 ch0Var) {
        y57 y57Var = this.f23295a;
        y57Var.getClass();
        eh0 eh0Var = ch0Var.f4273a;
        if (y57Var.m12439d()) {
            if (eh0Var == eh0.f7672m && !y57Var.m12440e()) {
                y57Var.m12445j();
                return;
            }
            float f = ch0Var.f4275c;
            List<String> list = ch0Var.f4274b;
            if (Math.abs(f) <= Float.MAX_VALUE) {
                int size = list.size();
                if (!list.isEmpty()) {
                    for (String str : list) {
                        Pattern patternCompile = Pattern.compile("#[0-9a-fA-F]{6}");
                        patternCompile.getClass();
                        str.getClass();
                        if (!patternCompile.matcher(str).matches()) {
                            return;
                        }
                    }
                }
                int iOrdinal = eh0Var.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    if (size != 0) {
                        return;
                    }
                } else if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        fr2.m3615n();
                        return;
                    } else if (2 > size || size >= 4) {
                        return;
                    }
                } else if (size != 1) {
                    return;
                }
                y57Var.m12437b(z57.m12890a((z57) y57Var.f41359h.getValue(), false, false, null, null, null, false, ch0Var, null, null, 0, null, null, false, false, null, null, false, false, false, false, 1048511));
            }
        }
    }
}
