package p000;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.ServiceConfigurationError;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ls7 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20338i;

    public /* synthetic */ ls7(byte b) {
        this.f20338i = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        switch (this.f20338i) {
            case 0:
                return ov6.m8182j(c04.f3512a);
            case 1:
                return new jv7(new LinkedHashMap());
            case 2:
                return null;
            case 3:
                return new h00(th2.f33944a, (byte) 0);
            case 4:
                return new se3(hl8.f12990a, ki8.f17937a, (byte) 1);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new jy7(0);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return Float.valueOf(0.0f);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new h00(wb4.Companion.serializer(), (byte) 0);
            case 9:
                return new h00(a08.Companion.serializer(), (byte) 0);
            case 10:
                return new dq2("com.skiy.lane.ui.navigation.SearchRoute", n08.INSTANCE, new Annotation[0]);
            case 11:
                return null;
            case 12:
                return ov6.m8182j(c04.f3512a);
            case 13:
                try {
                    return fy5.m3806P(d48.m2229J0(d48.m2222C0(Arrays.asList(new ga4()).iterator())));
                } catch (Throwable th) {
                    throw new ServiceConfigurationError(th.getMessage(), th);
                }
            case 14:
                try {
                    return fy5.m3806P(d48.m2229J0(d48.m2222C0(Arrays.asList(new qa3()).iterator())));
                } catch (Throwable th2) {
                    throw new ServiceConfigurationError(th2.getMessage(), th2);
                }
            case 15:
                return new dq2("com.skiy.lane.ui.navigation.SettingsRoute", w68.INSTANCE, new Annotation[0]);
            case 16:
                return new o78();
            case 17:
                return p98.f26972a;
            case 18:
                byte[] bArr = new byte[16384];
                for (int i = 0; i < 16384; i++) {
                    int i2 = i % 128;
                    if (i2 >= 64) {
                        i2 -= 128;
                    }
                    int i3 = i / 128;
                    if (i3 >= 64) {
                        i3 -= 128;
                    }
                    int i4 = ((i2 * 1597334677) ^ (i3 * (-482951495))) * (-2048144777);
                    bArr[i] = (byte) j15.m5435C(((i4 ^ (i4 >>> 13)) & 65535) * 0.0038909912f);
                }
                return bArr;
            case 19:
                return new h00(hl8.f12990a, (byte) 0);
            case 20:
                return new h00(cd8.Companion.serializer(), (byte) 0);
            case 21:
                return new h00(hl8.f12990a, (byte) 0);
            case 22:
                return dc9.f5870a;
            case 23:
                return new dq2("com.skiy.lane.ui.navigation.StorageLimitRoute", jh8.INSTANCE, new Annotation[0]);
            case 24:
                return new dq2("com.skiy.lane.ui.navigation.StorageSettingsRoute", lh8.INSTANCE, new Annotation[0]);
            case 25:
                return new h00(C0482mz.f23022a, (byte) 0);
            case 26:
                return new dl8("string:a_technical_report_can_help_identify_what_caused", r00.m9108q0(new po7[]{new po7(ov6.m8192t("ru"), "composeResources/lane.shared.generated.resources/values-ru/interface.commonMain.cvr", 265L, 248L), new po7(ov6.m8192t("uk"), "composeResources/lane.shared.generated.resources/values-uk/interface.commonMain.cvr", 265L, 256L), new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/values/interface.commonMain.cvr", 102L, 160L)}));
            case 27:
                return new dl8("string:add_more_codes_separated_by_commas_such_as", r00.m9108q0(new po7[]{new po7(ov6.m8192t("ru"), "composeResources/lane.shared.generated.resources/values-ru/interface.commonMain.cvr", 1732L, 186L), new po7(ov6.m8192t("uk"), "composeResources/lane.shared.generated.resources/values-uk/interface.commonMain.cvr", 1716L, 170L), new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/values/interface.commonMain.cvr", 1097L, 118L)}));
            case 28:
                return new dl8("string:a_track_an_artist_or_an_album", r00.m9108q0(new po7[]{new po7(ov6.m8192t("ru"), "composeResources/lane.shared.generated.resources/values-ru/interface.commonMain.cvr", 514L, 97L), new po7(ov6.m8192t("uk"), "composeResources/lane.shared.generated.resources/values-uk/interface.commonMain.cvr", 522L, 97L), new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/values/interface.commonMain.cvr", 263L, 81L)}));
            default:
                return new dl8("string:add_to", r00.m9108q0(new po7[]{new po7(ov6.m8192t("ru"), "composeResources/lane.shared.generated.resources/values-ru/interface.commonMain.cvr", 2196L, 42L), new po7(ov6.m8192t("uk"), "composeResources/lane.shared.generated.resources/values-uk/interface.commonMain.cvr", 2168L, 38L), new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/values/interface.commonMain.cvr", 1389L, 22L)}));
        }
    }
}
