package p000;

import java.util.List;

/* JADX INFO: renamed from: da */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0126da implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5749i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f5750j;

    public /* synthetic */ C0126da(ef5 ef5Var, byte b) {
        this.f5749i = b;
        this.f5750j = ef5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f5749i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f5750j;
        switch (b) {
            case 0:
                List list = AbstractC0310ia.f14120c;
                ((w73) ef5Var.getValue()).mo240b();
                return dc9Var;
            case 1:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 2:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 3:
                ef5Var.setValue(null);
                return dc9Var;
            case 4:
                ef5Var.setValue(null);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return (be4) ef5Var.getValue();
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ef5Var.setValue(null);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ef5Var.setValue(null);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ef5Var.setValue(null);
                return dc9Var;
            case 9:
                be4 be4Var = (be4) ef5Var.getValue();
                if (be4Var != null) {
                    return be4Var;
                }
                vy3.m11160d("Required value was null.");
                fr2.m3617p();
                return null;
            case 10:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 11:
                return (be4) ef5Var.getValue();
            case 12:
                ef5Var.setValue(null);
                return dc9Var;
            case 13:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 14:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 15:
                return (be4) ef5Var.getValue();
            case 16:
                return (be4) ef5Var.getValue();
            case 17:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 18:
                ef5Var.setValue(h55.Downloads);
                return dc9Var;
            case 19:
                ef5Var.setValue(h55.DownloadsWifi);
                return dc9Var;
            case 20:
                ef5Var.setValue(h55.Mobile);
                return dc9Var;
            case 21:
                ef5Var.setValue(h55.Wifi);
                return dc9Var;
            case 22:
                ef5Var.setValue(h55.Motion);
                return dc9Var;
            case 23:
                ef5Var.setValue(null);
                return dc9Var;
            case 24:
                ef5Var.setValue(null);
                return dc9Var;
            case 25:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 26:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 27:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 28:
                ef5Var.setValue(null);
                return dc9Var;
            default:
                ((y73) ef5Var.getValue()).mo37c("Badge renderer failed");
                return dc9Var;
        }
    }
}
