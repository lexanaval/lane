package p000;

import android.os.Build;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gf7 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11028i;

    public /* synthetic */ gf7(byte b) {
        this.f11028i = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        int i = 0;
        switch (this.f11028i) {
            case 0:
                List listM12032L0 = xb1.m12032L0((List) r58.f30033a.getValue(), new vk4((byte) 13));
                ArrayList arrayList = new ArrayList();
                int size = listM12032L0.size();
                while (i < size) {
                    ((ga4) listM12032L0.get(i)).getClass();
                    arrayList.add(new ox5(new wk5(new v44((byte) 16)), fk7.m3566a(rd9.class)));
                    i++;
                }
                return arrayList;
            case 1:
                List listM12032L1 = xb1.m12032L0((List) r58.f30034b.getValue(), new vk4((byte) 14));
                ArrayList arrayList2 = new ArrayList();
                int size2 = listM12032L1.size();
                while (i < size2) {
                    ((qa3) listM12032L1.get(i)).getClass();
                    arrayList2.add(Build.VERSION.SDK_INT >= 28 ? new C0475ms() : new oa3());
                    i++;
                }
                return arrayList2;
            case 2:
                return null;
            case 3:
                return new h00(pg3.f27247a, (byte) 0);
            case 4:
                return l14.m6466n("com.skiy.lane.data.model.RecommendationDiscoveryLevel", xf7.values(), new String[]{"conservative", "balanced", "adventurous"}, new Annotation[][]{null, null, null});
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return dg7.Companion.serializer();
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return l14.m6466n("com.skiy.lane.data.model.RecommendationExclusionKind", dg7.values(), new String[]{"track", "artist"}, new Annotation[][]{null, null});
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return EnumC0527o6.Companion.serializer();
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return nh7.Companion.serializer();
            case 9:
                return new h00(qg7.f28798a, (byte) 0);
            case 10:
                return nh7.Companion.serializer();
            case 11:
                return l14.m6466n("com.skiy.lane.data.model.RecommendationFeedbackValue", nh7.values(), new String[]{"more_like_this", "less_like_this"}, new Annotation[][]{null, null});
            case 12:
                return new h00(hl8.f12990a, (byte) 0);
            case 13:
                return new h00(hl8.f12990a, (byte) 0);
            case 14:
                return new h00(hl8.f12990a, (byte) 0);
            case 15:
                return xf7.Companion.serializer();
            case 16:
                return new dq2("com.skiy.lane.ui.navigation.RecommendationSettingsRoute", fi7.INSTANCE, new Annotation[0]);
            case 17:
                return EnumC0527o6.Companion.serializer();
            case 18:
                return l14.m6466n("com.skiy.lane.data.model.RecommendationWaveMode", ti7.values(), new String[]{"familiar", "balanced", "discovery"}, new Annotation[][]{null, null, null});
            case 19:
                return dj7.Companion.serializer();
            case 20:
                return new h00(ej7.f7849a, (byte) 0);
            case 21:
                return bj7.Companion.serializer();
            case 22:
                return l14.m6466n("com.skiy.lane.data.model.RecommendationWaveSourceType", bj7.values(), new String[]{"track", "playlist", "personal"}, new Annotation[][]{null, null, null});
            case 23:
                return l14.m6466n("com.skiy.lane.data.model.RecommendationWaveStatus", dj7.values(), new String[]{"preparing", "ready", "exhausted"}, new Annotation[][]{null, null, null});
            case 24:
                return yd1.Companion.serializer();
            case 25:
                return io7.f14948a;
            case 26:
                return new h00(ap7.f1446a, (byte) 0);
            case 27:
                return new h00(f54.f8843a, (byte) 0);
            case 28:
                we2 we2Var = tp7.f34510a;
                return zz1.f44125a;
            default:
                return new nr7();
        }
    }
}
