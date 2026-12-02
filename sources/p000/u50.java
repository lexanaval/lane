package p000;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u50 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35109i;

    public /* synthetic */ u50(byte b) {
        this.f35109i = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        switch (this.f35109i) {
            case 0:
                return Float.valueOf(0.0f);
            case 1:
                return new h00(c70.f3792a, (byte) 0);
            case 2:
                return new h00(e51.f7130a, (byte) 0);
            case 3:
                return new dq2("com.skiy.lane.ui.navigation.AudioQualitySettingsRoute", ha0.INSTANCE, new Annotation[0]);
            case 4:
                return i15.m4847q(null);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new dq2("com.skiy.lane.ui.navigation.AuthGraph", vb0.INSTANCE, new Annotation[0]);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ov6.m8182j(c04.f3512a);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return f95.m3330B().toString();
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return dc9.f5870a;
            case 9:
                return new h00(l52.f19146a, (byte) 0);
            case 10:
                return new te8(jo7.m5799f(1308617531));
            case 11:
                return new h00(rg0.f30427a, (byte) 0);
            case 12:
                qg0[] qg0VarArrValues = qg0.values();
                qg0VarArrValues.getClass();
                return new dq2("com.skiy.lane.data.model.AvatarBadgeKind", qg0VarArrValues);
            case 13:
                return qg0.Companion.serializer();
            case 14:
                return qg0.Companion.serializer();
            case 15:
                return eh0.Companion.serializer();
            case 16:
                return new h00(hl8.f12990a, (byte) 0);
            case 17:
                eh0[] eh0VarArrValues = eh0.values();
                eh0VarArrValues.getClass();
                return new dq2("com.skiy.lane.data.model.AvatarFrameKind", eh0VarArrValues);
            case 18:
                return new h00(jj0.f16290a, (byte) 0);
            case 19:
                return new h00(hl8.f12990a, (byte) 0);
            case 20:
                return new h00(hl8.f12990a, (byte) 0);
            case 21:
                return new h00(mj0.f22302a, (byte) 0);
            case 22:
                return new h00(ra2.f30197a, (byte) 0);
            case 23:
                hi0 hi0Var = new hi0();
                for (int i = 0; i < 82944; i++) {
                    float f = (i % 384) / 383.0f;
                    float f2 = (i / 384) / 215.0f;
                    float f3 = 12.0f * f2;
                    float fSin = (float) Math.sin((((float) Math.sin(f3)) * 1.35f) + ((10.0f * f) - (7.0f * f2)));
                    float f4 = (f * 9.0f) + f3;
                    float f5 = 13.0f * f;
                    float fCos = (float) Math.cos((((float) Math.sin(f5)) * 1.25f) + f4);
                    float fM7751j = nv4.m7751j((0.025f * fCos) + (0.065f * fSin) + f, 0.0f, 1.0f) * 191.0f;
                    float fM7751j2 = nv4.m7751j((0.072f * fCos) + f2, 0.0f, 1.0f) * 107.0f;
                    int i2 = (int) fM7751j;
                    if (i2 > 190) {
                        i2 = 190;
                    }
                    int i3 = (int) fM7751j2;
                    if (i3 > 106) {
                        i3 = 106;
                    }
                    hi0Var.f12828a[i] = (i3 * 192) + i2;
                    hi0Var.f12829b[i] = fM7751j - i2;
                    hi0Var.f12830c[i] = fM7751j2 - i3;
                    float f6 = 1.0f - f2;
                    float fAbs = Math.abs(f - 0.5f) * 2.0f;
                    float f7 = 1.0f - ((fAbs * fAbs) * 0.38f);
                    float fAbs2 = 1.0f - Math.abs((float) Math.sin((fCos * 1.3f) + ((fSin * 1.8f) + ((f2 * 9.0f) + f5))));
                    hi0Var.f12831d[i] = (((fAbs2 * fAbs2 * 4.0f) + (11.0f * f7)) * f6) + 19.0f;
                    hi0Var.f12832e[i] = ov6.m8198z(f6, 0.085f, 0.03f, f7);
                }
                return hi0Var;
            case 24:
                return new h00(il0.f14717a, (byte) 0);
            case 25:
                return new dq2("com.skiy.lane.ui.navigation.BadgeCatalogRoute", km0.INSTANCE, new Annotation[0]);
            case 26:
                return new h00(wp0.f39090a, (byte) 0);
            case 27:
                return fu0.Companion.serializer();
            case 28:
                return fu0.Companion.serializer();
            default:
                return new h00(jo0.f16505a, (byte) 0);
        }
    }
}
