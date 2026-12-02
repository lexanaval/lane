package p000;

import android.os.StatFs;
import java.io.File;
import java.lang.annotation.Annotation;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.SignStyle;
import java.time.temporal.ChronoField;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ug9 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35654i;

    public /* synthetic */ ug9(byte b) {
        this.f35654i = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        switch (this.f35654i) {
            case 0:
                sg9 sg9Var = new sg9(new C0333iz((byte) 0));
                mr9.m7300h(sg9Var, new y73[]{new z59((byte) 21)}, new z59((byte) 22));
                return new tg9(sg9Var.build());
            case 1:
                C0333iz c0333iz = new C0333iz((byte) 0);
                dw5 dw5Var = dw5.f6782i;
                c0333iz.m5331a(new da8(new nv0(new bh9(dw5Var))));
                c0333iz.m5331a(new nv0(new yg9(dw5Var)));
                return new tg9(new d51(c0333iz.f15387a));
            case 2:
                return new DateTimeFormatterBuilder().parseCaseInsensitive().appendOffsetId().toFormatter();
            case 3:
                return new DateTimeFormatterBuilder().parseCaseInsensitive().appendOffset("+HHmmss", "Z").toFormatter();
            case 4:
                return new DateTimeFormatterBuilder().parseCaseInsensitive().appendOffset("+HHMM", "+0000").toFormatter();
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                o64 o64Var = ku2.f18597i;
                hz5 hz5VarM4804e = ku2.f18598j.m4804e("coil3_disk_cache");
                long jM7754m = 10485760;
                try {
                    File file = hz5VarM4804e.toFile();
                    file.mkdir();
                    StatFs statFs = new StatFs(file.getAbsolutePath());
                    jM7754m = nv4.m7754m((long) (0.02d * statFs.getBlockSizeLong() * statFs.getBlockCountLong()), 10485760L, 262144000L);
                    break;
                } catch (Exception unused) {
                }
                return new cf7(jM7754m, o64Var, hz5VarM4804e);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return dc9.f5870a;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new dq2("com.skiy.lane.ui.navigation.WinterGreetingRoute", fo9.INSTANCE, new Annotation[0]);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new h00(uo9.f35970a, (byte) 0);
            case 9:
                return new dq2("com.skiy.lane.ui.navigation.WinterWishesRoute", fp9.INSTANCE, new Annotation[0]);
            case 10:
                yq9 yq9Var = new yq9(new C0333iz((byte) 0));
                hy1.m4725c(yq9Var);
                mr9.m7305m(yq9Var, '-');
                hy1.m4726f(yq9Var);
                return new zq9(yq9Var.build());
            default:
                return new DateTimeFormatterBuilder().parseCaseInsensitive().appendValue(ChronoField.YEAR, 4, 10, SignStyle.EXCEEDS_PAD).appendLiteral('-').appendValue(ChronoField.MONTH_OF_YEAR, 2).toFormatter();
        }
    }
}
