package p000;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u42 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35076i;

    public /* synthetic */ u42(byte b) {
        this.f35076i = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f35076i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return new dq2("com.skiy.lane.ui.navigation.DeveloperSettingsRoute", v42.INSTANCE, new Annotation[0]);
            case 1:
                return new dq2("com.skiy.lane.ui.navigation.DevicesSettingsRoute", o52.INSTANCE, new Annotation[0]);
            case 2:
                return dc9Var;
            case 3:
                return new h00(q62.f28423a, (byte) 0);
            case 4:
                return ov6.m8182j(c04.f3512a);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                int iHashCode = f95.m3330B().hashCode() % 20;
                return Boolean.valueOf(iHashCode + ((((iHashCode ^ 20) & ((-iHashCode) | iHashCode)) >> 31) & 20) == 0);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return st4.m9925b("io.ktor.client.plugins.SaveBody");
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ep3 ep3Var = new ep3((byte) 21);
                ep3Var.m3105S("M4,12.17C5.43,12.17 6.59,13.3 7.47,14.42C7.72,14.73 7.99,15 8.3,15.25C9.43,16.13 10.55,17.29 10.55,18.72C10.55,20.42 9.07,21.8 7.48,21.17C4.78,20.1 2.62,17.94 1.55,15.24C0.92,13.66 2.3,12.17 4,12.17ZM12.2,11.39C12.2,11.84 11.84,12.2 11.39,12.2C10.94,12.2 10.58,11.84 10.58,11.39C10.58,10.94 10.94,10.58 11.39,10.58C11.84,10.58 12.2,10.94 12.2,11.39ZM12.17,4C12.17,2.3 13.66,0.92 15.24,1.55C17.94,2.62 20.1,4.78 21.17,7.48C21.8,9.07 20.42,10.55 18.72,10.55C17.29,10.55 16.13,9.43 15.25,8.3C15,7.99 14.73,7.72 14.42,7.47C13.3,6.59 12.17,5.43 12.17,4Z");
                return ep3.m3082a0(ep3Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
                return dc9Var;
            case 10:
                return Boolean.TRUE;
            case 11:
                return new ae2("drawable:album_0", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/album_0.xml", -1L, -1L)));
            case 12:
                return new ae2("drawable:emoji_people_hugging", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/emoji_people_hugging.png", -1L, -1L)));
            case 13:
                return new ae2("drawable:album_1", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/album_1.xml", -1L, -1L)));
            case 14:
                return new ae2("drawable:emoji_waving_hand", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/emoji_waving_hand.png", -1L, -1L)));
            case 15:
                return new ae2("drawable:home_fill", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/home_fill.xml", -1L, -1L)));
            case 16:
                return new ae2("drawable:home_outline", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/home_outline.xml", -1L, -1L)));
            case 17:
                return new ae2("drawable:ic_apple", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/ic_apple.xml", -1L, -1L)));
            case 18:
                return new ae2("drawable:ic_google", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/ic_google.xml", -1L, -1L)));
            case 19:
                return new ae2("drawable:ic_import_spotify", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/ic_import_spotify.xml", -1L, -1L)));
            case 20:
                return new ae2("drawable:ic_import_yandex_music", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/ic_import_yandex_music.xml", -1L, -1L)));
            case 21:
                return new ae2("drawable:ic_lane_lossless", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/ic_lane_lossless.xml", -1L, -1L)));
            case 22:
                return new ae2("drawable:badges_guide_render", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/badges_guide_render.png", -1L, -1L)));
            case 23:
                return new ae2("drawable:ic_soundcloud", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/ic_soundcloud.png", -1L, -1L)));
            case 24:
                return new ae2("drawable:ic_spotify", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/ic_spotify.png", -1L, -1L)));
            case 25:
                return new ae2("drawable:album_2", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/album_2.xml", -1L, -1L)));
            case 26:
                return new ae2("drawable:ic_telegram", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/ic_telegram.xml", -1L, -1L)));
            case 27:
                return new ae2("drawable:illane", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/illane.xml", -1L, -1L)));
            case 28:
                return new ae2("drawable:lane_main_logo", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/lane_main_logo.xml", -1L, -1L)));
            default:
                return new ae2("drawable:memorial_candle", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/drawable/memorial_candle.png", -1L, -1L)));
        }
    }
}
