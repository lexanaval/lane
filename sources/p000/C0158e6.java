package p000;

import com.skiy.lane.activity.ActivityDatabase;
import com.skiy.lane.data.local.PlaylistMetadataDatabase;
import com.skiy.lane.player.NativeLaneMediaSessionService;
import com.skiy.lane.player.PersonalWaveDatabase;
import com.skiy.lane.player.PlaybackDatabase;

/* JADX INFO: renamed from: e6 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0158e6 implements w73 {

    /* JADX INFO: renamed from: j */
    public static final C0158e6 f7175j = new C0158e6((byte) 0);

    /* JADX INFO: renamed from: k */
    public static final C0158e6 f7176k = new C0158e6((byte) 1);

    /* JADX INFO: renamed from: l */
    public static final C0158e6 f7177l = new C0158e6((byte) 2);

    /* JADX INFO: renamed from: m */
    public static final C0158e6 f7178m = new C0158e6((byte) 3);

    /* JADX INFO: renamed from: n */
    public static final C0158e6 f7179n = new C0158e6((byte) 4);

    /* JADX INFO: renamed from: o */
    public static final C0158e6 f7180o = new C0158e6((byte) 5);

    /* JADX INFO: renamed from: p */
    public static final C0158e6 f7181p = new C0158e6((byte) 6);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7182i;

    public C0158e6(NativeLaneMediaSessionService nativeLaneMediaSessionService) {
        this.f7182i = (byte) 7;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        switch (this.f7182i) {
            case 0:
                return (cs7) zl5.m13041t(ActivityDatabase.class);
            case 1:
                return new bc1(jo7.m5799f(1308617531));
            case 2:
                return new bc1(bc1.f2448b);
            case 3:
                return "There is more input to consume";
            case 4:
                return (cs7) zl5.m13041t(PersonalWaveDatabase.class);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return (cs7) zl5.m13041t(PlaybackDatabase.class);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return (cs7) zl5.m13041t(PlaylistMetadataDatabase.class);
            default:
                dc1 dc1Var = fv7.f10085P;
                if (dc1Var != null) {
                    return ((qx7) ((s58) dc1Var.f5825k).f31638m).m9028e(fk7.m3566a(wh5.class), null, null);
                }
                fr2.m3619r("KoinApplication has not been started");
                return null;
        }
    }

    public /* synthetic */ C0158e6(byte b) {
        this.f7182i = b;
    }
}
