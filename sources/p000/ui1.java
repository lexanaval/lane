package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ui1 {

    /* JADX INFO: renamed from: a */
    public final k93 f35685a;

    /* JADX INFO: renamed from: b */
    public q71 f35686b;

    /* JADX INFO: renamed from: c */
    public boolean f35687c;

    /* JADX INFO: renamed from: f */
    public int f35690f;

    /* JADX INFO: renamed from: g */
    public int f35691g;

    /* JADX INFO: renamed from: l */
    public int f35696l;

    /* JADX INFO: renamed from: d */
    public final y04 f35688d = new y04((byte) 1);

    /* JADX INFO: renamed from: e */
    public boolean f35689e = true;

    /* JADX INFO: renamed from: h */
    public final ArrayList f35692h = new ArrayList();

    /* JADX INFO: renamed from: i */
    public int f35693i = -1;

    /* JADX INFO: renamed from: j */
    public int f35694j = -1;

    /* JADX INFO: renamed from: k */
    public int f35695k = -1;

    public ui1(k93 k93Var, q71 q71Var) {
        this.f35685a = k93Var;
        this.f35686b = q71Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m10715a() {
        m10717c();
        ArrayList arrayList = this.f35692h;
        if (arrayList.isEmpty()) {
            this.f35691g++;
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10716b() {
        int i = this.f35691g;
        if (i > 0) {
            uu5 uu5Var = this.f35686b.f28453G;
            uu5Var.m10809N(qu5.f29372c);
            uu5Var.f36146g[uu5Var.f36147h - uu5Var.f36144e[uu5Var.f36145f - 1].f32892a] = i;
            this.f35691g = 0;
        }
        ArrayList arrayList = this.f35692h;
        if (arrayList.isEmpty()) {
            return;
        }
        q71 q71Var = this.f35686b;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i2] = arrayList.get(i2);
        }
        q71Var.getClass();
        if (size != 0) {
            uu5 uu5Var2 = q71Var.f28453G;
            uu5Var2.m10809N(tt5.f34651c);
            gp4.m4230I(uu5Var2, 0, objArr);
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: c */
    public final void m10717c() {
        int i = this.f35696l;
        if (i > 0) {
            int i2 = this.f35693i;
            if (i2 >= 0) {
                m10716b();
                uu5 uu5Var = this.f35686b.f28453G;
                uu5Var.m10809N(iu5.f15228c);
                int i3 = uu5Var.f36147h - uu5Var.f36144e[uu5Var.f36145f - 1].f32892a;
                int[] iArr = uu5Var.f36146g;
                iArr[i3] = i2;
                iArr[i3 + 1] = i;
                this.f35693i = -1;
            } else {
                int i4 = this.f35695k;
                int i5 = this.f35694j;
                m10716b();
                uu5 uu5Var2 = this.f35686b.f28453G;
                uu5Var2.m10809N(eu5.f8413c);
                int i6 = uu5Var2.f36147h - uu5Var2.f36144e[uu5Var2.f36145f - 1].f32892a;
                int[] iArr2 = uu5Var2.f36146g;
                iArr2[i6 + 1] = i4;
                iArr2[i6] = i5;
                iArr2[i6 + 2] = i;
                this.f35694j = -1;
                this.f35695k = -1;
            }
            this.f35696l = 0;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10718d(boolean z) {
        fc8 fc8Var = this.f35685a.f17457G;
        int i = z ? fc8Var.f9207i : fc8Var.f9205g;
        int i2 = i - this.f35690f;
        if (i2 < 0) {
            xi1.m12177a("Tried to seek backward");
        }
        if (i2 > 0) {
            uu5 uu5Var = this.f35686b.f28453G;
            uu5Var.m10809N(mt5.f22754c);
            uu5Var.f36146g[uu5Var.f36147h - uu5Var.f36144e[uu5Var.f36145f - 1].f32892a] = i2;
            this.f35690f = i;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m10719e(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                xi1.m12177a("Invalid remove index " + i);
            }
            if (this.f35693i == i) {
                this.f35696l += i2;
                return;
            }
            m10717c();
            this.f35693i = i;
            this.f35696l = i2;
        }
    }
}
