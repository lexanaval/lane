package p000;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sk8 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32504i;

    public /* synthetic */ sk8(byte b) {
        this.f32504i = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f32504i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return new dl8("string:try_a_different_username", r00.m9108q0(new po7[]{new po7(ov6.m8192t("ru"), "composeResources/lane.shared.generated.resources/values-ru/interface.commonMain.cvr", 60886L, 120L), new po7(ov6.m8192t("uk"), "composeResources/lane.shared.generated.resources/values-uk/interface.commonMain.cvr", 61538L, 112L), new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/values/interface.commonMain.cvr", 40307L, 64L)}));
            case 1:
                return new dl8("string:try_again", r00.m9108q0(new po7[]{new po7(ov6.m8192t("ru"), "composeResources/lane.shared.generated.resources/values-ru/interface.commonMain.cvr", 61159L, 61L), new po7(ov6.m8192t("uk"), "composeResources/lane.shared.generated.resources/values-uk/interface.commonMain.cvr", 61795L, 61L), new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/values/interface.commonMain.cvr", 40456L, 29L)}));
            case 2:
                return new dl8("string:try_again_importmusic", r00.m9108q0(new po7[]{new po7(ov6.m8192t("ru"), "composeResources/lane.shared.generated.resources/values-ru/interface.commonMain.cvr", 61007L, 77L), new po7(ov6.m8192t("uk"), "composeResources/lane.shared.generated.resources/values-uk/interface.commonMain.cvr", 61651L, 73L), new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/values/interface.commonMain.cvr", 40372L, 41L)}));
            case 3:
                return new dl8("string:similar_to_tracks_in_this_playlist", r00.m9108q0(new po7[]{new po7(ov6.m8192t("ru"), "composeResources/lane.shared.generated.resources/values-ru/interface.commonMain.cvr", 53402L, 126L), new po7(ov6.m8192t("uk"), "composeResources/lane.shared.generated.resources/values-uk/interface.commonMain.cvr", 54146L, 126L), new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/values/interface.commonMain.cvr", 35195L, 90L)}));
            case 4:
                return new dl8("string:snackbar_track_added_to_playlist", r00.m9108q0(new po7[]{new po7(ov6.m8192t("ru"), "composeResources/lane.shared.generated.resources/values-ru/playlist_snackbar.commonMain.cvr", 198L, 100L), new po7(ov6.m8192t("uk"), "composeResources/lane.shared.generated.resources/values-uk/playlist_snackbar.commonMain.cvr", 194L, 100L), new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/values/playlist_snackbar.commonMain.cvr", 138L, 72L)}));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return wn2.f38991i;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return "";
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new h00(hl8.f12990a, (byte) 0);
            case 9:
                return i15.m4847q(null);
            case 10:
                return new dq2("com.skiy.lane.ui.navigation.SubscriptionSettingsRoute", ln8.INSTANCE, new Annotation[0]);
            case 11:
                return i15.m4847q(null);
            case 12:
                return new gb2(0.0f);
            case 13:
            case 14:
            case 15:
                return null;
            case 16:
                return ja9.f15974a;
            case 17:
                return new p04(0L);
            case 18:
                return new p04(0L);
            case 19:
                return s22.f31454a;
            case 20:
                g48[] g48VarArr = new g48[0];
                if (nl8.m7654p0("kotlinx.datetime.TimeBased")) {
                    fr2.m3618q("Blank serial names are prohibited");
                    return null;
                }
                q91 q91Var = new q91("kotlinx.datetime.TimeBased");
                ru4 ru4Var = ru4.f31152a;
                q91Var.m8686a("nanoseconds", ru4.f31153b);
                return new i48("kotlinx.datetime.TimeBased", wl8.f38939d, q91Var.f28533c.size(), r00.m9104o0(g48VarArr), q91Var);
            case 21:
                return Float.valueOf(0.0f);
            case 22:
                return dc9Var;
            case 23:
                return i15.m4847q(Float.valueOf(1.0f));
            case 24:
                return dc9Var;
            case 25:
                return Long.valueOf(c04.f3512a.mo6876m().f13i);
            case 26:
                return dc9Var;
            case 27:
                return i15.m4847q(Boolean.FALSE);
            case 28:
                return ov6.m8182j(c04.f3512a);
            default:
                return new h00(hl8.f12990a, (byte) 0);
        }
    }
}
