package p000;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gp0 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11588i;

    public /* synthetic */ gp0(byte b) {
        this.f11588i = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f11588i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return new dq2("com.skiy.lane.ui.navigation.BadgeGuideRoute", hp0.INSTANCE, new Annotation[0]);
            case 1:
                return ym3.m12673a(new op0((byte) 2));
            case 2:
            case 3:
            case 4:
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return null;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new h00(jr0.f16701a, (byte) 0);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new h00(ra2.f30197a, (byte) 0);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new h00(ra2.f30197a, (byte) 0);
            case 9:
                fu0[] fu0VarArrValues = fu0.values();
                fu0VarArrValues.getClass();
                return new dq2("com.skiy.lane.data.model.BadgeSignal", fu0VarArrValues);
            case 10:
                return i15.m4847q(Boolean.FALSE);
            case 11:
            case 12:
                return null;
            case 13:
                return vx0.f37748c;
            case 14:
                return new h00(hl8.f12990a, (byte) 0);
            case 15:
                hl8 hl8Var = hl8.f12990a;
                return new se3(hl8Var, hl8Var, (byte) 1);
            case 16:
                return new h00(xn8.f40673a, (byte) 0);
            case 17:
                return new h00(hl8.f12990a, (byte) 0);
            case 18:
                return new se3(hl8.f12990a, q51.f28366a, (byte) 1);
            case 19:
            case 20:
                return dc9Var;
            case 21:
                return Boolean.TRUE;
            case 22:
                return l14.m6466n("com.skiy.lane.data.model.CommentReportReason", yd1.values(), new String[]{"spam", "abuse", "hate_speech", "sexual_content", "violence", "other"}, new Annotation[][]{null, null, null, null, null, null});
            case 23:
                he1[] he1VarArrValues = he1.values();
                he1VarArrValues.getClass();
                return new dq2("com.skiy.lane.data.model.CommentSortBy", he1VarArrValues);
            case 24:
                return new dq2("com.skiy.lane.ui.navigation.CommunityRoute", cf1.INSTANCE, new Annotation[0]);
            case 25:
                return dc9Var;
            case 26:
                return new te4(2);
            case 27:
            case 28:
            default:
                return null;
        }
    }
}
