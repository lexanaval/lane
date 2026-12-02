package p000;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pt1 {

    /* JADX INFO: renamed from: A */
    public static final String f27810A;

    /* JADX INFO: renamed from: B */
    public static final String f27811B;

    /* JADX INFO: renamed from: C */
    public static final String f27812C;

    /* JADX INFO: renamed from: D */
    public static final String f27813D;

    /* JADX INFO: renamed from: E */
    public static final String f27814E;

    /* JADX INFO: renamed from: F */
    public static final String f27815F;

    /* JADX INFO: renamed from: G */
    public static final String f27816G;

    /* JADX INFO: renamed from: H */
    public static final String f27817H;

    /* JADX INFO: renamed from: I */
    public static final String f27818I;

    /* JADX INFO: renamed from: J */
    public static final String f27819J;

    /* JADX INFO: renamed from: K */
    public static final String f27820K;

    /* JADX INFO: renamed from: L */
    public static final String f27821L;

    /* JADX INFO: renamed from: s */
    public static final String f27822s;

    /* JADX INFO: renamed from: t */
    public static final String f27823t;

    /* JADX INFO: renamed from: u */
    public static final String f27824u;

    /* JADX INFO: renamed from: v */
    public static final String f27825v;

    /* JADX INFO: renamed from: w */
    public static final String f27826w;

    /* JADX INFO: renamed from: x */
    public static final String f27827x;

    /* JADX INFO: renamed from: y */
    public static final String f27828y;

    /* JADX INFO: renamed from: z */
    public static final String f27829z;

    /* JADX INFO: renamed from: a */
    public final CharSequence f27830a;

    /* JADX INFO: renamed from: b */
    public final Layout.Alignment f27831b;

    /* JADX INFO: renamed from: c */
    public final Layout.Alignment f27832c;

    /* JADX INFO: renamed from: d */
    public final Bitmap f27833d;

    /* JADX INFO: renamed from: e */
    public final float f27834e;

    /* JADX INFO: renamed from: f */
    public final int f27835f;

    /* JADX INFO: renamed from: g */
    public final int f27836g;

    /* JADX INFO: renamed from: h */
    public final float f27837h;

    /* JADX INFO: renamed from: i */
    public final int f27838i;

    /* JADX INFO: renamed from: j */
    public final float f27839j;

    /* JADX INFO: renamed from: k */
    public final float f27840k;

    /* JADX INFO: renamed from: l */
    public final boolean f27841l;

    /* JADX INFO: renamed from: m */
    public final int f27842m;

    /* JADX INFO: renamed from: n */
    public final int f27843n;

    /* JADX INFO: renamed from: o */
    public final float f27844o;

    /* JADX INFO: renamed from: p */
    public final int f27845p;

    /* JADX INFO: renamed from: q */
    public final float f27846q;

    /* JADX INFO: renamed from: r */
    public final int f27847r;

    static {
        new pt1("", null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
        String str = fh9.f9454a;
        f27822s = "0";
        f27823t = "h";
        f27824u = "1";
        f27825v = "2";
        f27826w = "3";
        f27827x = "i";
        f27828y = "4";
        f27829z = "5";
        f27810A = "6";
        f27811B = "7";
        f27812C = "8";
        f27813D = "9";
        f27814E = "a";
        f27815F = "b";
        f27816G = "c";
        f27817H = "d";
        f27818I = "e";
        f27819J = "f";
        f27820K = "g";
        f27821L = "j";
    }

    public pt1(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z, int i5, int i6, float f6, int i7) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            du4.m2555o(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f27830a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f27830a = charSequence.toString();
        } else {
            this.f27830a = null;
        }
        this.f27831b = alignment;
        this.f27832c = alignment2;
        this.f27833d = bitmap;
        this.f27834e = f;
        this.f27835f = i;
        this.f27836g = i2;
        this.f27837h = f2;
        this.f27838i = i3;
        this.f27839j = f4;
        this.f27840k = f5;
        this.f27841l = z;
        this.f27842m = i5;
        this.f27843n = i4;
        this.f27844o = f3;
        this.f27845p = i6;
        this.f27846q = f6;
        this.f27847r = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pt1.class != obj.getClass()) {
            return false;
        }
        pt1 pt1Var = (pt1) obj;
        if (!TextUtils.equals(this.f27830a, pt1Var.f27830a) || this.f27831b != pt1Var.f27831b || this.f27832c != pt1Var.f27832c) {
            return false;
        }
        Bitmap bitmap = pt1Var.f27833d;
        Bitmap bitmap2 = this.f27833d;
        if (bitmap2 == null) {
            if (bitmap != null) {
                return false;
            }
        } else if (bitmap == null || !bitmap2.sameAs(bitmap)) {
            return false;
        }
        return this.f27834e == pt1Var.f27834e && this.f27835f == pt1Var.f27835f && this.f27836g == pt1Var.f27836g && this.f27837h == pt1Var.f27837h && this.f27838i == pt1Var.f27838i && this.f27839j == pt1Var.f27839j && this.f27840k == pt1Var.f27840k && this.f27841l == pt1Var.f27841l && this.f27842m == pt1Var.f27842m && this.f27843n == pt1Var.f27843n && this.f27844o == pt1Var.f27844o && this.f27845p == pt1Var.f27845p && this.f27846q == pt1Var.f27846q && this.f27847r == pt1Var.f27847r;
    }

    public final int hashCode() {
        return Objects.hash(this.f27830a, this.f27831b, this.f27832c, this.f27833d, Float.valueOf(this.f27834e), Integer.valueOf(this.f27835f), Integer.valueOf(this.f27836g), Float.valueOf(this.f27837h), Integer.valueOf(this.f27838i), Float.valueOf(this.f27839j), Float.valueOf(this.f27840k), Boolean.valueOf(this.f27841l), Integer.valueOf(this.f27842m), Integer.valueOf(this.f27843n), Float.valueOf(this.f27844o), Integer.valueOf(this.f27845p), Float.valueOf(this.f27846q), Integer.valueOf(this.f27847r));
    }
}
