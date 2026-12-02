package p000;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hj2 {

    /* JADX INFO: renamed from: a */
    public static final String[] f12891a;

    /* JADX INFO: renamed from: b */
    public static final String[] f12892b;

    static {
        String[] strArr = new String[6];
        for (int i = 0; i < 6; i++) {
            strArr[i] = ov6.m8185m(i, "node");
        }
        f12891a = strArr;
        String[] strArr2 = new String[6];
        for (int i2 = 0; i2 < 6; i2++) {
            strArr2[i2] = ov6.m8185m(i2, "color");
        }
        f12892b = strArr2;
    }

    /* JADX INFO: renamed from: a */
    public static final void m4567a(w73 w73Var, ob5 ob5Var, C0765ul c0765ul, k93 k93Var, int i) {
        w73Var.getClass();
        k93Var.m6067d0(-1374815333);
        int i2 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6070f(ob5Var) ? 32 : 16) | (k93Var.m6070f(c0765ul) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
            }
            k93Var.m6091q();
            int i3 = Build.VERSION.SDK_INT;
            C0769up c0769up = ti1.f33974a;
            m83 m83Var = null;
            if (i3 >= 33) {
                k93Var.m6065c0(1453111161);
                Object objM6051Q = k93Var.m6051Q();
                if (objM6051Q == c0769up) {
                    try {
                        AbstractC0672s2.m9540i();
                        final RuntimeShader runtimeShaderM9532a = AbstractC0672s2.m9532a(eg2.f7637a);
                        final Paint paint = new Paint();
                        paint.setShader(runtimeShaderM9532a);
                        m83Var = new m83() { // from class: gg2
                            @Override // p000.m83
                            /* JADX INFO: renamed from: o */
                            public final Object mo5o(Object obj, Object obj2) {
                                RuntimeShader runtimeShader = runtimeShaderM9532a;
                                md2 md2Var = (md2) obj;
                                fg2 fg2Var = (fg2) obj2;
                                md2Var.getClass();
                                fg2Var.getClass();
                                Canvas canvasM10714b = AbstractC0762ui.m10714b(md2Var.mo194y0().m7923v());
                                if (canvasM10714b.isHardwareAccelerated()) {
                                    runtimeShader.setFloatUniform("viewport", fg2Var.f9345c);
                                    runtimeShader.setFloatUniform("base", fg2Var.f9348f);
                                    runtimeShader.setFloatUniform("grade", fg2Var.f9347e);
                                    runtimeShader.setFloatUniform("optics", fg2Var.f9346d);
                                    for (int i4 = 0; i4 < 6; i4++) {
                                        runtimeShader.setFloatUniform(hj2.f12891a[i4], fg2Var.f9344b[i4]);
                                        runtimeShader.setFloatUniform(hj2.f12892b[i4], fg2Var.f9343a[i4]);
                                    }
                                    canvasM10714b.drawRect(0.0f, 0.0f, Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)), Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)), paint);
                                } else {
                                    hj2.m4568b(md2Var, fg2Var);
                                }
                                return dc9.f5870a;
                            }
                        };
                    } catch (IllegalArgumentException unused) {
                    }
                    k93Var.m6083l0(m83Var);
                    objM6051Q = m83Var;
                }
                m83Var = (m83) objM6051Q;
            } else {
                k93Var.m6065c0(1453151832);
            }
            k93Var.m6090p(false);
            m83 m83Var2 = m83Var;
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new fg2();
                k93Var.m6083l0(objM6051Q2);
            }
            fg2 fg2Var = (fg2) objM6051Q2;
            boolean zM6074h = ((i2 & 14) == 4) | k93Var.m6074h(fg2Var) | k93Var.m6070f(m83Var2) | ((((i2 & 896) ^ 384) > 256 && k93Var.m6074h(c0765ul)) || (i2 & 384) == 256);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h || objM6051Q3 == c0769up) {
                C0437lr c0437lr = new C0437lr(w73Var, fg2Var, m83Var2, c0765ul, (byte) 5);
                k93Var.m6083l0(c0437lr);
                objM6051Q3 = c0437lr;
            }
            z14.m12803a(ob5Var, (y73) objM6051Q3, k93Var, (i2 >> 3) & 14);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ig2(w73Var, ob5Var, c0765ul, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m4568b(md2 md2Var, fg2 fg2Var) {
        fg2Var.getClass();
        md2.m7146Y(md2Var, m4569c(fg2Var.f9348f), 0L, 0L, 0.0f, null, null, 126);
        for (int i = 0; i < 6; i++) {
            float[] fArr = fg2Var.f9344b[i];
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) * fArr[0])) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) * fArr[1])) & 4294967295L);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) / fArr[2];
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) / fArr[3];
            if (fIntBitsToFloat > 0.0f && fIntBitsToFloat2 > 0.0f) {
                long jM4569c = m4569c(fg2Var.f9343a[i]);
                float f = fIntBitsToFloat * 1.7f;
                yd7 yd7Var = new yd7(zl5.m13005E(new bc1(jM4569c), new bc1(bc1.m1005c(0.65f, jM4569c)), new bc1(bc1.m1005c(0.0f, jM4569c))), null, jFloatToRawIntBits, f, 0);
                float f2 = fIntBitsToFloat2 / fIntBitsToFloat;
                oa1 oa1VarMo194y0 = md2Var.mo194y0();
                long jM7889E = oa1VarMo194y0.m7889E();
                oa1VarMo194y0.m7923v().mo9341i();
                try {
                    ((ct7) oa1VarMo194y0.f25076j).m2128u(jFloatToRawIntBits, 1.0f, f2);
                    md2.m7151m(md2Var, yd7Var, f, jFloatToRawIntBits, null, 120);
                    ov6.m8194v(oa1VarMo194y0, jM7889E);
                } catch (Throwable th) {
                    ov6.m8194v(oa1VarMo194y0, jM7889E);
                    throw th;
                }
            }
        }
        md2.m7144Q0(md2Var, new oo4(zl5.m13005E(new bc1(bc1.f2454h), new bc1(bc1.m1005c(0.35f, bc1.f2448b))), null, ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) * 0.5f)) & 4294967295L, ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)))) & 4294967295L, 0), 0L, 0L, 0.0f, null, null, 0, 126);
    }

    /* JADX INFO: renamed from: c */
    public static final long m4569c(float[] fArr) {
        double[] dArr = i70.f13933a;
        double[] dArrM4896e = i70.m4896e(fArr[0], fArr[1], fArr[2]);
        ArrayList arrayList = new ArrayList(3);
        for (int i = 0; i < 3; i++) {
            double dM7750i = nv4.m7750i(dArrM4896e[i], 0.0d, 1.0d);
            arrayList.add(Double.valueOf(dM7750i <= 0.0031308d ? dM7750i * 12.92d : (Math.pow(dM7750i, 0.4166666666666667d) * 1.055d) - 0.055d));
        }
        double[] dArrM12037Q0 = xb1.m12037Q0(arrayList);
        return jo7.m5802i((float) dArrM12037Q0[0], (float) dArrM12037Q0[1], (float) dArrM12037Q0[2], 0.0f, 24);
    }
}
