package p000;

import android.graphics.RectF;
import android.text.Layout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sw8 {

    /* JADX INFO: renamed from: a */
    public final rw8 f32982a;

    /* JADX INFO: renamed from: b */
    public final fd5 f32983b;

    /* JADX INFO: renamed from: c */
    public final long f32984c;

    /* JADX INFO: renamed from: d */
    public final float f32985d;

    /* JADX INFO: renamed from: e */
    public final float f32986e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f32987f;

    public sw8(rw8 rw8Var, fd5 fd5Var, long j) {
        this.f32982a = rw8Var;
        this.f32983b = fd5Var;
        this.f32984c = j;
        ArrayList arrayList = fd5Var.f9238h;
        float fM8999d = 0.0f;
        this.f32985d = arrayList.isEmpty() ? 0.0f : ((tx5) arrayList.get(0)).f34823a.f32532d.m8999d(0) + 0.0f;
        if (!arrayList.isEmpty()) {
            tx5 tx5Var = (tx5) xb1.m12067r0(arrayList);
            qw8 qw8Var = tx5Var.f34823a.f32532d;
            fM8999d = qw8Var.m8999d(qw8Var.f29479g - 1) + 0.0f + tx5Var.f34828f;
        }
        this.f32986e = fM8999d;
        this.f32987f = fd5Var.f9237g;
    }

    /* JADX INFO: renamed from: a */
    public final co7 m9948a(int i) {
        fd5 fd5Var = this.f32983b;
        fd5Var.m3463k(i);
        int length = ((C0699st) fd5Var.f9231a.f5823i).f32825j.length();
        ArrayList arrayList = fd5Var.f9238h;
        tx5 tx5Var = (tx5) arrayList.get(i == length ? arrayList.size() - 1 : fy4.m3737Y(i, arrayList));
        return tx5Var.f34823a.f32532d.f29478f.isRtlCharAt(tx5Var.m10429b(i)) ? co7.f4707j : co7.f4706i;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0081  */
    /* JADX WARN: Code duplicated, block: B:20:0x008b  */
    /* JADX INFO: renamed from: b */
    public final uj7 m9949b(int i) {
        float fM9006k;
        float fM9006k2;
        float fM9005j;
        float fM9005j2;
        fd5 fd5Var = this.f32983b;
        fd5Var.m3462j(i);
        ArrayList arrayList = fd5Var.f9238h;
        tx5 tx5Var = (tx5) arrayList.get(fy4.m3737Y(i, arrayList));
        C0692sm c0692sm = tx5Var.f34823a;
        int iM10429b = tx5Var.m10429b(i);
        CharSequence charSequence = c0692sm.f32533e;
        if (iM10429b < 0 || iM10429b >= charSequence.length()) {
            ty3.m10581a("offset(" + iM10429b + ") is out of bounds [0," + charSequence.length() + ")");
        }
        qw8 qw8Var = c0692sm.f32532d;
        int iM9002g = qw8Var.m9002g(iM10429b);
        float fM9004i = qw8Var.m9004i(iM9002g);
        float fM9000e = qw8Var.m9000e(iM9002g);
        Layout layout = qw8Var.f29478f;
        boolean z = layout.getParagraphDirection(iM9002g) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iM10429b);
        if (z) {
            if (zIsRtlCharAt) {
                if (zIsRtlCharAt) {
                    fM9005j = qw8Var.m9006k(iM10429b, false);
                    fM9005j2 = qw8Var.m9006k(iM10429b + 1, true);
                } else if (zIsRtlCharAt) {
                    fM9005j = qw8Var.m9005j(iM10429b, false);
                    fM9005j2 = qw8Var.m9005j(iM10429b + 1, true);
                } else {
                    fM9006k = qw8Var.m9006k(iM10429b, false);
                    fM9006k2 = qw8Var.m9006k(iM10429b + 1, true);
                }
                float f = fM9005j;
                fM9006k = fM9005j2;
                fM9006k2 = f;
            } else {
                fM9006k = qw8Var.m9005j(iM10429b, false);
                fM9006k2 = qw8Var.m9005j(iM10429b + 1, true);
            }
        } else if (zIsRtlCharAt) {
            fM9005j = qw8Var.m9005j(iM10429b, false);
            fM9005j2 = qw8Var.m9005j(iM10429b + 1, true);
            float f2 = fM9005j;
            fM9006k = fM9005j2;
            fM9006k2 = f2;
        } else {
            fM9006k = qw8Var.m9006k(iM10429b, false);
            fM9006k2 = qw8Var.m9006k(iM10429b + 1, true);
        }
        RectF rectF = new RectF(fM9006k, fM9004i, fM9006k2, fM9000e);
        float f3 = rectF.left;
        float f4 = rectF.top + 0.0f;
        float f5 = rectF.right;
        float f6 = rectF.bottom + 0.0f;
        int iFloatToRawIntBits = (int) (((long) Float.floatToRawIntBits(tx5Var.f34828f)) & 4294967295L);
        return new uj7(f3 + 0.0f, Float.intBitsToFloat(iFloatToRawIntBits) + f4, 0.0f + f5, Float.intBitsToFloat(iFloatToRawIntBits) + f6);
    }

    /* JADX INFO: renamed from: c */
    public final uj7 m9950c(int i) {
        fd5 fd5Var = this.f32983b;
        fd5Var.m3463k(i);
        int length = ((C0699st) fd5Var.f9231a.f5823i).f32825j.length();
        ArrayList arrayList = fd5Var.f9238h;
        tx5 tx5Var = (tx5) arrayList.get(i == length ? arrayList.size() - 1 : fy4.m3737Y(i, arrayList));
        C0692sm c0692sm = tx5Var.f34823a;
        int iM10429b = tx5Var.m10429b(i);
        CharSequence charSequence = c0692sm.f32533e;
        qw8 qw8Var = c0692sm.f32532d;
        if (iM10429b < 0 || iM10429b > charSequence.length()) {
            ty3.m10581a("offset(" + iM10429b + ") is out of bounds [0," + charSequence.length() + "]");
        }
        float fM9005j = qw8Var.m9005j(iM10429b, false);
        int iM9002g = qw8Var.m9002g(iM10429b);
        float fM9004i = qw8Var.m9004i(iM9002g) + 0.0f;
        float fM9000e = qw8Var.m9000e(iM9002g) + 0.0f;
        float f = 0.0f + fM9005j;
        int iFloatToRawIntBits = (int) (((long) Float.floatToRawIntBits(tx5Var.f34828f)) & 4294967295L);
        return new uj7(f, Float.intBitsToFloat(iFloatToRawIntBits) + fM9004i, f, Float.intBitsToFloat(iFloatToRawIntBits) + fM9000e);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m9951d() {
        return ((float) ((int) (this.f32984c >> 32))) < this.f32983b.f9234d;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m9952e() {
        if (m9951d()) {
            return true;
        }
        fd5 fd5Var = this.f32983b;
        return fd5Var.f9233c || ((float) ((int) (this.f32984c & 4294967295L))) < fd5Var.f9235e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sw8) {
            sw8 sw8Var = (sw8) obj;
            if (this.f32982a.equals(sw8Var.f32982a) && this.f32983b == sw8Var.f32983b && x04.m11749a(this.f32984c, sw8Var.f32984c) && this.f32985d == sw8Var.f32985d && this.f32986e == sw8Var.f32986e && this.f32987f.equals(sw8Var.f32987f)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final float m9953f(int i, boolean z) {
        fd5 fd5Var = this.f32983b;
        fd5Var.m3463k(i);
        int length = ((C0699st) fd5Var.f9231a.f5823i).f32825j.length();
        ArrayList arrayList = fd5Var.f9238h;
        tx5 tx5Var = (tx5) arrayList.get(i == length ? arrayList.size() - 1 : fy4.m3737Y(i, arrayList));
        C0692sm c0692sm = tx5Var.f34823a;
        int iM10429b = tx5Var.m10429b(i);
        qw8 qw8Var = c0692sm.f32532d;
        return z ? qw8Var.m9005j(iM10429b, false) : qw8Var.m9006k(iM10429b, false);
    }

    /* JADX INFO: renamed from: g */
    public final float m9954g(int i) {
        fd5 fd5Var = this.f32983b;
        fd5Var.m3464l(i);
        ArrayList arrayList = fd5Var.f9238h;
        tx5 tx5Var = (tx5) arrayList.get(fy4.m3738Z(i, arrayList));
        C0692sm c0692sm = tx5Var.f34823a;
        int i2 = i - tx5Var.f34826d;
        qw8 qw8Var = c0692sm.f32532d;
        return qw8Var.f29478f.getLineLeft(i2) + (i2 == qw8Var.f29479g + (-1) ? qw8Var.f29482j : 0.0f);
    }

    /* JADX INFO: renamed from: h */
    public final float m9955h(int i) {
        fd5 fd5Var = this.f32983b;
        fd5Var.m3464l(i);
        ArrayList arrayList = fd5Var.f9238h;
        tx5 tx5Var = (tx5) arrayList.get(fy4.m3738Z(i, arrayList));
        C0692sm c0692sm = tx5Var.f34823a;
        int i2 = i - tx5Var.f34826d;
        qw8 qw8Var = c0692sm.f32532d;
        return qw8Var.f29478f.getLineRight(i2) + (i2 == qw8Var.f29479g + (-1) ? qw8Var.f29483k : 0.0f);
    }

    public final int hashCode() {
        return this.f32987f.hashCode() + ml1.m7213a(this.f32986e, ml1.m7213a(this.f32985d, tc5.m10161d((this.f32983b.hashCode() + (this.f32982a.hashCode() * 31)) * 31, 31, this.f32984c), 31), 31);
    }

    /* JADX INFO: renamed from: i */
    public final int m9956i(int i) {
        fd5 fd5Var = this.f32983b;
        fd5Var.m3464l(i);
        ArrayList arrayList = fd5Var.f9238h;
        tx5 tx5Var = (tx5) arrayList.get(fy4.m3738Z(i, arrayList));
        C0692sm c0692sm = tx5Var.f34823a;
        return c0692sm.f32532d.f29478f.getLineStart(i - tx5Var.f34826d) + tx5Var.f34824b;
    }

    /* JADX INFO: renamed from: j */
    public final co7 m9957j(int i) {
        fd5 fd5Var = this.f32983b;
        fd5Var.m3463k(i);
        int length = ((C0699st) fd5Var.f9231a.f5823i).f32825j.length();
        ArrayList arrayList = fd5Var.f9238h;
        tx5 tx5Var = (tx5) arrayList.get(i == length ? arrayList.size() - 1 : fy4.m3737Y(i, arrayList));
        C0692sm c0692sm = tx5Var.f34823a;
        int iM10429b = tx5Var.m10429b(i);
        qw8 qw8Var = c0692sm.f32532d;
        return qw8Var.f29478f.getParagraphDirection(qw8Var.m9002g(iM10429b)) == 1 ? co7.f4706i : co7.f4707j;
    }

    /* JADX INFO: renamed from: k */
    public final C0951zm m9958k(int i, int i2) {
        fd5 fd5Var = this.f32983b;
        C0699st c0699st = (C0699st) fd5Var.f9231a.f5823i;
        if (i < 0 || i > i2 || i2 > c0699st.f32825j.length()) {
            int length = c0699st.f32825j.length();
            StringBuilder sbM10178u = tc5.m10178u("Start(", i, ") or End(", i2, ") is out of range [0..");
            sbM10178u.append(length);
            sbM10178u.append("), or start > end!");
            ty3.m10581a(sbM10178u.toString());
        }
        if (i == i2) {
            return AbstractC0100cn.m1818a();
        }
        C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
        fy4.m3742b0(fd5Var.f9238h, qr4.m8900c(i, i2), new wh3(c0951zmM1818a, i, i2, (byte) 1));
        return c0951zmM1818a;
    }

    /* JADX INFO: renamed from: l */
    public final long m9959l(int i) {
        int iM12338l;
        int iM12336j;
        int iM12336j2;
        fd5 fd5Var = this.f32983b;
        fd5Var.m3463k(i);
        int length = ((C0699st) fd5Var.f9231a.f5823i).f32825j.length();
        ArrayList arrayList = fd5Var.f9238h;
        tx5 tx5Var = (tx5) arrayList.get(i == length ? arrayList.size() - 1 : fy4.m3737Y(i, arrayList));
        C0692sm c0692sm = tx5Var.f34823a;
        int iM10429b = tx5Var.m10429b(i);
        C0888xx c0888xxM9007l = c0692sm.f32532d.m9007l();
        if (c0888xxM9007l.m12335i(c0888xxM9007l.m12338l(iM10429b))) {
            c0888xxM9007l.m12328b(iM10429b);
            iM12338l = iM10429b;
            while (iM12338l != -1 && (!c0888xxM9007l.m12335i(iM12338l) || c0888xxM9007l.m12331e(iM12338l))) {
                iM12338l = c0888xxM9007l.m12338l(iM12338l);
            }
        } else {
            c0888xxM9007l.m12328b(iM10429b);
            if (c0888xxM9007l.m12334h(iM10429b)) {
                iM12338l = (!c0888xxM9007l.m12332f(iM10429b) || c0888xxM9007l.m12330d(iM10429b)) ? c0888xxM9007l.m12338l(iM10429b) : iM10429b;
            } else {
                iM12338l = c0888xxM9007l.m12330d(iM10429b) ? c0888xxM9007l.m12338l(iM10429b) : -1;
            }
        }
        if (iM12338l == -1) {
            iM12338l = iM10429b;
        }
        if (c0888xxM9007l.m12331e(c0888xxM9007l.m12336j(iM10429b))) {
            c0888xxM9007l.m12328b(iM10429b);
            iM12336j = iM10429b;
            while (iM12336j != -1 && (c0888xxM9007l.m12335i(iM12336j) || !c0888xxM9007l.m12331e(iM12336j))) {
                iM12336j = c0888xxM9007l.m12336j(iM12336j);
            }
        } else {
            c0888xxM9007l.m12328b(iM10429b);
            if (c0888xxM9007l.m12330d(iM10429b)) {
                if (!c0888xxM9007l.m12332f(iM10429b) || c0888xxM9007l.m12334h(iM10429b)) {
                    iM12336j2 = c0888xxM9007l.m12336j(iM10429b);
                    iM12336j = iM12336j2;
                } else {
                    iM12336j = iM10429b;
                }
            } else if (c0888xxM9007l.m12334h(iM10429b)) {
                iM12336j2 = c0888xxM9007l.m12336j(iM10429b);
                iM12336j = iM12336j2;
            } else {
                iM12336j = -1;
            }
        }
        if (iM12336j != -1) {
            iM10429b = iM12336j;
        }
        return tx5Var.m10428a(qr4.m8900c(iM12338l, iM10429b), false);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m9960m(int i) {
        fd5 fd5Var = this.f32983b;
        fd5Var.m3464l(i);
        ArrayList arrayList = fd5Var.f9238h;
        tx5 tx5Var = (tx5) arrayList.get(fy4.m3738Z(i, arrayList));
        C0692sm c0692sm = tx5Var.f34823a;
        int i2 = i - tx5Var.f34826d;
        Layout layout = c0692sm.f32532d.f29478f;
        ThreadLocal threadLocal = vw8.f37743a;
        return layout.getEllipsisCount(i2) > 0;
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f32982a + ", multiParagraph=" + this.f32983b + ", size=" + x04.m11750b(this.f32984c) + ", firstBaseline=" + this.f32985d + ", lastBaseline=" + this.f32986e + ", placeholderRects=" + this.f32987f + ")";
    }
}
