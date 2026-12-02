package p000;

import android.content.res.Resources;
import android.os.Build;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fr2 implements InterfaceC0789v8, a00, u61, na2, do8, qg1, ze2 {

    /* JADX INFO: renamed from: j */
    public static final fr2 f9842j = new fr2((byte) 0);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9843i;

    public /* synthetic */ fr2(byte b) {
        this.f9843i = b;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m3607c() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m3608d(int i, int i2, Object obj, String str) {
        throw new IllegalArgumentException((str + i + obj + i2 + ')').toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m3609e(int i, String str, int i2) {
        throw new IllegalArgumentException((str + i + ((char) i2)).toString());
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m3610i(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m3611j(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m3612k(Object obj, Object obj2, String str) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m3613l(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m3614m(String str) {
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m3615n() {
        throw new sf1();
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m3616o(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m3617p() {
        throw new sf1();
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m3618q(String str) {
        throw new IllegalArgumentException(str);
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m3619r(String str) {
        throw new IllegalStateException(str);
    }

    @Override // p000.ze2
    /* JADX INFO: renamed from: a */
    public final float mo1146a(float f) {
        if (f < 0.36363637f) {
            return 7.5625f * f * f;
        }
        if (f < 0.72727275f) {
            float f2 = f - 0.54545456f;
            return (7.5625f * f2 * f2) + 0.75f;
        }
        if (f < 0.90909094f) {
            float f3 = f - 0.8181818f;
            return (7.5625f * f3 * f3) + 0.9375f;
        }
        float f4 = f - 0.95454544f;
        return (7.5625f * f4 * f4) + 0.984375f;
    }

    @Override // p000.na2
    /* JADX INFO: renamed from: b */
    public final double mo954b(double d) {
        switch (this.f9843i) {
            case 12:
                double d2 = d < 0.0d ? -d : d;
                return Math.copySign(d2 >= 0.0031308049535603718d ? (Math.pow(d2, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d : d2 / 0.07739938080495357d, d);
            case 13:
                double d3 = d < 0.0d ? -d : d;
                return Math.copySign(d3 >= 0.04045d ? Math.pow((0.9478672985781991d * d3) + 0.05213270142180095d, 2.4d) : d3 * 0.07739938080495357d, d);
            case 14:
                float[] fArr = sc1.f32077a;
                return sc1.m9712b(sc1.f32079c, d);
            case 15:
                float[] fArr2 = sc1.f32077a;
                return sc1.m9711a(sc1.f32079c, d);
            case 16:
                float[] fArr3 = sc1.f32077a;
                return sc1.m9714d(sc1.f32080d, d);
            default:
                float[] fArr4 = sc1.f32077a;
                return sc1.m9713c(sc1.f32080d, d);
        }
    }

    @Override // p000.qg1
    /* JADX INFO: renamed from: f */
    public final Object mo1149f(dc1 dc1Var) {
        Set setMo2305b = dc1Var.mo2305b(qd7.m8700a(rf0.class));
        qb3 qb3Var = qb3.f28575b;
        if (qb3Var == null) {
            synchronized (qb3.class) {
                qb3Var = qb3.f28575b;
                if (qb3Var == null) {
                    qb3Var = new qb3((byte) 0);
                    qb3.f28575b = qb3Var;
                }
            }
        }
        return new x22(setMo2305b, qb3Var);
    }

    @Override // p000.InterfaceC0789v8
    /* JADX INFO: renamed from: g */
    public final void mo2117g(Object obj) {
        ((Boolean) obj).getClass();
        uc7 uc7Var = uc7.f35427a;
        uc7.m10672a();
    }

    @Override // p000.do8
    public final Object get() {
        int dimensionPixelSize;
        switch (this.f9843i) {
            case 20:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (executorServiceNewSingleThreadExecutor instanceof dc5) {
                    return (dc5) executorServiceNewSingleThreadExecutor;
                }
                return executorServiceNewSingleThreadExecutor instanceof ScheduledExecutorService ? new gc5((ScheduledExecutorService) executorServiceNewSingleThreadExecutor) : new dc5(executorServiceNewSingleThreadExecutor);
            default:
                Resources system = Resources.getSystem();
                try {
                    dimensionPixelSize = system.getDimensionPixelSize(system.getIdentifier("notification_right_icon_size", "dimen", "android"));
                    if (Build.VERSION.SDK_INT < 31) {
                        dimensionPixelSize = Integer.max(Integer.max(dimensionPixelSize, system.getDimensionPixelSize(system.getIdentifier("notification_media_image_max_width", "dimen", "android"))), system.getDimensionPixelSize(system.getIdentifier("notification_media_image_max_height", "dimen", "android")));
                    }
                    break;
                } catch (Resources.NotFoundException unused) {
                    dimensionPixelSize = (int) ((Build.VERSION.SDK_INT < 31 ? 280 : 48) * system.getDisplayMetrics().density);
                }
                return Integer.valueOf(dimensionPixelSize);
        }
    }

    @Override // p000.a00
    /* JADX INFO: renamed from: h */
    public final int mo2h(int i, ce4 ce4Var) {
        return Math.round((1.0f + (ce4Var == ce4.f4130i ? -1.0f : 1.0f)) * (i / 2.0f));
    }

    @Override // p000.u61
    public final void cancel() {
    }
}
