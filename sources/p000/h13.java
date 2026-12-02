package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h13 {

    /* JADX INFO: renamed from: a */
    public static final float[] f12040a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};

    /* JADX INFO: renamed from: b */
    public static volatile jf8 f12041b = new jf8(0);

    /* JADX INFO: renamed from: c */
    public static final Object[] f12042c;

    static {
        Object[] objArr = new Object[0];
        f12042c = objArr;
        synchronized (objArr) {
            f12041b.m5693d(115, new i13(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f12041b.m5693d(130, new i13(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f12041b.m5693d(150, new i13(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f12041b.m5693d(180, new i13(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f12041b.m5693d(200, new i13(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((f12041b.m5692c(0) / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        uy3.m10833b("You should only apply non-linear scaling to font scales > 1");
    }

    /* JADX INFO: renamed from: a */
    public static g13 m4353a(float f) {
        float fM5692c;
        g13 i13Var;
        float[] fArr = f12040a;
        if (f < 1.03f) {
            return null;
        }
        jf8 jf8Var = f12041b;
        int i = (int) (f * 100.0f);
        jf8Var.getClass();
        g13 g13Var = (g13) j15.m5455k(jf8Var, i);
        if (g13Var != null) {
            return g13Var;
        }
        jf8 jf8Var2 = f12041b;
        if (jf8Var2.f16167i) {
            j15.m5456l(jf8Var2);
        }
        int iM5451g = j15.m5451g(jf8Var2.f16170l, i, jf8Var2.f16168j);
        jf8 jf8Var3 = f12041b;
        if (iM5451g >= 0) {
            return (g13) jf8Var3.m5695f(iM5451g);
        }
        int i2 = -(iM5451g + 1);
        int i3 = i2 - 1;
        if (i2 >= jf8Var3.m5694e()) {
            i13 i13Var2 = new i13(new float[]{1.0f}, new float[]{f});
            m4354b(f, i13Var2);
            return i13Var2;
        }
        if (i3 < 0) {
            i13Var = new i13(fArr, fArr);
            fM5692c = 1.0f;
        } else {
            fM5692c = f12041b.m5692c(i3) / 100.0f;
            i13Var = (g13) f12041b.m5695f(i3);
        }
        float fM5692c2 = f12041b.m5692c(i2) / 100.0f;
        float fMax = (Math.max(0.0f, Math.min(1.0f, fM5692c == fM5692c2 ? 0.0f : (f - fM5692c) / (fM5692c2 - fM5692c))) * 1.0f) + 0.0f;
        g13 g13Var2 = (g13) f12041b.m5695f(i2);
        float[] fArr2 = new float[9];
        for (int i4 = 0; i4 < 9; i4++) {
            float f2 = fArr[i4];
            float fMo3898b = i13Var.mo3898b(f2);
            fArr2[i4] = ((g13Var2.mo3898b(f2) - fMo3898b) * fMax) + fMo3898b;
        }
        i13 i13Var3 = new i13(fArr, fArr2);
        m4354b(f, i13Var3);
        return i13Var3;
    }

    /* JADX INFO: renamed from: b */
    public static void m4354b(float f, i13 i13Var) {
        synchronized (f12042c) {
            jf8 jf8VarClone = f12041b.clone();
            jf8VarClone.m5693d((int) (f * 100.0f), i13Var);
            f12041b = jf8VarClone;
        }
    }
}
