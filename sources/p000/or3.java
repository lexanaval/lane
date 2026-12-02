package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class or3 {

    /* JADX INFO: renamed from: a */
    public final String f26109a;

    /* JADX INFO: renamed from: b */
    public final float f26110b;

    /* JADX INFO: renamed from: c */
    public final float f26111c;

    /* JADX INFO: renamed from: d */
    public final float f26112d;

    /* JADX INFO: renamed from: e */
    public final float f26113e;

    /* JADX INFO: renamed from: f */
    public final long f26114f;

    /* JADX INFO: renamed from: g */
    public final int f26115g;

    /* JADX INFO: renamed from: h */
    public final boolean f26116h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f26117i;

    /* JADX INFO: renamed from: j */
    public final nr3 f26118j;

    /* JADX INFO: renamed from: k */
    public boolean f26119k;

    public or3(String str, float f, float f2, float f3, float f4, long j, int i, boolean z, int i2) {
        str = (i2 & 1) != 0 ? "" : str;
        long j2 = (i2 & 32) != 0 ? bc1.f2455i : j;
        int i3 = (i2 & 64) != 0 ? 5 : i;
        boolean z2 = (i2 & 128) != 0 ? false : z;
        this.f26109a = str;
        this.f26110b = f;
        this.f26111c = f2;
        this.f26112d = f3;
        this.f26113e = f4;
        this.f26114f = j2;
        this.f26115g = i3;
        this.f26116h = z2;
        ArrayList arrayList = new ArrayList();
        this.f26117i = arrayList;
        nr3 nr3Var = new nr3(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.f26118j = nr3Var;
        arrayList.add(nr3Var);
    }

    /* JADX INFO: renamed from: b */
    public static void m8121b(or3 or3Var, String str, List list) {
        or3Var.m8123a(str, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, list);
    }

    /* JADX INFO: renamed from: d */
    public static void m8122d(or3 or3Var, ArrayList arrayList, te8 te8Var) {
        or3Var.m8124c(1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0, 0, 2, te8Var, null, "", arrayList);
    }

    /* JADX INFO: renamed from: a */
    public final void m8123a(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list) {
        if (this.f26119k) {
            sy3.m9965b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        this.f26117i.add(new nr3(str, f, f2, f3, f4, f5, f6, f7, list, 512));
    }

    /* JADX INFO: renamed from: c */
    public final void m8124c(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, int i2, int i3, o01 o01Var, o01 o01Var2, String str, List list) {
        if (this.f26119k) {
            sy3.m9965b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ArrayList arrayList = this.f26117i;
        ((nr3) arrayList.get(arrayList.size() - 1)).f24264j.add(new ki9(f, f2, f3, f4, f5, f6, f7, i, i2, i3, o01Var, o01Var2, str, list));
    }

    /* JADX INFO: renamed from: e */
    public final pr3 m8125e() {
        if (this.f26119k) {
            sy3.m9965b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        while (this.f26117i.size() > 1) {
            m8126f();
        }
        nr3 nr3Var = this.f26118j;
        pr3 pr3Var = new pr3(this.f26109a, this.f26110b, this.f26111c, this.f26112d, this.f26113e, new gi9(nr3Var.f24255a, nr3Var.f24256b, nr3Var.f24257c, nr3Var.f24258d, nr3Var.f24259e, nr3Var.f24260f, nr3Var.f24261g, nr3Var.f24262h, nr3Var.f24263i, nr3Var.f24264j), this.f26114f, this.f26115g, this.f26116h);
        this.f26119k = true;
        return pr3Var;
    }

    /* JADX INFO: renamed from: f */
    public final void m8126f() {
        if (this.f26119k) {
            sy3.m9965b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ArrayList arrayList = this.f26117i;
        nr3 nr3Var = (nr3) arrayList.remove(arrayList.size() - 1);
        ((nr3) arrayList.get(arrayList.size() - 1)).f24264j.add(new gi9(nr3Var.f24255a, nr3Var.f24256b, nr3Var.f24257c, nr3Var.f24258d, nr3Var.f24259e, nr3Var.f24260f, nr3Var.f24261g, nr3Var.f24262h, nr3Var.f24263i, nr3Var.f24264j));
    }
}
