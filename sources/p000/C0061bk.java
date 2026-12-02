package p000;

import android.os.Looper;
import android.view.Choreographer;
import java.lang.annotation.Annotation;
import java.util.UUID;

/* JADX INFO: renamed from: bk */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0061bk implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2770i;

    public /* synthetic */ C0061bk(byte b) {
        this.f2770i = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        Choreographer choreographer;
        byte b = this.f2770i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                AbstractC0097ck.m1772a("LocalResourceIdCache");
                throw null;
            case 1:
                AbstractC0097ck.m1772a("LocalView");
                throw null;
            case 2:
                return UUID.randomUUID();
            case 3:
                return "DEFAULT_TEST_TAG";
            case 4:
                return UUID.randomUUID();
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    f22 f22Var = p92.f26968a;
                    choreographer = (Choreographer) zl5.m13016P(sv4.f32931a, new C0006a5(2, null, (byte) 6));
                }
                C0659rq c0659rq = new C0659rq(choreographer, a25.m56j(Looper.getMainLooper()));
                return x11.m11770E(c0659rq, c0659rq.f30999t);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
                return dc9Var;
            case 10:
                return 0L;
            case 11:
                return ov6.m8182j(c04.f3512a);
            case 12:
                return new fz7("com.skiy.lane.data.model.AppNotificationResponse", fk7.m3566a(AbstractC0704sy.class), new p91[]{fk7.m3566a(sd1.class), fk7.m3566a(wd1.class), fk7.m3566a(gl5.class), fk7.m3566a(ol5.class), fk7.m3566a(ik6.class)}, new a74[]{qd1.f28643a, ud1.f35441a, el5.f7944a, ml5.f22403a, gk6.f11336a}, new Annotation[0]);
            case 13:
                return new dq2("com.skiy.lane.ui.navigation.AppearanceAnimationSpeedRoute", C0741ty.INSTANCE, new Annotation[0]);
            case 14:
                return new dq2("com.skiy.lane.ui.navigation.AppearanceLanguageRoute", C0778uy.INSTANCE, new Annotation[0]);
            case 15:
                return new dq2("com.skiy.lane.ui.navigation.AppearancePlayerRoute", C0815vy.INSTANCE, new Annotation[0]);
            case 16:
                return new dq2("com.skiy.lane.ui.navigation.AppearanceSettingsRoute", C0075bz.INSTANCE, new Annotation[0]);
            case 17:
                return new vk8("string-array:echo_stats_months_short", r00.m9108q0(new po7[]{new po7(ov6.m8192t("ru"), "composeResources/lane.shared.generated.resources/values-ru/echo_stats.commonMain.cvr", 201L, 144L), new po7(ov6.m8192t("uk"), "composeResources/lane.shared.generated.resources/values-uk/echo_stats.commonMain.cvr", 197L, 144L), new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/values/echo_stats.commonMain.cvr", 102L, 96L)}));
            case 18:
                return new h00(j60.f15758a, (byte) 0);
            case 19:
                return new h00(ua4.f35339a, (byte) 0);
            case 20:
                return new h00(ua4.f35339a, (byte) 0);
            case 21:
                return dc9Var;
            case 22:
                return i15.m4847q(Boolean.FALSE);
            case 23:
                return i15.m4847q(r30.Newest);
            case 24:
            case 27:
                return Float.valueOf(1.0f);
            case 25:
                return i15.m4847q("");
            case 26:
                return i15.m4847q("");
            case 28:
                return i15.m4847q(Boolean.FALSE);
            default:
                return dc9Var;
        }
    }
}
