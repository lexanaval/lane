package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a36 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f113a;

    /* JADX INFO: renamed from: b */
    public int f114b;

    /* JADX INFO: renamed from: c */
    public boolean f115c;

    /* JADX INFO: renamed from: d */
    public hn2 f116d;
    private volatile /* synthetic */ Object interceptors$delegate;

    public a36(hn2... hn2VarArr) {
        C0823w5.m11368c();
        this.f113a = zl5.m13010J(Arrays.copyOf(hn2VarArr, hn2VarArr.length));
        this.interceptors$delegate = null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:30:0x006a  */
    /* JADX WARN: Code duplicated, block: B:32:0x007f A[LOOP:2: B:31:0x007d->B:32:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008b A[LOOP:1: B:25:0x005c->B:34:0x008b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x008e A[EDGE_INSN: B:45:0x008e->B:35:0x008e BREAK  A[LOOP:1: B:25:0x005c->B:34:0x008b], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final Object m93a(Object obj, Object obj2, nn1 nn1Var) {
        ArrayList arrayList;
        int size;
        int i;
        Object obj3;
        t26 t26Var;
        List list;
        int size2;
        int i2;
        int size3;
        qo1 qo1VarMo914q = nn1Var.mo914q();
        if (((List) this.interceptors$delegate) == null) {
            int i3 = this.f114b;
            if (i3 == 0) {
                this.interceptors$delegate = wn2.f38991i;
                this.f115c = false;
                this.f116d = null;
            } else {
                ArrayList arrayList2 = this.f113a;
                if (i3 != 1 || (size3 = arrayList2.size() - 1) < 0) {
                    arrayList = new ArrayList();
                    size = arrayList2.size() - 1;
                    if (size >= 0) {
                        i = 0;
                        while (true) {
                            obj3 = arrayList2.get(i);
                            if (obj3 instanceof t26) {
                                t26Var = (t26) obj3;
                            } else {
                                t26Var = null;
                            }
                            if (t26Var != null) {
                                list = t26Var.f33280c;
                                arrayList.ensureCapacity(list.size() + arrayList.size());
                                size2 = list.size();
                                for (i2 = 0; i2 < size2; i2++) {
                                    arrayList.add(list.get(i2));
                                }
                            }
                            if (i != size) {
                                break;
                            }
                            i++;
                        }
                    }
                    this.interceptors$delegate = arrayList;
                    this.f115c = false;
                    this.f116d = null;
                } else {
                    int i4 = 0;
                    while (true) {
                        Object obj4 = arrayList2.get(i4);
                        t26 t26Var2 = obj4 instanceof t26 ? (t26) obj4 : null;
                        if (t26Var2 != null && !t26Var2.f33280c.isEmpty()) {
                            List list2 = t26Var2.f33280c;
                            t26Var2.f33281d = true;
                            this.interceptors$delegate = list2;
                            this.f115c = false;
                            this.f116d = t26Var2.f33278a;
                        } else if (i4 != size3) {
                            i4++;
                        } else {
                            arrayList = new ArrayList();
                            size = arrayList2.size() - 1;
                            if (size >= 0) {
                                i = 0;
                                while (true) {
                                    obj3 = arrayList2.get(i);
                                    if (obj3 instanceof t26) {
                                        t26Var = (t26) obj3;
                                    } else {
                                        t26Var = null;
                                    }
                                    if (t26Var != null) {
                                        list = t26Var.f33280c;
                                        arrayList.ensureCapacity(list.size() + arrayList.size());
                                        size2 = list.size();
                                        while (i2 < size2) {
                                            arrayList.add(list.get(i2));
                                        }
                                    }
                                    if (i != size) {
                                        break;
                                        break;
                                    }
                                    i++;
                                }
                            }
                            this.interceptors$delegate = arrayList;
                            this.f115c = false;
                            this.f116d = null;
                        }
                    }
                }
            }
        }
        this.f115c = true;
        List list3 = (List) this.interceptors$delegate;
        list3.getClass();
        boolean zMo96d = mo96d();
        obj2.getClass();
        qo1VarMo914q.getClass();
        return ((c36.f3625a || zMo96d) ? new hz1(obj, list3, obj2, qo1VarMo914q) : new yo8(obj2, obj, list3)).mo844a(nn1Var, obj2);
    }

    /* JADX INFO: renamed from: b */
    public final t26 m94b(hn2 hn2Var) {
        ArrayList arrayList = this.f113a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == hn2Var) {
                t26 t26Var = new t26(hn2Var, f36.f8782c);
                arrayList.set(i, t26Var);
                return t26Var;
            }
            if (obj instanceof t26) {
                t26 t26Var2 = (t26) obj;
                if (t26Var2.f33278a == hn2Var) {
                    return t26Var2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final int m95c(hn2 hn2Var) {
        ArrayList arrayList = this.f113a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == hn2Var || ((obj instanceof t26) && ((t26) obj).f33278a == hn2Var)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo96d();

    /* JADX INFO: renamed from: e */
    public final boolean m97e(hn2 hn2Var) {
        ArrayList arrayList = this.f113a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == hn2Var) {
                return true;
            }
            if ((obj instanceof t26) && ((t26) obj).f33278a == hn2Var) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m98f(hn2 hn2Var, hn2 hn2Var2) {
        hn2Var.getClass();
        if (m97e(hn2Var2)) {
            return;
        }
        int iM95c = m95c(hn2Var);
        if (iM95c != -1) {
            this.f113a.add(iM95c, new t26(hn2Var2, new e36()));
        } else {
            throw new C0373k0("Phase " + hn2Var + " was not registered for this pipeline", (byte) 3);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m99g(hn2 hn2Var, n83 n83Var) {
        hn2Var.getClass();
        t26 t26VarM94b = m94b(hn2Var);
        if (t26VarM94b == null) {
            throw new C0373k0("Phase " + hn2Var + " was not registered for this pipeline", (byte) 3);
        }
        List list = (List) this.interceptors$delegate;
        if (!this.f113a.isEmpty() && list != null && !this.f115c && (!(list instanceof s64) || (list instanceof u64))) {
            if (z14.m12812k(this.f116d, hn2Var)) {
                list.add(n83Var);
            } else if (hn2Var == xb1.m12067r0(this.f113a) || m95c(hn2Var) == this.f113a.size() - 1) {
                t26 t26VarM94b2 = m94b(hn2Var);
                t26VarM94b2.getClass();
                if (t26VarM94b2.f33281d) {
                    t26VarM94b2.f33280c = new ArrayList(t26VarM94b2.f33280c);
                    t26VarM94b2.f33281d = false;
                }
                t26VarM94b2.f33280c.add(n83Var);
                list.add(n83Var);
            }
            this.f114b++;
            return;
        }
        if (t26VarM94b.f33281d) {
            t26VarM94b.f33280c = new ArrayList(t26VarM94b.f33280c);
            t26VarM94b.f33281d = false;
        }
        t26VarM94b.f33280c.add(n83Var);
        this.f114b++;
        this.interceptors$delegate = null;
        this.f115c = false;
        this.f116d = null;
    }
}
