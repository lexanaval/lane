package p000;

import android.text.Layout;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fd5 {

    /* JADX INFO: renamed from: a */
    public final dc1 f9231a;

    /* JADX INFO: renamed from: b */
    public final int f9232b;

    /* JADX INFO: renamed from: c */
    public final boolean f9233c;

    /* JADX INFO: renamed from: d */
    public final float f9234d;

    /* JADX INFO: renamed from: e */
    public final float f9235e;

    /* JADX INFO: renamed from: f */
    public final int f9236f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f9237g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f9238h;

    public fd5(dc1 dc1Var, long j, int i, int i2) {
        int i3;
        boolean z;
        int i4;
        int iM7602g;
        int i5;
        this.f9231a = dc1Var;
        this.f9232b = i;
        if (nl1.m7605j(j) != 0 || nl1.m7604i(j) != 0) {
            ty3.m10581a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) dc1Var.f5827m;
        int size = arrayList2.size();
        float f = 0.0f;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 >= size) {
                i3 = 0;
                z = false;
                break;
            }
            ux5 ux5Var = (ux5) arrayList2.get(i6);
            C0840wm c0840wm = ux5Var.f36254a;
            int iM7603h = nl1.m7603h(j);
            if (nl1.m7598c(j)) {
                i4 = i6;
                iM7602g = nl1.m7602g(j) - ((int) Math.ceil(f));
                if (iM7602g < 0) {
                    iM7602g = 0;
                }
            } else {
                i4 = i6;
                iM7602g = nl1.m7602g(j);
            }
            i3 = 0;
            C0692sm c0692sm = new C0692sm(c0840wm, this.f9232b - i7, i2, ol1.m8072b(0, iM7603h, 0, iM7602g, 5));
            float f2 = c0692sm.f32534f + f;
            qw8 qw8Var = c0692sm.f32532d;
            int i8 = i7 + qw8Var.f29479g;
            arrayList.add(new tx5(c0692sm, ux5Var.f36255b, ux5Var.f36256c, i7, i8, f, f2));
            if (!qw8Var.f29476d) {
                if (i8 == this.f9232b) {
                    i5 = i4;
                    if (i5 != zl5.m13046y((ArrayList) this.f9231a.f5827m)) {
                    }
                } else {
                    i5 = i4;
                }
                i6 = i5 + 1;
                i7 = i8;
                f = f2;
            }
            z = true;
            i7 = i8;
            f = f2;
            break;
        }
        this.f9235e = f;
        this.f9236f = i7;
        this.f9233c = z;
        this.f9238h = arrayList;
        this.f9234d = nl1.m7603h(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i9 = i3; i9 < size2; i9++) {
            tx5 tx5Var = (tx5) arrayList.get(i9);
            List list = tx5Var.f34823a.f32535g;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i10 = i3; i10 < size3; i10++) {
                uj7 uj7Var = (uj7) list.get(i10);
                arrayList4.add(uj7Var != null ? uj7Var.m10739m(((long) Float.floatToRawIntBits(tx5Var.f34828f)) & 4294967295L) : null);
            }
            xb1.m12045Y(arrayList3, arrayList4);
        }
        if (arrayList3.size() < ((List) this.f9231a.f5824j).size()) {
            int size4 = ((List) this.f9231a.f5824j).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i11 = i3; i11 < size4; i11++) {
                arrayList5.add(null);
            }
            arrayList3 = xb1.m12073x0(arrayList3, arrayList5);
        }
        this.f9237g = arrayList3;
    }

    /* JADX INFO: renamed from: a */
    public final void m3453a(long j, float[] fArr) {
        m3462j(dx8.m2614g(j));
        m3463k(dx8.m2613f(j));
        ak7 ak7Var = new ak7();
        ak7Var.f987i = 0;
        fy4.m3742b0(this.f9238h, j, new ty0(j, (Object) fArr, (Object) ak7Var, (Object) new zj7(), (byte) 4));
    }

    /* JADX INFO: renamed from: b */
    public final float m3454b(int i) {
        m3464l(i);
        ArrayList arrayList = this.f9238h;
        tx5 tx5Var = (tx5) arrayList.get(fy4.m3738Z(i, arrayList));
        C0692sm c0692sm = tx5Var.f34823a;
        return c0692sm.f32532d.m9000e(i - tx5Var.f34826d) + tx5Var.f34828f;
    }

    /* JADX INFO: renamed from: c */
    public final int m3455c(int i, boolean z) {
        int iM9001f;
        m3464l(i);
        ArrayList arrayList = this.f9238h;
        tx5 tx5Var = (tx5) arrayList.get(fy4.m3738Z(i, arrayList));
        C0692sm c0692sm = tx5Var.f34823a;
        int i2 = i - tx5Var.f34826d;
        qw8 qw8Var = c0692sm.f32532d;
        if (z) {
            Layout layout = qw8Var.f29478f;
            ThreadLocal threadLocal = vw8.f37743a;
            if (layout.getEllipsisCount(i2) <= 0 || qw8Var.f29474b != TextUtils.TruncateAt.END) {
                dc1 dc1VarM8998c = qw8Var.m8998c();
                Layout layout2 = (Layout) dc1VarM8998c.f5823i;
                iM9001f = dc1VarM8998c.m2327y(layout2.getLineEnd(i2), layout2.getLineStart(i2));
            } else {
                iM9001f = layout.getEllipsisStart(i2) + layout.getLineStart(i2);
            }
        } else {
            iM9001f = qw8Var.m9001f(i2);
        }
        return iM9001f + tx5Var.f34824b;
    }

    /* JADX INFO: renamed from: d */
    public final int m3456d(int i) {
        int iM3737Y;
        int length = ((C0699st) this.f9231a.f5823i).f32825j.length();
        ArrayList arrayList = this.f9238h;
        if (i >= length) {
            iM3737Y = arrayList.size() - 1;
        } else {
            iM3737Y = i < 0 ? 0 : fy4.m3737Y(i, arrayList);
        }
        tx5 tx5Var = (tx5) arrayList.get(iM3737Y);
        return tx5Var.f34823a.f32532d.m9002g(tx5Var.m10429b(i)) + tx5Var.f34826d;
    }

    /* JADX INFO: renamed from: e */
    public final int m3457e(float f) {
        int lineForVertical;
        ArrayList arrayList = this.f9238h;
        tx5 tx5Var = (tx5) arrayList.get(fy4.m3740a0(arrayList, f));
        int i = tx5Var.f34825c - tx5Var.f34824b;
        int i2 = tx5Var.f34826d;
        if (i == 0) {
            return i2;
        }
        C0692sm c0692sm = tx5Var.f34823a;
        float f2 = f - tx5Var.f34828f;
        qw8 qw8Var = c0692sm.f32532d;
        int i3 = (int) (f2 - 0.0f);
        int i4 = qw8Var.f29479g;
        if (i4 <= 0) {
            lineForVertical = 0;
        } else {
            lineForVertical = qw8Var.f29478f.getLineForVertical(i3 - qw8Var.f29480h);
            int i5 = i4 - 1;
            if (lineForVertical > i5) {
                lineForVertical = i5;
            }
        }
        return lineForVertical + i2;
    }

    /* JADX INFO: renamed from: f */
    public final float m3458f(int i) {
        m3464l(i);
        ArrayList arrayList = this.f9238h;
        tx5 tx5Var = (tx5) arrayList.get(fy4.m3738Z(i, arrayList));
        C0692sm c0692sm = tx5Var.f34823a;
        return c0692sm.f32532d.m9004i(i - tx5Var.f34826d) + tx5Var.f34828f;
    }

    /* JADX INFO: renamed from: g */
    public final int m3459g(long j) {
        int offsetForHorizontal;
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        ArrayList arrayList = this.f9238h;
        tx5 tx5Var = (tx5) arrayList.get(fy4.m3740a0(arrayList, fIntBitsToFloat));
        int i2 = tx5Var.f34825c;
        int i3 = tx5Var.f34824b;
        if (i2 - i3 == 0) {
            return i3;
        }
        C0692sm c0692sm = tx5Var.f34823a;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat(i) - tx5Var.f34828f;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
        qw8 qw8Var = c0692sm.f32532d;
        int lineForVertical = qw8Var.f29478f.getLineForVertical(((int) (Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits)) - 0.0f)) - qw8Var.f29480h);
        int i4 = qw8Var.f29479g;
        Layout layout = qw8Var.f29478f;
        if (lineForVertical >= i4) {
            offsetForHorizontal = layout.getText().length();
        } else {
            offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, (qw8Var.m8997b(lineForVertical) * (-1.0f)) + Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)));
        }
        return offsetForHorizontal + i3;
    }

    /* JADX INFO: renamed from: h */
    public final long m3460h(uj7 uj7Var, int i, px7 px7Var) {
        long jM10428a;
        long j;
        float f = uj7Var.f35800b;
        ArrayList arrayList = this.f9238h;
        int iM3740a0 = fy4.m3740a0(arrayList, f);
        float f2 = ((tx5) arrayList.get(iM3740a0)).f34829g;
        float f3 = uj7Var.f35802d;
        if (f2 >= f3 || iM3740a0 == arrayList.size() - 1) {
            tx5 tx5Var = (tx5) arrayList.get(iM3740a0);
            return tx5Var.m10428a(tx5Var.f34823a.m9897b(uj7Var.m10739m(((long) Float.floatToRawIntBits(-tx5Var.f34828f)) & 4294967295L), i, px7Var), true);
        }
        int iM3740a1 = fy4.m3740a0(arrayList, f3);
        long jM10428a2 = dx8.f6868b;
        while (true) {
            jM10428a = dx8.f6868b;
            if (!dx8.m2610c(jM10428a2, jM10428a) || iM3740a0 > iM3740a1) {
                break;
            }
            tx5 tx5Var2 = (tx5) arrayList.get(iM3740a0);
            jM10428a2 = tx5Var2.m10428a(tx5Var2.f34823a.m9897b(uj7Var.m10739m(((long) Float.floatToRawIntBits(-tx5Var2.f34828f)) & 4294967295L), i, px7Var), true);
            iM3740a0++;
        }
        if (dx8.m2610c(jM10428a2, jM10428a)) {
            return jM10428a;
        }
        while (true) {
            j = dx8.f6868b;
            if (!dx8.m2610c(jM10428a, j) || iM3740a0 > iM3740a1) {
                break;
            }
            tx5 tx5Var3 = (tx5) arrayList.get(iM3740a1);
            jM10428a = tx5Var3.m10428a(tx5Var3.f34823a.m9897b(uj7Var.m10739m(((long) Float.floatToRawIntBits(-tx5Var3.f34828f)) & 4294967295L), i, px7Var), true);
            iM3740a1--;
        }
        return dx8.m2610c(jM10428a, j) ? jM10428a2 : qr4.m8900c((int) (jM10428a2 >> 32), (int) (jM10428a & 4294967295L));
    }

    /* JADX INFO: renamed from: i */
    public final void m3461i(x61 x61Var, long j, g78 g78Var, ms8 ms8Var, nd2 nd2Var) {
        x61Var.mo9341i();
        ArrayList arrayList = this.f9238h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            tx5 tx5Var = (tx5) arrayList.get(i);
            tx5Var.f34823a.m9900e(x61Var, j, g78Var, ms8Var, nd2Var);
            x61Var.mo9347o(0.0f, tx5Var.f34823a.f32534f);
        }
        x61Var.mo9349q();
    }

    /* JADX INFO: renamed from: j */
    public final void m3462j(int i) {
        C0699st c0699st = (C0699st) this.f9231a.f5823i;
        if (i < 0 || i >= c0699st.f32825j.length()) {
            ty3.m10581a("offset(" + i + ") is out of bounds [0, " + c0699st.f32825j.length() + ")");
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3463k(int i) {
        C0699st c0699st = (C0699st) this.f9231a.f5823i;
        if (i < 0 || i > c0699st.f32825j.length()) {
            ty3.m10581a("offset(" + i + ") is out of bounds [0, " + c0699st.f32825j.length() + "]");
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m3464l(int i) {
        boolean z = false;
        int i2 = this.f9236f;
        if (i >= 0 && i < i2) {
            z = true;
        }
        if (z) {
            return;
        }
        ty3.m10581a("lineIndex(" + i + ") is out of bounds [0, " + i2 + ")");
    }
}
