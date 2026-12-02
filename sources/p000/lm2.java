package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lm2 {

    /* JADX INFO: renamed from: a */
    public final C0888xx f20044a;

    /* JADX INFO: renamed from: b */
    public int f20045b;

    /* JADX INFO: renamed from: c */
    public int f20046c;

    /* JADX INFO: renamed from: d */
    public int f20047d;

    /* JADX INFO: renamed from: e */
    public int f20048e;

    public lm2(C0699st c0699st, long j) {
        String str = c0699st.f32825j;
        C0888xx c0888xx = new C0888xx();
        c0888xx.f41006d = str;
        c0888xx.f41004b = -1;
        c0888xx.f41005c = -1;
        this.f20044a = c0888xx;
        this.f20045b = dx8.m2614g(j);
        this.f20046c = dx8.m2613f(j);
        this.f20047d = -1;
        this.f20048e = -1;
        int iM2614g = dx8.m2614g(j);
        int iM2613f = dx8.m2613f(j);
        if (iM2614g < 0 || iM2614g > str.length()) {
            fr2.m3616o(tc5.m10167j(iM2614g, str.length(), "start (", ") offset is outside of text region "));
            throw null;
        }
        if (iM2613f < 0 || iM2613f > str.length()) {
            fr2.m3616o(tc5.m10167j(iM2613f, str.length(), "end (", ") offset is outside of text region "));
            throw null;
        }
        if (iM2614g <= iM2613f) {
            return;
        }
        fr2.m3618q(tc5.m10167j(iM2614g, iM2613f, "Do not set reversed range: ", " > "));
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final void m6894a(int i, int i2) {
        long jM8900c = qr4.m8900c(i, i2);
        this.f20044a.m12339m(i, "", i2);
        long jM11113D = vv6.m11113D(qr4.m8900c(this.f20045b, this.f20046c), jM8900c);
        m6901h(dx8.m2614g(jM11113D));
        m6900g(dx8.m2613f(jM11113D));
        int i3 = this.f20047d;
        if (i3 != -1) {
            long jM11113D2 = vv6.m11113D(qr4.m8900c(i3, this.f20048e), jM8900c);
            if (dx8.m2611d(jM11113D2)) {
                this.f20047d = -1;
                this.f20048e = -1;
            } else {
                this.f20047d = dx8.m2614g(jM11113D2);
                this.f20048e = dx8.m2613f(jM11113D2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final char m6895b(int i) {
        C0888xx c0888xx = this.f20044a;
        f93 f93Var = (f93) c0888xx.f41007e;
        if (f93Var == null) {
            return ((String) c0888xx.f41006d).charAt(i);
        }
        if (i < c0888xx.f41004b) {
            return ((String) c0888xx.f41006d).charAt(i);
        }
        int iM3328a = f93Var.f9003b - f93Var.m3328a();
        int i2 = c0888xx.f41004b;
        if (i >= iM3328a + i2) {
            return ((String) c0888xx.f41006d).charAt(i - ((iM3328a - c0888xx.f41005c) + i2));
        }
        int i3 = i - i2;
        int i4 = f93Var.f9005d;
        char[] cArr = f93Var.f9004c;
        return i3 < i4 ? cArr[i3] : cArr[(i3 - i4) + f93Var.f9006e];
    }

    /* JADX INFO: renamed from: c */
    public final dx8 m6896c() {
        int i = this.f20047d;
        if (i != -1) {
            return new dx8(qr4.m8900c(i, this.f20048e));
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m6897d(int i, String str, int i2) {
        C0888xx c0888xx = this.f20044a;
        if (i < 0 || i > c0888xx.m12329c()) {
            fr2.m3616o(tc5.m10167j(i, c0888xx.m12329c(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > c0888xx.m12329c()) {
            fr2.m3616o(tc5.m10167j(i2, c0888xx.m12329c(), "end (", ") offset is outside of text region "));
            return;
        }
        if (i > i2) {
            fr2.m3618q(tc5.m10167j(i, i2, "Do not set reversed range: ", " > "));
            return;
        }
        c0888xx.m12339m(i, str, i2);
        m6901h(str.length() + i);
        m6900g(str.length() + i);
        this.f20047d = -1;
        this.f20048e = -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m6898e(int i, int i2) {
        C0888xx c0888xx = this.f20044a;
        if (i < 0 || i > c0888xx.m12329c()) {
            fr2.m3616o(tc5.m10167j(i, c0888xx.m12329c(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > c0888xx.m12329c()) {
            fr2.m3616o(tc5.m10167j(i2, c0888xx.m12329c(), "end (", ") offset is outside of text region "));
        } else if (i >= i2) {
            fr2.m3618q(tc5.m10167j(i, i2, "Do not set reversed or empty range: ", " > "));
        } else {
            this.f20047d = i;
            this.f20048e = i2;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m6899f(int i, int i2) {
        C0888xx c0888xx = this.f20044a;
        if (i < 0 || i > c0888xx.m12329c()) {
            fr2.m3616o(tc5.m10167j(i, c0888xx.m12329c(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > c0888xx.m12329c()) {
            fr2.m3616o(tc5.m10167j(i2, c0888xx.m12329c(), "end (", ") offset is outside of text region "));
        } else if (i > i2) {
            fr2.m3618q(tc5.m10167j(i, i2, "Do not set reversed range: ", " > "));
        } else {
            m6901h(i);
            m6900g(i2);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m6900g(int i) {
        if (!(i >= 0)) {
            ty3.m10581a("Cannot set selectionEnd to a negative value: " + i);
        }
        this.f20046c = i;
    }

    /* JADX INFO: renamed from: h */
    public final void m6901h(int i) {
        if (!(i >= 0)) {
            ty3.m10581a("Cannot set selectionStart to a negative value: " + i);
        }
        this.f20045b = i;
    }

    public final String toString() {
        return this.f20044a.toString();
    }
}
