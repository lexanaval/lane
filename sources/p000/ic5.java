package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ic5 implements hc5 {

    /* JADX INFO: renamed from: i */
    public final Context f14286i;

    /* JADX INFO: renamed from: j */
    public q41 f14287j;

    /* JADX INFO: renamed from: k */
    public final gy5 f14288k = new gy5(1.0f);

    /* JADX INFO: renamed from: l */
    public xf8 f14289l;

    public ic5(Context context) {
        this.f14286i = context;
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: A */
    public final qo1 mo87A(po1 po1Var) {
        return x11.m11769D(this, po1Var);
    }

    @Override // p000.hc5
    /* JADX INFO: renamed from: B */
    public final float mo1630B() {
        kg8 kg8Var;
        if (this.f14289l == null) {
            Context context = this.f14286i;
            xe5 xe5Var = co9.f4709a;
            synchronized (xe5Var) {
                Object objM12116g = xe5Var.m12116g(context);
                if (objM12116g == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    f11 f11VarM3814c = fy5.m3814c(-1, 6, null);
                    iw1 iw1Var = new iw1(new cd0(contentResolver, uriFor, new C0213fo(f11VarM3814c, a25.m56j(Looper.getMainLooper()), (byte) 1), f11VarM3814c, context, null), (byte) 11);
                    co8 co8VarM6133c = ka5.m6133c();
                    f22 f22Var = p92.f26968a;
                    objM12116g = ni0.m7553i0(iw1Var, new q41(x11.m11770E(co8VarM6133c, sv4.f32931a)), new gg8(0L), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    xe5Var.m12122m(context, objM12116g);
                }
                kg8Var = (kg8) objM12116g;
            }
            this.f14288k.m4325i(((Number) kg8Var.getValue()).floatValue());
            q41 q41Var = this.f14287j;
            if (q41Var == null) {
                fr2.m3619r("MotionDurationScale scale factor requested before recomposer loop start");
                return 0.0f;
            }
            this.f14289l = e65.m2776G(q41Var, null, null, new tw3(kg8Var, this, null, (byte) 18), 3);
        }
        return this.f14288k.m4324h();
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: J */
    public final qo1 mo88J(qo1 qo1Var) {
        return x11.m11770E(this, qo1Var);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: O */
    public final oo1 mo89O(po1 po1Var) {
        return x11.m11801y(this, po1Var);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: y */
    public final Object mo90y(m83 m83Var, Object obj) {
        return m83Var.mo5o(obj, this);
    }
}
