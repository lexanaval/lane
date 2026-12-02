package p000;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v96 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36799i;

    public /* synthetic */ v96(byte b) {
        this.f36799i = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        switch (this.f36799i) {
            case 0:
                return new h00(v04.f36362a, (byte) 0);
            case 1:
                return s96.Companion.serializer();
            case 2:
                return new h00(d26.f5386a, (byte) 0);
            case 3:
                return g96.Companion.serializer();
            case 4:
                return s96.Companion.serializer();
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new dq2("com.skiy.lane.ui.navigation.PlaybackSettingsRoute", ka6.INSTANCE, new Annotation[0]);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return l14.m6466n("com.skiy.lane.data.model.PlaybackStartedBy", ra6.values(), new String[]{"user", "autoplay"}, new Annotation[][]{null, null});
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ov6.m8182j(c04.f3512a);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return o86.Companion.serializer();
            case 9:
                return ra6.Companion.serializer();
            case 10:
                return vb6.Companion.serializer();
            case 11:
                return ti7.Companion.serializer();
            case 12:
                return Integer.valueOf(gc6.f10851a.size());
            case 13:
                ep3 ep3Var = new ep3((byte) 21);
                ep3Var.m3105S("M4,12.17C5.43,12.17 6.59,13.3 7.47,14.42C7.72,14.73 7.99,15 8.3,15.25C9.43,16.13 10.55,17.29 10.55,18.72C10.55,20.42 9.07,21.8 7.48,21.17C4.78,20.1 2.62,17.94 1.55,15.24C0.92,13.66 2.3,12.17 4,12.17ZM12.2,11.39C12.2,11.84 11.84,12.2 11.39,12.2C10.94,12.2 10.58,11.84 10.58,11.39C10.58,10.94 10.94,10.58 11.39,10.58C11.84,10.58 12.2,10.94 12.2,11.39ZM12.17,4C12.17,2.3 13.66,0.92 15.24,1.55C17.94,2.62 20.1,4.78 21.17,7.48C21.8,9.07 20.42,10.55 18.72,10.55C17.29,10.55 16.13,9.43 15.25,8.3C15,7.99 14.73,7.72 14.42,7.47C13.3,6.59 12.17,5.43 12.17,4Z");
                return ep3.m3082a0(ep3Var);
            case 14:
                return null;
            case 15:
                return new h00(hl8.f12990a, (byte) 0);
            case 16:
                return f95.m3330B().toString();
            case 17:
                return ov6.m8182j(c04.f3512a);
            case 18:
                return i15.m4847q(Boolean.FALSE);
            case 19:
                return i15.m4847q(Boolean.FALSE);
            case 20:
                return new jq6();
            case 21:
                return new jq6();
            case 22:
                return i15.m4847q(Boolean.FALSE);
            case 23:
                return new h00(or6.f26130a, (byte) 0);
            case 24:
                return l14.m6466n("com.skiy.lane.data.model.PlaylistTrackSort", es6.values(), new String[]{"default", "title_asc", "title_desc", "artist_asc", "artist_desc", "duration_asc", "duration_desc"}, new Annotation[][]{null, null, null, null, null, null, null});
            case 25:
            case 26:
                return "";
            case 27:
                return new zs6("plurals:badge_copies_issued", "badge_copies_issued", r00.m9108q0(new po7[]{new po7(ov6.m8192t("ru"), "composeResources/lane.shared.generated.resources/values-ru/interface.commonMain.cvr", 10L, 254L), new po7(ov6.m8192t("uk"), "composeResources/lane.shared.generated.resources/values-uk/interface.commonMain.cvr", 10L, 254L), new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/values/interface.commonMain.cvr", 10L, 91L)}));
            case 28:
                return new zs6("plurals:echo_rank_minute_unit", "echo_rank_minute_unit", r00.m9108q0(new po7[]{new po7(ov6.m8192t("ru"), "composeResources/lane.shared.generated.resources/values-ru/echo_rankings.commonMain.cvr", 10L, 116L), new po7(ov6.m8192t("uk"), "composeResources/lane.shared.generated.resources/values-uk/echo_rankings.commonMain.cvr", 10L, 128L), new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/values/echo_rankings.commonMain.cvr", 10L, 61L)}));
            default:
                return new zs6("plurals:echo_stats_different_tracks", "echo_stats_different_tracks", r00.m9108q0(new po7[]{new po7(ov6.m8192t("ru"), "composeResources/lane.shared.generated.resources/values-ru/echo_stats.commonMain.cvr", 10L, 190L), new po7(ov6.m8192t("uk"), "composeResources/lane.shared.generated.resources/values-uk/echo_stats.commonMain.cvr", 10L, 186L), new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/values/echo_stats.commonMain.cvr", 10L, 91L)}));
        }
    }
}
