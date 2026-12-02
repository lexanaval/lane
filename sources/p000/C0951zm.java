package p000;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: renamed from: zm */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0951zm {

    /* JADX INFO: renamed from: a */
    public final Path f43576a;

    /* JADX INFO: renamed from: b */
    public RectF f43577b;

    /* JADX INFO: renamed from: c */
    public float[] f43578c;

    /* JADX INFO: renamed from: d */
    public Matrix f43579d;

    public C0951zm(Path path) {
        this.f43576a = path;
    }

    /* JADX INFO: renamed from: a */
    public static void m13049a(C0951zm c0951zm, C0951zm c0951zm2) {
        Path path = c0951zm.f43576a;
        if (c0951zm2 != null) {
            path.addPath(c0951zm2.f43576a, Float.intBitsToFloat(0), Float.intBitsToFloat(0));
        } else {
            px7.m8575l("Unable to obtain android.graphics.Path");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m13050b(C0951zm c0951zm, uj7 uj7Var) {
        c0951zm.getClass();
        float f = uj7Var.f35799a;
        float f2 = uj7Var.f35802d;
        float f3 = uj7Var.f35801c;
        float f4 = uj7Var.f35800b;
        if (Float.isNaN(f) || Float.isNaN(f4) || Float.isNaN(f3) || Float.isNaN(f2)) {
            AbstractC0100cn.m1819b("Invalid rectangle, make sure no value is NaN");
        }
        RectF rectF = c0951zm.f43577b;
        if (rectF == null) {
            rectF = new RectF();
            c0951zm.f43577b = rectF;
        }
        rectF.set(uj7Var.f35799a, f4, f3, f2);
        Path path = c0951zm.f43576a;
        RectF rectF2 = c0951zm.f43577b;
        rectF2.getClass();
        path.addRect(rectF2, Path.Direction.CCW);
    }

    /* JADX INFO: renamed from: c */
    public static void m13051c(C0951zm c0951zm, jt7 jt7Var) {
        RectF rectF = c0951zm.f43577b;
        if (rectF == null) {
            rectF = new RectF();
            c0951zm.f43577b = rectF;
        }
        float f = jt7Var.f16770a;
        long j = jt7Var.f16777h;
        long j2 = jt7Var.f16776g;
        long j3 = jt7Var.f16775f;
        long j4 = jt7Var.f16774e;
        rectF.set(f, jt7Var.f16771b, jt7Var.f16772c, jt7Var.f16773d);
        float[] fArr = c0951zm.f43578c;
        if (fArr == null) {
            fArr = new float[8];
            c0951zm.f43578c = fArr;
        }
        fArr[0] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j3 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j3 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j2 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j2 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j & 4294967295L));
        Path path = c0951zm.f43576a;
        RectF rectF2 = c0951zm.f43577b;
        rectF2.getClass();
        float[] fArr2 = c0951zm.f43578c;
        fArr2.getClass();
        path.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }

    /* JADX INFO: renamed from: d */
    public final void m13052d() {
        this.f43576a.close();
    }

    /* JADX INFO: renamed from: e */
    public final void m13053e(float f, float f2, float f3, float f4, float f5, float f6) {
        this.f43576a.cubicTo(f, f2, f3, f4, f5, f6);
    }

    /* JADX INFO: renamed from: f */
    public final uj7 m13054f() {
        RectF rectF = this.f43577b;
        if (rectF == null) {
            rectF = new RectF();
            this.f43577b = rectF;
        }
        this.f43576a.computeBounds(rectF, true);
        return new uj7(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX INFO: renamed from: g */
    public final void m13055g(float f, float f2) {
        this.f43576a.lineTo(f, f2);
    }

    /* JADX INFO: renamed from: h */
    public final void m13056h(float f, float f2) {
        this.f43576a.moveTo(f, f2);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m13057i(C0951zm c0951zm, C0951zm c0951zm2, int i) {
        Path.Op op;
        if (i == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i == 1) {
            op = Path.Op.INTERSECT;
        } else if (i == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (c0951zm instanceof C0951zm) {
            Path path = c0951zm.f43576a;
            if (c0951zm2 != null) {
                return this.f43576a.op(path, c0951zm2.f43576a, op);
            }
        }
        px7.m8575l("Unable to obtain android.graphics.Path");
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final void m13058j() {
        this.f43576a.reset();
    }

    /* JADX INFO: renamed from: k */
    public final void m13059k() {
        this.f43576a.rewind();
    }

    /* JADX INFO: renamed from: l */
    public final void m13060l(int i) {
        this.f43576a.setFillType(i == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    /* JADX INFO: renamed from: m */
    public final void m13061m(long j) {
        Matrix matrix = this.f43579d;
        if (matrix == null) {
            this.f43579d = new Matrix();
        } else {
            matrix.reset();
        }
        Matrix matrix2 = this.f43579d;
        matrix2.getClass();
        matrix2.setTranslate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        Matrix matrix3 = this.f43579d;
        matrix3.getClass();
        this.f43576a.transform(matrix3);
    }
}
