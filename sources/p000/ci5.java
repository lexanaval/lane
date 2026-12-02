package p000;

import android.graphics.PathMeasure;
import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ci5 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f4363i;

    public /* synthetic */ ci5(byte b) {
        this.f4363i = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        switch (this.f4363i) {
            case 0:
                rg2 rg2Var = new rg2((byte) 10);
                rg2Var.m9271f(fk7.m3566a(di5.class), new yx4((byte) 14));
                return rg2Var.m9274n();
            case 1:
                q41 q41VarM5358e = iz1.m5358e(tn2.f34412i);
                iz1.m5366m(q41VarM5358e, null);
                return q41VarM5358e;
            case 2:
                return z41.f42824a;
            case 3:
                return ub9.f35402a;
            case 4:
                return AbstractC0704sy.Companion.serializer();
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new dq2("com.skiy.lane.ui.navigation.NotificationsRoute", sn5.INSTANCE, new Annotation[0]);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new dq2("com.skiy.lane.ui.navigation.OfflineMusicRoute", sp5.INSTANCE, new Annotation[0]);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new er5(new dr5());
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new uv5();
            case 9:
                return new C0064bn(new PathMeasure());
            case 10:
                return fe9.Companion.serializer();
            case 11:
                return new dq2("com.skiy.lane.ui.navigation.PeopleSearchRoute", e16.INSTANCE, new Annotation[0]);
            case 12:
                return ti7.Companion.serializer();
            case 13:
                return new h00(m26.f20723a, (byte) 0);
            case 14:
                return new h00(v04.f36362a, (byte) 0);
            case 15:
                return new h00(d26.f5386a, (byte) 0);
            case 16:
                return null;
            case 17:
                f22 f22Var = p92.f26968a;
                return b12.f1947k;
            case 18:
                return null;
            case 19:
                return ra6.Companion.serializer();
            case 20:
                return ov6.m8182j(c04.f3512a);
            case 21:
                return f95.m3330B().toString();
            case 22:
                return a66.Companion.serializer();
            case 23:
                return l14.m6466n("com.skiy.lane.data.model.PlaybackCheckpointAction", a66.values(), new String[]{"start", "progress", "pause", "resume", "seek"}, new Annotation[][]{null, null, null, null, null});
            case 24:
                return ov6.m8182j(c04.f3512a);
            case 25:
                return l14.m6466n("com.skiy.lane.data.model.PlaybackEndReason", o86.values(), new String[]{"completed", "user_skip", "user_stop", "playback_error", "interrupted"}, new Annotation[][]{null, null, null, null, null});
            case 26:
                return new h00(hl8.f12990a, (byte) 0);
            case 27:
                return es6.Companion.serializer();
            case 28:
                return es6.Companion.serializer();
            default:
                return new h00(ba6.f2387a, (byte) 0);
        }
    }
}
