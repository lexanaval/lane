package p000;

import java.lang.annotation.Annotation;
import java.util.UUID;

/* JADX INFO: renamed from: m3 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0450m3 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20760i;

    public /* synthetic */ C0450m3(byte b) {
        this.f20760i = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        switch (this.f20760i) {
            case 0:
                return new h00(hl8.f12990a, (byte) 0);
            case 1:
                return new h00(hl8.f12990a, (byte) 0);
            case 2:
                return new h00(hl8.f12990a, (byte) 0);
            case 3:
                return new dq2("com.skiy.lane.ui.navigation.AccountSettingsRoute", C0598q3.INSTANCE, new Annotation[0]);
            case 4:
                return new h00(fe9.Companion.serializer(), (byte) 0);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new h00(hl8.f12990a, (byte) 0);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new h00(hl8.f12990a, (byte) 0);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new h00(C0639r6.f30045a, (byte) 0);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return EnumC0309i9.Companion.serializer();
            case 9:
                return l14.m6466n("com.skiy.lane.data.model.ActivityEntityKind", EnumC0527o6.values(), new String[]{"track", "artist", "album", "playlist"}, new Annotation[][]{null, null, null, null});
            case 10:
                return new h00(t06.Companion.serializer(), (byte) 0);
            case 11:
                return new h00(eb6.f7433a, (byte) 0);
            case 12:
                return new h00(o56.f24855a, (byte) 0);
            case 13:
                return new h00(eb6.f7433a, (byte) 0);
            case 14:
                return new h00(o56.f24855a, (byte) 0);
            case 15:
                return ov6.m8182j(c04.f3512a);
            case 16:
                return f95.m3330B().toString();
            case 17:
                return Integer.valueOf(ce7.f4136j.mo1129d(2147418112) + 65536);
            case 18:
                return UUID.randomUUID().toString();
            case 19:
                return l14.m6466n("com.skiy.lane.data.model.ActivitySource", EnumC0309i9.values(), new String[]{"search", "library", "recommendation", "playlist", "album", "artist", "queue", "share", "other"}, new Annotation[][]{null, null, null, null, null, null, null, null, null});
            case 20:
                return i15.m4847q(Boolean.FALSE);
            case 21:
                return i15.m4847q("");
            case 22:
                return i15.m4847q(Boolean.FALSE);
            case 23:
                return i15.m4847q(Boolean.FALSE);
            case 24:
                return new h00(h39.f12127a, (byte) 0);
            case 25:
                iw5 iw5Var = AbstractC0573pf.f27206a;
                return d02.f5318a;
            case 26:
                return dc9.f5870a;
            case 27:
                AbstractC0097ck.m1772a("LocalConfiguration");
                throw null;
            case 28:
                AbstractC0097ck.m1772a("LocalContext");
                throw null;
            default:
                AbstractC0097ck.m1772a("LocalImageVectorCache");
                throw null;
        }
    }
}
