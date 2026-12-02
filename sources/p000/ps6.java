package p000;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ps6 implements g48, i51 {

    /* JADX INFO: renamed from: a */
    public final String f27776a;

    /* JADX INFO: renamed from: b */
    public final u93 f27777b;

    /* JADX INFO: renamed from: c */
    public final int f27778c;

    /* JADX INFO: renamed from: d */
    public int f27779d = -1;

    /* JADX INFO: renamed from: e */
    public final String[] f27780e;

    /* JADX INFO: renamed from: f */
    public final List[] f27781f;

    /* JADX INFO: renamed from: g */
    public ArrayList f27782g;

    /* JADX INFO: renamed from: h */
    public final boolean[] f27783h;

    /* JADX INFO: renamed from: i */
    public Map f27784i;

    /* JADX INFO: renamed from: j */
    public final kf4 f27785j;

    /* JADX INFO: renamed from: k */
    public final kf4 f27786k;

    /* JADX INFO: renamed from: l */
    public final kf4 f27787l;

    public ps6(String str, u93 u93Var, int i) {
        this.f27776a = str;
        this.f27777b = u93Var;
        this.f27778c = i;
        String[] strArr = new String[i];
        final byte b = 0;
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.f27780e = strArr;
        int i3 = this.f27778c;
        this.f27781f = new List[i3];
        this.f27783h = new boolean[i3];
        this.f27784i = xn2.f40641i;
        w73 w73Var = new w73(this) { // from class: os6

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ps6 f26179j;

            {
                this.f26179j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                ArrayList arrayList;
                byte b2 = b;
                ps6 ps6Var = this.f26179j;
                switch (b2) {
                    case 0:
                        u93 u93Var2 = ps6Var.f27777b;
                        return u93Var2 != null ? u93Var2.mo21b() : e72.f7258k;
                    case 1:
                        u93 u93Var3 = ps6Var.f27777b;
                        if (u93Var3 != null) {
                            a74[] a74VarArrMo5326a = u93Var3.mo5326a();
                            arrayList = new ArrayList(a74VarArrMo5326a.length);
                            for (a74 a74Var : a74VarArrMo5326a) {
                                arrayList.add(a74Var.mo24e());
                            }
                        } else {
                            arrayList = null;
                        }
                        return iz1.m5368r(arrayList);
                    default:
                        return Integer.valueOf(f95.m3349q(ps6Var, (g48[]) ps6Var.f27786k.getValue()));
                }
            }
        };
        hj4 hj4Var = hj4.f12910j;
        this.f27785j = o99.m7840K(hj4Var, w73Var);
        final byte b2 = 1;
        this.f27786k = o99.m7840K(hj4Var, new w73(this) { // from class: os6

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ps6 f26179j;

            {
                this.f26179j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                ArrayList arrayList;
                byte b3 = b2;
                ps6 ps6Var = this.f26179j;
                switch (b3) {
                    case 0:
                        u93 u93Var2 = ps6Var.f27777b;
                        return u93Var2 != null ? u93Var2.mo21b() : e72.f7258k;
                    case 1:
                        u93 u93Var3 = ps6Var.f27777b;
                        if (u93Var3 != null) {
                            a74[] a74VarArrMo5326a = u93Var3.mo5326a();
                            arrayList = new ArrayList(a74VarArrMo5326a.length);
                            for (a74 a74Var : a74VarArrMo5326a) {
                                arrayList.add(a74Var.mo24e());
                            }
                        } else {
                            arrayList = null;
                        }
                        return iz1.m5368r(arrayList);
                    default:
                        return Integer.valueOf(f95.m3349q(ps6Var, (g48[]) ps6Var.f27786k.getValue()));
                }
            }
        });
        final byte b3 = 2;
        this.f27787l = o99.m7840K(hj4Var, new w73(this) { // from class: os6

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ps6 f26179j;

            {
                this.f26179j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                ArrayList arrayList;
                byte b4 = b3;
                ps6 ps6Var = this.f26179j;
                switch (b4) {
                    case 0:
                        u93 u93Var2 = ps6Var.f27777b;
                        return u93Var2 != null ? u93Var2.mo21b() : e72.f7258k;
                    case 1:
                        u93 u93Var3 = ps6Var.f27777b;
                        if (u93Var3 != null) {
                            a74[] a74VarArrMo5326a = u93Var3.mo5326a();
                            arrayList = new ArrayList(a74VarArrMo5326a.length);
                            for (a74 a74Var : a74VarArrMo5326a) {
                                arrayList.add(a74Var.mo24e());
                            }
                        } else {
                            arrayList = null;
                        }
                        return iz1.m5368r(arrayList);
                    default:
                        return Integer.valueOf(f95.m3349q(ps6Var, (g48[]) ps6Var.f27786k.getValue()));
                }
            }
        });
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: a */
    public final String mo3220a() {
        return this.f27776a;
    }

    @Override // p000.i51
    /* JADX INFO: renamed from: b */
    public final Set mo4380b() {
        return this.f27784i.keySet();
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: d */
    public final int mo3926d(String str) {
        str.getClass();
        Integer num = (Integer) this.f27784i.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: e */
    public yy4 mo536e() {
        return wl8.f38939d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ps6) {
            g48 g48Var = (g48) obj;
            if (this.f27776a.equals(g48Var.mo3220a()) && Arrays.equals((g48[]) this.f27786k.getValue(), (g48[]) ((ps6) obj).f27786k.getValue())) {
                int iMo3927f = g48Var.mo3927f();
                int i = this.f27778c;
                if (i == iMo3927f) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (z14.m12812k(mo537j(i2).mo3220a(), g48Var.mo537j(i2).mo3220a()) && z14.m12812k(mo537j(i2).mo536e(), g48Var.mo537j(i2).mo536e())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: f */
    public final int mo3927f() {
        return this.f27778c;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: g */
    public final String mo3928g(int i) {
        return this.f27780e[i];
    }

    @Override // p000.g48
    public final List getAnnotations() {
        ArrayList arrayList = this.f27782g;
        return arrayList == null ? wn2.f38991i : arrayList;
    }

    public int hashCode() {
        return ((Number) this.f27787l.getValue()).intValue();
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: i */
    public final List mo3930i(int i) {
        List list = this.f27781f[i];
        return list == null ? wn2.f38991i : list;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: j */
    public g48 mo537j(int i) {
        return ((a74[]) this.f27785j.getValue())[i].mo24e();
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: k */
    public final boolean mo3931k(int i) {
        return this.f27783h[i];
    }

    /* JADX INFO: renamed from: l */
    public final void m8493l(String str, boolean z) {
        str.getClass();
        int i = this.f27779d + 1;
        this.f27779d = i;
        String[] strArr = this.f27780e;
        strArr[i] = str;
        this.f27783h[i] = z;
        this.f27781f[i] = null;
        if (i == this.f27778c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.f27784i = map;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m8494m(Annotation annotation) {
        annotation.getClass();
        ArrayList arrayList = this.f27782g;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            this.f27782g = arrayList;
        }
        arrayList.getClass();
        arrayList.add(annotation);
    }

    public String toString() {
        return f95.m3331C(this);
    }
}
