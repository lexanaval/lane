package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fk0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9523i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f9524j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f9525k;

    public /* synthetic */ fk0(long j, Object obj, byte b) {
        this.f9523i = b;
        this.f9524j = j;
        this.f9525k = obj;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        z22 z22Var;
        byte b = this.f9523i;
        long j = this.f9524j;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f9525k;
        switch (b) {
            case 0:
                ((String) obj).getClass();
                ((y73) obj2).mo37c(Long.valueOf(j));
                return dc9Var;
            case 1:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                md2.m7152n0(md2Var, (C0765ul) obj2, 0L, 0L, 0L, this.f9524j, 0.0f, null, 0, 1006);
                return dc9Var;
            case 2:
                oo4 oo4Var = (oo4) obj2;
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                md2.m7146Y(md2Var2, this.f9524j, 0L, 0L, 0.0f, null, null, 126);
                md2.m7144Q0(md2Var2, oo4Var, 0L, 0L, 0.0f, null, null, 0, 126);
                return dc9Var;
            case 3:
                ch4 ch4Var = (ch4) obj2;
                ch4Var.m1734d(p04.m8247c(((p04) ((C0585pr) obj).m8478e()).f26552a, j));
                ch4Var.f4294c.mo240b();
                return dc9Var;
            case 4:
                md2 md2Var3 = (md2) obj;
                md2Var3.getClass();
                rq4.m9394l(md2Var3, (sw8) obj2, this.f9524j, 0L, 0.0f, 252);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((hy5) obj2).m4728i((int) ((5999999999L - nv4.m7754m(((Long) obj).longValue() - j, 0L, 5000000000L)) / 1000000000));
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object key = entry.getKey();
                key.getClass();
                sm6 sm6Var = (sm6) key;
                Object value = entry.getValue();
                value.getClass();
                im6 im6Var = (im6) value;
                boolean z = (sm6Var.f32567b.equals((String) obj2) && sm6Var.f32568c == j) ? false : true;
                if (z && (z22Var = im6Var.f14819f) != null) {
                    z22Var.mo895i(null);
                }
                return Boolean.valueOf(z);
            default:
                md2.m7146Y((md2) obj, this.f9524j, 0L, 0L, nv4.m7751j(((Number) ((w73) obj2).mo240b()).floatValue(), 0.0f, 1.0f), null, null, 118);
                return dc9Var;
        }
    }

    public /* synthetic */ fk0(Object obj, long j, byte b) {
        this.f9523i = b;
        this.f9525k = obj;
        this.f9524j = j;
    }
}
